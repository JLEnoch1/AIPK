package defpackage;

import android.content.Context;
import androidx.core.view.PointerIconCompat;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class dd5 implements mi5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f20103a;

    public dd5(Context context) {
        this.f20103a = context.getApplicationContext();
    }

    @Override // defpackage.mi5
    public void a(int i, int i2, String str, int i3, long j) {
        cw cwVarTl;
        ml5 ml5VarG;
        Context context = this.f20103a;
        if (context == null || (cwVarTl = ae.xt(context).tl(i)) == null || cwVarTl.i() == 0 || (ml5VarG = lc5.e().g(cwVarTl)) == null) {
            return;
        }
        if (i2 == 1) {
            k95.l(cwVarTl, ml5VarG);
            if ("application/vnd.android.package-archive".equals(cwVarTl.xw())) {
                sa5.a().b(cwVarTl, ml5VarG.xt(), ml5VarG.vl(), ml5VarG.up(), cwVarTl.g(), ml5VarG.r(), cwVarTl.ws());
                return;
            }
            return;
        }
        if (i2 == 3) {
            u95.a().o("download_notification", "download_notification_install", k95.w(new JSONObject(), cwVarTl), ml5VarG);
            return;
        }
        if (i2 == 5) {
            u95.a().m("download_notification", "download_notification_pause", ml5VarG);
        } else if (i2 == 6) {
            u95.a().m("download_notification", "download_notification_continue", ml5VarG);
        } else {
            if (i2 != 7) {
                return;
            }
            u95.a().m("download_notification", "download_notification_click", ml5VarG);
        }
    }

    @Override // defpackage.mi5
    public void b(int i, int i2, String str, String str2, String str3) {
        cw cwVarTl;
        Context context = this.f20103a;
        if (context == null || (cwVarTl = ae.xt(context).tl(i)) == null || cwVarTl.i() != -3) {
            return;
        }
        cwVarTl.ae(str2);
        rk5.a().b(this.f20103a, cwVarTl);
    }

    @Override // defpackage.mi5
    public void j(Context context, String str) {
        k95.e().o(str);
    }

    @Override // defpackage.mi5
    public boolean j(int i, boolean z) {
        ij5.c();
        return false;
    }

    @Override // defpackage.mi5
    public void j(cw cwVar) {
        if (cwVar == null) {
            return;
        }
        b65.c().h(cwVar);
        if (j.j(cwVar.ae()).j("report_download_cancel", 1) == 1) {
            u95.a().h(cwVar, new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_NO_DROP, ""));
        } else {
            u95.a().u(cwVar, new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_NO_DROP, ""));
        }
    }

    @Override // defpackage.mi5
    public boolean j() {
        return rk5.a().c();
    }
}
