package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class xd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xd1 f27730a = new xd1();

    public static xd1 b() {
        return f27730a;
    }

    public boolean a(Context context) {
        return vg5.f27100c.c(context);
    }

    public void c(wd1<String> wd1Var) {
        vg5 vg5Var = vg5.f27100c;
        gk5 gk5Var = vg5Var.f27101a;
        gk5Var.f21595a.execute(new zh5(gk5Var, new fd5(vg5Var, false), wd1Var));
    }

    public void d(Context context, boolean z) {
        boolean z2;
        vg5 vg5Var = vg5.f27100c;
        dh5 dh5Var = new dh5();
        dh5Var.f20176a = context.getApplicationContext();
        dh5Var.f20177b = z;
        vg5Var.getClass();
        synchronized (vg5Var) {
            if (vg5Var.f27102b == null) {
                vg5Var.f27102b = dh5Var;
                z2 = dh5Var.f20177b;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            gk5 gk5Var = vg5Var.f27101a;
            gk5Var.f21595a.execute(new zh5(gk5Var, new fd5(vg5Var, true), null));
        }
    }
}
