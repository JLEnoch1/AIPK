package com.netease.nimlib.chatroom.d;

import com.umeng.analytics.pro.ei;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {AgooConstants.REPORT_MESSAGE_NULL})
public class u extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14974c;
    private String d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14974c = fVar.e();
        this.d = fVar.e();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ PollQueueResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "key = " + this.f14974c);
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "value = " + this.d);
        com.netease.nimlib.log.b.J("************ PollQueueResponse end ****************");
        return null;
    }

    public String b() {
        return this.d;
    }

    public String a() {
        return this.f14974c;
    }
}
