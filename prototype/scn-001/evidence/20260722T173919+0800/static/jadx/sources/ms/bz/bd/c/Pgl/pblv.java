package ms.bz.bd.c.Pgl;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class pblv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final pblv f24377b = new pblv();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24378a;

    public static pblv a() {
        return f24377b;
    }

    public final void b(Context context) {
        this.f24378a = context != null ? context.getApplicationContext() : null;
    }

    public final Context c() {
        return this.f24378a;
    }
}
