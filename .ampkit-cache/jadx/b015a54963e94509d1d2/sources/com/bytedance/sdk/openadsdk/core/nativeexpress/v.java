package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.xt;
import com.bytedance.sdk.openadsdk.core.qv.xt.j;
import com.bytedance.sdk.openadsdk.core.rn.l;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.xt.j.cw.cw;
import com.bytedance.sdk.openadsdk.mediation.MediationNativeManagerDefault;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class v extends xt {
    private com.bytedance.sdk.openadsdk.core.qv.xt.j ae;
    private EmptyView ch;
    protected n cw;
    private final FrameLayout f;
    protected NativeExpressView j;
    private up kt;
    private j m;
    private m mi;
    private com.bytedance.sdk.openadsdk.core.dislike.ui.j oq;
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw qv;
    private boolean s;
    protected WeakReference<jy> up;
    private final com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r v;
    protected final Context xt;
    protected String r = "embeded_ad";
    private long vl = 0;
    private Double jy = null;
    private boolean ws = false;
    private boolean az = false;
    private AtomicBoolean av = new AtomicBoolean(false);
    private AtomicBoolean i = new AtomicBoolean(false);
    private AtomicBoolean w = new AtomicBoolean(false);
    private volatile boolean tj = false;
    private final ViewGroup x = new FrameLayout(com.bytedance.sdk.openadsdk.core.v.getContext());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f8153a = new j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.v.1
        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
        public void j(View view, int i) {
            if (v.this.m != null) {
                v.this.m.j(v.this.x, i);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
        public void xt(View view, int i) {
            boolean zRs = com.bytedance.sdk.openadsdk.core.v.xt().rs();
            if (v.this.m != null && (!v.this.w.getAndSet(true) || zRs)) {
                v.this.m.xt(v.this.x, i);
                com.bytedance.sdk.openadsdk.core.tj.i iVarM125if = v.this.cw.m125if();
                if (v.this.cw.up() && iVarM125if != null) {
                    com.bytedance.sdk.openadsdk.ae.j.j().j(v.this.xt, iVarM125if.xt());
                }
            }
            if (v.this.v == null || v.this.v.j() == null) {
                return;
            }
            v.this.v.j().r();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
        public void j(View view, String str, int i) {
            if (v.this.m != null) {
                v.this.m.j(v.this.x, str, i);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
        public void j(View view, float f, float f2) {
            v vVar = v.this;
            if (vVar.j != null && vVar.v != null) {
                v vVar2 = v.this;
                vVar2.j.setEasyPlayableSender(vVar2.v.j());
                v.this.v.j(v.this.j.getEasyPlayableLayout(), v.this.j.getVideoContainer());
            }
            v.this.x.removeAllViews();
            v.this.x.addView(view);
            v.this.x.addView(v.this.f, new FrameLayout.LayoutParams((int) f, (int) f2));
            if (v.this.m != null) {
                v.this.m.j(v.this.x, f, f2);
            }
        }
    };

    public v(Context context, final n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        this.s = false;
        this.xt = context;
        this.cw = nVar;
        this.s = com.bytedance.sdk.openadsdk.core.v.xt().ua() || com.bytedance.sdk.openadsdk.core.v.xt().lv();
        j(context, nVar, xtVar);
        this.f = new FrameLayout(context);
        this.v = new com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r(nVar, false, new com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.v.2
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int cw() {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    return nativeExpressView.cw();
                }
                return 0;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long getActualPlayDuration() {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    return nativeExpressView.getActualPlayDuration();
                }
                return 0L;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i) {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.j(i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(ViewGroup viewGroup) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void m() {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.m();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void r() {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void setPauseFromExpressView(boolean z) {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.setPauseFromExpressView(z);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void up() {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.up();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int xt() {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    return nativeExpressView.xt();
                }
                return 0;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long j() {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    return nativeExpressView.j();
                }
                return 0L;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void xt(int i) {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.xt(i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i, String str) {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.j(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void xt(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.j(view, i, cwVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(float f) {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.j(f);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(View view) {
                v.this.f8153a.j(view, nVar.jl());
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
                NativeExpressView nativeExpressView = v.this.j;
                if (nativeExpressView != null) {
                    nativeExpressView.j(view, i, cwVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jy() {
        if (!this.tj) {
            this.tj = true;
            if (this.cw.jl() == 4) {
                com.bytedance.sdk.openadsdk.l.ae.j(new com.bytedance.sdk.component.oq.g("native_register_download") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.v.3
                    @Override // java.lang.Runnable
                    public void run() {
                        v vVar = v.this;
                        vVar.qv = com.bytedance.sdk.openadsdk.core.qv.tl.j(vVar.xt, vVar.cw, vVar.r, false);
                        if (v.this.mi != null) {
                            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) v.this.mi.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(v.this.qv);
                        }
                        if (v.this.kt != null) {
                            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) v.this.kt.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(v.this.qv);
                        }
                        v vVar2 = v.this;
                        if (vVar2.xt instanceof Activity) {
                            vVar2.qv.j((Activity) v.this.xt);
                        }
                        v vVar3 = v.this;
                        vVar3.j(vVar3.qv, v.this.j);
                        v.this.qv.j(false);
                        v.this.qv.j(v.this.tl);
                    }
                });
                return;
            }
            return;
        }
        if (this.qv != null) {
            m mVar = this.mi;
            if (mVar != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) mVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.qv);
            }
            up upVar = this.kt;
            if (upVar != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.qv);
            }
            try {
                j(this.qv, this.j);
                this.qv.j(false);
                this.qv.j(this.tl);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> ws() {
        HashMap map = new HashMap();
        s.j(map, this.cw, this.j);
        return map;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void ae() {
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.f();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public int cw() {
        n nVar = this.cw;
        if (nVar == null) {
            return -1;
        }
        return nVar.jl();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.up g() {
        return new MediationNativeManagerDefault();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public com.bytedance.sdk.openadsdk.i.cw.xt.r m() {
        n nVar = this.cw;
        if (nVar == null || nVar.gs() == null) {
            return null;
        }
        this.cw.gs().xt(this.r);
        return new com.bytedance.sdk.openadsdk.core.dislike.cw.j(this.cw.gs());
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt
    public n oq() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void r() {
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = this.oq;
        if (jVar != null) {
            jVar.j(this.j);
        }
        this.j.i();
        com.bytedance.sdk.openadsdk.core.ae.r.j().j(this.cw);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public Map<String, Object> tl() {
        n nVar = this.cw;
        if (nVar != null) {
            return nVar.lg();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void up() {
        super.up();
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.jy();
        }
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.qv;
        if (cwVar != null) {
            cwVar.xt();
        }
        com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r rVar = this.v;
        if (rVar != null) {
            rVar.xt();
        }
        n nVar = this.cw;
        rn.xt(nVar != null ? nVar.ae() : 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public int xt() {
        n nVar = this.cw;
        if (nVar == null) {
            return -1;
        }
        return nVar.ve();
    }

    private void xt(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        if (this.oq == null) {
            com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar2 = new com.bytedance.sdk.openadsdk.core.dislike.ui.j(activity, this.cw.gs(), this.r, false);
            this.oq = jVar2;
            com.bytedance.sdk.openadsdk.core.dislike.cw.j(activity, this.cw, jVar2);
        }
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar3 = this.oq;
        if (jVar3 != null) {
            jVar3.j(this.j);
        }
        this.oq.j(jVar);
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.setDislike(this.oq);
        }
    }

    public void j(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        NativeExpressView nativeExpressView = new NativeExpressView(context, nVar, xtVar, this.r);
        this.j = nativeExpressView;
        this.x.addView(nativeExpressView);
        j(this.j, this.cw);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public View j() {
        com.bytedance.sdk.openadsdk.core.ae.r.j().j(this.cw);
        return this.x;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.xt xtVar) {
        this.m = j.j(xtVar);
        this.j.setExpressInteractionListener(this.f8153a);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.j jVar) {
        this.m = j.j(jVar);
        this.j.setExpressInteractionListener(this.f8153a);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void xt(Double d) {
        this.jy = d;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        com.bytedance.sdk.openadsdk.core.qv.xt.j jVarJ = j.C0348j.j(cwVar);
        this.ae = jVarJ;
        xt.j jVar = this.tl;
        if (jVar != null) {
            jVar.j(jVarJ);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        if (jVar == null || activity == null) {
            return;
        }
        xt(activity, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(String str) {
        com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.cw, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt
    protected void j(Dialog dialog) {
        if (dialog == null) {
            com.bytedance.sdk.component.utils.vl.cw("dialog is null, please check");
            return;
        }
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.setOuterDislike(dialog);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
        if (this.oq == null) {
            xt(activity, null);
        }
        return this.oq;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(JSONObject jSONObject) {
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.j(jSONObject);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    protected void j(NativeExpressView nativeExpressView, final n nVar) {
        this.cw = nVar;
        nativeExpressView.setBackupListener(new com.bytedance.sdk.component.adexpress.xt.cw() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.v.4
            @Override // com.bytedance.sdk.component.adexpress.xt.cw
            public boolean j(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).mi();
                    jy jyVar = new jy(viewGroup.getContext());
                    com.bytedance.sdk.openadsdk.core.video.r.j.j(Integer.valueOf(nVar.hashCode()), v.this);
                    v vVar = v.this;
                    jyVar.j(vVar.cw, (NativeExpressView) viewGroup, vVar.qv);
                    jyVar.setDislikeInner(v.this.oq);
                    jyVar.setDislikeOuter(v.this.g);
                    v vVar2 = v.this;
                    n nVar2 = vVar2.cw;
                    if (nVar2 != null) {
                        vVar2.j(nVar2.gs());
                    }
                    v.this.up = new WeakReference<>(jyVar);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar);
        EmptyView emptyViewJ = j(nativeExpressView);
        this.ch = emptyViewJ;
        if (emptyViewJ == null) {
            EmptyView emptyView = new EmptyView(this.xt, nativeExpressView, nVar != null ? nVar.at() : 1000);
            this.ch = emptyView;
            emptyView.j(this.cw, this.r);
            nativeExpressView.addView(this.ch);
        }
        this.ch.setCallback(new EmptyView.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.v.5
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(boolean z) {
                if (v.this.qv != null) {
                    if (z) {
                        v.this.qv.j();
                    } else {
                        com.bytedance.sdk.openadsdk.core.qv.xt.cw unused = v.this.qv;
                    }
                }
                v vVar = v.this;
                vVar.vl = com.bytedance.sdk.openadsdk.core.jy.cw.j(vVar.vl, z, nVar, v.this.r, 2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void xt() {
                if (v.this.qv != null) {
                    v.this.qv.xt();
                }
                v vVar = v.this;
                vVar.vl = com.bytedance.sdk.openadsdk.core.jy.cw.j(vVar.vl, nVar, v.this.r, 22);
                v.this.av.set(false);
                v.this.i.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j() {
                v.this.jy();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(View view, Map<String, Object> map) {
                v.this.jy();
                v.this.vl = System.currentTimeMillis();
                Map mapWs = v.this.ws();
                mapWs.put("is_repeat", Boolean.valueOf(v.this.w.get()));
                if (map != null && map.containsKey("show_send_type")) {
                    mapWs.put("show_send_type", map.get("show_send_type"));
                }
                mapWs.put("is_repeat", Boolean.valueOf(v.this.w.get()));
                v.this.av.set(true);
                if (!v.this.i.get()) {
                    v.this.i.set(true);
                    n nVar2 = nVar;
                    v vVar = v.this;
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar2, vVar.r, (Map<String, Object>) mapWs, vVar.jy);
                    com.bytedance.sdk.openadsdk.core.a.j.j().r();
                    n nVar3 = nVar;
                    rn.j(nVar3 != null ? nVar3.ae() : 0);
                }
                v.this.f8153a.xt(view, nVar.jl());
                NativeExpressView nativeExpressView2 = v.this.j;
                if (nativeExpressView2 != null) {
                    nativeExpressView2.w();
                    v.this.j.av();
                }
            }
        });
        Context context = this.xt;
        String str = this.r;
        m mVar = new m(context, nVar, str, uf.xt(str));
        this.mi = mVar;
        j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) mVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        this.mi.j(nativeExpressView);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.mi.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this);
        this.j.setClickListener(this.mi);
        Context context2 = this.xt;
        String str2 = this.r;
        up upVar = new up(context2, nVar, str2, uf.xt(str2));
        this.kt = upVar;
        j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        this.kt.j(nativeExpressView);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.kt.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this);
        this.j.setClickCreativeListener(this.kt);
        if (this.s) {
            return;
        }
        this.ch.setNeedCheckingShow(true);
    }

    public void j(final com.bytedance.sdk.openadsdk.core.xt.j.cw.cw cwVar) {
        cwVar.j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.v.6
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.j
            public boolean j() {
                cwVar.j(v.this.ch);
                cwVar.j(v.this.ws());
                cwVar.j(v.this.r);
                cwVar.j(v.this.jy);
                return v.this.av.get();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar, NativeExpressView nativeExpressView) {
        if (cwVar == null || nativeExpressView == null) {
            return;
        }
        n nVar = this.cw;
        xt.j jVar = new xt.j(this.ae, nVar != null ? nVar.fs() : "");
        this.tl = jVar;
        cwVar.j(jVar);
    }

    private EmptyView j(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d) {
        if (this.ws) {
            return;
        }
        l.j(this.cw, d);
        this.ws = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d, String str, String str2) {
        if (this.az) {
            return;
        }
        l.j(this.cw, d, str, str2);
        this.az = true;
    }
}
