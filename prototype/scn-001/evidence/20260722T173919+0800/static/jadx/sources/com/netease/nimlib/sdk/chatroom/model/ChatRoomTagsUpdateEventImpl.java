package com.netease.nimlib.sdk.chatroom.model;

import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.o.w;
import com.netease.nimlib.push.packet.b.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomTagsUpdateEventImpl implements ChatRoomTagsUpdateEvent {
    private static final String TAG = "ChatRoomTagsUpdateEventImpl";
    private final String roomId;
    private final List<String> tags = new ArrayList();

    public ChatRoomTagsUpdateEventImpl(String str, c cVar) {
        JSONArray jSONArray;
        this.roomId = str;
        String strC = cVar.c(1);
        if (w.b((CharSequence) strC)) {
            try {
                jSONArray = new JSONArray(strC);
            } catch (Throwable unused) {
                a.e(TAG, "the format of tags is unexpected. " + strC);
                jSONArray = null;
            }
            if (jSONArray == null) {
                return;
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                if (strOptString != null) {
                    this.tags.add(strOptString);
                }
            }
        }
    }

    @Override // com.netease.nimlib.sdk.chatroom.model.ChatRoomTagsUpdateEvent
    public String getRoomId() {
        return this.roomId;
    }

    @Override // com.netease.nimlib.sdk.chatroom.model.ChatRoomTagsUpdateEvent
    public List<String> getTags() {
        return this.tags;
    }

    public String toString() {
        return "ChatRoomTagsUpdateEventImpl{roomId='" + this.roomId + "', tags=" + this.tags + '}';
    }
}
