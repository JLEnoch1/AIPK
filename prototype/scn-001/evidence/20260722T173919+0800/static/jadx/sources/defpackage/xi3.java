package defpackage;

import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class xi3 extends o0<SharedFlowImpl<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f27769a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o40<? super k34> f27770b;

    @Override // defpackage.o0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(SharedFlowImpl<?> sharedFlowImpl) {
        if (this.f27769a >= 0) {
            return false;
        }
        this.f27769a = sharedFlowImpl.W();
        return true;
    }

    @Override // defpackage.o0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public o40<k34>[] b(SharedFlowImpl<?> sharedFlowImpl) {
        long j = this.f27769a;
        this.f27769a = -1L;
        this.f27770b = null;
        return sharedFlowImpl.V(j);
    }
}
