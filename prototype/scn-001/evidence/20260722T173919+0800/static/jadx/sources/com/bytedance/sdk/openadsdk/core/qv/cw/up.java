package com.bytedance.sdk.openadsdk.core.qv.cw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.ed;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.mi;
import com.bytedance.sdk.openadsdk.core.qv.r.cw;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.xt.j.xt.cw;
import com.bytedance.sdk.openadsdk.core.xt.j.xt.up;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class up extends cw implements l.j {
    protected final String az;
    private volatile com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw ch;
    protected WeakReference<Context> cw;
    protected Function<SparseArray<Object>, Object> f;
    protected volatile Runnable kt;
    protected String m;
    protected HashSet<Integer> qv;
    protected final com.bytedance.sdk.openadsdk.core.tj.up r;
    protected n up;
    protected volatile boolean v;
    protected com.bytedance.sdk.openadsdk.core.qv.xt.up vl;
    protected av w;
    protected boolean x;
    protected final AtomicInteger ae = new AtomicInteger(1);
    protected final AtomicBoolean tl = new AtomicBoolean(false);
    protected boolean g = false;
    protected final AtomicBoolean oq = new AtomicBoolean(false);
    protected final l jy = new l(Looper.getMainLooper(), this);
    protected boolean ws = true;
    protected boolean av = false;
    protected volatile boolean i = false;
    protected j mi = new j();
    protected int tj = 0;
    private List<mi> s = new CopyOnWriteArrayList();

    public class j extends com.bytedance.sdk.component.oq.g {
        long cw;
        String j;
        String r;
        String up;
        long xt;

        j() {
            super("DownloadCallbackRunnable");
        }

        public void cw(String str) {
            this.up = str;
        }

        public void j(String str) {
            this.j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                up.this.g().j(up.this.az, this.j, this.xt, this.cw, this.r, this.up);
            } catch (Throwable unused) {
            }
        }

        public void xt(long j) {
            this.cw = j;
        }

        public void j(long j) {
            this.xt = j;
        }

        public void xt(String str) {
            this.r = str;
        }

        j(String str, long j, long j2, String str2, String str3) {
            super("DownloadCallbackRunnable");
            this.j = str;
            this.xt = j;
            this.cw = j2;
            this.r = str2;
            this.up = str3;
        }
    }

    public up(Context context, n nVar, String str, boolean z) {
        this.cw = new WeakReference<>(context);
        this.up = nVar;
        com.bytedance.sdk.openadsdk.core.tj.up upVarBy = nVar.by();
        this.r = upVarBy;
        str = TextUtils.isEmpty(str) ? uf.xt(nVar) : str;
        this.m = TextUtils.isEmpty(str) ? "embeded_ad" : str;
        this.az = nVar.hashCode() + nVar.ej();
        this.f = com.bytedance.sdk.openadsdk.core.oq.i().gx();
        if (upVarBy == null) {
            return;
        }
        if (v.getContext() == null) {
            v.j(context);
        }
        this.vl = new com.bytedance.sdk.openadsdk.core.qv.xt.up();
        j(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae(final JSONObject jSONObject, final boolean z) {
        int iJ = com.bytedance.sdk.openadsdk.core.live.xt.j().j(this.up, new com.bytedance.sdk.openadsdk.core.live.j.cw() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.8
            @Override // com.bytedance.sdk.openadsdk.core.live.j.cw
            public void j(int i) {
                up.this.tl(jSONObject, z);
            }
        }, this.m);
        if (iJ == 1 || iJ == 2) {
            return;
        }
        tl(jSONObject, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
            com.bytedance.sdk.component.oq.ae.cw().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.2
                @Override // java.lang.Runnable
                public void run() {
                    av avVarJ = av.j.j(com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext()).j(3));
                    try {
                        synchronized (up.this.s) {
                            if (avVarJ != null) {
                                if (up.this.s.size() > 0) {
                                    Iterator it = up.this.s.iterator();
                                    while (it.hasNext()) {
                                        avVarJ.xt(up.this.az, (mi) it.next());
                                    }
                                    up.this.s.clear();
                                }
                            }
                        }
                    } catch (RemoteException e) {
                        vl.j(e);
                    }
                }
            });
        }
    }

    private void w() {
        if (this.av) {
            return;
        }
        this.av = true;
        j(4, new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.7
            @Override // com.bytedance.sdk.openadsdk.core.qv.r.cw.j
            public boolean j(int i, String str, String str2, String str3, Object obj) {
                if (i != 4) {
                    return true;
                }
                if ("market_click_open".equals(str3) || "applink_click".equals(str3)) {
                    com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_time", System.currentTimeMillis());
                    com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_ad_tag", str2);
                    com.bytedance.sdk.openadsdk.core.xt.j().j("save_dpl_success_materialmeta", str);
                }
                return true;
            }
        });
    }

    public abstract void av();

    public boolean az() {
        n nVar = this.up;
        return (nVar == null || this.r == null || tj.m(nVar) != 3 || this.r.j() == null) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public abstract boolean cw();

    public boolean cw(JSONObject jSONObject, boolean z) {
        if (this.ae.get() == 1) {
            if (ws.cw(getContext()) == 0) {
                try {
                    a.j(getContext(), kt.j(getContext(), "tt_no_network"), 0);
                } catch (Exception unused) {
                }
            } else {
                if (uf.xt(getContext())) {
                    uf.j(this.i, this.up, this.m);
                }
                r(jSONObject, z);
            }
            return true;
        }
        if (uf.xt(getContext())) {
            uf.j(this.i, this.up, this.m);
        }
        j(jSONObject, z);
        if (this.ae.get() == 3 || this.ae.get() == 4) {
            this.tl.set(false);
            return false;
        }
        if (this.ae.get() != 6) {
            return false;
        }
        this.tl.set(true);
        return false;
    }

    protected av g() {
        if (this.w == null) {
            this.w = av.j.j(com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext()).j(3));
        }
        return this.w;
    }

    protected Context getContext() {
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

    protected boolean jy() {
        if (this.f == null || tj.mi(this.up) == 1 || tj.oq(this.up)) {
            return true;
        }
        Object objApply = this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6).j(Boolean.class).j(0, new la().j("downloadUrl", this.r.xt()).j("hashCode", Integer.valueOf(ae()))).xt());
        if (objApply == null || !((Boolean) objApply).booleanValue()) {
            return true;
        }
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.5
            @Override // java.lang.Runnable
            public void run() {
                a.j(up.this.getContext(), "应用正在下载...", 0);
            }
        });
        return false;
    }

    public boolean m() {
        if (this.up.m125if() != null) {
            String strXt = this.up.m125if().xt();
            if (!TextUtils.isEmpty(strXt)) {
                i.j((String) null);
                Uri uri = Uri.parse(strXt);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                uf.xt(intent);
                if (this.i) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.up, this.m, "lp_open_dpl", j(strXt));
                }
                if (uf.j(getContext(), intent)) {
                    try {
                        uf.j(this.i, this.up, this.m);
                        if (!j(this.m, "open_url_app", this.up)) {
                            HashMap map = new HashMap();
                            map.put("source", "DMLibManager");
                            com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.up, this.m, "open_url_app", map);
                        }
                        com.bytedance.sdk.component.utils.xt.startActivity(getContext(), intent, TextUtils.equals("main", UMModuleRegister.INNER));
                        com.bytedance.sdk.openadsdk.core.jy.m.j().j(this.up, this.m, this.i);
                        if (this.i) {
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, this.m, "lp_openurl", (Throwable) null);
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, this.m, "lp_deeplink_success_realtime", (Throwable) null);
                        } else {
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, this.m, "deeplink_success_realtime", (Throwable) null);
                        }
                        return true;
                    } catch (Throwable th) {
                        if (!TextUtils.isEmpty(this.up.yb())) {
                            ed.j(getContext(), this.up.yb(), this.up, this.m);
                        }
                        if (this.i) {
                            com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.up, this.m, "lp_openurl_failed");
                            j(this.up, this.m, "lp_deeplink_fail_realtime", th);
                        } else {
                            j(this.up, this.m, "deeplink_fail_realtime", th);
                        }
                        return false;
                    }
                }
                if (this.i) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.up, this.m, "lp_openurl_failed");
                    j(this.up, this.m, "lp_deeplink_fail_realtime", null);
                } else {
                    j(this.up, this.m, "deeplink_fail_realtime", null);
                }
            }
            if (this.ae.get() != 4 && this.ae.get() != 3 && (!this.g || this.tl.get())) {
                this.g = true;
                if (!j(this.m, "open_fallback_url", this.up)) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.up, this.m, "open_fallback_url", null);
                }
            }
        }
        return false;
    }

    protected void oq() {
        if (this.cw == null) {
            return;
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !com.bytedance.sdk.openadsdk.core.oq.i().j(activity)) {
            i();
        } else {
            xt(activity);
        }
    }

    protected abstract void qv();

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void r(boolean z) {
        this.x = z;
    }

    public com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw tl() {
        if (this.ch == null) {
            synchronized (this) {
                if (this.ch == null) {
                    this.ch = new com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw(getContext(), this.up);
                }
            }
        }
        return this.ch;
    }

    public abstract void tl(boolean z);

    protected void up(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.up, this.m, "quickapp_success");
        } else {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.up, this.m, "quickapp_fail");
        }
    }

    public int vl() {
        return this.ae.get();
    }

    protected com.bytedance.sdk.openadsdk.core.qv.cw.cw.j ws() {
        return cw() ? new com.bytedance.sdk.openadsdk.core.qv.cw.cw.up() : this.i ? new com.bytedance.sdk.openadsdk.core.qv.cw.cw.r() : new com.bytedance.sdk.openadsdk.core.qv.cw.cw.xt();
    }

    protected void r(JSONObject jSONObject, boolean z) {
        m(jSONObject, z);
        this.tl.set(true);
    }

    private void xt(Activity activity) {
        com.bytedance.sdk.openadsdk.core.rn.j jVarR = com.bytedance.sdk.openadsdk.core.oq.i().r();
        if (jVarR != null && this.kt == null) {
            this.kt = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.1
                @Override // java.lang.Runnable
                public void run() {
                    up.this.i();
                    up.this.kt = null;
                }
            };
            jVarR.j(activity, this.kt);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(boolean z) {
        tl(z);
        av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public Map<String, Object> up() {
        return new HashMap();
    }

    protected boolean ae(boolean z) {
        if (this.r == null || !az()) {
            return false;
        }
        boolean zJ = j(getContext(), this.r.j(), this.up, this.m, this.i);
        if (zJ) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 9;
            messageObtain.obj = Boolean.valueOf(z);
            this.jy.sendMessageDelayed(messageObtain, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_ad_tag", this.m);
            com.bytedance.sdk.openadsdk.core.xt.j().j("save_dpl_success_materialmeta", this.up.tv().toString());
        } else {
            up(false);
        }
        return zJ;
    }

    protected void up(JSONObject jSONObject, boolean z) {
        if (m()) {
            this.tl.set(true);
            return;
        }
        if (!this.i && this.up.by() == null && this.up.yb() != null && !this.up.er()) {
            ed.j(getContext(), this.up.yb(), this.up, this.m);
        } else if (ae(z)) {
            this.tl.set(true);
        } else {
            if (this.up.er()) {
                return;
            }
            xt(jSONObject, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
        j(jVar, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar, boolean z) {
        if (jVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = this.vl;
        if (upVar != null) {
            upVar.j(jVar);
        }
        if (z) {
            xt(jVar);
        }
        av();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tl(final JSONObject jSONObject, final boolean z) {
        com.bytedance.sdk.openadsdk.core.live.xt xtVarJ = com.bytedance.sdk.openadsdk.core.live.xt.j();
        HashMap map = new HashMap(1);
        map.put("event_tag", this.m);
        if ((xtVarJ.j(getContext(), this.up, map) & 255) == 0) {
            com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_ad_tag", this.m);
            com.bytedance.sdk.openadsdk.core.xt.j().j("save_dpl_success_materialmeta", this.up.tv().toString());
            return;
        }
        tl().j(ws(), this.up);
        boolean zJ = com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j();
        if (zJ) {
            com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j(false);
        }
        if (!zJ) {
            if (new com.bytedance.sdk.openadsdk.core.xt.j.xt.up(this.up, getContext()).j(this.m).j(uf.xt(this.m)).xt(this.i).j(new up.j() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.9
                @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j
                public void j() {
                    com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_time", System.currentTimeMillis());
                    com.bytedance.sdk.openadsdk.core.xt.j().j("save_jump_success_ad_tag", up.this.m);
                    com.bytedance.sdk.openadsdk.core.xt.j().j("save_dpl_success_materialmeta", up.this.up.tv().toString());
                }

                @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j
                public void xt() {
                    up.this.up(jSONObject, z);
                }
            })) {
                return;
            }
            up(jSONObject, z);
            return;
        }
        up(jSONObject, z);
    }

    protected void xt(final com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
        if (!com.bytedance.sdk.openadsdk.core.multipro.xt.cw() || jVar == null) {
            return;
        }
        com.bytedance.sdk.component.oq.ae.cw().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.multipro.aidl.j jVarJ = com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext());
                com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m mVar = new com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m(jVar);
                av avVarJ = av.j.j(jVarJ.j(3));
                if (avVarJ != null) {
                    try {
                        avVarJ.j(up.this.az, mVar);
                        synchronized (up.this.s) {
                            up.this.s.add(mVar);
                        }
                    } catch (RemoteException e) {
                        vl.j(e);
                    }
                }
            }
        });
    }

    protected void xt(JSONObject jSONObject, boolean z) {
        com.bytedance.sdk.openadsdk.core.tj.up upVar = this.r;
        if (upVar == null || upVar.xt() == null) {
            return;
        }
        cw(jSONObject, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(int i, cw.j jVar) {
        if (this.qv == null) {
            this.qv = new HashSet<>();
        }
        this.qv.add(Integer.valueOf(i));
        if (this.f != null) {
            Object jVar2 = jVar;
            if (!com.bytedance.sdk.openadsdk.i.cw.r.xt(h.xt)) {
                jVar2 = new com.bytedance.sdk.openadsdk.core.qv.j.j(jVar);
            }
            this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(9).j(Void.class).j(0, new la().j("hid", Integer.valueOf(i)).j("id", Integer.valueOf(i)).j("onEventLogHandler", jVar2).j("hashCode", Integer.valueOf(ae()))).xt());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void xt() {
        com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = this.vl;
        if (upVar != null) {
            upVar.xt();
        }
        qv();
        HashSet<Integer> hashSet = this.qv;
        if (hashSet != null && hashSet.size() > 0) {
            HashSet hashSet2 = new HashSet();
            hashSet2.addAll(this.qv);
            this.qv.clear();
            final Iterator it = hashSet2.iterator();
            com.bytedance.sdk.openadsdk.l.ae.j(new com.bytedance.sdk.component.oq.g("remove_log_hanlder") { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.4
                @Override // java.lang.Runnable
                public void run() {
                    while (it.hasNext()) {
                        int iIntValue = ((Integer) it.next()).intValue();
                        Function<SparseArray<Object>, Object> function = up.this.f;
                        if (function != null) {
                            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(3).j(Void.class).j(0, new la().j("hid", Integer.valueOf(iIntValue)).j("hashCode", Integer.valueOf(up.this.ae()))).xt());
                        }
                        it.remove();
                    }
                }
            });
        }
        WeakReference<Context> weakReference = this.cw;
        if (weakReference != null) {
            weakReference.clear();
            this.cw = null;
        }
        this.ch = null;
    }

    protected String j(String str) {
        Uri uri;
        return (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || TextUtils.isEmpty(uri.getScheme())) ? "" : uri.getScheme().toLowerCase(Locale.US);
    }

    protected void j(n nVar, String str, String str2, Throwable th) {
        if (cw()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, str, str2, th);
    }

    protected boolean j(String str, String str2, n nVar) {
        if (this.f != null) {
            Object objApply = this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(2).j(Boolean.class).j(0, new la().j("tagIntercept", str).j("label", str2).j("hashCode", Integer.valueOf(ae())).j("meta", nVar.tv().toString())).xt());
            if (objApply != null && ((Boolean) objApply).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public void m(boolean z) {
        this.i = z;
    }

    private void m(JSONObject jSONObject, boolean z) {
        j(jSONObject, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j() {
        if (v.getContext() == null) {
            v.j(getContext());
        }
        av();
    }

    protected void j(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> function = this.f;
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(16).j(Void.class).j(0, map).xt());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(Activity activity) {
        if (activity == null) {
            return;
        }
        this.cw = new WeakReference<>(activity);
        av();
    }

    public void j(Message message) {
        if (message.what != 9) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.oq.i() != null && !com.bytedance.sdk.openadsdk.core.oq.i().j()) {
            up(false);
            if (this.ws) {
                Object obj = message.obj;
                xt(uf.mi(this.up), obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false);
                return;
            }
            return;
        }
        up(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(int i) {
        this.tj = i;
    }

    protected void j(String str, long j2, long j3, String str2, String str3) {
        j jVar = this.mi;
        if (jVar == null) {
            this.mi = new j(str, j2, j3, str2, str3);
        } else {
            jVar.j(str);
            this.mi.j(j2);
            this.mi.xt(j3);
            this.mi.xt(str2);
            this.mi.cw(str3);
        }
        com.bytedance.sdk.component.oq.ae.cw().execute(this.mi);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(final n nVar, final boolean z) {
        if (getContext() == null) {
            return;
        }
        this.up = nVar;
        w();
        if (com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.j(this.up, false) && !com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.up) && !com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.up)) {
            new com.bytedance.sdk.openadsdk.core.xt.j.xt.cw(this.up, getContext()).j(this.m).j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.up.6
                @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.j
                public void j() {
                    up.this.ae(uf.mi(nVar), z);
                }
            });
        } else {
            ae(uf.mi(nVar), z);
        }
    }

    public boolean j(Context context, String str, n nVar, String str2, boolean z) {
        if (context == null) {
            return false;
        }
        try {
            uf.j(z, nVar, str2);
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra("open_url", str);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
