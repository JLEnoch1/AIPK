package com.netease.nimlib.qchat.d.b;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class bc extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Long> f16271b;

    public bc(List<Long> list) {
        this.f16271b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (this.f16271b != null) {
            cVar.a(1, new JSONArray((Collection) this.f16271b).toString());
        }
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ QChatGetMyServerIdentifyRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverIds", this.f16271b);
        com.netease.nimlib.log.b.J("************ QChatGetMyServerIdentifyRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 8;
    }

    public List<Long> d() {
        return this.f16271b;
    }
}
