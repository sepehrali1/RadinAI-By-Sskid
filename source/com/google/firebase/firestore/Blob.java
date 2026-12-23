package com.google.firebase.firestore;

import com.google.firebase.firestore.util.Preconditions;
import com.google.firebase.firestore.util.Util;
import com.google.protobuf.ByteString;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Blob implements Comparable<Blob> {
    private final ByteString bytes;
    private final int subtype;

    private Blob(ByteString byteString, int i) {
        this.bytes = byteString;
        this.subtype = i;
    }

    public static Blob fromBytes(byte[] bArr) {
        Preconditions.checkNotNull(bArr, "Provided bytes array must not be null.");
        return new Blob(ByteString.copyFrom(bArr), 0);
    }

    public static Blob fromByteString(ByteString byteString) {
        Preconditions.checkNotNull(byteString, "Provided ByteString must not be null.");
        return new Blob(byteString, 0);
    }

    public static Blob createBsonBinary(byte[] bArr) {
        Preconditions.checkNotNull(bArr, "Provided bytes array must not be null.");
        return new Blob(ByteString.copyFrom(bArr), 0);
    }

    public static Blob createBsonBinary(int i, byte[] bArr) {
        Preconditions.checkNotNull(bArr, "Provided bytes array must not be null.");
        if (i < 0 || i > 255) {
            throw new IllegalArgumentException("The subtype for Blob must be a value in the inclusive [0, 255] range.");
        }
        return new Blob(ByteString.copyFrom(bArr), i);
    }

    public static Blob createBsonBinary(int i, ByteString byteString) {
        Preconditions.checkNotNull(byteString, "Provided ByteString must not be null.");
        if (i < 0 || i > 255) {
            throw new IllegalArgumentException("The subtype for Blob must be a value in the inclusive [0, 255] range.");
        }
        return new Blob(byteString, i);
    }

    public int getSubType() {
        return this.subtype;
    }

    public byte[] toBytes() {
        return this.bytes.toByteArray();
    }

    public String toString() {
        return "Blob { bytes=" + Util.toDebugString(this.bytes) + ", subtype=" + this.subtype + " }";
    }

    public ByteString toByteString() {
        return this.bytes;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Blob)) {
            return false;
        }
        Blob blob = (Blob) obj;
        return this.subtype == blob.subtype && this.bytes.equals(blob.bytes);
    }

    public int hashCode() {
        return Objects.hash(this.bytes, Integer.valueOf(this.subtype));
    }

    @Override // java.lang.Comparable
    public int compareTo(Blob blob) {
        int iCompare = Integer.compare(this.subtype, blob.subtype);
        return iCompare != 0 ? iCompare : Util.compareByteStrings(this.bytes, blob.bytes);
    }
}
