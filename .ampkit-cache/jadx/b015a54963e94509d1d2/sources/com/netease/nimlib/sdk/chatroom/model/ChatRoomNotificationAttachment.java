package com.netease.nimlib.sdk.chatroom.model;

import androidx.annotation.NonNull;
import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachment;
import com.netease.nimlib.session.j;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ChatRoomNotificationAttachment extends NotificationAttachment {
    private static final String TAG_EXTENSION = "ext";
    private static final String TAG_OPERATOR = "operator";
    private static final String TAG_OPERATOR_NICK = "opeNick";
    private static final String TAG_TAGS = "tags";
    private static final String TAG_TARGET = "target";
    private static final String TAG_TARGET_NICK = "tarNick";
    private Map<String, Object> extension;
    private String operator;
    private String operatorNick;
    private ArrayList<String> tags;
    private ArrayList<String> targetNicks;
    private ArrayList<String> targets;

    public Map<String, Object> getExtension() {
        return this.extension;
    }

    public String getOperator() {
        return this.operator;
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public ArrayList<String> getTags() {
        return this.tags;
    }

    public ArrayList<String> getTargetNicks() {
        return this.targetNicks;
    }

    public ArrayList<String> getTargets() {
        return this.targets;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.NotificationAttachment
    public void parse(JSONObject jSONObject) {
        JSONArray jSONArrayB;
        if (jSONObject.has("target")) {
            JSONArray jSONArrayH = l.h(jSONObject, "target");
            this.targets = new ArrayList<>(jSONArrayH.length());
            for (int i = 0; i < jSONArrayH.length(); i++) {
                this.targets.add(l.b(jSONArrayH, i));
            }
        }
        if (jSONObject.has(TAG_TARGET_NICK)) {
            JSONArray jSONArrayH2 = l.h(jSONObject, TAG_TARGET_NICK);
            this.targetNicks = new ArrayList<>(jSONArrayH2.length());
            for (int i2 = 0; i2 < jSONArrayH2.length(); i2++) {
                this.targetNicks.add(l.b(jSONArrayH2, i2));
            }
        }
        if (jSONObject.has(TAG_OPERATOR)) {
            this.operator = l.e(jSONObject, TAG_OPERATOR);
        }
        if (jSONObject.has(TAG_OPERATOR_NICK)) {
            this.operatorNick = l.e(jSONObject, TAG_OPERATOR_NICK);
        }
        if (jSONObject.has("ext")) {
            this.extension = j.b(l.e(jSONObject, "ext"));
        }
        if (!jSONObject.has(TAG_TAGS) || (jSONArrayB = l.b(l.e(jSONObject, TAG_TAGS))) == null) {
            return;
        }
        this.tags = new ArrayList<>(jSONArrayB.length());
        for (int i3 = 0; i3 < jSONArrayB.length(); i3++) {
            this.tags.add(l.b(jSONArrayB, i3));
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChatRoomNotificationAttachment{targets=");
        ArrayList<String> arrayList = this.targets;
        sb.append(arrayList == null ? "null" : arrayList.toString());
        sb.append(", targetNicks=");
        ArrayList<String> arrayList2 = this.targetNicks;
        sb.append(arrayList2 == null ? "null" : arrayList2.toString());
        sb.append(", operator='");
        sb.append(this.operator);
        sb.append('\'');
        sb.append(", operatorNick='");
        sb.append(this.operatorNick);
        sb.append('\'');
        sb.append(", extension=");
        sb.append(this.extension);
        sb.append(", tags=");
        ArrayList<String> arrayList3 = this.tags;
        sb.append(arrayList3 != null ? arrayList3.toString() : "null");
        sb.append('}');
        return sb.toString();
    }
}
