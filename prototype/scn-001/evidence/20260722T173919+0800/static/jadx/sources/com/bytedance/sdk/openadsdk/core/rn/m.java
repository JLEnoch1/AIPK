package com.bytedance.sdk.openadsdk.core.rn;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.jy.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private static final Map<String, j> j = Collections.synchronizedMap(new HashMap());
    private static com.bytedance.sdk.openadsdk.core.av xt;

    public interface j {
        void onDialogBtnNo();

        void onDialogBtnYes();

        void onDialogCancel();
    }

    public static void cw(final com.bytedance.sdk.openadsdk.core.tj.n nVar, final Context context, final String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        j(context, nVar.fs(), nVar.ov(), new j() { // from class: com.bytedance.sdk.openadsdk.core.rn.m.5
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                m.r(nVar, context, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
            }
        });
    }

    public static void r(com.bytedance.sdk.openadsdk.core.tj.n nVar, Context context, String str) {
        int iW = com.bytedance.sdk.openadsdk.core.tj.tj.w(nVar);
        if (nVar == null || context == null) {
            return;
        }
        if (nVar.jl() == 4 || iW != 0) {
            com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarJ = com.bytedance.sdk.openadsdk.core.qv.tl.j(context, nVar, str, false);
            if (cwVarJ instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) {
                ((com.bytedance.sdk.openadsdk.core.qv.cw.up) cwVarJ).tl().j(false);
            }
            cwVarJ.j(nVar, false);
        }
    }

    public static j up(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return j.remove(str);
    }

    public static void j(Context context, String str, String str2, String str3, j jVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        j(str, jVar);
        TTDelegateActivity.j(context, str, str2, str3);
    }

    public static void xt(final com.bytedance.sdk.openadsdk.core.tj.n nVar, final Context context, final String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        j(context, nVar.fs(), new j() { // from class: com.bytedance.sdk.openadsdk.core.rn.m.4
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                m.r(nVar, context, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
            }
        }, nVar.ov());
    }

    public static void cw(String str) {
        j(str, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.core.av cw() {
        if (xt == null) {
            xt = av.j.j(com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(com.bytedance.sdk.openadsdk.core.v.getContext()).j(2));
        }
        return xt;
    }

    public static void j(final Context context, final String str, final String str2, final String str3, final j jVar, final com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar, final com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.m.1
            @Override // java.lang.Runnable
            public void run() {
                boolean zJ = com.bytedance.sdk.openadsdk.core.oq.i().j(true);
                if (!com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    if (m.j.containsKey(str)) {
                        return;
                    }
                    if (!uf.r() && !zJ) {
                        return;
                    }
                }
                m.j(str, jVar);
                TTDelegateActivity.j(context, str, str2, str3, aeVar, nVar);
            }
        });
    }

    public static void xt(Context context, String str, String str2, j jVar) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        j(str2, jVar);
        TTDelegateActivity.cw(context, str2, str);
    }

    public static void r(String str) {
        j(str, 3);
    }

    public static void xt(String str) {
        j(str, 1);
    }

    public static void j(final Context context, final String str, final String str2, final String str3, final j jVar, final com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.m.2
            @Override // java.lang.Runnable
            public void run() {
                boolean zJ = com.bytedance.sdk.openadsdk.core.oq.i().j(true);
                if (!com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    if (m.j.containsKey(str)) {
                        return;
                    }
                    if (!uf.r() && !zJ) {
                        return;
                    }
                }
                m.j(str, jVar);
                TTDelegateActivity.j(context, str, str2, str3, nVar);
            }
        });
    }

    public static void j(String str) {
        Map<String, j> map = j;
        if (map != null) {
            map.remove(str);
        }
    }

    private static void j(Context context, String str, j jVar, String str2, com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        j(str, jVar);
        TTDelegateActivity.j(context, str, str2, nVar);
    }

    public static void j(final com.bytedance.sdk.openadsdk.core.tj.n nVar, final Context context, final String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        j(context, nVar.fs(), new j() { // from class: com.bytedance.sdk.openadsdk.core.rn.m.3
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                m.r(nVar, context, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
            }
        }, nVar.ov(), nVar);
    }

    public static void j(Context context, String str, j jVar, String str2) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        j(str, jVar);
        TTDelegateActivity.xt(context, str, str2);
    }

    public static void j(Context context, String str, String str2, j jVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        j(str, jVar);
        TTDelegateActivity.j(context, str, str2);
    }

    public static void j(final Context context, final com.bytedance.sdk.openadsdk.core.tj.n nVar, final String str) {
        if (nVar == null) {
            return;
        }
        String strFs = nVar.fs();
        if (TextUtils.isEmpty(strFs)) {
            return;
        }
        j(strFs, new j() { // from class: com.bytedance.sdk.openadsdk.core.rn.m.6
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                m.r(nVar, context, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
            }
        });
        com.bytedance.sdk.openadsdk.core.tj.m mVarEt = nVar.et();
        if (mVarEt == null) {
            return;
        }
        TTDelegateActivity.cw(context, strFs, mVarEt.g());
    }

    public static void j(Context context, String str) {
        TTDelegateActivity.j(context, str);
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(str);
    }

    public static void j(Context context, String str, String str2, String str3, String str4, String str5, j jVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        j(str, jVar);
        TTDelegateActivity.j(context, str, str2, str3, str4, str5);
    }

    public static void j(Context context, String str, boolean z, j jVar) {
        if (z) {
            TTDelegateActivity.j(context, str, z);
        } else {
            if (TextUtils.isEmpty(str) || jVar == null) {
                return;
            }
            j(str, jVar);
            TTDelegateActivity.j(context, str, z);
        }
    }

    public static void j(final String str, final j jVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("addDialogListener") { // from class: com.bytedance.sdk.openadsdk.core.rn.m.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        m.cw().j(str, new com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.j(jVar));
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
        } else {
            j.put(str, jVar);
        }
    }

    private static void j(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("doHandler") { // from class: com.bytedance.sdk.openadsdk.core.rn.m.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        m.cw().j(str, i);
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
            return;
        }
        j jVarUp = up(str);
        if (jVarUp == null) {
            return;
        }
        if (i == 1) {
            jVarUp.onDialogBtnYes();
            return;
        }
        if (i == 2) {
            jVarUp.onDialogBtnNo();
        } else if (i != 3) {
            jVarUp.onDialogCancel();
        } else {
            jVarUp.onDialogCancel();
        }
    }

    public static void j(Context context, String str, com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        TTDelegateActivity.j(context, str, nVar);
    }

    public static void j(Context context, final com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return;
        }
        new j.C0338j().up(nVar.fs()).j("pangle_logo").xt("open_policy").r(nVar.os()).j(new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.rn.m.9
            @Override // com.bytedance.sdk.openadsdk.m.j.j
            public void j(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ad_info", nVar.fj());
                jSONObject2.put("ad_slot_type", uf.tl(nVar));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        });
        TTDelegateActivity.xt(context, nVar.fj());
    }

    public static boolean j(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null || nVar.mz() || nVar.fx() == null || com.bytedance.sdk.openadsdk.core.tj.tj.jy(nVar) == 1 || nVar.jl() != 4 || com.bytedance.sdk.openadsdk.core.tj.tj.vl(nVar) == 0) {
            return false;
        }
        int iKt = nVar.kt();
        return iKt == 4 || iKt == 5;
    }
}
