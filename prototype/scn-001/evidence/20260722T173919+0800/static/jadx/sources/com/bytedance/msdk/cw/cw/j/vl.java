package com.bytedance.msdk.cw.cw.j;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class vl implements j {
    private final long j = 500;

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        interfaceC0242j.j((String) null);
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        if (xtVarJ.vl() == null && xtVarJ.mi().f() == 3 && !com.bytedance.msdk.core.xt.xt().l() && xtVarJ.h() != null) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "执行开启开屏兜底...............");
            j(interfaceC0242j, xtVarJ, xtVarJ.mi(), xtVarJ.h());
        } else {
            interfaceC0242j.j(xtVarJ);
        }
    }

    protected void j(final j.InterfaceC0242j interfaceC0242j, final com.bytedance.msdk.cw.m.j.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2, com.bytedance.msdk.api.r.qv qvVar) {
        if (qvVar != null && xtVar2 != null) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar2.v()) + "settings config.......AdUnitId = " + xtVar2.v() + "  开屏广告走了开发者自定义兜底方案   adnName:" + com.bytedance.msdk.xt.j.j(qvVar.j()));
        }
        com.bytedance.msdk.up.m.xt(xtVar2, -4);
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "开屏广告走了开发者自定义开屏兜底，数据为: getAdNetworkFlatFromId = " + qvVar.j() + " getAppId = " + qvVar.cw() + " getAppKey = " + qvVar.r() + " getAdNetworkSlotId = " + qvVar.xt());
        if (!TextUtils.isEmpty(qvVar.xt()) && (!TextUtils.isEmpty(qvVar.cw()) || !TextUtils.isEmpty(qvVar.r()))) {
            int iJ = qvVar.j();
            final String strJ = com.bytedance.msdk.xt.j.j(iJ);
            final String strXt = qvVar.xt();
            if (TextUtils.isEmpty(strJ)) {
                j(xtVar, 840027);
                xtVar.j(new com.bytedance.msdk.api.j(840027, com.bytedance.msdk.api.j.j(840027)));
                return;
            }
            if (iJ == 3) {
                new com.bytedance.msdk.m.j.up(qvVar).j(qvVar);
                Looper looperXt = com.bytedance.msdk.j.up.m.xt();
                if (looperXt != null) {
                    new Handler(looperXt).postDelayed(new Runnable() { // from class: com.bytedance.msdk.cw.cw.j.vl.1
                        @Override // java.lang.Runnable
                        public void run() {
                            vl.this.j(interfaceC0242j, xtVar, strJ, strXt);
                        }
                    }, 500L);
                    return;
                }
                return;
            }
            if (iJ == 1) {
                com.bytedance.msdk.m.j.oq.xt(qvVar).j(qvVar, new com.bytedance.msdk.j.j.cw() { // from class: com.bytedance.msdk.cw.cw.j.vl.2
                    @Override // com.bytedance.msdk.j.j.cw
                    public void j() {
                        vl.this.j(interfaceC0242j, xtVar, strJ, strXt);
                    }

                    @Override // com.bytedance.msdk.j.j.cw
                    public void j(@NonNull com.bytedance.msdk.api.j jVar) {
                        vl.this.j(xtVar, 840027);
                        xtVar.j(new com.bytedance.msdk.api.j(840027, com.bytedance.msdk.api.j.j(840027)));
                    }
                });
                return;
            }
            if (iJ == 7) {
                new com.bytedance.msdk.m.j.ae(qvVar).j(qvVar);
                j(interfaceC0242j, xtVar, strJ, strXt);
                return;
            }
            if (iJ == 6) {
                new com.bytedance.msdk.m.j.xt(qvVar).j(qvVar);
                j(interfaceC0242j, xtVar, strJ, strXt);
                return;
            }
            if (iJ == 4) {
                new com.bytedance.msdk.m.j.tl(qvVar).j(qvVar);
                j(interfaceC0242j, xtVar, strJ, strXt);
                return;
            } else if (iJ == 8) {
                new com.bytedance.msdk.m.j.vl(qvVar).j(qvVar);
                j(interfaceC0242j, xtVar, strJ, strXt);
                return;
            } else if (iJ == 9) {
                new com.bytedance.msdk.m.j.m(qvVar).j(qvVar, new com.bytedance.msdk.j.j.cw() { // from class: com.bytedance.msdk.cw.cw.j.vl.3
                    @Override // com.bytedance.msdk.j.j.cw
                    public void j() {
                        vl.this.j(interfaceC0242j, xtVar, strJ, strXt);
                    }

                    @Override // com.bytedance.msdk.j.j.cw
                    public void j(@NonNull com.bytedance.msdk.api.j jVar) {
                        vl.this.j(xtVar, 840027);
                        xtVar.j(new com.bytedance.msdk.api.j(840027, com.bytedance.msdk.api.j.j(840027)));
                    }
                });
                return;
            } else {
                j(xtVar, 840027);
                xtVar.j(new com.bytedance.msdk.api.j(840027, com.bytedance.msdk.api.j.j(840027)));
                return;
            }
        }
        j(xtVar, 840027);
        xtVar.j(new com.bytedance.msdk.api.j(840027, com.bytedance.msdk.api.j.j(840027)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.msdk.cw.m.j.xt xtVar, int i) {
        com.bytedance.msdk.up.m.j(xtVar.mi(), (String) null, !xtVar.v(), xtVar.wq().j, i, (Map<String, Object>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(j.InterfaceC0242j interfaceC0242j, com.bytedance.msdk.cw.m.j.xt xtVar, String str, String str2) {
        xtVar.j(j(xtVar.mi().v(), str, str2));
        interfaceC0242j.j(xtVar);
    }

    private com.bytedance.msdk.core.oq.xt j(String str, String str2, String str3) {
        com.bytedance.msdk.core.oq.oq oqVarJ = com.bytedance.msdk.core.ae.cw.j(str3, str2, -4, -4);
        if (oqVarJ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(oqVarJ);
        com.bytedance.msdk.core.oq.xt xtVar = new com.bytedance.msdk.core.oq.xt();
        xtVar.r(str);
        xtVar.ws(3);
        xtVar.r(400L);
        xtVar.up(2000L);
        xtVar.m(PushUIConfig.dismissTime);
        xtVar.ae(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        xtVar.j(arrayList);
        return xtVar;
    }
}
