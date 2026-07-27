package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class yw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f28532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f28533b;

    public yw(byte[] bArr, byte[] bArr2) {
        pn1.f(bArr, "ciphertext");
        pn1.f(bArr2, "initializationVector");
        this.f28532a = bArr;
        this.f28533b = bArr2;
    }

    public final byte[] a() {
        return this.f28532a;
    }

    public final byte[] b() {
        return this.f28533b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw)) {
            return false;
        }
        yw ywVar = (yw) obj;
        return pn1.a(this.f28532a, ywVar.f28532a) && pn1.a(this.f28533b, ywVar.f28533b);
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f28532a) * 31) + Arrays.hashCode(this.f28533b);
    }

    public String toString() {
        return "CiphertextWrapper(ciphertext=" + Arrays.toString(this.f28532a) + ", initializationVector=" + Arrays.toString(this.f28533b) + ')';
    }
}
