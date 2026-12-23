package com.google.common.io;

import com.google.common.base.FinalizablePhantomReference;
import com.google.common.base.FinalizableReferenceQueue;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.Sets;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.Reference;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class FileBackedOutputStream extends OutputStream {
    private static final boolean IS_REACHABILITY_FENCE_METHOD_USABLE = computeIsReachabilityFenceMethodUsable();
    private final FbosByteSource byteSource;
    private final State state;

    private static final class MemoryOutput extends ByteArrayOutputStream {
        private MemoryOutput() {
        }

        byte[] getBuffer() {
            return this.buf;
        }

        int getCount() {
            return this.count;
        }
    }

    File getFile() {
        return this.state.getFile();
    }

    public FileBackedOutputStream(int fileThreshold) {
        this(fileThreshold, false);
    }

    public FileBackedOutputStream(int fileThreshold, boolean resetWhenGarbageCollected) {
        Preconditions.checkArgument(fileThreshold >= 0, "fileThreshold must be non-negative, but was %s", fileThreshold);
        State state = new State(fileThreshold, resetWhenGarbageCollected);
        this.state = state;
        FbosByteSource fbosByteSource = new FbosByteSource(state);
        this.byteSource = fbosByteSource;
        if (resetWhenGarbageCollected) {
            FinalizableReference.register(fbosByteSource);
        }
    }

    private static final class FinalizableReference extends FinalizablePhantomReference<ByteSource> {
        static final FinalizableReferenceQueue referenceQueue = new FinalizableReferenceQueue();
        static final Set<FinalizableReference> references = Sets.newConcurrentHashSet();
        final State state;

        static void register(FbosByteSource referent) {
            references.add(new FinalizableReference(referent));
        }

        FinalizableReference(FbosByteSource referent) {
            super(referent, referenceQueue);
            this.state = referent.state;
        }

        @Override // com.google.common.base.FinalizableReference
        public void finalizeReferent() {
            references.remove(this);
            try {
                this.state.reset();
            } catch (Throwable th) {
                th.printStackTrace(System.err);
            }
        }
    }

    private static final class FbosByteSource extends ByteSource {
        final State state;

        FbosByteSource(State state) {
            this.state = state;
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openStream() throws IOException {
            return this.state.openInputStream();
        }
    }

    public ByteSource asByteSource() {
        return this.byteSource;
    }

    public void reset() throws IOException {
        try {
            this.state.reset();
        } finally {
            reachabilityFence(this.byteSource);
        }
    }

    @Override // java.io.OutputStream
    public void write(int b) throws IOException {
        try {
            this.state.write(b);
        } finally {
            reachabilityFence(this.byteSource);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] b) throws IOException {
        write(b, 0, b.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b, int off, int len) throws IOException {
        try {
            this.state.write(b, off, len);
        } finally {
            reachabilityFence(this.byteSource);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.state.close();
        } finally {
            reachabilityFence(this.byteSource);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.state.flush();
        } finally {
            reachabilityFence(this.byteSource);
        }
    }

    private static final class State {
        File file;
        final int fileThreshold;
        MemoryOutput memory;
        OutputStream out;
        final boolean resetWhenGarbageCollected;

        State(int fileThreshold, boolean resetWhenGarbageCollected) {
            this.fileThreshold = fileThreshold;
            this.resetWhenGarbageCollected = resetWhenGarbageCollected;
            MemoryOutput memoryOutput = new MemoryOutput();
            this.memory = memoryOutput;
            this.out = memoryOutput;
        }

        synchronized File getFile() {
            return this.file;
        }

        synchronized InputStream openInputStream() throws IOException {
            if (this.file != null) {
                return new FileInputStream(this.file);
            }
            Objects.requireNonNull(this.memory);
            return new ByteArrayInputStream(this.memory.getBuffer(), 0, this.memory.getCount());
        }

        synchronized void reset() throws IOException {
            try {
                close();
                MemoryOutput memoryOutput = this.memory;
                if (memoryOutput == null) {
                    this.memory = new MemoryOutput();
                } else {
                    memoryOutput.reset();
                }
                this.out = this.memory;
                File file = this.file;
                if (file != null) {
                    this.file = null;
                    if (!file.delete()) {
                        throw new IOException("Could not delete: " + file);
                    }
                }
            } catch (Throwable th) {
                if (this.memory == null) {
                    this.memory = new MemoryOutput();
                } else {
                    this.memory.reset();
                }
                this.out = this.memory;
                File file2 = this.file;
                if (file2 != null) {
                    this.file = null;
                    if (!file2.delete()) {
                        throw new IOException("Could not delete: " + file2);
                    }
                }
                throw th;
            }
        }

        synchronized void write(int b) throws IOException {
            update(1);
            this.out.write(b);
        }

        synchronized void write(byte[] b, int off, int len) throws IOException {
            update(len);
            this.out.write(b, off, len);
        }

        synchronized void close() throws IOException {
            this.out.close();
        }

        synchronized void flush() throws IOException {
            this.out.flush();
        }

        void update(int len) throws IOException {
            MemoryOutput memoryOutput = this.memory;
            if (memoryOutput == null || memoryOutput.getCount() + len <= this.fileThreshold) {
                return;
            }
            File fileCreateTempFile = TempFileCreator.INSTANCE.createTempFile("FileBackedOutputStream");
            if (this.resetWhenGarbageCollected) {
                fileCreateTempFile.deleteOnExit();
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream2.write(this.memory.getBuffer(), 0, this.memory.getCount());
                    fileOutputStream2.flush();
                    this.out = fileOutputStream2;
                    this.file = fileCreateTempFile;
                    this.memory = null;
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e.addSuppressed(e2);
                        }
                    }
                    fileCreateTempFile.delete();
                    throw e;
                }
            } catch (IOException e3) {
                e = e3;
            }
        }
    }

    static void reachabilityFence(Object o) {
        if (IS_REACHABILITY_FENCE_METHOD_USABLE) {
            Reference.reachabilityFence(o);
        }
    }

    private static boolean computeIsReachabilityFenceMethodUsable() {
        try {
            Reference.class.getMethod("reachabilityFence", Object.class).invoke(null, FileBackedOutputStream.class);
            return true;
        } catch (IllegalAccessException | NoSuchMethodException unused) {
            return false;
        } catch (InvocationTargetException e) {
            Throwables.throwIfUnchecked(e.getCause());
            throw new AssertionError(e.getCause());
        }
    }
}
