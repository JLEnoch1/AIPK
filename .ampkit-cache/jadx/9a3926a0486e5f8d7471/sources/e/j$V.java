package e;

import f.InterfaceC0257j$e;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes2.dex */
class j$V implements j$J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection f9472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Iterator f9473b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f9475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9476e;

    public j$V(Collection collection, int i6) {
        this.f9472a = collection;
        this.f9474c = (i6 & _BufferKt.SEGMENTING_THRESHOLD) == 0 ? i6 | 64 | Http2.INITIAL_MAX_FRAME_SIZE : i6;
    }

    @Override // e.j$J
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        interfaceC0257j$e.getClass();
        Iterator it = this.f9473b;
        if (it == null) {
            Iterator it2 = this.f9472a.iterator();
            this.f9473b = it2;
            this.f9475d = r0.size();
            it = it2;
        }
        if (it instanceof InterfaceC0236j$j) {
            ((InterfaceC0236j$j) it).b(interfaceC0257j$e);
        } else {
            while (it.hasNext()) {
                interfaceC0257j$e.s(it.next());
            }
        }
    }

    @Override // e.j$J
    public final int characteristics() {
        return this.f9474c;
    }

    @Override // e.j$J
    public final long estimateSize() {
        if (this.f9473b != null) {
            return this.f9475d;
        }
        Collection collection = this.f9472a;
        this.f9473b = collection.iterator();
        long size = collection.size();
        this.f9475d = size;
        return size;
    }

    @Override // e.j$J
    public Comparator getComparator() {
        if (AbstractC0227j$a.i(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    @Override // e.j$J
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC0227j$a.h(this);
    }

    @Override // e.j$J
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return AbstractC0227j$a.i(this, i6);
    }

    @Override // e.j$J
    public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        interfaceC0257j$e.getClass();
        if (this.f9473b == null) {
            this.f9473b = this.f9472a.iterator();
            this.f9475d = r0.size();
        }
        if (!this.f9473b.hasNext()) {
            return false;
        }
        interfaceC0257j$e.s(this.f9473b.next());
        return true;
    }

    @Override // e.j$J
    public final j$J trySplit() {
        long size;
        Iterator it = this.f9473b;
        if (it == null) {
            Collection collection = this.f9472a;
            Iterator it2 = collection.iterator();
            this.f9473b = it2;
            size = collection.size();
            this.f9475d = size;
            it = it2;
        } else {
            size = this.f9475d;
        }
        if (size <= 1 || !it.hasNext()) {
            return null;
        }
        int i6 = this.f9476e + Segment.SHARE_MINIMUM;
        if (i6 > size) {
            i6 = (int) size;
        }
        if (i6 > 33554432) {
            i6 = 33554432;
        }
        Object[] objArr = new Object[i6];
        int i7 = 0;
        do {
            objArr[i7] = it.next();
            i7++;
            if (i7 >= i6) {
                break;
            }
        } while (it.hasNext());
        this.f9476e = i7;
        long j6 = this.f9475d;
        if (j6 != Long.MAX_VALUE) {
            this.f9475d = j6 - ((long) i7);
        }
        return new j$O(objArr, 0, i7, this.f9474c);
    }
}
