package com.netease.nimlib.biz.e.d;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"28"})
public class e extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.netease.nimlib.push.packet.b.c f14622c;
    private byte[] d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.d = Arrays.copyOfRange(fVar.b().array(), fVar.b().position(), fVar.b().limit());
        this.f14622c = com.netease.nimlib.push.packet.c.d.a(fVar);
        return null;
    }

    public byte[] a() {
        return this.d;
    }
}
