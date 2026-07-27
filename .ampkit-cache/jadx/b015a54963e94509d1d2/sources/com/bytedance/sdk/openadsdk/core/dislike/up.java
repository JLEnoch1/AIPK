package com.bytedance.sdk.openadsdk.core.dislike;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.p.tl;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.l.ae;
import com.bytedance.sdk.openadsdk.ws.j;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up implements com.bytedance.sdk.openadsdk.core.dislike.xt.j {
    private final r cw;
    private final n j;
    private String r;
    private final WeakReference<Context> xt;

    public up(n nVar, Context context, r rVar) {
        this.j = nVar;
        this.xt = new WeakReference<>(context);
        this.cw = rVar;
    }

    private String cw(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, oq.i().v());
            jSONObject.putOpt("app_id", oq.i().f());
            jSONObject.putOpt("os_api", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt(bt.y, Build.VERSION.RELEASE);
            jSONObject.putOpt("manufacturer", Build.MANUFACTURER);
            jSONObject.putOpt("did", m.j().cw());
            jSONObject.putOpt("sdk_version", 7012);
            jSONObject.putOpt("sdk_api_version", Integer.valueOf(h.xt));
            jSONObject.putOpt("live_sdk_version", com.bytedance.sdk.openadsdk.core.live.xt.j().ae());
            jSONObject.putOpt("msg", str);
            jSONObject.putOpt("recordId", str2);
            jSONObject.putOpt("os", AnalyticsConstants.SDK_TYPE);
            jSONObject.putOpt("ad_info", this.j.fj());
            com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = this.j.rr();
            if (xtVarRr != null) {
                jSONObject.putOpt("ad_slot_type", Integer.valueOf(xtVarRr.kt()));
                jSONObject.putOpt("rit", xtVarRr.mi());
            }
            return jSONObject.toString();
        } catch (Exception e) {
            vl.xt("#oncall#", e);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(String str, String str2) throws Throwable {
        File file = new File(com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext()), str);
        file.mkdirs();
        a aVar = (a) v.j();
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = this.j.rr();
        JSONObject jSONObjectJ = aVar.j(xtVarRr, new nd(), xtVarRr.kt(), false, 6);
        if (jSONObjectJ == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.l.r.j(com.bytedance.sdk.openadsdk.core.cw.m.j().xt(jSONObjectJ.toString()).r().toString(), new File(file, "request.info"));
        HashMap map = null;
        com.bytedance.sdk.openadsdk.l.r.j(com.bytedance.sdk.component.utils.j.j(tl.j((com.bytedance.sdk.openadsdk.core.p.up) null).up()).toString(), new File(file, "setting.info"));
        com.bytedance.sdk.openadsdk.l.r.j(com.bytedance.sdk.component.utils.j.j(this.j.tv()).toString(), new File(file, "meta.info"));
        File fileJ = com.bytedance.sdk.openadsdk.l.r.j(file, str + ".zip");
        String strCw = cw(str2, str);
        HashMap map2 = new HashMap();
        Pair<Integer, JSONObject> pairJ = com.bytedance.sdk.openadsdk.core.cw.m.j().j(strCw, false);
        if (pairJ != null) {
            map = new HashMap();
            map2.put("deviceInfo", ((JSONObject) pairJ.second).optString("message"));
            map.put("x-pglcypher", String.valueOf(pairJ.first));
        }
        new com.bytedance.sdk.openadsdk.ws.j().j(this.cw.cw(), fileJ, map2, new j.InterfaceC0386j() { // from class: com.bytedance.sdk.openadsdk.core.dislike.up.5
            @Override // com.bytedance.sdk.openadsdk.ws.j.InterfaceC0386j
            public void j(String str3) {
                up.this.j("反馈上传成功！");
            }

            @Override // com.bytedance.sdk.openadsdk.ws.j.InterfaceC0386j
            public void j(int i, String str3) {
                up.this.j("反馈失败！");
            }
        }, map);
        fileJ.delete();
        com.bytedance.sdk.openadsdk.l.r.j(file);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.j
    public boolean j(String str, Dialog dialog) {
        if (TextUtils.isEmpty(str) || this.xt.get() == null || !str.startsWith("#oncall#")) {
            return false;
        }
        return j(this.xt.get(), str, dialog);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.j
    public boolean j(com.bytedance.sdk.openadsdk.i.cw.xt.m mVar, String str, Dialog dialog) {
        com.bytedance.sdk.openadsdk.core.dislike.cw.cw cwVarJ = r.j();
        if (cwVarJ == null || !TextUtils.equals(mVar.j(), cwVarJ.j()) || !TextUtils.equals(mVar.xt(), cwVarJ.xt())) {
            return false;
        }
        vl.xt("TTAdDislikeImpl", "click feedback :" + mVar.xt() + Constants.COLON_SEPARATOR + mVar.j());
        return j(this.xt.get(), str, dialog);
    }

    public boolean j(Context context, final String str, Dialog dialog) {
        try {
            if (this.r == null) {
                this.r = UUID.randomUUID().toString();
            }
            if (dialog != null) {
                dialog.dismiss();
            }
            new AlertDialog.Builder(context).setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dislike.up.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                    up upVar = up.this;
                    upVar.j(upVar.r, str);
                }
            }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dislike.up.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                }
            }).setMessage(this.cw.r() + "\n\n您此次反馈的id为：" + this.r).setCancelable(true).create().show();
            return true;
        } catch (Exception e) {
            vl.j(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str) {
        ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dislike.up.3
            @Override // java.lang.Runnable
            public void run() {
                if (up.this.xt.get() != null) {
                    com.bytedance.sdk.component.utils.a.j((Context) up.this.xt.get(), str, 1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str, final String str2) {
        j("反馈上传中，请您稍等！");
        com.bytedance.sdk.component.oq.ae.xt(new g("upload_oncall") { // from class: com.bytedance.sdk.openadsdk.core.dislike.up.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up.this.xt(str, str2);
                } catch (Throwable th) {
                    vl.xt("#oncall#", th);
                }
            }
        });
    }

    public static void j(Context context, com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar, n nVar) {
        r rVarY;
        if (jVar == null || nVar == null || (rVarY = v.xt().y()) == null || !rVarY.xt() || TextUtils.isEmpty(rVarY.cw())) {
            return;
        }
        jVar.j(new up(nVar, context, rVarY));
    }
}
