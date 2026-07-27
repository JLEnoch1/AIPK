package com.netease.nimlib.v2.chatroom.a;

import android.text.TextUtils;
import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomQueueNotificationAttachment;
import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomQueueChangeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g extends f implements V2NIMChatroomQueueNotificationAttachment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Map<String, String>> f16963c;
    private V2NIMChatroomQueueChangeType d;

    @Override // com.netease.nimlib.v2.chatroom.a.f
    public void a(JSONObject jSONObject) {
        JSONArray jSONArrayB;
        super.a(jSONObject);
        if (jSONObject.has("queueChange")) {
            JSONObject jSONObjectA = l.a(l.e(jSONObject, "queueChange"));
            if (jSONObjectA.has("_e")) {
                this.d = V2NIMChatroomQueueChangeType.typeOfValue(l.a(jSONObjectA, "_e"));
            }
            this.f16963c = new ArrayList();
            if (jSONObjectA.has("key")) {
                String strE = l.e(jSONObjectA, "key");
                if (!TextUtils.isEmpty(strE) && jSONObjectA.has("content")) {
                    String strE2 = l.e(jSONObjectA, "content");
                    HashMap map = new HashMap(2);
                    map.put(strE, strE2);
                    this.f16963c.add(map);
                }
            }
            if (jSONObjectA.has("kvObject")) {
                this.f16963c.add(l.a(l.a(l.e(jSONObjectA, "kvObject"))));
            }
            if (!jSONObjectA.has("elements") || (jSONArrayB = l.b(l.e(jSONObjectA, "elements"))) == null) {
                return;
            }
            int length = jSONArrayB.length();
            for (int i = 0; i < length; i++) {
                try {
                    this.f16963c.add(l.a(jSONArrayB.getJSONObject(i)));
                } catch (JSONException e) {
                    com.netease.nimlib.log.b.a("parse elements error", e);
                    return;
                }
            }
        }
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomQueueNotificationAttachment
    public List<Map<String, String>> getKeyValues() {
        return this.f16963c;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomQueueNotificationAttachment
    public V2NIMChatroomQueueChangeType getQueueChangeType() {
        return this.d;
    }
}
