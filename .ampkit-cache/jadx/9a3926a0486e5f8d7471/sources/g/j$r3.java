package g;

import e.AbstractC0227j$a;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$r3 extends j$t3 implements e.j$H {
    j$r3(e.j$H j_h, long j6, long j7) {
        super(j_h, j6, j7);
    }

    j$r3(e.j$H j_h, j$r3 j_r3) {
        super(j_h, j_r3);
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: forEachRemaining, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void l(Object obj) {
        obj.getClass();
        j$V2 j_v2Y = null;
        while (true) {
            int iW = w();
            if (iW == 1) {
                return;
            }
            e.j$J j_j = this.f10483a;
            if (iW != 2) {
                ((e.j$H) j_j).l(obj);
                return;
            }
            if (j_v2Y == null) {
                j_v2Y = y();
            } else {
                j_v2Y.f10303b = 0;
            }
            long j6 = 0;
            while (((e.j$H) j_j).p(j_v2Y)) {
                j6++;
                if (j6 >= 128) {
                    break;
                }
            }
            if (j6 == 0) {
                return;
            } else {
                j_v2Y.b(obj, t(j6));
            }
        }
    }

    @Override // e.j$J
    public final Comparator getComparator() {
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

    @Override // e.j$H
    /* JADX INFO: renamed from: tryAdvance, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final boolean p(Object obj) {
        obj.getClass();
        while (w() != 1 && ((e.j$H) this.f10483a).p(this)) {
            if (t(1L) == 1) {
                x(obj);
                return true;
            }
        }
        return false;
    }

    protected abstract void x(Object obj);

    protected abstract j$V2 y();
}
