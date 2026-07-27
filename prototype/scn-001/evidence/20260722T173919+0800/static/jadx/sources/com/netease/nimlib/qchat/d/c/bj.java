package com.netease.nimlib.qchat.d.c;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {"1"})
public class bj extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16412c;
    private Long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f16412c = cVarA.c(1);
        if (cVarA.g(2)) {
            this.d = Long.valueOf(cVarA.e(2));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetRTCChannelRoomTokenResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property = " + cVarA);
        com.netease.nimlib.log.b.J("************ QChatGetRTCChannelRoomTokenResponse end ****************");
        return null;
    }

    public Long b() {
        return this.d;
    }

    public String a() {
        return this.f16412c;
    }
}
