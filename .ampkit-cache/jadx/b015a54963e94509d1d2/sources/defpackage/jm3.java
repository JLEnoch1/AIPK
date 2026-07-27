package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class jm3 implements Comparable<jm3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23117b;

    public jm3(int i, int i2) {
        this.f23116a = i;
        this.f23117b = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull jm3 jm3Var) {
        int i = this.f23117b * this.f23116a;
        int i2 = jm3Var.f23117b * jm3Var.f23116a;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public jm3 c() {
        return new jm3(this.f23117b, this.f23116a);
    }

    public jm3 d(jm3 jm3Var) {
        int i = this.f23116a;
        int i2 = jm3Var.f23117b;
        int i3 = i * i2;
        int i4 = jm3Var.f23116a;
        int i5 = this.f23117b;
        return i3 <= i4 * i5 ? new jm3(i4, (i5 * i4) / i) : new jm3((i * i2) / i5, i2);
    }

    public jm3 e(jm3 jm3Var) {
        int i = this.f23116a;
        int i2 = jm3Var.f23117b;
        int i3 = i * i2;
        int i4 = jm3Var.f23116a;
        int i5 = this.f23117b;
        return i3 >= i4 * i5 ? new jm3(i4, (i5 * i4) / i) : new jm3((i * i2) / i5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        jm3 jm3Var = (jm3) obj;
        return this.f23116a == jm3Var.f23116a && this.f23117b == jm3Var.f23117b;
    }

    public int hashCode() {
        return (this.f23116a * 31) + this.f23117b;
    }

    public String toString() {
        return this.f23116a + "x" + this.f23117b;
    }
}
