package f;

import java.util.function.IntConsumer;

/* JADX INFO: renamed from: f.j$s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0271j$s implements InterfaceC0272j$t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IntConsumer f9929a;

    private /* synthetic */ C0271j$s(IntConsumer intConsumer) {
        this.f9929a = intConsumer;
    }

    public static /* synthetic */ C0271j$s b(IntConsumer intConsumer) {
        if (intConsumer == null) {
            return null;
        }
        return new C0271j$s(intConsumer);
    }

    @Override // f.InterfaceC0272j$t
    public final /* synthetic */ void e(int i6) {
        this.f9929a.accept(i6);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0271j$s) {
            obj = ((C0271j$s) obj).f9929a;
        }
        return this.f9929a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9929a.hashCode();
    }
}
