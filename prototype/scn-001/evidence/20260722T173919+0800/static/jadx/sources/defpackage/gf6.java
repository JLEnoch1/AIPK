package defpackage;

import android.os.DeadObjectException;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
final class gf6 implements ru5<ks5> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zc6 f21542a;

    gf6(zc6 zc6Var) {
        this.f21542a = zc6Var;
    }

    @Override // defpackage.ru5
    public final void a() {
        this.f21542a.n();
    }

    @Override // defpackage.ru5
    public final /* synthetic */ IInterface getService() throws DeadObjectException {
        return (ks5) this.f21542a.y();
    }
}
