package com.bytedance.sdk.openadsdk.core.qv.cw;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends up {
    private Map<String, Object> ch;
    private final com.bytedance.sdk.openadsdk.core.qv.j.cw s;

    public ae(Context context, n nVar, String str, boolean z) {
        super(context, nVar, str, z);
        this.s = new com.bytedance.sdk.openadsdk.core.qv.j.cw() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.ae.1
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw, defpackage.eg5
            public void j() {
                ae.this.ae.set(1);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    ae.this.j("onIdle", 0L, 0L, (String) null, (String) null);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = ae.this.vl;
                if (upVar != null) {
                    upVar.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadActive(long j, long j2, String str2) {
                n nVar2;
                ae.this.ae.set(3);
                ae.this.tl.set(false);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    ae aeVar = ae.this;
                    aeVar.j("onDownloadActive", j, j2, str2, aeVar.r.cw());
                    return;
                }
                ae aeVar2 = ae.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = aeVar2.vl;
                if (upVar != null) {
                    upVar.j(j, j2, str2, aeVar2.r.cw());
                }
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar2 = ae.this.vl;
                if (upVar2 == null || upVar2.cw() || (nVar2 = ae.this.up) == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.f.j.xt(nVar2.hm());
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadFailed(long j, long j2, String str2) {
                ae.this.ae.set(5);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    ae aeVar = ae.this;
                    aeVar.j("onDownloadFailed", j, j2, str2, aeVar.r.cw());
                    return;
                }
                ae aeVar2 = ae.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = aeVar2.vl;
                if (upVar != null) {
                    upVar.cw(j, j2, str2, aeVar2.r.cw());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadFinished(long j, long j2, String str2) {
                ae.this.ae.set(6);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    ae aeVar = ae.this;
                    aeVar.j("onDownloadFinished", j, j2, str2, aeVar.r.cw());
                    return;
                }
                ae aeVar2 = ae.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = aeVar2.vl;
                if (upVar != null) {
                    upVar.j(j, str2, aeVar2.r.cw());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadPaused(long j, long j2, String str2) {
                ae.this.ae.set(4);
                ae.this.tl.set(false);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    ae aeVar = ae.this;
                    aeVar.j("onDownloadPaused", j, j2, str2, aeVar.r.cw());
                    return;
                }
                ae aeVar2 = ae.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = aeVar2.vl;
                if (upVar != null) {
                    upVar.xt(j, j2, str2, aeVar2.r.cw());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadStart() {
                ae.this.ae.set(2);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    ae.this.j("onIdle", 0L, 0L, (String) null, (String) null);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = ae.this.vl;
                if (upVar != null) {
                    upVar.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onInstalled(long j, long j2, String str2) {
                ae.this.ae.set(7);
                ae.this.tl.set(true);
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                String str3 = str2;
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    ae aeVar = ae.this;
                    aeVar.j("onInstalled", j, j2, str3, aeVar.r.cw());
                    return;
                }
                ae aeVar2 = ae.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = aeVar2.vl;
                if (upVar != null) {
                    upVar.j(str3, aeVar2.r.cw());
                }
            }
        };
    }

    private void i() {
        com.bytedance.sdk.openadsdk.core.tj.up upVarBy = this.up.by();
        if (upVarBy != null) {
            this.ch.put("download_url", upVarBy.xt());
        }
        this.ch.put("download_status_listener", this.s);
        this.ch.put("event_tag", this.m);
        this.ch.put("dialog_to_landing_page_convert", new com.bytedance.sdk.openadsdk.core.g.j.j.j() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.ae.2
            @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
            public boolean j(Map<String, Object> map) {
                ae aeVar = ae.this;
                Context context = aeVar.getContext();
                ae aeVar2 = ae.this;
                return aeVar.j(context, aeVar2.up, aeVar2.m);
            }
        });
        this.ch.put("download_popup_manager", tl());
        this.ch.put("download_manager_hash_code", Integer.valueOf(hashCode()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public synchronized void av() {
        i();
        this.oq.set(true);
        if (this.f != null) {
            this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(5).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(ae())).j("downloadStatusChangeListener", com.bytedance.sdk.openadsdk.i.cw.r.j(this.s))).xt());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public boolean az() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public boolean cw() {
        Function<SparseArray<Object>, Object> function = this.f;
        return function != null && com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(function, ae()) == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public boolean cw(JSONObject jSONObject, boolean z) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(n nVar, boolean z) {
        if (getContext() == null) {
            return;
        }
        j(uf.mi(nVar), z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public void m(boolean z) {
        this.ch.put("convert_from_landing_page", Boolean.valueOf(z));
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public boolean m() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    protected synchronized void qv() {
        if (this.r == null) {
            return;
        }
        if (this.f != null && h.xt >= 6400 && !h.m()) {
            com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j((com.bytedance.sdk.openadsdk.core.qv.j.r) null, ae());
        }
        AtomicBoolean atomicBoolean = this.oq;
        if (atomicBoolean != null && atomicBoolean.get()) {
            this.oq.set(false);
            if (this.f != null) {
                this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(4).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(ae()))).xt());
            }
        }
        oq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void r() {
        if (this.r == null) {
            return;
        }
        this.oq.set(false);
        Function<SparseArray<Object>, Object> function = this.f;
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8).j(Void.class).j(0, new la().j("force", Boolean.TRUE).j("hashCode", Integer.valueOf(ae()))).xt());
        }
        av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public void tl(boolean z) {
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.m, this.up, (JSONObject) null, ae());
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.up, ae(), z);
        this.ch = new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public Map<String, Object> up() {
        return this.ch;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void cw(boolean z) {
        this.ch.put("is_open_oppo_market_auto_download", Boolean.valueOf(z));
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(int i) {
        this.ch.put("need_check_compliance", Integer.valueOf(i));
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(JSONObject jSONObject, boolean z) {
        uf.a();
        HashMap map = new HashMap();
        map.put("material_meta", this.up);
        map.put(f.X, getContext());
        map.put("is_market_covert", Boolean.valueOf(cw()));
        com.bytedance.sdk.openadsdk.core.tj.up upVarBy = this.up.by();
        if (upVarBy != null) {
            map.put("download_url", upVarBy.xt());
        }
        Map<String, Object> map2 = this.ch;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put("download_status_listener", this.s);
        map.put("event_tag", this.m);
        map.put("source", Integer.valueOf(uf.xt(this.m)));
        map.put("dialog_to_landing_page_convert", new com.bytedance.sdk.openadsdk.core.g.j.j.j() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.ae.3
            @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
            public boolean j(Map<String, Object> map3) {
                ae aeVar = ae.this;
                Context context = aeVar.getContext();
                ae aeVar2 = ae.this;
                return aeVar.j(context, aeVar2.up, aeVar2.m);
            }
        });
        map.put("download_popup_manager", tl());
        map.putAll(com.bytedance.sdk.component.qv.up.j.j().j(this.up.hashCode() + this.up.ej()));
        map.put("convert_from_downloader", Boolean.TRUE);
        map.put("download_manager_hash_code", Integer.valueOf(ae()));
        map.put("is_feed_register_direct_download", Boolean.valueOf(z));
        HashMap map3 = new HashMap();
        map.put("download_manager_hash_code", Integer.valueOf(ae()));
        com.bytedance.sdk.openadsdk.core.g.j.r.j.j(this.up, map3, "clickEvent", map, this.m, new HashMap());
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void r(boolean z) {
        this.x = z;
        this.ch.put("is_click_button", Boolean.valueOf(z));
    }
}
