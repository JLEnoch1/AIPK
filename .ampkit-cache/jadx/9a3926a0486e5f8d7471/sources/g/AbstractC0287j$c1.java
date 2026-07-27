package g;

import java.util.Deque;

/* JADX INFO: renamed from: g.j$c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0287j$c1 extends AbstractC0295j$e1 implements e.j$H {
    AbstractC0287j$c1(j$A0 j_a0) {
        super(j_a0);
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: forEachRemaining, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void l(Object obj) {
        if (this.f10351a == null) {
            return;
        }
        if (this.f10354d != null) {
            while (p(obj)) {
            }
            return;
        }
        e.j$J j_j = this.f10353c;
        if (j_j != null) {
            ((e.j$H) j_j).l(obj);
            return;
        }
        Deque dequeD = d();
        while (true) {
            j$A0 j_a0 = (j$A0) AbstractC0295j$e1.a(dequeD);
            if (j_a0 == null) {
                this.f10351a = null;
                return;
            }
            j_a0.l(obj);
        }
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: tryAdvance, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final boolean p(Object obj) {
        j$A0 j_a0;
        if (!e()) {
            return false;
        }
        boolean zP = ((e.j$H) this.f10354d).p(obj);
        if (!zP) {
            if (this.f10353c == null && (j_a0 = (j$A0) AbstractC0295j$e1.a(this.f10355e)) != null) {
                e.j$H j_hSpliterator = j_a0.spliterator();
                this.f10354d = j_hSpliterator;
                return j_hSpliterator.p(obj);
            }
            this.f10351a = null;
        }
        return zP;
    }
}
