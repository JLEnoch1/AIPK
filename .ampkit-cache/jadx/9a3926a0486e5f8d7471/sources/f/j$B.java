package f;

import java.util.function.LongBinaryOperator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$B implements j$C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LongBinaryOperator f9904a;

    private /* synthetic */ j$B(LongBinaryOperator longBinaryOperator) {
        this.f9904a = longBinaryOperator;
    }

    public static /* synthetic */ j$B a(LongBinaryOperator longBinaryOperator) {
        if (longBinaryOperator == null) {
            return null;
        }
        return new j$B(longBinaryOperator);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$B) {
            obj = ((j$B) obj).f9904a;
        }
        return this.f9904a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9904a.hashCode();
    }

    @Override // f.j$C
    public final /* synthetic */ long k(long j6, long j7) {
        return this.f9904a.applyAsLong(j6, j7);
    }
}
