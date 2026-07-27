package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatAddMembersToServerRoleParam;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16365c;
    private final List<String> d;

    public g(QChatAddMembersToServerRoleParam qChatAddMembersToServerRoleParam) {
        this.f16364b = qChatAddMembersToServerRoleParam.getServerId().longValue();
        this.f16365c = qChatAddMembersToServerRoleParam.getRoleId().longValue();
        this.d = qChatAddMembersToServerRoleParam.getAccids();
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16364b);
        bVar.a(this.f16365c);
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
        com.netease.nimlib.log.b.J("************ QChatAddMembersToServerRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16364b);
        com.netease.nimlib.log.b.a(b(), c(), "roleId = " + this.f16365c);
        com.netease.nimlib.log.b.a(b(), c(), "accids = " + string);
        com.netease.nimlib.log.b.J("************ QChatAddMembersToServerRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 73;
    }
}
