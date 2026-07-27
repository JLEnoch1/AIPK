package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.sdk.msg.model.MessageKey;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {"18", "115"})
public class b extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MessageKey f14674c;
    private com.netease.nimlib.session.n d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14674c = new MessageKey(com.netease.nimlib.push.packet.c.d.a(fVar));
        this.d = new com.netease.nimlib.session.n(com.netease.nimlib.push.packet.c.d.a(fVar));
        return null;
    }

    public com.netease.nimlib.session.n b() {
        return this.d;
    }

    public MessageKey a() {
        return this.f14674c;
    }
}
