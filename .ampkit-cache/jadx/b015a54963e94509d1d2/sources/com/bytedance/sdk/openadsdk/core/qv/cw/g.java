package com.bytedance.sdk.openadsdk.core.qv.cw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.qv.r.cw;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.v;
import com.taobao.accs.common.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class g extends tl {
    private WeakReference<Context> cw;
    private volatile com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw g;
    private String m;
    private volatile boolean oq;
    private String r;
    private final n up;
    private int tl = 0;
    private boolean qv = false;
    private Function<SparseArray<Object>, Object> ae = com.bytedance.sdk.openadsdk.core.oq.i().gx();

    public g(Context context, String str, n nVar, String str2, boolean z) {
        this.cw = new WeakReference<>(context);
        this.up = nVar;
        this.m = str2;
        this.r = str;
        j(z);
    }

    private boolean av() {
        if (this.ae == null || tj.mi(this.up) == 1 || tj.oq(this.up) || !i()) {
            return true;
        }
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.g.3
            @Override // java.lang.Runnable
            public void run() {
                a.j(g.this.getContext(), "应用正在下载...", 0);
            }
        });
        return false;
    }

    private boolean az() {
        n nVar = this.up;
        if (nVar == null || nVar.m125if() == null) {
            return false;
        }
        String strXt = this.up.m125if().xt();
        if (TextUtils.isEmpty(strXt)) {
            return false;
        }
        i.j((String) null);
        Uri uri = Uri.parse(strXt);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        if (!uf.j(getContext(), intent)) {
            return false;
        }
        if (!(getContext() instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            getContext().startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private synchronized void g() {
        if (this.ae == null) {
            return;
        }
        if (h.xt >= 6400 && !h.m()) {
            com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j((com.bytedance.sdk.openadsdk.core.qv.j.r) null, ae());
        }
        if (qv()) {
            this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(2).j(Boolean.class).j(0, new la().j("hashCode", Integer.valueOf(ae()))).xt());
        } else {
            this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(4).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(ae()))).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        try {
            WeakReference<Context> weakReference = this.cw;
            if (weakReference == null) {
                return v.getContext();
            }
            Context context = weakReference.get();
            return context == null ? v.getContext() : context;
        } catch (Throwable unused) {
            return v.getContext();
        }
    }

    private boolean i() {
        if (this.ae == null) {
            return false;
        }
        Object objApply = this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6).j(Boolean.class).j(0, new la().j("downloadUrl", this.r).j("hashCode", Integer.valueOf(ae()))).xt());
        return objApply != null && ((Boolean) objApply).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jy() {
        return az() || ws();
    }

    private void kt() {
        if (h.xt >= 5400 && cw() && !this.oq) {
            com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(false, (com.bytedance.sdk.openadsdk.core.qv.j.r) null, ae());
        }
    }

    private Map<String, Object> mi() {
        long jLongValue = Double.valueOf(this.up.fs()).longValue();
        return qv() ? new la().j("userAgent", null).j("isDisableDialog", Boolean.TRUE).j("downloadStatusChangeListener", null).j("action_type_button", 2).j("id", Long.valueOf(jLongValue)).j("hashCode", Integer.valueOf(ae())) : new la().j("downloadUrl", this.r).j("hashCode", Integer.valueOf(ae())).j("id", Long.valueOf(jLongValue)).j("action_type_button", 2);
    }

    private synchronized void oq() {
        if (this.ae == null) {
            return;
        }
        if (!qv()) {
            this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(5).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(ae()))).xt());
            return;
        }
        la laVar = new la();
        laVar.j("hashCode", Integer.valueOf(ae()));
        Object objApply = this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(19).j(Boolean.class).j(0, laVar).xt());
        if (objApply != null && ((Boolean) objApply).booleanValue()) {
            this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(14).j(Boolean.class).j(0, new la().j("hashCode", Integer.valueOf(ae()))).xt());
        }
    }

    private boolean qv() {
        n nVar = this.up;
        if (nVar != null) {
            return tj.j(nVar);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean vl() {
        int i = this.tl;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("tt_download_check") { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.g.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.tj.r rVarJ = v.j().j(g.this.up, g.this.r);
                    if (rVarJ == null || !rVarJ.up()) {
                        oq.j(v.getContext());
                        return;
                    }
                    String strM = rVarJ.m();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject = new JSONObject(strM);
                    } catch (JSONException unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.tj.m mVarUp = com.bytedance.sdk.openadsdk.core.j.up(jSONObject);
                    com.bytedance.sdk.openadsdk.core.tj.m mVarEt = g.this.up.et();
                    if (mVarEt == null) {
                        g.this.up.j(mVarUp);
                    } else {
                        mVarEt.oq(mVarUp.ws());
                        mVarEt.xt(mVarUp.up());
                        mVarEt.r(mVarUp.ae());
                        mVarEt.xt(mVarUp.vl());
                        mVarEt.up(mVarUp.tl());
                        mVarEt.g(mVarUp.jy());
                        mVarEt.cw(mVarUp.m());
                        mVarEt.m(mVarUp.g());
                        mVarEt.ae(mVarUp.oq());
                        mVarEt.tl(mVarUp.qv());
                        mVarUp = mVarEt;
                    }
                    if (g.this.jy()) {
                        return;
                    }
                    g.this.j(mVarUp.m(), mVarUp.ws(), mVarUp.jy());
                    g.this.j(rVarJ);
                }
            });
            return true;
        }
        if (jy()) {
            return true;
        }
        oq.j(v.getContext());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        final Map<String, Object> mapMi = mi();
        if (!cw()) {
            j(16, mapMi);
        } else {
            com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(mapMi, new com.bytedance.sdk.openadsdk.core.qv.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.g.4
                @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
                public void j() {
                    if (mapMi == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(0, g.this.ae());
                    g.this.m().j(g.this.tl());
                    mapMi.remove("downloadButtonClickListener");
                    if (g.this.vl()) {
                        return;
                    }
                    g.this.j((com.bytedance.sdk.openadsdk.core.tj.r) null);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
                public void j(boolean z) {
                }
            });
            j(mapMi);
        }
    }

    private boolean ws() {
        n nVar = this.up;
        com.bytedance.sdk.openadsdk.core.tj.m mVarEt = nVar != null ? nVar.et() : null;
        String strJy = mVarEt != null ? mVarEt.jy() : "";
        Intent intentXt = TextUtils.isEmpty(strJy) ? null : uf.xt(getContext(), strJy);
        if (intentXt != null && uf.cw(getContext(), strJy)) {
            try {
                getContext().startActivity(intentXt);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(int i, cw.j jVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(Activity activity) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(n nVar, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.qv.cw.cw.j tl() {
        return cw() ? new com.bytedance.sdk.openadsdk.core.qv.cw.cw.up() : new com.bytedance.sdk.openadsdk.core.qv.cw.cw.r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public boolean cw() {
        Function<SparseArray<Object>, Object> function = this.ae;
        return function != null && com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(function, ae()) == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.tl
    public com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw m() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.g = new com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw(getContext(), this.up);
                }
            }
        }
        return this.g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void r(boolean z) {
        this.qv = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public Map<String, Object> up() {
        return new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void xt() {
        g();
        WeakReference<Context> weakReference = this.cw;
        if (weakReference != null) {
            weakReference.clear();
            this.cw = null;
        }
        this.g = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void r() {
        Function<SparseArray<Object>, Object> function = this.ae;
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8).j(Void.class).j(0, new la().j("force", Boolean.TRUE).j("hashCode", Integer.valueOf(ae()))).xt());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void cw(boolean z) {
        if (h.xt >= 5400 && z) {
            this.oq = z;
            if (cw()) {
                com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(true, com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.up, this.qv), ae());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(boolean z) {
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.r, this.m, this.up, (JSONObject) null, ae());
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.up, ae(), z);
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.m, ae());
        oq();
    }

    private boolean xt(com.bytedance.sdk.openadsdk.core.tj.r rVar) {
        com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw cwVarM = m();
        if (!cwVarM.r(false) || i()) {
            return false;
        }
        if (j(getContext(), this.up, this.m)) {
            return true;
        }
        cwVarM.j(rVar, this.m, this.r, new com.bytedance.sdk.openadsdk.core.qv.cw.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.g.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.cw.j.xt
            public void j() {
                g.this.w();
                g.this.cw(true);
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j() {
        oq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(JSONObject jSONObject, boolean z) {
        m().j(tl());
        if (av()) {
            if (cw() || !vl()) {
                j((com.bytedance.sdk.openadsdk.core.tj.r) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, String str2, String str3) {
        if (this.ae == null) {
            return;
        }
        this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(24).j(Boolean.class).j(0, new la().j("appIcon", str).j("appName", str2).j("hashCode", Integer.valueOf(ae())).j(Constants.KEY_PACKAGE_NAME, str3)).xt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.tj.r rVar) {
        kt();
        if (xt(rVar)) {
            return;
        }
        w();
    }

    private void j(final Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.qv.g.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.g.5
            @Override // java.lang.Runnable
            public void run() {
                g.this.j(17, (Map<String, Object>) map);
            }
        }, this.up);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final int i, final Map<String, Object> map) {
        try {
            if (this.ae == null) {
                return;
            }
            if (qv()) {
                this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(13).j(Void.class).j(0, map).xt());
                this.oq = false;
            } else {
                map.put("itemClickListener", com.bytedance.sdk.openadsdk.i.cw.r.j(new com.bytedance.sdk.openadsdk.core.qv.j.up() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.g.6
                    @Override // com.bytedance.sdk.openadsdk.core.qv.j.up
                    public void onItemClick() {
                        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.xt(1, g.this.ae());
                        map.remove("itemClickListener");
                        g.this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(i).j(Void.class).j(0, map).xt());
                    }
                }));
                this.ae.apply(com.bytedance.sdk.openadsdk.i.r.j().j(i).j(Void.class).j(0, map).xt());
                this.oq = false;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(int i) {
        this.tl = i;
    }
}
