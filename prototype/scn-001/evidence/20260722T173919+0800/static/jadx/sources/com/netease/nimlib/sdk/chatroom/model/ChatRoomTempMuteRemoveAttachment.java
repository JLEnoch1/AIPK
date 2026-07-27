package com.netease.nimlib.sdk.chatroom.model;

import com.netease.nimlib.o.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomTempMuteRemoveAttachment extends ChatRoomNotificationAttachment {
    private static final String TAG_MUTE_DURATION = "muteDuration";
    private long muteDuration;

    public long getMuteDuration() {
        return this.muteDuration;
    }

    @Override // com.netease.nimlib.sdk.chatroom.model.ChatRoomNotificationAttachment, com.netease.nimlib.sdk.msg.attachment.NotificationAttachment
    public void parse(JSONObject jSONObject) {
        super.parse(jSONObject);
        if (jSONObject.has(TAG_MUTE_DURATION)) {
            this.muteDuration = l.b(jSONObject, TAG_MUTE_DURATION);
        }
    }
}
