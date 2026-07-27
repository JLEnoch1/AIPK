package com.netease.nimlib.superteam.b;

import com.qq.e.comm.managers.setting.GlobalSetting;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {21, 32}, b = {GlobalSetting.UNIFIED_BANNER_AD})
public class n extends com.netease.nimlib.biz.e.a {
    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ LeaveSuperTeamResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.J("************ LeaveSuperTeamResponse end ****************");
        return null;
    }
}
