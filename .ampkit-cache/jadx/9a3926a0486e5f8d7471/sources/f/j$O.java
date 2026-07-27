package f;

import java.util.function.ObjIntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$O implements j$P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObjIntConsumer f9912a;

    private /* synthetic */ j$O(ObjIntConsumer objIntConsumer) {
        this.f9912a = objIntConsumer;
    }

    public static /* synthetic */ j$O a(ObjIntConsumer objIntConsumer) {
        if (objIntConsumer == null) {
            return null;
        }
        return new j$O(objIntConsumer);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$O) {
            obj = ((j$O) obj).f9912a;
        }
        return this.f9912a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9912a.hashCode();
    }

    @Override // f.j$P
    public final /* synthetic */ void p(int i6, Object obj) {
        this.f9912a.accept(obj, i6);
    }
}
