package com.bytedance.sdk.openadsdk.core.jy;

import android.text.TextUtils;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.openadsdk.core.ed;
import com.bytedance.sdk.openadsdk.core.jy.ae;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private static volatile m j;

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(n nVar, String str) {
        if (nVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        xtVarJ.j("save_jump_success_time", System.currentTimeMillis());
        JSONObject jSONObjectTv = nVar.tv();
        if (jSONObjectTv == null) {
            return;
        }
        xtVarJ.j("save_dpl_success_materialmeta", jSONObjectTv.toString());
        xtVarJ.j("save_jump_success_ad_tag", str);
    }

    public static m j() {
        if (j == null) {
            synchronized (m.class) {
                if (j == null) {
                    j = new m();
                }
            }
        }
        return j;
    }

    public void j(final n nVar, final String str, final boolean z) {
        if (nVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        new ae().j(new ae.j() { // from class: com.bytedance.sdk.openadsdk.core.jy.m.1
            private boolean m = false;

            private void xt(String str2) {
                n nVar2 = nVar;
                if (nVar2 == null || this.m) {
                    return;
                }
                boolean zSh = nVar2.sh();
                i iVarM125if = nVar.m125if();
                if (iVarM125if == null || iVarM125if.j()) {
                    return;
                }
                int iCw = iVarM125if.cw();
                if (zSh) {
                    return;
                }
                if (iCw == 1 || iCw == 2) {
                    ed.j(nVar, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
            public void j() {
                j(false, "resume");
                if (!z) {
                    xt(str);
                }
                com.bytedance.sdk.openadsdk.core.xt.j().j("dpl_reject_by_dialog", true);
                cw.j(nVar, str, "dpl_popup", System.currentTimeMillis() - jCurrentTimeMillis);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
            public void j(String str2) {
                j(false, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
            public void j(boolean z2) {
                this.m = z2;
                j(z2, "stop");
                if (!this.m && !z) {
                    xt(str);
                }
                com.bytedance.sdk.openadsdk.core.xt.j().j("dpl_reject_by_dialog", false);
            }

            private void j(final boolean z2, final String str2) {
                com.bytedance.sdk.component.oq.ae.j(new g("EventData") { // from class: com.bytedance.sdk.openadsdk.core.jy.m.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (z) {
                            cw.cw(nVar, str, z2 ? "lp_dpl_success" : "lp_dpl_failed");
                            return;
                        }
                        String str3 = z2 ? "dpl_success" : "dpl_failed";
                        HashMap map = new HashMap();
                        boolean zJ = oq.i().j();
                        map.put("has_focus", Boolean.valueOf(oq.i().j(true)));
                        map.put("is_background", Boolean.valueOf(zJ));
                        map.put("life", str2);
                        map.put("total_duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        cw.tl(nVar, str, str3, map);
                        AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                        n nVar2 = nVar;
                        if (nVar2 != null) {
                            m.xt(nVar2, str);
                        }
                    }
                }, 5);
            }
        });
    }
}
