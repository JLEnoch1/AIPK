package defpackage;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class mo0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qo0 f24287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f24288b;

    public mo0(@NonNull qo0 qo0Var, @NonNull byte[] bArr) {
        if (qo0Var == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f24287a = qo0Var;
        this.f24288b = bArr;
    }

    public byte[] a() {
        return this.f24288b;
    }

    public qo0 b() {
        return this.f24287a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mo0)) {
            return false;
        }
        mo0 mo0Var = (mo0) obj;
        if (this.f24287a.equals(mo0Var.f24287a)) {
            return Arrays.equals(this.f24288b, mo0Var.f24288b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f24287a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f24288b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f24287a + ", bytes=[...]}";
    }
}
