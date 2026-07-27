package com.netease.nimlib.v2.chatroom.a;

import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomChatBannedNotificationAttachment;
import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomMessageNotificationType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a extends f implements V2NIMChatroomChatBannedNotificationAttachment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f16956c;
    private Boolean d;
    private Long e;

    @Override // com.netease.nimlib.v2.chatroom.a.f
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        if (jSONObject.has("muteDuration")) {
            this.e = Long.valueOf(l.b(jSONObject, "muteDuration"));
        }
        V2NIMChatroomMessageNotificationType type = getType();
        if (type == V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_CHAT_BANNED_ADDED) {
            this.f16956c = Boolean.TRUE;
            return;
        }
        if (type == V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_CHAT_BANNED_REMOVED) {
            this.f16956c = Boolean.FALSE;
            return;
        }
        if (type == V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_TEMP_CHAT_BANNED_ADDED) {
            this.d = Boolean.TRUE;
            return;
        }
        if (type == V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_TEMP_CHAT_BANNED_REMOVED) {
            this.d = Boolean.FALSE;
        } else if (type == V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_TAG_TEMP_CHAT_BANNED_ADDED) {
            this.d = Boolean.TRUE;
        } else if (type == V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_TAG_TEMP_CHAT_BANNED_REMOVED) {
            this.d = Boolean.FALSE;
        }
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomChatBannedNotificationAttachment
    public long getTempChatBannedDuration() {
        Long l = this.e;
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomChatBannedNotificationAttachment
    public boolean isChatBanned() {
        return Boolean.TRUE.equals(this.f16956c);
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomChatBannedNotificationAttachment
    public boolean isTempChatBanned() {
        return Boolean.TRUE.equals(this.d);
    }
}
