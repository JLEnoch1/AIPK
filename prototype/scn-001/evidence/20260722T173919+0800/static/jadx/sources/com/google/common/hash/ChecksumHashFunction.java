package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import defpackage.nz2;
import defpackage.zc1;
import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
final class ChecksumHashFunction extends com.google.common.hash.b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final e<? extends Checksum> checksumSupplier;
    private final String toString;

    private final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Checksum f11446b;

        @Override // defpackage.zc1
        public HashCode e() {
            long value = this.f11446b.getValue();
            return ChecksumHashFunction.this.bits == 32 ? HashCode.fromInt((int) value) : HashCode.fromLong(value);
        }

        @Override // com.google.common.hash.a
        protected void update(byte b2) {
            this.f11446b.update(b2);
        }

        private b(Checksum checksum) {
            this.f11446b = (Checksum) nz2.p(checksum);
        }

        @Override // com.google.common.hash.a
        protected void update(byte[] bArr, int i, int i2) {
            this.f11446b.update(bArr, i, i2);
        }
    }

    ChecksumHashFunction(e<? extends Checksum> eVar, int i, String str) {
        this.checksumSupplier = (e) nz2.p(eVar);
        nz2.f(i == 32 || i == 64, "bits (%s) must be either 32 or 64", i);
        this.bits = i;
        this.toString = (String) nz2.p(str);
    }

    public int bits() {
        return this.bits;
    }

    @Override // defpackage.wc1
    public zc1 newHasher() {
        return new b(this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
