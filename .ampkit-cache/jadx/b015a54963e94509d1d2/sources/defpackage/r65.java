package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.jy.j;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class r65 {
    public static String a(dz4 dz4Var) {
        try {
            if (TextUtils.isEmpty(dz4Var.ch())) {
                return null;
            }
            return new JSONObject(dz4Var.ch()).optString("clickid");
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    private static int b(sc5 sc5Var, String str) {
        j jVarJ = j.j(sc5Var.R());
        JSONObject jSONObjectR = jVarJ.r("download_dir");
        if (jSONObjectR == null || TextUtils.isEmpty(jSONObjectR.optString("dir_name"))) {
            return -1;
        }
        String strN0 = sc5Var.N0();
        String strX = sc5Var.x();
        if (TextUtils.isEmpty(strX)) {
            strX = wy4.t(str, strN0, sc5Var.F0(), true);
        }
        if (strX.length() > 255) {
            strX = strX.substring(strX.length() - 255);
        }
        if (TextUtils.isEmpty(strN0)) {
            strN0 = strX;
        }
        String strL = sc5Var.l();
        if (TextUtils.isEmpty(strL)) {
            strL = wy4.L();
        }
        String str2 = strL + File.separator + wy4.s(strN0, jVarJ);
        cw cwVarJ = a.L().j(sc5Var.getContext(), str);
        if (cwVarJ != null && cwVarJ.ag()) {
            sc5Var.n(cwVarJ.qv());
            try {
                sc5Var.L(new JSONObject(cwVarJ.hl()));
            } catch (Throwable unused) {
            }
            return 0;
        }
        if (cwVarJ != null || !"application/vnd.android.package-archive".equalsIgnoreCase(a.L().n(strX, sc5Var.F0()))) {
            return cwVarJ != null ? 8 : 9;
        }
        int iC = uk5.c(jVarJ);
        if (iC == 0) {
            sc5Var.n(str2);
        }
        return iC;
    }

    public static int c(@NonNull ti5 ti5Var, boolean z, sc5 sc5Var) {
        int iB;
        if (sc5Var == null || TextUtils.isEmpty(sc5Var.C()) || sc5Var.getContext() == null) {
            return 0;
        }
        try {
            iB = b(sc5Var, sc5Var.C());
        } catch (Throwable th) {
            ij5.w().j(th, "redirectSavePathIfPossible");
            iB = 4;
        }
        sc5Var.N(iB);
        if (iB == 0) {
            sc5Var.H(new g95());
        }
        if (!sc5Var.Q()) {
            sc5Var.H(new rl5());
        }
        int iH = a.L().h(sc5Var);
        ml5 ml5VarD = d(ti5Var, iH);
        lc5.e().m(ml5VarD);
        ml5VarD.b(iH);
        ml5VarD.C0(System.currentTimeMillis());
        ml5VarD.z(0L);
        j jVarJ = j.j(sc5Var.R());
        if (!h(sc5Var, jVarJ, iH) && ti5Var.f26510b.qv()) {
            String strGx = ti5Var.f26510b.gx();
            if (TextUtils.isEmpty(strGx)) {
                strGx = jVarJ.cw("download_start_toast_text");
            }
            if (TextUtils.isEmpty(strGx)) {
                strGx = z ? "已开始下载，可在\"我的\"里查看管理" : "已开始下载";
            }
            ij5.d().j(2, sc5Var.getContext(), ti5Var.f26510b, strGx, null, 0);
        }
        return iH;
    }

    private static ml5 d(ti5 ti5Var, int i) {
        ml5 ml5Var = new ml5(ti5Var.f26510b, ti5Var.f26511c, ti5Var.d, i);
        boolean z = true;
        if (j.j(i).j("download_event_opt", 1) > 1) {
            try {
                String strS = ti5Var.f26510b.s();
                if (!TextUtils.isEmpty(strS)) {
                    if (ij5.getContext().getPackageManager().getPackageInfo(strS, 0) == null) {
                        z = false;
                    }
                    ml5Var.E0(z);
                }
            } catch (Throwable unused) {
            }
        }
        return ml5Var;
    }

    public static boolean e(int i) {
        return i == 0 || i == 1;
    }

    public static boolean f(dz4 dz4Var) {
        return dz4Var.x() && (dz4Var instanceof jz4) && dz4Var.la() == 1;
    }

    public static boolean g(dz4 dz4Var, v75 v75Var) {
        return dz4Var.x() && v75Var != null;
    }

    private static boolean h(sc5 sc5Var, @NonNull j jVar, int i) {
        String strOptString;
        JSONArray jSONArrayUp = jVar.up("ah_plans");
        if (jSONArrayUp != null && jSONArrayUp.length() != 0) {
            int length = jSONArrayUp.length();
            JSONObject jSONObject = null;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayUp.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null && ((strOptString = jSONObjectOptJSONObject.optString("type")) == "plan_c" || fa5.f(jSONObjectOptJSONObject))) {
                        strOptString.hashCode();
                        switch (strOptString) {
                            case "plan_a":
                            case "plan_b":
                            case "plan_e":
                            case "plan_f":
                                if (uk5.d(jSONObjectOptJSONObject, jVar).f2449b != 0) {
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "plan_c":
                                jSONObject = jSONObjectOptJSONObject;
                                continue;
                                break;
                            case "plan_g":
                                if (uk5.A(jSONObjectOptJSONObject, jVar).f2449b != 0) {
                                    break;
                                } else {
                                    break;
                                }
                                break;
                        }
                    }
                    i2++;
                }
            }
            if (jSONObject != null) {
                if (jSONObject.optInt("show_unknown_source_on_startup") == 1) {
                    return uk5.q(com.ss.android.socialbase.downloader.downloader.cw.nd(), null, jSONObject, i, new ca5());
                }
            }
        }
        return false;
    }

    public static String i(dz4 dz4Var) {
        try {
            if (TextUtils.isEmpty(dz4Var.ch())) {
                return null;
            }
            return new JSONObject(dz4Var.ch()).optString("intent_extra");
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    public static boolean j(int i) {
        return i == 2 || i == 1;
    }

    public static boolean k(dz4 dz4Var) {
        return dz4Var != null && dz4Var.la() == 2;
    }
}
