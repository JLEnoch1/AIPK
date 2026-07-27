package com.netease.nimlib.chatroom.d;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"3"})
public class h extends g implements com.netease.nimlib.biz.e.d.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14965c = 0;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        String strC = cVarA.c(5);
        if (strC != null && strC.length() > 0) {
            this.f14965c = new JSONObject(strC).optInt("logUploadType", 0);
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ ChatroomUploadLogNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "property", cVarA);
        com.netease.nimlib.log.b.J("************ ChatroomUploadLogNotify end ****************");
        return null;
    }

    @Override // com.netease.nimlib.biz.e.d.m
    public int a() {
        return this.f14965c;
    }
}
