package com.bytedance.sdk.openadsdk.core.up.up;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.core.up.xt;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.l.ae;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.f;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class r extends xt {
    private final long up;

    private interface j {
        void j(boolean z);
    }

    public r(int i) {
        super(i);
        this.up = System.currentTimeMillis();
    }

    private void cw(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, up upVar, nd ndVar) {
        j(xtVar, upVar, ndVar, (com.bytedance.sdk.openadsdk.core.up.up.j.xt) null);
    }

    private void m(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, up upVar, nd ndVar) {
        double d;
        tl.xt xtVarQv = this.j.qv();
        xt.j jVarJ = com.bytedance.sdk.openadsdk.core.up.xt.j(xtVar.r(), xtVarQv);
        if (xtVarQv.xt() > 0) {
            try {
                d = Double.parseDouble(com.bytedance.sdk.openadsdk.core.ch.j.j().j("DeviceRate", "bytebench_value"));
            } catch (Exception unused) {
                d = 0.0d;
            }
            if (d > 0.0d && d < xtVarQv.xt()) {
                StringBuilder sb = new StringBuilder();
                sb.append(d);
                j(xtVar, upVar, ndVar, true, 0L, "device_score", sb.toString());
                return;
            }
        }
        if (xtVarQv.cw() > 0) {
            int iCw = ws.cw(v.getContext());
            boolean z = true;
            if (iCw == 2 ? (xtVarQv.cw() & 1) == 0 : iCw == 3 ? (2 & xtVarQv.cw()) == 0 : iCw == 4 ? (xtVarQv.cw() & 16) == 0 : iCw == 5 ? (4 & xtVarQv.cw()) == 0 : iCw != 6 || (xtVarQv.cw() & 8) == 0) {
                z = false;
            }
            if (z) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iCw);
                j(xtVar, upVar, ndVar, true, 0L, HiAnalyticsConstant.BI_KEY_NET_TYPE, sb2.toString());
                return;
            }
        }
        if (xtVarQv.r() > 0) {
            jVarJ.j(xtVarQv);
            int iJ = jVarJ.j(xtVarQv.r(), xtVarQv);
            if (iJ > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - ((((long) iJ) * 60) * 1000);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(iJ);
                j(xtVar, upVar, ndVar, true, jCurrentTimeMillis, "good_cache", sb3.toString());
                return;
            }
            if (iJ == 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(iJ);
                j(xtVar, upVar, ndVar, true, 0L, "behavior_score", sb4.toString());
                return;
            }
        }
        j(xtVar, upVar, ndVar, false, 0L, "", "");
    }

    private void r(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final up upVar, nd ndVar) {
        j(xtVar, upVar, (com.bytedance.sdk.openadsdk.core.up.up.j.xt) null, 0L, new j() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.10
            @Override // com.bytedance.sdk.openadsdk.core.up.up.r.j
            public void j(boolean z) {
                if (z) {
                    return;
                }
                upVar.j(-3, "no cache");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, up upVar, nd ndVar) {
        final tl.xt xtVarQv = this.j.qv();
        final xt.j jVarJ = com.bytedance.sdk.openadsdk.core.up.xt.j(xtVar.r(), xtVarQv);
        final com.bytedance.sdk.openadsdk.core.up.up.j.r rVar = new com.bytedance.sdk.openadsdk.core.up.up.j.r(this.j);
        rVar.j();
        j(xtVar, upVar, ndVar, rVar);
        final int iJ = jVarJ.j(xtVarQv.up(), xtVarQv);
        if (iJ < 0) {
            rVar.j(false);
        } else {
            j(xtVar, upVar, rVar, iJ > 0 ? System.currentTimeMillis() - ((((long) iJ) * 60) * 1000) : 0L, new j() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.11
                @Override // com.bytedance.sdk.openadsdk.core.up.up.r.j
                public void j(boolean z) {
                    rVar.j(z);
                    if (z) {
                        xt.j jVar = jVarJ;
                        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar2 = xtVar;
                        tl.xt xtVar3 = xtVarQv;
                        StringBuilder sb = new StringBuilder();
                        sb.append(iJ);
                        jVar.j(xtVar2, xtVar3, "backup_cache", sb.toString());
                    }
                }
            });
        }
    }

    public void xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, up upVar) {
        if (i == -1) {
            i = xt();
        }
        tl.j jVar = this.j;
        if (jVar != null) {
            jVar.j();
        }
        if (i == 1) {
            j(xtVar, upVar, ndVar, 0L);
            return;
        }
        if (i == 2) {
            j(xtVar, upVar, ndVar);
            return;
        }
        if (i == 3) {
            xt(xtVar, upVar, ndVar);
            return;
        }
        if (i == 4) {
            r(xtVar, upVar, ndVar);
        } else if (i != 5) {
            cw(xtVar, upVar, ndVar);
        } else {
            m(xtVar, upVar, ndVar);
        }
    }

    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final nd ndVar, final int i, final up upVar) {
        ae.r(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.1
            @Override // java.lang.Runnable
            public void run() {
                r.this.xt(xtVar, ndVar, i, new m(upVar));
            }
        });
    }

    private void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final up upVar, final nd ndVar, long j2) {
        final com.bytedance.sdk.openadsdk.core.up.up.j.j jVar = new com.bytedance.sdk.openadsdk.core.up.up.j.j(this.j) { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.6
            @Override // com.bytedance.sdk.openadsdk.core.up.up.j.j
            public void j() {
                r.this.j(xtVar, upVar, ndVar, this);
            }
        };
        j(xtVar, upVar, jVar, j2, new j() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.7
            @Override // com.bytedance.sdk.openadsdk.core.up.up.r.j
            public void j(boolean z) {
                if (z) {
                    return;
                }
                jVar.j(false);
            }
        });
    }

    private void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, up upVar, nd ndVar) {
        final com.bytedance.sdk.openadsdk.core.up.up.j.r rVar = new com.bytedance.sdk.openadsdk.core.up.up.j.r(this.j);
        rVar.j();
        j(xtVar, upVar, ndVar, rVar);
        j(xtVar, upVar, rVar, 0L, new j() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.8
            @Override // com.bytedance.sdk.openadsdk.core.up.up.r.j
            public void j(boolean z) {
                rVar.j(true);
            }
        });
    }

    private void xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, up upVar, nd ndVar) {
        final com.bytedance.sdk.openadsdk.core.up.up.j.cw cwVar = new com.bytedance.sdk.openadsdk.core.up.up.j.cw(this.j);
        j(xtVar, upVar, ndVar, cwVar);
        j(xtVar, upVar, cwVar, 0L, new j() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.9
            @Override // com.bytedance.sdk.openadsdk.core.up.up.r.j
            public void j(boolean z) {
                if (z) {
                    return;
                }
                cwVar.j(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int xt() {
        tl.j jVar = this.j;
        return (jVar == null || jVar.tl() == -1) ? com.bytedance.sdk.openadsdk.core.up.up.j.j(this.xt) : this.j.tl();
    }

    private void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final up upVar, final nd ndVar, boolean z, long j2, final String str, final String str2) {
        final tl.xt xtVarQv = this.j.qv();
        final xt.j jVarJ = com.bytedance.sdk.openadsdk.core.up.xt.j(xtVar.r(), xtVarQv);
        if (z) {
            final com.bytedance.sdk.openadsdk.core.up.up.j.j jVar = new com.bytedance.sdk.openadsdk.core.up.up.j.j(this.j) { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.12
                @Override // com.bytedance.sdk.openadsdk.core.up.up.j.j
                public void j() {
                    r.this.up(xtVar, upVar, ndVar);
                }
            };
            j(xtVar, upVar, jVar, j2, new j() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.13
                @Override // com.bytedance.sdk.openadsdk.core.up.up.r.j
                public void j(boolean z2) {
                    if (z2) {
                        jVarJ.j(xtVar, xtVarQv, str, str2);
                    } else {
                        jVar.j(false);
                    }
                }
            });
        } else {
            up(xtVar, upVar, ndVar);
        }
    }

    private void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final up upVar, final com.bytedance.sdk.openadsdk.core.up.up.j.xt xtVar2, long j2, final j jVar) {
        n nVarJ;
        xtVar.r();
        if (!TextUtils.isEmpty(xtVar.tj())) {
            jVar.j(false);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strR = xtVar.r();
        com.bytedance.sdk.openadsdk.core.up.cw.j jVar2 = this.cw;
        if (jVar2 != null) {
            jVar2.xt(strR);
            nVarJ = this.cw.j(strR, j2);
        } else {
            nVarJ = null;
        }
        final n nVar = nVarJ;
        if (nVar == null) {
            jVar.j(false);
            return;
        }
        if (!j(nVar)) {
            jVar.j(false);
            return;
        }
        com.bytedance.sdk.openadsdk.core.up.j.xt xtVar3 = this.r;
        if (xtVar3 == null) {
            jVar.j(false);
            return;
        }
        if (!xtVar3.j(xtVar, nVar)) {
            jVar.j(false);
            return;
        }
        com.bytedance.sdk.openadsdk.core.up.xt.j jVar3 = new com.bytedance.sdk.openadsdk.core.up.xt.j(this.xt);
        jVar3.j(jCurrentTimeMillis);
        jVar3.xt(System.currentTimeMillis());
        jVar3.j(nVar, new com.bytedance.sdk.openadsdk.core.up.xt.m() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.2
            @Override // com.bytedance.sdk.openadsdk.core.up.xt.m
            public void j(boolean z, long j3) {
                if (z) {
                    r.this.j(nVar, xtVar, xtVar2, upVar, jVar);
                } else {
                    jVar.j(false);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.up.xt.m
            public void xt() {
                r.this.j(nVar, xtVar, xtVar2, upVar, jVar);
            }

            @Override // com.bytedance.sdk.openadsdk.core.up.xt.m
            public void j() {
                r.this.j(xtVar, nVar, upVar, xtVar2, jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final n nVar, final up upVar, final com.bytedance.sdk.openadsdk.core.up.up.j.xt xtVar2, final j jVar) {
        tl.j jVar2 = this.j;
        if (jVar2 != null && jVar2.oq() == 1) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            List<com.bytedance.sdk.openadsdk.core.up.xt.r> listJ = com.bytedance.sdk.openadsdk.core.up.xt.r.j(nVar);
            if (listJ != null && !listJ.isEmpty()) {
                listJ.size();
                v.j().j(listJ, new com.bytedance.sdk.openadsdk.core.up.xt.xt<com.bytedance.sdk.openadsdk.core.up.xt.cw>() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.3
                    @Override // com.bytedance.sdk.openadsdk.core.up.xt.xt
                    public void j(com.bytedance.sdk.openadsdk.core.up.xt.cw cwVar, long j2, long j3) {
                        n nVarJ = com.bytedance.sdk.openadsdk.core.up.xt.r.j(cwVar, nVar);
                        com.bytedance.sdk.openadsdk.core.kt.ws.j(xtVar, nVarJ != null, j2, j3, System.currentTimeMillis() - jCurrentTimeMillis, r.this.xt);
                        if (nVarJ == null) {
                            jVar.j(false);
                        } else {
                            r.this.j(nVarJ, xtVar, xtVar2, upVar, jVar);
                        }
                    }
                });
                return;
            } else {
                jVar.j(false);
                return;
            }
        }
        j(nVar, xtVar, xtVar2, upVar, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final up upVar, final nd ndVar, final com.bytedance.sdk.openadsdk.core.up.up.j.xt xtVar2) {
        xtVar.r();
        v.j().j(xtVar, ndVar, this.xt, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.4
            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar3) {
                com.bytedance.sdk.openadsdk.core.up.j.xt xtVar4 = r.this.r;
                if (xtVar4 != null) {
                    xtVar4.j(xtVar, i, str, xtVar3);
                }
                com.bytedance.sdk.openadsdk.core.up.up.j.xt xtVar5 = xtVar2;
                if (xtVar5 != null) {
                    xtVar5.j(upVar, i, str);
                    return;
                }
                up upVar2 = upVar;
                if (upVar2 != null) {
                    upVar2.j(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar3) {
                com.bytedance.sdk.openadsdk.core.up.j.xt xtVar4 = r.this.r;
                cw cwVarJ = xtVar4 == null ? null : xtVar4.j(jVar, xtVar3, ndVar, xtVar, upVar);
                if (cwVarJ != null) {
                    com.bytedance.sdk.openadsdk.core.up.up.j.xt xtVar5 = xtVar2;
                    if (xtVar5 == null) {
                        cwVarJ.j();
                    } else {
                        xtVar5.j(cwVarJ);
                    }
                }
                com.bytedance.sdk.openadsdk.core.up.up.j.xt xtVar6 = xtVar2;
                if (xtVar6 != null) {
                    xtVar6.cw();
                }
            }
        });
    }

    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final nd ndVar) {
        if (xtVar == null) {
            return;
        }
        xtVar.r();
        if (com.bytedance.sdk.openadsdk.core.live.up.r.j(xtVar.f())) {
            ae.r(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.up.up.r.5
                @Override // java.lang.Runnable
                public void run() {
                    if (!TextUtils.isEmpty(xtVar.tj())) {
                        com.bytedance.sdk.openadsdk.core.up.j.xt xtVar2 = r.this.r;
                        if (xtVar2 != null) {
                            xtVar2.j(xtVar);
                            return;
                        }
                        return;
                    }
                    if (r.this.xt() != 0 && r.this.cw.j(xtVar.r())) {
                        xtVar.r();
                        r.this.j(xtVar, (up) null, ndVar, (com.bytedance.sdk.openadsdk.core.up.up.j.xt) null);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, com.bytedance.sdk.openadsdk.core.up.up.j.xt xtVar2, up upVar, j jVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_playAgain", false);
        bundle.putBoolean("is_cache", true);
        bundle.putLong(f.p, this.up);
        cw cwVarJ = this.r.j(nVar, xtVar, upVar, bundle);
        if (xtVar2 != null) {
            xtVar2.xt(cwVarJ);
            xtVar2.j(true);
            xtVar.r();
        } else {
            cwVarJ.j();
            xtVar.r();
        }
        jVar.j(true);
    }
}
