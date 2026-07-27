package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ns3<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hv6 f24640a = new hv6();

    public ns3() {
    }

    public ns3(@NonNull qu quVar) {
        quVar.b(new yp6(this));
    }

    @NonNull
    public Task1<TResult> a() {
        return this.f24640a;
    }

    public void b(@NonNull Exception exc) {
        this.f24640a.p(exc);
    }

    public boolean c(@NonNull Exception exc) {
        return this.f24640a.s(exc);
    }

    public boolean d(@Nullable TResult tresult) {
        return this.f24640a.t(tresult);
    }

    public void setResult(@Nullable TResult tresult) {
        this.f24640a.q(tresult);
    }
}
