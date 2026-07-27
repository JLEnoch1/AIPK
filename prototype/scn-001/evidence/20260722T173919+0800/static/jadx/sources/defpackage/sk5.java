package defpackage;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class sk5 implements xq4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static yf5 f26245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static lz4 f26246b;

    class a implements yf5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ml5 f26249c;
        final /* synthetic */ mh5 d;

        a(int i, int i2, ml5 ml5Var, mh5 mh5Var) {
            this.f26247a = i;
            this.f26248b = i2;
            this.f26249c = ml5Var;
            this.d = mh5Var;
        }

        @Override // defpackage.yf5
        public void j() {
            yf5 unused = sk5.f26245a = null;
            sk5.this.e(this.f26247a, this.f26248b, this.f26249c, "apk_size_cancel", "confirm");
        }

        @Override // defpackage.yf5
        public void xt() {
            yf5 unused = sk5.f26245a = null;
            sk5.this.e(this.f26247a, this.f26248b, this.f26249c, "apk_size_cancel", "cancel");
            this.d.a(this.f26249c);
        }
    }

    class b implements lz4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ml5 f26252c;
        final /* synthetic */ lz4 d;

        b(int i, int i2, ml5 ml5Var, lz4 lz4Var) {
            this.f26250a = i;
            this.f26251b = i2;
            this.f26252c = ml5Var;
            this.d = lz4Var;
        }

        @Override // defpackage.lz4
        public void delete() {
            yf5 unused = sk5.f26245a = null;
            sk5.this.e(this.f26250a, this.f26251b, this.f26252c, "apk_size_cancel", "delete");
            this.d.delete();
        }
    }

    private int b(int i) {
        return j.j(i).j("cancel_pause_optimise_apk_size", 100) * 1024 * 1024;
    }

    public static yf5 c() {
        return f26245a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i, int i2, ml5 ml5Var, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", str2);
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i2));
        } catch (JSONException e) {
            vl.j(e);
        }
        u95.a().q("pause_cancel_optimise", jSONObject, ml5Var);
    }

    public static void f(lz4 lz4Var) {
        f26246b = lz4Var;
    }

    private boolean h(na5 na5Var) {
        return ui5.k(na5Var).j("cancel_pause_optimise_apk_retain_switch", 0) == 1 && na5Var.i();
    }

    public static lz4 i() {
        return f26246b;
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
        long jB = zd5.b(cwVarC.ae(), cwVarC.uq(), cwVarC.ka());
        long jKa = cwVarC.ka();
        if (jB >= 0 && jKa > 0) {
            if (jKa <= b(ml5Var.mi())) {
                int i2 = (int) (jB / 1048576);
                f26245a = new a(i2, i2, ml5Var, mh5Var);
                String str = String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", wa5.o(jKa - jB));
                if (lz4Var != null) {
                    f(new b(i2, i2, ml5Var, lz4Var));
                }
                TTDelegateActivity.m(ml5Var, str, "继续", "暂停", "删除");
                return true;
            }
        }
        return false;
    }
}
