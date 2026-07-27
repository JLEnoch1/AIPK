package defpackage;

import androidx.core.internal.view.SupportMenu;
import defpackage.yd3;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public abstract class yd3<S extends yd3<S>> extends b20<S> {
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(yd3.class, "cleanedAndPointers");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28384c;
    private volatile /* synthetic */ int cleanedAndPointers;

    public yd3(long j, S s, int i) {
        super(s);
        this.f28384c = j;
        this.cleanedAndPointers = i << 16;
    }

    @Override // defpackage.b20
    public boolean g() {
        return this.cleanedAndPointers == n() && !i();
    }

    public final boolean l() {
        return d.addAndGet(this, SupportMenu.CATEGORY_MASK) == n() && !i();
    }

    public final long m() {
        return this.f28384c;
    }

    public abstract int n();

    public final void o() {
        if (d.incrementAndGet(this) != n() || i()) {
            return;
        }
        j();
    }

    public final boolean p() {
        int i;
        do {
            i = this.cleanedAndPointers;
            if (!(i != n() || i())) {
                return false;
            }
        } while (!d.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
