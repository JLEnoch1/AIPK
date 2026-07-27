package defpackage;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e95 implements s65 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static yf5 f20419a;

    class a implements yf5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f20420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mh5 f20421b;

        a(ml5 ml5Var, mh5 mh5Var) {
            this.f20420a = ml5Var;
            this.f20421b = mh5Var;
        }

        @Override // defpackage.yf5
        public void j() {
            yf5 unused = e95.f20419a = null;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("pause_optimise_type", "apk_size");
                jSONObject.putOpt("pause_optimise_action", "confirm");
            } catch (JSONException e) {
                vl.j(e);
            }
            u95.a().q("pause_optimise", jSONObject, this.f20420a);
        }

        @Override // defpackage.yf5
        public void xt() {
            yf5 unused = e95.f20419a = null;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("pause_optimise_type", "apk_size");
                jSONObject.putOpt("pause_optimise_action", "cancel");
            } catch (JSONException e) {
                vl.j(e);
            }
            u95.a().q("pause_optimise", jSONObject, this.f20420a);
            this.f20421b.a(this.f20420a);
        }
    }

    private int b(int i) {
        return j.j(i).j("pause_optimise_apk_size", 100) * 1024 * 1024;
    }

    public static yf5 c() {
        return f20419a;
    }

    private boolean e(na5 na5Var) {
        return ui5.k(na5Var).j("pause_optimise_apk_size_switch", 0) == 1 && na5Var.i();
    }

    @Override // defpackage.s65
    public boolean a(ml5 ml5Var, int i, mh5 mh5Var) {
        if (ml5Var == null || ml5Var.w0() || !e(ml5Var)) {
            return false;
        }
        cw cwVarC = !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(ij5.getContext()).c(ml5Var.h(), null, true) : ze5.f(ij5.getContext()).t(ml5Var.j());
        if (cwVarC == null) {
            return false;
        }
        long jB = zd5.b(cwVarC.ae(), cwVarC.uq(), cwVarC.ka());
        long jKa = cwVarC.ka();
        if (jB <= 0 || jKa <= 0 || jKa > b(ml5Var.mi())) {
            return false;
        }
        f20419a = new a(ml5Var, mh5Var);
        TTDelegateActivity.l(ml5Var, String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", wa5.o(jKa - jB)), "继续", "暂停");
        ml5Var.S0(true);
        return true;
    }
}
