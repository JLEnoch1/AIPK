package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes3.dex */
public class ed {
    private static boolean j = false;

    public static boolean j(n nVar, String str) {
        if (nVar == null) {
            return false;
        }
        String strYb = nVar.yb();
        if (TextUtils.isEmpty(strYb)) {
            return false;
        }
        return j(strYb, nVar, str);
    }

    public static boolean j(String str, n nVar, String str2) {
        return j(v.getContext(), str, nVar, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str2), str2);
    }

    public static boolean j(Context context, String str, n nVar, String str2) {
        return j(context, str, nVar, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str2), str2);
    }

    public static boolean j(Context context, String str, n nVar, int i, String str2) {
        try {
            return com.bytedance.sdk.component.utils.xt.j(context, j(context, str, nVar, i, null, str2, false), null);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean j(Object obj) {
        if (obj == null || !(obj instanceof j.InterfaceC0343j)) {
            return false;
        }
        try {
            return ((j.InterfaceC0343j) obj).p();
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent j(Context context, String str, n nVar, int i, Object obj, String str2, boolean z) {
        Class cls;
        boolean z2 = false;
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.m(nVar)) {
            cls = TTNativePageActivity.class;
        } else if (!(obj instanceof com.bytedance.sdk.openadsdk.i.cw.xt.g) && n.xt(nVar) && !j && !j(obj) && com.bytedance.sdk.openadsdk.core.rn.uf.up(nVar) && (nVar == null || !nVar.g())) {
            cls = TTVideoWebPageActivity.class;
            z2 = true;
        } else {
            cls = TTWebPageActivity.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        if (z2) {
            j(context, nVar, obj, z, intent);
        }
        j(context, str, nVar, i, str2, intent);
        return intent;
    }

    private static void j(Context context, n nVar, Object obj, boolean z, Intent intent) {
        int i;
        if (obj != null) {
            jVarQv = obj instanceof j.InterfaceC0343j ? ((j.InterfaceC0343j) obj).la() : null;
            if (jVarQv != null) {
                intent.putExtra("multi_process_data", jVarQv.j().toString());
            }
        }
        if ((obj instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.xt) && (jVarQv = ((com.bytedance.sdk.openadsdk.core.nativeexpress.xt) obj).qv()) != null) {
            intent.putExtra("multi_process_data", jVarQv.j().toString());
        }
        if (jVarQv != null) {
            intent.putExtra("video_is_auto_play", jVarQv.r);
            com.bytedance.sdk.component.utils.vl.j("videoDataModel", "videoDataModel=" + jVarQv.j().toString());
        }
        if (jVarQv != null || z) {
            try {
                if (jVarQv != null) {
                    i = (int) ((jVarQv.ae / jVarQv.up) * 100.0f);
                } else {
                    com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = new com.bytedance.sdk.openadsdk.core.multipro.xt.j();
                    jVar.ae = 100L;
                    jVar.j = true;
                    jVar.r = com.bytedance.sdk.openadsdk.core.rn.uf.tj(nVar);
                    intent.putExtra("multi_process_data", jVar.j().toString());
                    i = 100;
                }
                if (nVar.o() == 0) {
                    intent.setComponent(new ComponentName(context, (Class<?>) TTVideoScrollWebPageActivity.class));
                } else {
                    if (nVar.o() <= 0 || i <= nVar.o() || !com.bytedance.sdk.openadsdk.core.rn.uf.tj(nVar)) {
                        return;
                    }
                    intent.setComponent(new ComponentName(context, (Class<?>) TTVideoScrollWebPageActivity.class));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static void j(Context context, String str, n nVar, int i, String str2, Intent intent) {
        if (!new com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw(context, nVar).r(false)) {
            nVar.cw(true);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", nVar.el());
        intent.putExtra("title", nVar.hw());
        intent.putExtra("sdk_version", h.xt);
        intent.putExtra(MediationConstant.EXTRA_ADID, nVar.fs());
        intent.putExtra(MediationConstant.EXTRA_LOG_EXTRA, nVar.os());
        intent.putExtra("icon_url", nVar.ig() == null ? null : nVar.ig().j());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i);
        intent.putExtra("is_outer_click", true);
        intent.putExtra("has_phone_num_status", nVar.cw());
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        com.bytedance.sdk.openadsdk.core.rn.uf.j(intent, nVar);
    }

    public static boolean j(Context context, n nVar, int i, String str, String str2) {
        try {
            Intent intent = new Intent(context, (Class<?>) TTNativePageActivity.class);
            intent.putExtra("is_replace_dialog", true);
            j(context, null, nVar, i, str, intent);
            if (n.xt(nVar) && !TextUtils.isEmpty(str2)) {
                intent.putExtra("multi_process_data", str2);
            }
            return com.bytedance.sdk.component.utils.xt.j(context, intent, null);
        } catch (Throwable unused) {
            return false;
        }
    }
}
