package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetExistingServerRolesByAccidsParam;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class as extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatGetExistingServerRolesByAccidsParam f16257b;

    public as(QChatGetExistingServerRolesByAccidsParam qChatGetExistingServerRolesByAccidsParam) {
        this.f16257b = qChatGetExistingServerRolesByAccidsParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16257b.getServerId().longValue());
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f16257b.getAccids().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        bVar.a(jSONArray.toString());
        com.netease.nimlib.log.b.J("************ QChatGetExistingServerRolesByAccidsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), this.f16257b.toString());
        com.netease.nimlib.log.b.J("************ QChatGetExistingServerRolesByAccidsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 77;
    }
}
