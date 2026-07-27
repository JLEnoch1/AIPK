package com.netease.nimlib.qchat.d.c;

import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {GlobalSetting.NATIVE_UNIFIED_AD})
public class cy extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Long> f16437c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatServerMarkReadNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatServerMarkReadNotify end ****************");
        }
        this.f16437c = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(cVarA.c(1));
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f16437c.add(Long.valueOf(jSONArray.optLong(i)));
            }
        } catch (Exception e) {
            com.netease.nimlib.log.b.c("QChatServerMarkReadNotify get successServerIds error " + e, e);
        }
        this.d = cVarA.e(3);
        return null;
    }

    public long b() {
        return this.d;
    }

    public List<Long> a() {
        return this.f16437c;
    }
}
