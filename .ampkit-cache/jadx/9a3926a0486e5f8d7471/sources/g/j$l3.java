package g;

import e.AbstractC0227j$a;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$l3 extends j$n3 implements e.j$H {
    j$l3(e.j$H j_h, long j6, long j7) {
        super(j_h, j6, j7, 0L, Math.min(j_h.estimateSize(), j7));
    }

    j$l3(e.j$H j_h, long j6, long j7, long j8, long j9) {
        super(j_h, j6, j7, j8, j9);
    }

    protected abstract Object d();

    @Override // e.j$H
    /* JADX INFO: renamed from: forEachRemaining, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void l(Object obj) {
        obj.getClass();
        long j6 = this.f10432e;
        long j7 = this.f10428a;
        if (j7 >= j6) {
            return;
        }
        long j8 = this.f10431d;
        if (j8 >= j6) {
            return;
        }
        if (j8 >= j7 && ((e.j$H) this.f10430c).estimateSize() + j8 <= this.f10429b) {
            ((e.j$H) this.f10430c).l(obj);
            this.f10431d = this.f10432e;
            return;
        }
        while (j7 > this.f10431d) {
            ((e.j$H) this.f10430c).p(d());
            this.f10431d++;
        }
        while (this.f10431d < this.f10432e) {
            ((e.j$H) this.f10430c).p(obj);
            this.f10431d++;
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
        long j6;
        obj.getClass();
        long j7 = this.f10432e;
        long j8 = this.f10428a;
        if (j8 >= j7) {
            return false;
        }
        while (true) {
            j6 = this.f10431d;
            if (j8 <= j6) {
                break;
            }
            ((e.j$H) this.f10430c).p(d());
            this.f10431d++;
        }
        if (j6 >= this.f10432e) {
            return false;
        }
        this.f10431d = j6 + 1;
        return ((e.j$H) this.f10430c).p(obj);
    }
}
