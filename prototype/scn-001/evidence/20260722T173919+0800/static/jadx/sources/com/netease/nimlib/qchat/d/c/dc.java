package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {AgooConstants.ACK_PACK_ERROR})
public class dc extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatUnreadInfo> f16442c;
    private List<QChatChannelIdInfo> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16442c = new ArrayList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f16442c.add(com.netease.nimlib.qchat.model.ae.a(cVarA));
        }
        this.d = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (fVar.a() > 0) {
            try {
                int iG2 = fVar.g();
                this.d = new ArrayList(iG2);
                for (int i2 = 0; i2 < iG2; i2++) {
                    com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
                    arrayList2.add(cVarA2);
                    this.d.add(new QChatChannelIdInfo(cVarA2.e(1), cVarA2.e(2)));
                }
            } catch (Exception e) {
                com.netease.nimlib.log.b.I("24-15 parse failedList failed,e = " + e);
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatSubscribeResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "unreadInfoList", arrayList);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedList", arrayList2);
        com.netease.nimlib.log.b.J("************ QChatSubscribeResponse end ****************");
        return null;
    }

    public List<QChatChannelIdInfo> b() {
        return this.d;
    }

    public List<QChatUnreadInfo> a() {
        return this.f16442c;
    }
}
