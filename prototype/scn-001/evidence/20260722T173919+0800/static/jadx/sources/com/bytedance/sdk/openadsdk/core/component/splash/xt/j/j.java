package com.bytedance.sdk.openadsdk.core.component.splash.xt.j;

import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.up;
import com.bytedance.sdk.openadsdk.core.component.splash.j.j;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt cw;
    private com.bytedance.sdk.openadsdk.core.component.splash.j.j j;
    private boolean up;
    private String xt;
    private ae r = new ae();
    private com.bytedance.sdk.openadsdk.core.up.xt.j m = new com.bytedance.sdk.openadsdk.core.up.xt.j(4);

    public j(com.bytedance.sdk.openadsdk.core.component.splash.j.j jVar) {
        this.j = jVar;
        jVar.xt();
        this.up = v.xt().ff();
    }

    public void j(up upVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt<m, ae> xtVar) {
        if (upVar == null || xtVar == null) {
            return;
        }
        this.r.xt(true);
        this.cw = upVar.r();
        this.xt = upVar.m();
        if (com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.up.j(this.cw, upVar.up())) {
            this.r.xt(1);
            this.r.j("no cache");
            xtVar.j(this.r);
            return;
        }
        j(this.xt, xtVar);
    }

    private void j(String str, final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt<m, ae> xtVar) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.j.j(this.r, str, new j.InterfaceC0327j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.xt.j.j.1
            @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j.InterfaceC0327j
            public void j(final m mVar) {
                com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "缓存读取总耗时： " + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (xtVar == null) {
                    return;
                }
                if (mVar == null || mVar.xt() == null) {
                    if (mVar == null) {
                        j.this.r.xt(1);
                        j.this.r.j("no ad model cache");
                        xtVar.j(j.this.r);
                        return;
                    } else if (mVar.xt() == null) {
                        j.this.r.xt(1);
                        j.this.r.j("no splash material");
                        xtVar.j(j.this.r);
                        return;
                    }
                }
                n nVarXt = mVar.xt();
                j.this.m.j(jCurrentTimeMillis);
                j.this.m.xt(System.currentTimeMillis());
                j.this.m.j(nVarXt, new com.bytedance.sdk.openadsdk.core.up.xt.m() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.xt.j.j.1.1
                    @Override // com.bytedance.sdk.openadsdk.core.up.xt.m
                    public void j(boolean z, long j) {
                        if (z) {
                            xtVar.xt(mVar);
                            return;
                        }
                        j.this.r.xt(22);
                        j.this.r.j("check server cache unavailable");
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        xtVar.j(j.this.r);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.up.xt.m
                    public void xt() {
                        xtVar.xt(mVar);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.up.xt.m
                    public void j() {
                        if (j.this.up) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            j.this.j(mVar, (com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt<m, ae>) xtVar);
                        } else {
                            xtVar.xt(mVar);
                        }
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j.InterfaceC0327j
            public void j() {
                com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "缓存读取失败");
                com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt xtVar2 = xtVar;
                if (xtVar2 == null) {
                    return;
                }
                xtVar2.j(j.this.r);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final m mVar, final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt<m, ae> xtVar) {
        if (xtVar == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        n nVarXt = mVar.xt();
        v.j().j(nVarXt.fs(), nVarXt.os(), new s.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.xt.j.j.2
            @Override // com.bytedance.sdk.openadsdk.core.s.j
            public void j(boolean z, long j, long j2) {
                ws.j(j.this.cw, z, j, j2, System.currentTimeMillis() - jCurrentTimeMillis, 4);
                if (z) {
                    xtVar.xt(mVar);
                    return;
                }
                j.this.r.xt(22);
                j.this.r.j("check server cache unavailable");
                j.this.r.j(j);
                xtVar.j(j.this.r);
            }
        });
    }
}
