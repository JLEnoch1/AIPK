package com.netease.nimlib.v2.l.c;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {"19"})
public class ac extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17412c;
    private int d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f17412c = cVarA.e(1);
        this.d = cVarA.d(2);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2SyncConversationsResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "nextCursor = " + this.f17412c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "syncType = " + this.d);
        com.netease.nimlib.log.b.J("************ V2SyncConversationsResponse end ****************");
        return null;
    }

    public boolean b() {
        return this.d == 0;
    }

    public long a() {
        return this.f17412c;
    }
}
