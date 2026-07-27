package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.adsdk.ugeno.cw.f;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.openadsdk.core.nativeexpress.kt;
import com.bytedance.sdk.openadsdk.core.tj.a;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.express.xt;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up extends xt {
    private boolean ae;
    private final com.bytedance.sdk.openadsdk.core.f.xt g;
    private View m;
    private final ae oq;
    private int tl;
    private com.bytedance.sdk.openadsdk.core.ugeno.express.r up;

    public up(n nVar, boolean z, j jVar, cw cwVar) {
        super(nVar, jVar, cwVar);
        this.ae = false;
        this.tl = 2;
        this.oq = new ae() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.up.1
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void cw() {
                up.this.ae = false;
                if (up.this.m != null) {
                    up.this.m.setVisibility(8);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void j() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void j(boolean z2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void r() {
                if (a.j() && up.this.g != null) {
                    up.this.g.j(up.this.j);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void xt() {
                up.this.ae = true;
                up.this.up();
            }
        };
        this.g = new com.bytedance.sdk.openadsdk.core.f.xt(nVar);
        this.r = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt
    protected int j() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        View view = this.m;
        if (view == null || !this.ae) {
            return;
        }
        view.setVisibility(0);
    }

    public boolean cw() {
        return a.j(this.j);
    }

    public void r() {
        this.m = null;
        com.bytedance.sdk.openadsdk.core.ugeno.express.r rVar = this.up;
        if (rVar != null) {
            rVar.qv();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt
    public ae xt() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt
    public boolean j(int i, int i2) {
        return a.m(this.j).j(i, i2);
    }

    public void j(final ViewGroup viewGroup, final View view, final boolean z) {
        if (viewGroup == null) {
            HashMap map = new HashMap();
            map.put("render_type", Integer.valueOf(j()));
            map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 100);
            this.cw.j(false, (Map<String, Object>) map);
            return;
        }
        String strR = a.m(this.j).r();
        String strUp = a.m(this.j).up();
        this.tl = a.m(this.j).j();
        JSONObject jSONObjectXt = com.bytedance.sdk.openadsdk.core.ugeno.oq.xt(strR, strUp);
        if (jSONObjectXt != null && jSONObjectXt.length() > 0) {
            j(jSONObjectXt, viewGroup, view, z);
        } else {
            com.bytedance.sdk.openadsdk.core.ugeno.oq.j(strR, strUp, new com.bytedance.sdk.openadsdk.core.ugeno.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.up.2
                @Override // com.bytedance.sdk.openadsdk.core.ugeno.cw
                public void j(String str) {
                    try {
                        up.this.j(new JSONObject(str), viewGroup, view, z);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final JSONObject jSONObject, final ViewGroup viewGroup, final View view, final boolean z) {
        viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.up.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectJ;
                up upVar = up.this;
                if (upVar.j == null) {
                    return;
                }
                if (upVar.tl == 3) {
                    JSONObject jSONObjectJ2 = com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(view);
                    up upVar2 = up.this;
                    jSONObjectJ = com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(upVar2.j, jSONObjectJ2, jSONObject, upVar2.r);
                } else {
                    jSONObjectJ = jSONObject;
                }
                xt.j jVar = new xt.j();
                up upVar3 = up.this;
                jVar.up(com.bytedance.sdk.openadsdk.core.ugeno.oq.j(upVar3.j, viewGroup, upVar3.r));
                jVar.j(jSONObjectJ);
                jVar.j((f) new kt());
                int height = viewGroup.getHeight();
                int width = viewGroup.getWidth();
                jVar.xt(height);
                jVar.j(width);
                jVar.j(com.bytedance.sdk.openadsdk.core.oq.i().up());
                jVar.oq(up.this.j.ae());
                com.bytedance.sdk.openadsdk.core.ugeno.express.xt xtVarJ = jVar.j();
                if (up.this.tl == 3) {
                    up.this.up = new com.bytedance.sdk.openadsdk.core.ugeno.express.m(v.getContext(), up.this.j, xtVarJ, viewGroup);
                } else {
                    up.this.up = new com.bytedance.sdk.openadsdk.core.ugeno.express.r(v.getContext(), up.this.j, xtVarJ, viewGroup);
                }
                up.this.up.j(new com.bytedance.sdk.component.adexpress.xt.tl() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.up.3.1
                    @Override // com.bytedance.sdk.component.adexpress.xt.tl
                    public void j(View view2, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
                        up.this.xt.j(view2, i, cwVar);
                    }

                    @Override // com.bytedance.sdk.component.adexpress.xt.tl
                    public void j(View view2, int i, com.bytedance.sdk.component.adexpress.cw cwVar, int i2) {
                        up.this.xt.j(view2, i, cwVar);
                    }
                });
                up.this.up.j(new tl() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.up.3.2
                    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.tl
                    public void j() {
                        if (up.this.m != null) {
                            up.this.m.setVisibility(8);
                            try {
                                if (up.this.m.getParent() != null) {
                                    ((ViewGroup) up.this.m.getParent()).removeView(up.this.m);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
                up upVar4 = up.this;
                upVar4.cw.j(upVar4.j());
                up.this.up.j(new com.bytedance.sdk.component.adexpress.xt.ae() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.up.3.3
                    @Override // com.bytedance.sdk.component.adexpress.xt.ae
                    public void j(View view2, ws wsVar) {
                        boolean z2;
                        if (view2 == null) {
                            return;
                        }
                        up.this.m = view2;
                        up.this.m.setVisibility(8);
                        boolean z3 = false;
                        if (!(up.this.m instanceof ViewGroup) || ((ViewGroup) up.this.m).getChildCount() <= 0) {
                            z2 = false;
                        } else {
                            View childAt = ((ViewGroup) up.this.m).getChildAt(0);
                            if (childAt != null && childAt.getVisibility() == 8) {
                                z3 = true;
                            }
                            z2 = z3;
                        }
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        up upVar5 = up.this;
                        ViewGroup viewGroup2 = viewGroup;
                        View view3 = view;
                        View view4 = upVar5.m;
                        AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                        upVar5.j(viewGroup2, view3, view4, z, z2, up.this.up.r(), up.this.g);
                        up.this.up();
                    }

                    @Override // com.bytedance.sdk.component.adexpress.xt.ae
                    public void j(int i, String str) {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        up.this.xt.j(viewGroup);
                        HashMap map = new HashMap();
                        map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(i));
                        map.put("error_msg", str);
                        map.put("render_type", Integer.valueOf(up.this.j()));
                        up.this.cw.j(false, (Map<String, Object>) map);
                    }
                });
            }
        });
    }

    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar) {
        this.g.j(xtVar);
    }
}
