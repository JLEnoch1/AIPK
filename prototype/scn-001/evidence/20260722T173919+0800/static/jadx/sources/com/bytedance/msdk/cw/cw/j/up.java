package com.bytedance.msdk.cw.cw.j;

import android.text.TextUtils;
import androidx.media2.session.SessionCommand;
import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.msdk.tl.p;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up implements j {
    private int j(int i) {
        switch (i) {
            case 1:
                return 840032;
            case 2:
                return 840033;
            case 3:
                return 840034;
            case 4:
            case 6:
            default:
                return 840029;
            case 5:
                return 840035;
            case 7:
                return 840036;
            case 8:
                return 840037;
            case 9:
                return 840030;
            case 10:
                return 840039;
        }
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        com.bytedance.msdk.api.j.xt xtVarMi = xtVarJ.mi();
        com.bytedance.msdk.api.xt.j jVar = !com.bytedance.msdk.core.xt.xt().j(xtVarJ.mi().v(), xtVarJ.mi().f()) ? new com.bytedance.msdk.api.xt.j(840031, com.bytedance.msdk.api.j.j(840031)) : null;
        if (jVar == null && !com.bytedance.msdk.core.xt.xt().j(xtVarJ.mi().f())) {
            jVar = new com.bytedance.msdk.api.xt.j(j(xtVarJ.mi().f()), com.bytedance.msdk.api.j.j(j(xtVarJ.mi().f())));
        }
        if (jVar == null && !com.bytedance.msdk.m.cw.xt()) {
            jVar = new com.bytedance.msdk.api.xt.j(1, com.bytedance.msdk.api.j.j(1));
        }
        if (jVar == null && xtVarJ.m()) {
            jVar = new com.bytedance.msdk.api.xt.j(41044, com.bytedance.msdk.api.j.j(41044));
        }
        if (jVar == null && xtVarJ.getContext() == null) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "Context为null！！！");
            jVar = new com.bytedance.msdk.api.xt.j(41005, com.bytedance.msdk.api.j.j(41005));
        }
        if (jVar == null && TextUtils.isEmpty(xtVarJ.mi().v())) {
            jVar = new com.bytedance.msdk.api.xt.j(840026, "广告位id不能为空");
        }
        if (jVar == null && (xtVarJ.vl() == null || p.j(xtVarJ.vl().ol()))) {
            if (com.bytedance.msdk.ae.j.cw.j().cw()) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVarMi.v()) + "settings config.......没有settings config配置信息,AdUnitId = " + xtVarMi.v());
                jVar = new com.bytedance.msdk.api.xt.j(840040, com.bytedance.msdk.api.j.j(840040));
                com.bytedance.msdk.up.m.xt(xtVarMi, 1);
            } else if (xtVarJ.vl() == null || !p.j(xtVarJ.vl().ol())) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVarMi.v()) + "settings config.......注意，AdUnitId = " + xtVarMi.v() + " 的配置信息为 null ！！");
                jVar = new com.bytedance.msdk.api.xt.j(44406, "检查广告位ID的状态是否正常、初始化 useMediation 参数是否为 true、新建广告位ID生效期为20min左右");
                com.bytedance.msdk.up.m.xt(xtVarMi, 2);
            } else {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVarMi.v()) + "settings config.......注意，AdUnitId = " + xtVarMi.v() + "  没有对应的waterfall配置信息");
                com.bytedance.msdk.up.m.xt(xtVarMi, 3);
            }
            com.bytedance.msdk.core.ws.xt.j(com.bytedance.msdk.core.xt.xt()).xt(1);
        }
        if (jVar == null) {
            String strNd = xtVarMi.nd();
            if (!TextUtils.isEmpty(strNd) && !xtVarMi.rh() && !com.bytedance.msdk.cw.tl.r.j(xtVarMi.v(), strNd)) {
                jVar = new com.bytedance.msdk.api.xt.j(840044, "本次请求未包含聚合广告位头层设价最高的代码位，导致聚合请求失败；请调整请求，确保包含聚合广告位头层设价最高的代码位。");
            }
        }
        com.bytedance.msdk.api.xt.j jVar2 = jVar;
        if (jVar2 == null) {
            interfaceC0242j.j(interfaceC0242j.j());
        } else {
            com.bytedance.msdk.up.m.j(xtVarMi, xtVarJ.vl() != null ? xtVarJ.vl().hh() : null, !xtVarJ.v(), xtVarJ.wq().j, jVar2.j, (Map<String, Object>) null);
            xtVarJ.j(jVar2);
        }
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        if (xtVarJ.m()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "调用过销毁方法_destroy()！！！");
            xtVarJ.j(new com.bytedance.msdk.api.j(41044, com.bytedance.msdk.api.j.j(41044)));
        } else if (xtVarJ.jy().up()) {
            xtVarJ.j(new com.bytedance.msdk.api.j(SessionCommand.COMMAND_CODE_PLAYER_SET_SHUFFLE_MODE, "延长瀑布流总超时时长或者缩短层超时并添加兜底代码位"));
        } else {
            interfaceC0242j.j((String) null);
        }
    }
}
