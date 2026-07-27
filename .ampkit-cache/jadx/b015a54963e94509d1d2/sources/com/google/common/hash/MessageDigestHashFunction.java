package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import defpackage.nz2;
import defpackage.zc1;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
final class MessageDigestHashFunction extends com.google.common.hash.b implements Serializable {
    private final int bytes;
    private final MessageDigest prototype;
    private final boolean supportsClone;
    private final String toString;

    private static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final String algorithmName;
        private final int bytes;
        private final String toString;

        private Object readResolve() {
            return new MessageDigestHashFunction(this.algorithmName, this.bytes, this.toString);
        }

        private SerializedForm(String str, int i, String str2) {
            this.algorithmName = str;
            this.bytes = i;
            this.toString = str2;
        }
    }

    private static final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MessageDigest f11450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11451c;
        private boolean d;

        private void j() {
            nz2.w(!this.d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // defpackage.zc1
        public HashCode e() {
            j();
            this.d = true;
            return this.f11451c == this.f11450b.getDigestLength() ? HashCode.fromBytesNoCopy(this.f11450b.digest()) : HashCode.fromBytesNoCopy(Arrays.copyOf(this.f11450b.digest(), this.f11451c));
        }

        @Override // com.google.common.hash.a
        protected void update(byte b2) {
            j();
            this.f11450b.update(b2);
        }

        private b(MessageDigest messageDigest, int i) {
            this.f11450b = messageDigest;
            this.f11451c = i;
        }

        @Override // com.google.common.hash.a
        protected void update(byte[] bArr, int i, int i2) {
            j();
            this.f11450b.update(bArr, i, i2);
        }

        @Override // com.google.common.hash.a
        protected void update(ByteBuffer byteBuffer) {
            j();
            this.f11450b.update(byteBuffer);
        }
    }

    MessageDigestHashFunction(String str, String str2) {
        MessageDigest messageDigest = getMessageDigest(str);
        this.prototype = messageDigest;
        this.bytes = messageDigest.getDigestLength();
        this.toString = (String) nz2.p(str2);
        this.supportsClone = supportsClone(messageDigest);
    }

    private static MessageDigest getMessageDigest(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    private static boolean supportsClone(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    public int bits() {
        return this.bytes * 8;
    }

    @Override // defpackage.wc1
    public zc1 newHasher() {
        if (this.supportsClone) {
            try {
                return new b((MessageDigest) this.prototype.clone(), this.bytes);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(getMessageDigest(this.prototype.getAlgorithm()), this.bytes);
    }

    public String toString() {
        return this.toString;
    }

    Object writeReplace() {
        return new SerializedForm(this.prototype.getAlgorithm(), this.bytes, this.toString);
    }

    MessageDigestHashFunction(String str, int i, String str2) {
        this.toString = (String) nz2.p(str2);
        MessageDigest messageDigest = getMessageDigest(str);
        this.prototype = messageDigest;
        int digestLength = messageDigest.getDigestLength();
        nz2.g(i >= 4 && i <= digestLength, "bytes (%s) must be >= 4 and < %s", i, digestLength);
        this.bytes = i;
        this.supportsClone = supportsClone(messageDigest);
    }
}
