package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {GlobalSetting.UNIFIED_BANNER_AD})
public class da extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatUnreadInfo> f16440c;
    private List<Long> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16440c = new ArrayList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f16440c.add(com.netease.nimlib.qchat.model.ae.a(cVarA));
        }
        this.d = new ArrayList();
        String strE = fVar.e();
        JSONArray jSONArray = new JSONArray(strE);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            this.d.add(Long.valueOf(jSONArray.optLong(i2)));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatSubscribeAllChannelResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "unreadInfoList", arrayList);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedList" + strE);
        com.netease.nimlib.log.b.J("************ QChatSubscribeAllChannelResponse end ****************");
        return null;
    }

    public List<Long> b() {
        return this.d;
    }

    public List<QChatUnreadInfo> a() {
        return this.f16440c;
    }
}
