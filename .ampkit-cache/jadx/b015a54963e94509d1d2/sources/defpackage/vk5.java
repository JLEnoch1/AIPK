package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.r.h;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class vk5 {

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f27143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ cw f27144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f27145c;

        a(Context context, cw cwVar, int i) {
            this.f27143a = context;
            this.f27144b = cwVar;
            this.f27145c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            mi5 mi5VarD = com.ss.android.socialbase.appdownloader.a.L().d();
            h hVarG = ae.xt(this.f27143a).g(this.f27144b.ae());
            if (mi5VarD == null && hVarG == null) {
                return;
            }
            File file = new File(this.f27144b.qv(), this.f27144b.tl());
            if (file.exists()) {
                try {
                    PackageInfo packageInfoM = wy4.m(this.f27144b, file);
                    if (packageInfoM != null) {
                        String strLa = (this.f27145c == 1 || TextUtils.isEmpty(this.f27144b.la())) ? packageInfoM.packageName : this.f27144b.la();
                        if (mi5VarD != null) {
                            mi5VarD.a(this.f27144b.ae(), 1, strLa, -3, this.f27144b.hu());
                        }
                        if (hVarG != null) {
                            hVarG.j(1, this.f27144b, strLa, "");
                        }
                    }
                } catch (Exception e) {
                    vl.j(e);
                }
            }
        }
    }

    public static void a(cw cwVar) {
        b(cwVar);
    }

    private static void b(cw cwVar) {
        Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
        boolean z = true;
        if (((cwVar.tj() && !cwVar.f()) || wy4.Q(cwVar.h()) || TextUtils.isEmpty(cwVar.xw()) || !cwVar.xw().equals("application/vnd.android.package-archive")) && j.j(cwVar.ae()).j("auto_install_when_resume", 0) != 1) {
            z = false;
        }
        com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new a(contextNd, cwVar, z ? wy4.h(contextNd, cwVar.ae(), false) : 2));
    }
}
