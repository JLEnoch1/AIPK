package defpackage;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class kc5 implements s65 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static yf5 f23315a;

    class a implements yf5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f23316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mh5 f23317b;

        a(ml5 ml5Var, mh5 mh5Var) {
            this.f23316a = ml5Var;
            this.f23317b = mh5Var;
        }

        @Override // defpackage.yf5
        public void j() {
            yf5 unused = kc5.f23315a = null;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("pause_optimise_type", "download_percent");
                jSONObject.putOpt("pause_optimise_action", "confirm");
            } catch (JSONException e) {
                vl.j(e);
            }
            u95.a().q("pause_optimise", jSONObject, this.f23316a);
        }

        @Override // defpackage.yf5
        public void xt() {
            yf5 unused = kc5.f23315a = null;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("pause_optimise_type", "download_percent");
                jSONObject.putOpt("pause_optimise_action", "cancel");
            } catch (JSONException e) {
                vl.j(e);
            }
            u95.a().q("pause_optimise", jSONObject, this.f23316a);
            this.f23317b.a(this.f23316a);
        }
    }

    private int b(int i) {
        return j.j(i).j("pause_optimise_download_percent", 50);
    }

    public static yf5 c() {
        return f23315a;
    }

    private boolean e(na5 na5Var) {
        return ui5.k(na5Var).j("pause_optimise_download_percent_switch", 0) == 1 && na5Var.i();
    }

    @Override // defpackage.s65
    public boolean a(ml5 ml5Var, int i, mh5 mh5Var) {
        if (ml5Var == null || ml5Var.c1() || !e(ml5Var)) {
            return false;
        }
        cw cwVarC = !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(ij5.getContext()).c(ml5Var.h(), null, true) : ze5.f(ij5.getContext()).t(ml5Var.j());
        if (cwVarC == null) {
            return false;
        }
        long jUq = cwVarC.uq();
        long jKa = cwVarC.ka();
        if (jUq > 0 && jKa > 0) {
            int iA = zd5.a(cwVarC.ae(), (int) ((jUq * 100) / jKa));
            if (iA > b(ml5Var.mi())) {
                f23315a = new a(ml5Var, mh5Var);
                TTDelegateActivity.w(ml5Var, String.format("已下载%s%%，即将下载完成，是否继续下载？", Integer.valueOf(iA)), "继续", "暂停");
                ml5Var.j(true);
                return true;
            }
        }
        return false;
    }
}
