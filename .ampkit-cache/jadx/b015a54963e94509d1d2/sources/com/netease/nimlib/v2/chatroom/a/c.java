package com.netease.nimlib.v2.chatroom.a;

import com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomMemberRoleUpdateAttachment;
import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomMemberRole;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMember;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c extends f implements V2NIMChatroomMemberRoleUpdateAttachment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMChatroomMemberRole f16958c;

    @Override // com.netease.nimlib.v2.chatroom.a.f
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f16958c = V2NIMChatroomMemberRole.typeOfValue(jSONObject.optInt("previousRole"));
    }

    @Override // com.netease.nimlib.v2.chatroom.a.f, com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomMemberRoleUpdateAttachment
    public V2NIMChatroomMember getCurrentMember() {
        return this.f16960a;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomMemberRoleUpdateAttachment
    public V2NIMChatroomMemberRole getPreviousRole() {
        return this.f16958c;
    }
}
