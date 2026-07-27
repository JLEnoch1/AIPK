package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatRemoveMembersFromServerRoleParam;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class ch extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16311c;
    private final List<String> d;

    public ch(QChatRemoveMembersFromServerRoleParam qChatRemoveMembersFromServerRoleParam) {
        this.f16310b = qChatRemoveMembersFromServerRoleParam.getServerId().longValue();
        this.f16311c = qChatRemoveMembersFromServerRoleParam.getRoleId().longValue();
        this.d = qChatRemoveMembersFromServerRoleParam.getAccids();
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16310b);
        bVar.a(this.f16311c);
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.d.size(); i++) {
            try {
                jSONArray.put(i, this.d.get(i));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        String string = jSONArray.toString();
        bVar.a(string);
        com.netease.nimlib.log.b.J("************ QChatRemoveMembersFromServerRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16310b);
        com.netease.nimlib.log.b.a(b(), c(), "roleId = " + this.f16311c);
        com.netease.nimlib.log.b.a(b(), c(), "accids = " + string);
        com.netease.nimlib.log.b.J("************ QChatRemoveMembersFromServerRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 74;
    }
}
