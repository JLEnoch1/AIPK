package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.mi;
import com.ss.android.socialbase.downloader.downloader.ws;
import com.ss.android.socialbase.downloader.impls.w;
import com.ss.android.socialbase.downloader.m.j;
import com.ss.android.socialbase.downloader.notification.xt;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class wk5 implements ws {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Integer> f27451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f27452b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f27453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27454b;

        a(List list, int i) {
            this.f27453a = list;
            this.f27454b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                wk5.this.i(this.f27453a, this.f27454b);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    class b extends BroadcastReceiver {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f27457a;

            a(Context context) {
                this.f27457a = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (wk5.this.f27451a != null && !wk5.this.f27451a.isEmpty()) {
                        int size = wk5.this.f27451a.size();
                        Integer[] numArr = new Integer[size];
                        wk5.this.f27451a.toArray(numArr);
                        wk5.this.f27451a.clear();
                        for (int i = 0; i < size; i++) {
                            cw cwVarTl = ae.xt(this.f27457a).tl(numArr[i].intValue());
                            if (cwVarTl != null && (cwVarTl.v() == -5 || (cwVarTl.v() == -2 && cwVarTl.qb()))) {
                                wk5.this.c(this.f27457a, cwVarTl, true, 2);
                            }
                        }
                    }
                } catch (Exception e) {
                    vl.j(e);
                }
            }
        }

        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Context applicationContext = context.getApplicationContext();
            if (m.xt(applicationContext)) {
                j.xt("LaunchResume", "onReceive : wifi connected !!!");
                com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new a(applicationContext));
                try {
                    applicationContext.unregisterReceiver(wk5.this.f27452b);
                } catch (Throwable th) {
                    vl.j(th);
                }
                wk5.this.f27452b = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context, cw cwVar, boolean z, int i) {
        boolean z2;
        if (cwVar == null || !cwVar.yl()) {
            return;
        }
        int iV = cwVar.v();
        if (iV == -5 && ("application/ttpatch".equalsIgnoreCase(cwVar.xw()) || !cwVar.m131if())) {
            com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
            int iJ = jVarJ.j("failed_resume_max_count", 0);
            double dJ = jVarJ.j("failed_resume_max_hours", 72.0d);
            double dJ2 = jVarJ.j("failed_resume_min_hours", 12.0d);
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z3 = (cwVar.qb() && z) ? true : cwVar.pm() < iJ && ((double) (jCurrentTimeMillis - cwVar.lg())) < dJ * 3600000.0d && ((double) (jCurrentTimeMillis - cwVar.xc())) > dJ2 * 3600000.0d;
            if (z3) {
                boolean z4 = jVarJ.j("failed_resume_need_wifi", 1) == 1;
                boolean z5 = jVarJ.j("failed_resume_need_wait_wifi", 0) == 1;
                if (!z && z4 && z5) {
                    if (this.f27451a == null) {
                        this.f27451a = new ArrayList();
                    }
                    int iAe = cwVar.ae();
                    if (!this.f27451a.contains(Integer.valueOf(iAe))) {
                        this.f27451a.add(Integer.valueOf(iAe));
                    }
                    cwVar.r(true);
                    w.j().j(cwVar);
                    z2 = false;
                } else {
                    wy4.w(cwVar, true, z4);
                    cwVar.g(jCurrentTimeMillis);
                    cwVar.qv(cwVar.pm() + 1);
                    cwVar.ay();
                    if (cwVar.qb() && z) {
                        cwVar.up(true);
                        mi miVarB = com.ss.android.socialbase.appdownloader.a.L().b();
                        if (miVarB != null) {
                            miVarB.j(cwVar, 5, i);
                        }
                    }
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            j.cw("LaunchResume", "launchResume, name = " + cwVar.g() + ", canShowNotification = " + z3 + ", downloadResumed = " + z2);
            qh5 qh5VarC = com.ss.android.socialbase.appdownloader.a.L().c();
            if (qh5VarC != null) {
                qh5VarC.a(cwVar, z2);
                return;
            }
            return;
        }
        if (iV != -3 || !g(cwVar)) {
            if (iV == -2) {
                if (cwVar.qb()) {
                    if (z) {
                        wy4.w(cwVar, true, true);
                        cwVar.ay();
                        cwVar.up(true);
                        qh5 qh5VarC2 = com.ss.android.socialbase.appdownloader.a.L().c();
                        if (qh5VarC2 != null) {
                            qh5VarC2.a(cwVar, true);
                        }
                        mi miVarB2 = com.ss.android.socialbase.appdownloader.a.L().b();
                        if (miVarB2 != null) {
                            miVarB2.j(cwVar, 5, i);
                            return;
                        }
                        return;
                    }
                    if (this.f27451a == null) {
                        this.f27451a = new ArrayList();
                    }
                    int iAe2 = cwVar.ae();
                    if (!this.f27451a.contains(Integer.valueOf(iAe2))) {
                        this.f27451a.add(Integer.valueOf(iAe2));
                    }
                    w.j().j(cwVar);
                }
                d(cwVar, context);
                return;
            }
            return;
        }
        com.ss.android.socialbase.downloader.jy.j jVarJ2 = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
        if (wy4.z(context, cwVar)) {
            return;
        }
        int iJ2 = jVarJ2.j("uninstall_resume_max_count", 0);
        double dJ3 = jVarJ2.j("uninstall_resume_max_hours", 72.0d);
        double dJ4 = jVarJ2.j("uninstall_resume_min_hours", 12.0d);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        boolean z6 = cwVar.lc() < iJ2 && ((double) (jCurrentTimeMillis2 - cwVar.lg())) < dJ3 * 3600000.0d && ((double) (jCurrentTimeMillis2 - cwVar.vu())) > dJ4 * 3600000.0d;
        j.cw("LaunchResume", "uninstallResume, name = " + cwVar.g() + ", canShowNotification = " + z6);
        if (z6) {
            com.ss.android.socialbase.downloader.notification.j jVarUp = xt.j().up(cwVar.ae());
            if (jVarUp == null) {
                jVarUp = new ja5(context, cwVar.ae(), cwVar.g(), cwVar.qv(), cwVar.tl(), cwVar.h());
                xt.j().j(jVarUp);
            } else {
                jVarUp.j(cwVar);
            }
            jVarUp.xt(cwVar.ka());
            jVarUp.j(cwVar.ka());
            jVarUp.j(cwVar.i(), null, false, false);
            cwVar.oq(jCurrentTimeMillis2);
            cwVar.vl(cwVar.lc() + 1);
            cwVar.ay();
        }
    }

    private void d(cw cwVar, Context context) {
        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
        int iJ = jVarJ.j("paused_resume_max_count", 0);
        double dJ = jVarJ.j("paused_resume_max_hours", 72.0d);
        int iUh = cwVar.uh();
        if (iUh < iJ && ((double) (System.currentTimeMillis() - cwVar.lg())) < dJ * 3600000.0d) {
            com.ss.android.socialbase.downloader.notification.j jVarUp = xt.j().up(cwVar.ae());
            if (jVarUp == null) {
                jVarUp = new ja5(context, cwVar.ae(), cwVar.g(), cwVar.qv(), cwVar.tl(), cwVar.h());
                xt.j().j(jVarUp);
            } else {
                jVarUp.j(cwVar);
            }
            jVarUp.xt(cwVar.ka());
            jVarUp.j(cwVar.uq());
            jVarUp.j(cwVar.i(), null, false, false);
            cwVar.i(iUh + 1);
            cwVar.ay();
        }
    }

    private boolean g(cw cwVar) {
        return com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).xt("uninstall_can_not_resume_for_force_task", false) ? m.j(cwVar, false, cwVar.rn()) : cwVar.m131if();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(List<cw> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.ss.android.socialbase.appdownloader.a.L();
        Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
        if (contextNd == null) {
            return;
        }
        boolean zXt = m.xt(contextNd);
        Iterator<cw> it = list.iterator();
        while (it.hasNext()) {
            c(contextNd, it.next(), zXt, i);
        }
        List<Integer> list2 = this.f27451a;
        if (list2 == null || list2.isEmpty() || this.f27452b != null) {
            return;
        }
        this.f27452b = new b();
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
            contextNd.registerReceiver(this.f27452b, intentFilter);
        } catch (Throwable th) {
            vl.j(th);
            this.f27452b = null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ws
    public List<String> j() {
        return wy4.b();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ws
    public void j(List<cw> list, int i) {
        if (m.r()) {
            com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new a(list, i));
        } else {
            i(list, i);
        }
    }
}
