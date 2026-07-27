package com.netease.nimlib.v2.chatroom.a;

import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomMessageNotificationType;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMember;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.v2.chatroom.g.e f16960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.netease.nimlib.v2.chatroom.g.c f16961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMChatroomMessageNotificationType f16962c;
    private List<String> d;
    private List<String> e;
    private String f;
    private String g;
    private String h;
    private List<String> i;
    private String j;
    private String k;
    private String l;

    public void a(V2NIMChatroomMessageNotificationType v2NIMChatroomMessageNotificationType) {
        this.f16962c = v2NIMChatroomMessageNotificationType;
    }

    public void b(String str) {
        this.l = str;
    }

    public V2NIMChatroomMember getCurrentMember() {
        return this.f16960a;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public String getNotificationExtension() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public String getOperatorId() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public String getOperatorNick() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public List<String> getTags() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public List<String> getTargetIds() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public List<String> getTargetNicks() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public String getTargetTag() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment
    public V2NIMChatroomMessageNotificationType getType() {
        return this.f16962c;
    }

    public void a(String str) {
        this.k = str;
    }

    public V2NIMChatroomInfo a() {
        return this.f16961b;
    }

    public void a(JSONObject jSONObject) {
        JSONArray jSONArrayB;
        if (jSONObject.has("target")) {
            JSONArray jSONArrayH = l.h(jSONObject, "target");
            this.d = new ArrayList(jSONArrayH.length());
            for (int i = 0; i < jSONArrayH.length(); i++) {
                this.d.add(l.b(jSONArrayH, i));
            }
        }
        if (jSONObject.has("tarNick")) {
            JSONArray jSONArrayH2 = l.h(jSONObject, "tarNick");
            this.e = new ArrayList(jSONArrayH2.length());
            for (int i2 = 0; i2 < jSONArrayH2.length(); i2++) {
                this.e.add(l.b(jSONArrayH2, i2));
            }
        }
        if (jSONObject.has("operator")) {
            this.f = l.e(jSONObject, "operator");
        }
        if (jSONObject.has("opeNick")) {
            this.g = l.e(jSONObject, "opeNick");
        }
        if (jSONObject.has("targetTag")) {
            this.j = l.e(jSONObject, "targetTag");
        }
        if (jSONObject.has("ext")) {
            this.h = l.e(jSONObject, "ext");
        }
        if (jSONObject.has("tags") && (jSONArrayB = l.b(l.e(jSONObject, "tags"))) != null) {
            this.i = new ArrayList(jSONArrayB.length());
            for (int i3 = 0; i3 < jSONArrayB.length(); i3++) {
                this.i.add(l.b(jSONArrayB, i3));
            }
        }
        com.netease.nimlib.v2.chatroom.g.e eVarA = com.netease.nimlib.v2.chatroom.g.e.a(jSONObject.optJSONObject("member"));
        this.f16960a = eVarA;
        if (eVarA != null) {
            eVarA.a(this.l);
        }
        this.f16961b = com.netease.nimlib.v2.chatroom.g.c.a(jSONObject.optJSONObject("roomInfo"));
    }
}
