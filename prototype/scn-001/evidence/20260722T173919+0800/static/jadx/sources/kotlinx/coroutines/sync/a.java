package kotlinx.coroutines.sync;

import defpackage.ju;
import defpackage.k34;

/* JADX INFO: loaded from: classes5.dex */
final class a extends ju {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f23685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23686b;

    public a(d dVar, int i) {
        this.f23685a = dVar;
        this.f23686b = i;
    }

    @Override // defpackage.ku
    public void a(Throwable th) {
        this.f23685a.q(this.f23686b);
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        a(th);
        return k34.f23233a;
    }

    public String toString() {
        return "CancelSemaphoreAcquisitionHandler[" + this.f23685a + ", " + this.f23686b + ']';
    }
}
