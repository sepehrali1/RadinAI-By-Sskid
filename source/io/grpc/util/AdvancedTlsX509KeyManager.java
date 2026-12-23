package io.grpc.util;

import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedKeyManager;

/* JADX INFO: loaded from: classes6.dex */
public final class AdvancedTlsX509KeyManager extends X509ExtendedKeyManager {
    static final String ALIAS_PREFIX = "key-";
    private static final int MINIMUM_REFRESH_PERIOD_IN_MINUTES = 1;
    private static final Logger log = Logger.getLogger(AdvancedTlsX509KeyManager.class.getName());
    private final AtomicInteger revision = new AtomicInteger(0);
    private volatile KeyInfoSnapshot snapshot = new KeyInfoSnapshot(null, null);

    public interface Closeable extends java.io.Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        void close();
    }

    private String alias() {
        KeyInfo keyInfo = this.snapshot.current;
        if (keyInfo != null) {
            return keyInfo.alias;
        }
        return null;
    }

    @Override // javax.net.ssl.X509KeyManager
    public PrivateKey getPrivateKey(String str) {
        KeyInfoSnapshot keyInfoSnapshot = this.snapshot;
        if (keyInfoSnapshot.current != null && keyInfoSnapshot.current.alias.equals(str)) {
            return keyInfoSnapshot.current.key;
        }
        if (keyInfoSnapshot.previous == null || !keyInfoSnapshot.previous.alias.equals(str)) {
            return null;
        }
        return keyInfoSnapshot.previous.key;
    }

    @Override // javax.net.ssl.X509KeyManager
    public X509Certificate[] getCertificateChain(String str) {
        KeyInfoSnapshot keyInfoSnapshot = this.snapshot;
        if (keyInfoSnapshot.current != null && keyInfoSnapshot.current.alias.equals(str)) {
            return (X509Certificate[]) Arrays.copyOf(keyInfoSnapshot.current.certs, keyInfoSnapshot.current.certs.length);
        }
        if (keyInfoSnapshot.previous == null || !keyInfoSnapshot.previous.alias.equals(str)) {
            return null;
        }
        return (X509Certificate[]) Arrays.copyOf(keyInfoSnapshot.previous.certs, keyInfoSnapshot.previous.certs.length);
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getClientAliases(String str, Principal[] principalArr) {
        String strAlias = alias();
        if (strAlias != null) {
            return new String[]{strAlias};
        }
        return null;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
        return alias();
    }

    @Override // javax.net.ssl.X509ExtendedKeyManager
    public String chooseEngineClientAlias(String[] strArr, Principal[] principalArr, SSLEngine sSLEngine) {
        return alias();
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getServerAliases(String str, Principal[] principalArr) {
        String strAlias = alias();
        if (strAlias != null) {
            return new String[]{strAlias};
        }
        return null;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
        return alias();
    }

    @Override // javax.net.ssl.X509ExtendedKeyManager
    public String chooseEngineServerAlias(String str, Principal[] principalArr, SSLEngine sSLEngine) {
        return alias();
    }

    @Deprecated
    public void updateIdentityCredentials(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
        updateIdentityCredentials(x509CertificateArr, privateKey);
    }

    public void updateIdentityCredentials(X509Certificate[] x509CertificateArr, PrivateKey privateKey) {
        this.snapshot = new KeyInfoSnapshot(new KeyInfo((X509Certificate[]) Preconditions.checkNotNull(x509CertificateArr, "certs"), (PrivateKey) Preconditions.checkNotNull(privateKey, "key"), ALIAS_PREFIX + this.revision.incrementAndGet()), this.snapshot.current);
    }

    public Closeable updateIdentityCredentials(File file, File file2, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) throws GeneralSecurityException, IOException {
        long j2;
        TimeUnit timeUnit2;
        if (!readAndUpdate(file, file2, 0L, 0L).success) {
            throw new GeneralSecurityException("Files were unmodified before their initial update. Probably a bug.");
        }
        if (((TimeUnit) Preconditions.checkNotNull(timeUnit, "unit")).toMinutes(j) < 1) {
            log.log(Level.FINE, "Provided refresh period of {0} {1} is too small. Default value of {2} minute(s) will be used.", new Object[]{Long.valueOf(j), timeUnit.name(), 1});
            timeUnit2 = TimeUnit.MINUTES;
            j2 = 1;
        } else {
            j2 = j;
            timeUnit2 = timeUnit;
        }
        final ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = ((ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService, "executor")).scheduleWithFixedDelay(new LoadFilePathExecution(file, file2), j2, j2, timeUnit2);
        return new Closeable() { // from class: io.grpc.util.AdvancedTlsX509KeyManager$$ExternalSyntheticLambda0
            @Override // io.grpc.util.AdvancedTlsX509KeyManager.Closeable, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                scheduledFutureScheduleWithFixedDelay.cancel(false);
            }
        };
    }

    public void updateIdentityCredentials(File file, File file2) throws GeneralSecurityException, IOException {
        if (!readAndUpdate(file, file2, 0L, 0L).success) {
            throw new GeneralSecurityException("Files were unmodified before their initial update. Probably a bug.");
        }
    }

    @Deprecated
    public void updateIdentityCredentialsFromFile(File file, File file2) throws GeneralSecurityException, IOException {
        updateIdentityCredentials(file2, file);
    }

    @Deprecated
    public Closeable updateIdentityCredentialsFromFile(File file, File file2, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) throws GeneralSecurityException, IOException {
        return updateIdentityCredentials(file2, file, j, timeUnit, scheduledExecutorService);
    }

    private static class KeyInfo {
        final String alias;
        final X509Certificate[] certs;
        final PrivateKey key;

        public KeyInfo(X509Certificate[] x509CertificateArr, PrivateKey privateKey, String str) {
            this.certs = x509CertificateArr;
            this.key = privateKey;
            this.alias = str;
        }
    }

    private static class KeyInfoSnapshot {
        final KeyInfo current;
        final KeyInfo previous;

        KeyInfoSnapshot(KeyInfo keyInfo, KeyInfo keyInfo2) {
            this.current = keyInfo;
            this.previous = keyInfo2;
        }
    }

    private class LoadFilePathExecution implements Runnable {
        File certFile;
        long currentCertTime = 0;
        long currentKeyTime = 0;
        File keyFile;

        public LoadFilePathExecution(File file, File file2) {
            this.certFile = file;
            this.keyFile = file2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                UpdateResult andUpdate = AdvancedTlsX509KeyManager.this.readAndUpdate(this.certFile, this.keyFile, this.currentKeyTime, this.currentCertTime);
                if (andUpdate.success) {
                    this.currentCertTime = andUpdate.certTime;
                    this.currentKeyTime = andUpdate.keyTime;
                }
            } catch (IOException | GeneralSecurityException e) {
                AdvancedTlsX509KeyManager.log.log(Level.SEVERE, String.format("Failed refreshing certificate and private key chain from files. Using previous ones (certFile lastModified = %s, keyFile lastModified = %s)", Long.valueOf(this.certFile.lastModified()), Long.valueOf(this.keyFile.lastModified())), e);
            }
        }
    }

    private static class UpdateResult {
        long certTime;
        long keyTime;
        boolean success;

        public UpdateResult(boolean z, long j, long j2) {
            this.success = z;
            this.certTime = j;
            this.keyTime = j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UpdateResult readAndUpdate(File file, File file2, long j, long j2) throws GeneralSecurityException, IOException {
        long jLastModified = ((File) Preconditions.checkNotNull(file2, "keyFile")).lastModified();
        long jLastModified2 = ((File) Preconditions.checkNotNull(file, "certFile")).lastModified();
        if (jLastModified != j && jLastModified2 != j2) {
            FileInputStream fileInputStream = new FileInputStream(file2);
            try {
                PrivateKey privateKey = CertificateUtils.getPrivateKey(fileInputStream);
                fileInputStream = new FileInputStream(file);
                try {
                    updateIdentityCredentials(CertificateUtils.getX509Certificates(fileInputStream), privateKey);
                    UpdateResult updateResult = new UpdateResult(true, jLastModified, jLastModified2);
                    fileInputStream.close();
                    return updateResult;
                } finally {
                    fileInputStream.close();
                }
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
            }
        }
        return new UpdateResult(false, j, j2);
    }
}
