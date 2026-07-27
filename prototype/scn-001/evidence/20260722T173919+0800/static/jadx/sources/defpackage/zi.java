package defpackage;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;

/* JADX INFO: loaded from: classes3.dex */
final class zi<T> extends kp0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f28718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f28719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f28720c;

    zi(@Nullable Integer num, T t, Priority priority) {
        this.f28718a = num;
        if (t == null) {
            throw new NullPointerException("Null payload");
        }
        this.f28719b = t;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f28720c = priority;
    }

    @Override // defpackage.kp0
    @Nullable
    public Integer a() {
        return this.f28718a;
    }

    @Override // defpackage.kp0
    public T b() {
        return this.f28719b;
    }

    @Override // defpackage.kp0
    public Priority c() {
        return this.f28720c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kp0)) {
            return false;
        }
        kp0 kp0Var = (kp0) obj;
        Integer num = this.f28718a;
        if (num != null ? num.equals(kp0Var.a()) : kp0Var.a() == null) {
            if (this.f28719b.equals(kp0Var.b()) && this.f28720c.equals(kp0Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f28718a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f28719b.hashCode()) * 1000003) ^ this.f28720c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f28718a + ", payload=" + this.f28719b + ", priority=" + this.f28720c + "}";
    }
}
