package com.bytedance.sdk.openadsdk.core.qv.r;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.qv.r.cw;
import com.bytedance.sdk.openadsdk.core.qv.r.ws;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.r.gq;
import com.ss.android.socialbase.downloader.r.la;
import com.taobao.agoo.a.a.b;
import com.umeng.commonsdk.framework.UMModuleRegister;
import defpackage.aa5;
import defpackage.al5;
import defpackage.ce5;
import defpackage.cf5;
import defpackage.cr4;
import defpackage.d95;
import defpackage.de5;
import defpackage.dz4;
import defpackage.eh5;
import defpackage.ej5;
import defpackage.el5;
import defpackage.ez4;
import defpackage.f95;
import defpackage.gz4;
import defpackage.lc5;
import defpackage.lj5;
import defpackage.ml5;
import defpackage.of5;
import defpackage.t65;
import defpackage.tb5;
import defpackage.tq4;
import defpackage.v65;
import defpackage.v75;
import defpackage.v95;
import defpackage.w95;
import defpackage.x95;
import defpackage.xj5;
import defpackage.ze5;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class az {
    private static Map<Integer, cw.j> ae;
    public static com.bytedance.sdk.openadsdk.core.qv.r.r cw;
    private static final x95 g;
    public static volatile String j;
    private static Context m;
    private static TTAdInteractionListener tl;
    private static final AtomicBoolean r = new AtomicBoolean(false);
    private static final AtomicBoolean up = new AtomicBoolean(false);
    public static boolean xt = true;

    public static class m implements com.ss.android.socialbase.downloader.g.oq {
        @Override // com.ss.android.socialbase.downloader.g.oq
        public com.ss.android.socialbase.downloader.g.g j(int i, String str, List<com.ss.android.socialbase.downloader.ae.up> list) throws IOException {
            final ws.j jVarJ = ws.j(str, list);
            if (jVarJ != null) {
                return new com.ss.android.socialbase.downloader.g.g() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.m.1
                    @Override // com.ss.android.socialbase.downloader.g.ae
                    public void cw() {
                    }

                    @Override // com.ss.android.socialbase.downloader.g.g
                    public InputStream j() {
                        return jVarJ.j;
                    }

                    @Override // com.ss.android.socialbase.downloader.g.g
                    public void r() {
                        try {
                            jVarJ.r.disconnect();
                        } catch (Exception unused) {
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.g.ae
                    public int xt() {
                        return jVarJ.cw;
                    }

                    @Override // com.ss.android.socialbase.downloader.g.ae
                    public String j(String str2) {
                        Map<String, String> map = jVarJ.xt;
                        if (map != null) {
                            return map.get(str2);
                        }
                        return null;
                    }
                };
            }
            return null;
        }
    }

    public static class xt implements cr4 {
        private void cw(of5 of5Var) {
            if (of5Var == null) {
                return;
            }
            Object objM = of5Var.m();
            tl tlVarXt = tl.j().j(of5Var.o()).xt(of5Var.k()).j(objM instanceof JSONObject ? (JSONObject) objM : null).xt(of5Var.c());
            boolean z = "download_notification".equals(of5Var.o()) || "landing_h5_download_ad_button".equals(of5Var.o());
            if (az.ae() != null) {
                az.ae().j(tlVarXt, z);
            }
        }

        @Override // defpackage.cr4
        public void j(of5 of5Var) {
            j(of5Var, true);
        }

        @Override // defpackage.cr4
        public void xt(of5 of5Var) {
            j(of5Var, false);
            cw(of5Var);
        }

        private void j(of5 of5Var, boolean z) {
            ae aeVarXt;
            if (az.ae() == null || (aeVarXt = az.ae().xt()) == null || of5Var == null) {
                return;
            }
            if (aeVarXt.j() && az.ae().j(of5Var.toString())) {
                return;
            }
            if (z) {
                az.xt(of5Var);
            } else {
                az.xt(of5Var);
            }
        }
    }

    static {
        try {
            j = com.bytedance.sdk.openadsdk.api.plugin.xt.j(getContext(), Environment.DIRECTORY_DOWNLOADS).getPath();
        } catch (Throwable unused) {
        }
        g = new x95() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.8
            @Override // defpackage.x95
            public void j(com.ss.android.socialbase.downloader.ae.cw cwVar, String str) {
                az.cw(str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.core.qv.r.r ae() {
        if (cw == null) {
            cw = jy.r();
        }
        return cw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(String str) {
        ml5 ml5VarH;
        JSONObject jSONObjectAe;
        if (TextUtils.isEmpty(str) || (ml5VarH = lc5.e().h(str)) == null || (jSONObjectAe = ml5VarH.ae()) == null || ae() == null) {
            return;
        }
        ae().j(jSONObjectAe, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject g() {
        try {
            com.bytedance.sdk.openadsdk.core.qv.r.r rVarAe = ae();
            if (rVarAe != null) {
                JSONObject jSONObjectJ = rVarAe.j();
                if (jSONObjectJ.optInt("enable_app_install_receiver", 1) == 0) {
                    jSONObjectJ.put("enable_app_install_receiver", 0);
                }
                return jSONObjectJ;
            }
        } catch (Exception unused) {
        }
        return new JSONObject();
    }

    private static Context getContext() {
        Context context = m;
        return context == null ? v.getContext() : context;
    }

    public static Map<Integer, cw.j> r() {
        return ae;
    }

    private static boolean tl() {
        return UMModuleRegister.INNER.equals(h.m);
    }

    private static class j implements cf5 {
        private j() {
        }

        @Override // defpackage.cf5
        public boolean j(dz4 dz4Var, com.ss.android.socialbase.downloader.ae.cw cwVar) {
            com.bytedance.sdk.openadsdk.core.qv.r.r rVarAe = az.ae();
            if (rVarAe != null) {
                return rVarAe.j(dz4Var, cwVar);
            }
            return false;
        }

        @Override // defpackage.cf5
        public boolean xt(dz4 dz4Var, com.ss.android.socialbase.downloader.ae.cw cwVar) {
            com.bytedance.sdk.openadsdk.core.qv.r.r rVarAe = az.ae();
            if (rVarAe != null) {
                return rVarAe.xt(dz4Var, cwVar);
            }
            return false;
        }

        @Override // defpackage.cf5
        public boolean j(dz4 dz4Var) {
            com.bytedance.sdk.openadsdk.core.qv.r.r rVarAe = az.ae();
            if (rVarAe != null) {
                return rVarAe.j(dz4Var);
            }
            return false;
        }
    }

    private static class r implements de5 {
        @Override // defpackage.de5
        public void j(Activity activity, int i, String[] strArr, int[] iArr) {
        }

        @Override // defpackage.de5
        public void j(Activity activity, String[] strArr, final ej5 ej5Var) {
            if (az.ae() != null) {
                az.ae().j(activity, strArr, new com.bytedance.sdk.openadsdk.core.qv.r.m() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.r.1
                    @Override // com.bytedance.sdk.openadsdk.core.qv.r.m
                    public void j() {
                        ej5 ej5Var2 = ej5Var;
                        if (ej5Var2 != null) {
                            ej5Var2.j();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.r.m
                    public void j(String str) {
                        ej5 ej5Var2 = ej5Var;
                        if (ej5Var2 != null) {
                            ej5Var2.j(str);
                        }
                    }
                });
            }
        }

        @Override // defpackage.de5
        public boolean j(Context context, String str) {
            if (az.ae() != null) {
                return az.ae().j(context, str);
            }
            return false;
        }
    }

    public static void j(TTAdInteractionListener tTAdInteractionListener) {
        tl = tTAdInteractionListener;
    }

    public static ze5 xt() {
        j(getContext());
        return ze5.f(getContext());
    }

    private static class cw implements v65 {
        private cw() {
        }

        @Override // defpackage.v65
        public void j(String str, String str2, Map<String, Object> map, final eh5 eh5Var) {
            str.hashCode();
            int i = 0;
            if (!str.equals("GET") && str.equals("POST")) {
                i = 1;
            }
            if (az.ae() != null) {
                az.ae().j(i, str2, map, new com.bytedance.sdk.openadsdk.core.qv.r.up() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.cw.1
                    @Override // com.bytedance.sdk.openadsdk.core.qv.r.up
                    public void j(String str3) {
                        eh5 eh5Var2 = eh5Var;
                        if (eh5Var2 != null) {
                            eh5Var2.j(str3);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.r.up
                    public void j(Throwable th) {
                        eh5 eh5Var2 = eh5Var;
                        if (eh5Var2 != null) {
                            eh5Var2.j(th);
                        }
                    }
                });
            }
        }

        @Override // defpackage.v65
        public void j(String str, byte[] bArr, String str2, int i, final eh5 eh5Var) {
            if (az.ae() != null) {
                az.ae().j(str, bArr, str2, new com.bytedance.sdk.openadsdk.core.qv.r.up() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.cw.2
                    @Override // com.bytedance.sdk.openadsdk.core.qv.r.up
                    public void j(String str3) {
                        eh5 eh5Var2 = eh5Var;
                        if (eh5Var2 != null) {
                            eh5Var2.j(str3);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.r.up
                    public void j(Throwable th) {
                        eh5 eh5Var2 = eh5Var;
                        if (eh5Var2 != null) {
                            eh5Var2.j(th);
                        }
                    }
                });
            }
        }
    }

    public static class up implements xj5 {
        private final WeakReference<Context> j;

        public up(Context context) {
            this.j = new WeakReference<>(context);
        }

        private com.bytedance.sdk.openadsdk.core.qv.r.j cw(final ez4 ez4Var) {
            return com.bytedance.sdk.openadsdk.core.qv.r.j.j().j(ez4Var.f20646b).xt(ez4Var.f20647c).r(ez4Var.e).cw(ez4Var.d).j(ez4Var.g).j(new com.bytedance.sdk.openadsdk.core.qv.r.xt() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.up.1
                @Override // com.bytedance.sdk.openadsdk.core.qv.r.xt
                public void cw(DialogInterface dialogInterface) {
                    ez4.c cVar = ez4Var.h;
                    if (cVar != null) {
                        cVar.cw(dialogInterface);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.r.xt
                public void j(DialogInterface dialogInterface) {
                    ez4.c cVar = ez4Var.h;
                    if (cVar != null) {
                        cVar.j(dialogInterface);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.r.xt
                public void xt(DialogInterface dialogInterface) {
                    ez4.c cVar = ez4Var.h;
                    if (cVar != null) {
                        try {
                            cVar.xt(dialogInterface);
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                        }
                    }
                }
            });
        }

        @Override // defpackage.xj5
        public void j(int i, Context context, dz4 dz4Var, String str, Drawable drawable, int i2) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                Toast.makeText(context, str, 0).show();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.r("LibUIFactory", "showToastWithDuration e " + e.getMessage());
            }
        }

        @Override // defpackage.xj5
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public AlertDialog xt(ez4 ez4Var) {
            if (ez4Var != null && az.ae() != null) {
                Context context = ez4Var.f20645a;
                if (context != null && (context instanceof Activity)) {
                    return az.ae().j((Activity) ez4Var.f20645a, ez4Var.j == 1, cw(ez4Var));
                }
                az.ae().j(this.j, ez4Var.j == 1, cw(ez4Var));
            }
            return null;
        }
    }

    public static TTAdInteractionListener j() {
        return tl;
    }

    public static void j(Context context) {
        if (context == null) {
            context = v.getContext();
        }
        if (context == null) {
            return;
        }
        AtomicBoolean atomicBoolean = r;
        if (!atomicBoolean.get()) {
            synchronized (az.class) {
                if (!atomicBoolean.get()) {
                    m = context.getApplicationContext();
                    if (ae() != null) {
                        String strJ = ae().j(xt);
                        if (!TextUtils.isEmpty(strJ)) {
                            j = strJ;
                        }
                    }
                    atomicBoolean.set(xt(m));
                }
            }
        }
        if (atomicBoolean.get()) {
            AtomicBoolean atomicBoolean2 = up;
            if (atomicBoolean2.compareAndSet(false, true)) {
                if ((ae() != null ? ae().xt() : null) == null) {
                    atomicBoolean2.set(false);
                }
            }
        }
    }

    private static boolean xt(final Context context) {
        v95 v95VarE;
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            packageName = "";
        }
        if (tl()) {
            try {
                v95VarE = ze5.f(applicationContext).e("pangolin");
            } catch (Throwable unused) {
                v95VarE = ze5.f(applicationContext).d();
            }
        } else {
            v95VarE = ze5.f(applicationContext).d();
        }
        if (v95VarE == null) {
            return false;
        }
        v95VarE.c(new r()).b(new xt()).k(new up(applicationContext)).a(new cw()).f(new tq4() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.5
            @Override // defpackage.tq4
            public Uri j(int i, String str, String str2) {
                return av.j(context).j(str, str2);
            }
        }).d(new gz4() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.4
            @Override // defpackage.gz4
            public Map<String, Object> j(Object obj) {
                if (com.bytedance.sdk.openadsdk.i.cw.r.xt(h.xt)) {
                    return av.j(context).j(obj);
                }
                return null;
            }
        }).l(new lj5() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.3
            @Override // defpackage.lj5
            public JSONObject j() {
                return az.g();
            }
        }).g(new j()).j(new el5() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.2
            @Override // defpackage.el5
            public boolean j() {
                if (az.ae() != null) {
                    return az.ae().cw();
                }
                return false;
            }
        }).i(new aa5.a().i("143").c("open_news").a(h.cw).f(String.valueOf(h.xt)).d()).h(new tb5() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.1
            @Override // defpackage.tb5
            public byte[] j(byte[] bArr, int i) {
                return new byte[0];
            }
        }).j(packageName + ".TTFileProvider").e(j(applicationContext, g())).j();
        f95.d();
        if (!h.m.equals(UMModuleRegister.INNER)) {
            ze5.f(applicationContext).p().j(1);
            ze5.f(applicationContext).i(g);
            a.L().z(new gq() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.6
                @Override // com.ss.android.socialbase.downloader.r.gq
                public boolean j(Intent intent) {
                    return false;
                }
            });
        }
        return true;
    }

    public static void cw() {
        xt().a();
        if (ae() != null) {
            ae().xt(j);
        }
    }

    public static void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j = str;
    }

    public static boolean j(Context context, Uri uri, dz4 dz4Var, al5 al5Var, w95 w95Var, v75 v75Var) {
        return xt().r().d(context, uri, dz4Var, al5Var, w95Var, v75Var);
    }

    public static boolean j(Context context, Uri uri, dz4 dz4Var, al5 al5Var, w95 w95Var) {
        return xt().r().c(context, uri, dz4Var, al5Var, w95Var);
    }

    public static boolean j(Uri uri) {
        return ce5.a(uri);
    }

    public static void j(int i) {
        Map<Integer, cw.j> map = ae;
        if (map != null) {
            map.remove(Integer.valueOf(i));
        }
    }

    public static void j(int i, cw.j jVar) {
        if (jVar != null) {
            if (ae == null) {
                ae = Collections.synchronizedMap(new WeakHashMap());
            }
            ae.put(Integer.valueOf(i), jVar);
        }
    }

    public static boolean j(String str, String str2, JSONObject jSONObject, Object obj) {
        Map<Integer, cw.j> mapR;
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && jSONObject != null && (mapR = r()) != null) {
            for (Map.Entry<Integer, cw.j> entry : mapR.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                cw.j value = entry.getValue();
                if (value != null) {
                    boolean zJ = value.j(iIntValue, jSONObject.toString(), str, str2, obj);
                    if (!z && !zJ) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    private static com.ss.android.socialbase.downloader.downloader.tl j(Context context, JSONObject jSONObject) {
        return new com.ss.android.socialbase.downloader.downloader.tl(context).j(new la() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.7
            @Override // com.ss.android.socialbase.downloader.r.la
            public JSONObject j() {
                return az.g();
            }
        }).j(new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject xt(of5 of5Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", of5Var.e());
            jSONObject.put(RemoteMessageConst.Notification.TAG, of5Var.o());
            jSONObject.put("label", of5Var.c());
            jSONObject.put("isAd", of5Var.j());
            jSONObject.put("adId", of5Var.l());
            jSONObject.put("logExtra", of5Var.g());
            jSONObject.put("extValue", of5Var.a());
            jSONObject.put("extJson", of5Var.k());
            jSONObject.put("paramsJson", of5Var.d());
            jSONObject.put("eventSource", of5Var.i());
            jSONObject.put("extraObject", of5Var.m());
            jSONObject.put("clickTrackUrl", of5Var.h());
            jSONObject.put("isV3", of5Var.f());
            jSONObject.put("V3EventName", of5Var.n());
            jSONObject.put("V3EventParams", of5Var.b());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }

    public static boolean j(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            List<com.ss.android.socialbase.downloader.ae.cw> listW = a.L().W(context);
            if (!listW.isEmpty()) {
                for (com.ss.android.socialbase.downloader.ae.cw cwVar : listW) {
                    if (cwVar != null && str.equals(cwVar.oq())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Bundle j(int i, int i2, String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        try {
            if (i2 == 101) {
                boolean zCw = uf.cw(m, str);
                String str5 = zCw ? "open" : "install";
                if (zCw) {
                    bundle.putString("msg", "open " + t65.f(str).a());
                } else {
                    bundle.putString("msg", "install ".concat(String.valueOf(a.F(m, i))));
                }
                com.bytedance.sdk.openadsdk.core.qv.up.j(str2, str3, str4, str5, str, "media_install", (String) null, (String) null);
                bundle.putString("msg", b.JSON_SUCCESS);
            } else {
                bundle.putString("msg", "event_type:" + i + " not support");
            }
        } catch (Exception e) {
            bundle.putString("msg", e.getMessage());
        }
        return bundle;
    }

    public static boolean j(Activity activity, final com.bytedance.sdk.openadsdk.i.cw.j.j jVar) {
        return d95.b().h(activity, false, new d95.b() { // from class: com.bytedance.sdk.openadsdk.core.qv.r.az.9
            @Override // d95.b
            public void j() {
                com.bytedance.sdk.openadsdk.i.cw.j.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j();
                }
            }
        });
    }
}
