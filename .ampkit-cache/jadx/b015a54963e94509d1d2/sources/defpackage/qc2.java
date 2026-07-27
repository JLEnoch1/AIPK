package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class qc2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f25513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f25514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f25515c;

    public qc2() {
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f25513a = cls;
        this.f25514b = cls2;
        this.f25515c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        qc2 qc2Var = (qc2) obj;
        return this.f25513a.equals(qc2Var.f25513a) && this.f25514b.equals(qc2Var.f25514b) && o54.d(this.f25515c, qc2Var.f25515c);
    }

    public int hashCode() {
        int iHashCode = ((this.f25513a.hashCode() * 31) + this.f25514b.hashCode()) * 31;
        Class<?> cls = this.f25515c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f25513a + ", second=" + this.f25514b + '}';
    }

    public qc2(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
