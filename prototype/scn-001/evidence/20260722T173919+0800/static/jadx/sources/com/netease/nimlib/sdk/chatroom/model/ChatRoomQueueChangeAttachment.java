package com.netease.nimlib.sdk.chatroom.model;

import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.msg.constant.ChatRoomQueueChangeType;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomQueueChangeAttachment extends ChatRoomNotificationAttachment {
    private static final String TAG_CONTENT = "content";
    private static final String TAG_KEY = "key";
    private static final String TAG_KEYS = "kvObject";
    private static final String TAG_QUEUE_CHANGE = "queueChange";
    private static final String TAG_TYPE = "_e";
    private ChatRoomQueueChangeType chatRoomQueueChangeType;
    private String content;
    private Map<String, String> contentMap;
    private String key;

    public ChatRoomQueueChangeType getChatRoomQueueChangeType() {
        return this.chatRoomQueueChangeType;
    }

    public String getContent() {
        return this.content;
    }

    public Map<String, String> getContentMap() {
        return this.contentMap;
    }

    public String getKey() {
        return this.key;
    }

    @Override // com.netease.nimlib.sdk.chatroom.model.ChatRoomNotificationAttachment, com.netease.nimlib.sdk.msg.attachment.NotificationAttachment
    public void parse(JSONObject jSONObject) {
        super.parse(jSONObject);
        if (jSONObject.has(TAG_QUEUE_CHANGE)) {
            JSONObject jSONObjectA = l.a(l.e(jSONObject, TAG_QUEUE_CHANGE));
            if (jSONObjectA.has(TAG_TYPE)) {
                this.chatRoomQueueChangeType = ChatRoomQueueChangeType.valueOf(l.e(jSONObjectA, TAG_TYPE));
            }
            if (jSONObjectA.has(TAG_KEY)) {
                this.key = l.e(jSONObjectA, TAG_KEY);
            }
            if (jSONObjectA.has("content")) {
                this.content = l.e(jSONObjectA, "content");
            }
            if (jSONObjectA.has(TAG_KEYS)) {
                this.contentMap = l.a(l.a(l.e(jSONObjectA, TAG_KEYS)));
            }
        }
    }
}
