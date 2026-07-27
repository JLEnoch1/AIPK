package com.netease.nimlib.sdk.chatroom.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.log.b;
import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.msg.constant.ChatRoomQueueChangeType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomQueueBatchAddAttachment extends ChatRoomNotificationAttachment {
    private static final String TAG_ELEMENTS = "elements";
    private static final String TAG_QUEUE_CHANGE = "queueChange";
    private static final String TAG_TYPE = "_e";

    @Nullable
    private ChatRoomQueueChangeType chatRoomQueueChangeType = null;

    @Nullable
    private List<Map<String, String>> contentMapList = null;

    @Nullable
    public ChatRoomQueueChangeType getChatRoomQueueChangeType() {
        return this.chatRoomQueueChangeType;
    }

    @Nullable
    public List<Map<String, String>> getContentMapList() {
        return this.contentMapList;
    }

    @Override // com.netease.nimlib.sdk.chatroom.model.ChatRoomNotificationAttachment, com.netease.nimlib.sdk.msg.attachment.NotificationAttachment
    public void parse(JSONObject jSONObject) {
        JSONObject jSONObjectA;
        JSONArray jSONArrayB;
        super.parse(jSONObject);
        if (!jSONObject.has(TAG_QUEUE_CHANGE) || (jSONObjectA = l.a(l.e(jSONObject, TAG_QUEUE_CHANGE))) == null) {
            return;
        }
        if (jSONObjectA.has(TAG_TYPE)) {
            this.chatRoomQueueChangeType = ChatRoomQueueChangeType.valueOf(l.e(jSONObjectA, TAG_TYPE));
        }
        if (!jSONObjectA.has(TAG_ELEMENTS) || (jSONArrayB = l.b(l.e(jSONObjectA, TAG_ELEMENTS))) == null) {
            return;
        }
        int length = jSONArrayB.length();
        this.contentMapList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            try {
                this.contentMapList.add(l.a(jSONArrayB.getJSONObject(i)));
            } catch (JSONException e) {
                b.a("parse elements error", e);
                return;
            }
        }
    }

    @Override // com.netease.nimlib.sdk.chatroom.model.ChatRoomNotificationAttachment
    @NonNull
    public String toString() {
        return "ChatRoomQueueBatchAddAttachment{, " + super.toString() + "chatRoomQueueChangeType=" + this.chatRoomQueueChangeType + ", contentMapList=" + this.contentMapList + '}';
    }
}
