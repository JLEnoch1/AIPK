package f;

import java.util.function.DoubleConsumer;

/* JADX INFO: renamed from: f.j$h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0260j$h implements InterfaceC0261j$i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DoubleConsumer f9922a;

    private /* synthetic */ C0260j$h(DoubleConsumer doubleConsumer) {
        this.f9922a = doubleConsumer;
    }

    public static /* synthetic */ C0260j$h b(DoubleConsumer doubleConsumer) {
        if (doubleConsumer == null) {
            return null;
        }
        return new C0260j$h(doubleConsumer);
    }

    @Override // f.InterfaceC0261j$i
    public final /* synthetic */ void d(double d6) {
        this.f9922a.accept(d6);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0260j$h) {
            obj = ((C0260j$h) obj).f9922a;
        }
        return this.f9922a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9922a.hashCode();
    }
}
