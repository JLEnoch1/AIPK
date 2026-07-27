package kotlinx.coroutines.sync;

import defpackage.yd3;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes5.dex */
final class d extends yd3<d> {
    /* synthetic */ AtomicReferenceArray e;

    public d(long j, d dVar, int i) {
        super(j, dVar, i);
        this.e = new AtomicReferenceArray(SemaphoreKt.f);
    }

    @Override // defpackage.yd3
    public int n() {
        return SemaphoreKt.f;
    }

    public final void q(int i) {
        this.e.set(i, SemaphoreKt.e);
        o();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + m() + ", hashCode=" + hashCode() + ']';
    }
}
