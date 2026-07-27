package com.netease.nimlib.v2.chatroom.plugin;

import com.netease.nimlib.biz.g.d;
import com.netease.nimlib.plugin.interact.IV2ChatRoomInteract;
import com.netease.nimlib.v2.chatroom.a;
import com.netease.nimlib.v2.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class V2ChatRoomInteract implements IV2ChatRoomInteract {
    private static final String TAG = "V2ChatRoomInteract";

    @Override // com.netease.nimlib.plugin.interact.IV2ChatRoomInteract
    public void addSendTask(int i, d dVar) {
        a aVarA = c.a().a(i);
        if (aVarA != null) {
            aVarA.a(dVar);
        }
    }

    @Override // com.netease.nimlib.plugin.interact.IV2ChatRoomInteract
    public String getAccountByRoomClientId(int i) {
        com.netease.nimlib.v2.chatroom.b.d dVarD;
        a aVarA = c.a().a(i);
        if (aVarA == null || (dVarD = aVarA.d()) == null) {
            return null;
        }
        return dVarD.a();
    }

    @Override // com.netease.nimlib.plugin.interact.IV2ChatRoomInteract
    public String getAppKeyByRoomClientId(int i) {
        com.netease.nimlib.v2.chatroom.b.d dVarD;
        a aVarA = c.a().a(i);
        if (aVarA == null || (dVarD = aVarA.d()) == null) {
            return null;
        }
        return dVarD.b();
    }

    public void sendRequest(int i, com.netease.nimlib.biz.d.a aVar) {
        a aVarA = c.a().a(i);
        if (aVarA != null) {
            aVarA.b(aVar);
        }
    }
}
