package g;

import e.AbstractC0227j$a;
import f.InterfaceC0257j$e;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class j$Y2 implements e.j$J, InterfaceC0257j$e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f10310d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.j$J f10311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f10312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f10313c;

    j$Y2(e.j$J j_j) {
        this(j_j, new ConcurrentHashMap());
    }

    private j$Y2(e.j$J j_j, ConcurrentHashMap concurrentHashMap) {
        this.f10311a = j_j;
        this.f10312b = concurrentHashMap;
    }

    @Override // e.j$J
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        this.f10311a.b(new C0321j$l(6, this, interfaceC0257j$e));
    }

    @Override // e.j$J
    public final int characteristics() {
        return (this.f10311a.characteristics() & (-16469)) | 1;
    }

    @Override // e.j$J
    public final long estimateSize() {
        return this.f10311a.estimateSize();
    }

    @Override // e.j$J
    public final Comparator getComparator() {
        return this.f10311a.getComparator();
    }

    @Override // e.j$J
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC0227j$a.h(this);
    }

    @Override // e.j$J
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return AbstractC0227j$a.i(this, i6);
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        this.f10313c = obj;
    }

    @Override // e.j$J
    public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        while (this.f10311a.r(this)) {
            Object obj = this.f10313c;
            if (obj == null) {
                obj = f10310d;
            }
            if (this.f10312b.putIfAbsent(obj, Boolean.TRUE) == null) {
                interfaceC0257j$e.s(this.f10313c);
                this.f10313c = null;
                return true;
            }
        }
        return false;
    }

    final void t(InterfaceC0257j$e interfaceC0257j$e, Object obj) {
        if (this.f10312b.putIfAbsent(obj != null ? obj : f10310d, Boolean.TRUE) == null) {
            interfaceC0257j$e.s(obj);
        }
    }

    @Override // e.j$J
    public final e.j$J trySplit() {
        e.j$J j_jTrySplit = this.f10311a.trySplit();
        if (j_jTrySplit != null) {
            return new j$Y2(j_jTrySplit, this.f10312b);
        }
        return null;
    }
}
