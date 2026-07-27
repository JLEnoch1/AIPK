package defpackage;

import android.app.Activity;
import creativemaybeno.wakelock.NoActivityException;
import defpackage.y92;

/* JADX INFO: loaded from: classes5.dex */
public final class za4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f28657a;

    private final boolean a() {
        Activity activity = this.f28657a;
        pn1.c(activity);
        return (activity.getWindow().getAttributes().flags & 128) != 0;
    }

    public final y92.a b() throws NoActivityException {
        if (this.f28657a == null) {
            throw new NoActivityException();
        }
        y92.a aVar = new y92.a();
        aVar.b(Boolean.valueOf(a()));
        return aVar;
    }

    public final void c(Activity activity) {
        this.f28657a = activity;
    }

    public final void d(y92.b bVar) throws NoActivityException {
        pn1.f(bVar, "message");
        Activity activity = this.f28657a;
        if (activity == null) {
            throw new NoActivityException();
        }
        pn1.c(activity);
        boolean zA = a();
        Boolean boolB = bVar.b();
        pn1.c(boolB);
        if (boolB.booleanValue()) {
            if (zA) {
                return;
            }
            activity.getWindow().addFlags(128);
        } else if (zA) {
            activity.getWindow().clearFlags(128);
        }
    }

    public final Activity getActivity() {
        return this.f28657a;
    }
}
