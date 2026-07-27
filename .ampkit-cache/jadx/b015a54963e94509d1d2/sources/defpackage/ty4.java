package defpackage;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ty4 implements xq4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static yf5 f26624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static lz4 f26625b;

    class a implements yf5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26628c;
        final /* synthetic */ ml5 d;
        final /* synthetic */ mh5 e;

        a(int i, int i2, int i3, ml5 ml5Var, mh5 mh5Var) {
            this.f26626a = i;
            this.f26627b = i2;
            this.f26628c = i3;
            this.d = ml5Var;
            this.e = mh5Var;
        }

        @Override // defpackage.yf5
        public void j() {
            yf5 unused = ty4.f26624a = null;
            ty4.this.e(this.f26626a, this.f26627b, this.f26628c, this.d, "download_percent_cancel", "confirm");
        }

        @Override // defpackage.yf5
        public void xt() {
            yf5 unused = ty4.f26624a = null;
            ty4.this.e(this.f26626a, this.f26627b, this.f26628c, this.d, "download_percent_cancel", "cancel");
            this.e.a(this.d);
        }
    }

    class b implements lz4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26631c;
        final /* synthetic */ ml5 d;
        final /* synthetic */ lz4 e;

        b(int i, int i2, int i3, ml5 ml5Var, lz4 lz4Var) {
            this.f26629a = i;
            this.f26630b = i2;
            this.f26631c = i3;
            this.d = ml5Var;
            this.e = lz4Var;
        }

        @Override // defpackage.lz4
        public void delete() {
            yf5 unused = ty4.f26624a = null;
            ty4.this.e(this.f26629a, this.f26630b, this.f26631c, this.d, "download_percent_cancel", "delete");
            this.e.delete();
        }
    }

    private int b(int i) {
        return j.j(i).j("cancel_pause_optimise_download_percent_value", 50);
    }

    public static yf5 c() {
        return f26624a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i, int i2, int i3, ml5 ml5Var, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", str2);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            vl.j(e);
        }
        u95.a().q("pause_cancel_optimise", jSONObject, ml5Var);
    }

    public static void f(lz4 lz4Var) {
        f26625b = lz4Var;
    }

    private boolean h(na5 na5Var) {
        return ui5.k(na5Var).j("cancel_pause_optimise_download_percent_retain_switch", 0) == 1 && na5Var.i();
    }

    public static lz4 i() {
        return f26625b;
    }

    @Override // defpackage.xq4
    public boolean a(ml5 ml5Var, int i, mh5 mh5Var, lz4 lz4Var) {
        if (ml5Var == null || !h(ml5Var)) {
            return false;
        }
        cw cwVarC = !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(ij5.getContext()).c(ml5Var.h(), null, true) : ze5.f(ij5.getContext()).t(ml5Var.j());
        if (cwVarC == null) {
            return false;
        }
        long jUq = cwVarC.uq();
        long jKa = cwVarC.ka();
        if (jUq < 0 || jKa <= 0) {
            return false;
        }
        int iA = zd5.a(cwVarC.ae(), (int) ((100 * jUq) / jKa));
        int i2 = (int) (jUq / 1048576);
        boolean z = iA > b(ml5Var.mi());
        f26624a = new a(iA, i2, i2, ml5Var, mh5Var);
        String strO = wa5.o(zd5.b(ml5Var.mi(), jUq, jKa));
        String str = z ? String.format("该任务已下载%s，仅需%s即可下载完成，是否继续？", strO, wa5.o(jKa - jUq)) : String.format("该任务已下载%s，即将下载完成，是否继续下载？", strO);
        if (lz4Var != null) {
            f(new b(iA, i2, i2, ml5Var, lz4Var));
        }
        TTDelegateActivity.x(ml5Var, str, "继续", "暂停", "删除");
        return true;
    }
}
