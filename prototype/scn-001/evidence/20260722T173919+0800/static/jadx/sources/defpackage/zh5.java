package defpackage;

import com.hihonor.push.sdk.h;
import com.hihonor.push.sdk.l;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class zh5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Callable f28714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wd1 f28715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gk5 f28716c;

    public zh5(gk5 gk5Var, Callable callable, wd1 wd1Var) {
        this.f28716c = gk5Var;
        this.f28714a = callable;
        this.f28715b = wd1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h e;
        gk5 gk5Var;
        wd1 wd1Var;
        int i;
        try {
            Object objCall = this.f28714a.call();
            gk5 gk5Var2 = this.f28716c;
            gk5Var2.f21596b.execute(new hj5(gk5Var2, this.f28715b, objCall));
        } catch (h e2) {
            e = e2;
            gk5Var = this.f28716c;
            wd1Var = this.f28715b;
            i = e.f11969a;
            gk5.a(gk5Var, wd1Var, i, e.f11970b);
        } catch (Exception e3) {
            if (!(e3.getCause() instanceof h)) {
                gk5 gk5Var3 = this.f28716c;
                wd1 wd1Var2 = this.f28715b;
                l lVar = l.SUCCESS;
                gk5.a(gk5Var3, wd1Var2, 8003003, e3.getMessage());
                return;
            }
            e = (h) e3.getCause();
            gk5Var = this.f28716c;
            wd1Var = this.f28715b;
            i = e.f11969a;
            gk5.a(gk5Var, wd1Var, i, e.f11970b);
        }
    }
}
