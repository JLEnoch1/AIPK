package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17331c;
    private final long d;
    private final V2NIMConversationType e;
    private final String f;
    private final long g;
    private final String h;

    public i(String str, String str2, String str3, long j, V2NIMConversationType v2NIMConversationType, String str4, long j2) {
        this.f17329a = str;
        this.f17330b = str2;
        this.f17331c = str3;
        this.d = j;
        this.e = v2NIMConversationType;
        this.h = str4;
        this.f = V2NIMConversationIdUtil.conversationId(str4, v2NIMConversationType);
        this.g = j2;
    }

    public static i a(MessageKey messageKey) {
        return new i(messageKey.getFromAccount(), messageKey.getToAccount(), messageKey.getUuid(), messageKey.getServerId(), com.netease.nimlib.v2.i.a.b.a(messageKey.getSessionType()), com.netease.nimlib.session.g.a(messageKey, com.netease.nimlib.e.b()), messageKey.getTime());
    }

    public static V2NIMMessage b(V2NIMMessageRefer v2NIMMessageRefer) {
        if (v2NIMMessageRefer == null) {
            return null;
        }
        d dVar = new d();
        dVar.d(v2NIMMessageRefer.getSenderId());
        dVar.e(v2NIMMessageRefer.getReceiverId());
        dVar.c(v2NIMMessageRefer.getMessageClientId());
        dVar.c(w.a(v2NIMMessageRefer.getMessageServerId(), 0L));
        dVar.a(v2NIMMessageRefer.getConversationType());
        dVar.d(v2NIMMessageRefer.getCreateTime());
        dVar.a(V2NIMConversationIdUtil.conversationTargetId(v2NIMMessageRefer.getConversationId()));
        return dVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.d == iVar.d && this.g == iVar.g && Objects.equals(this.f17329a, iVar.f17329a) && Objects.equals(this.f17330b, iVar.f17330b) && Objects.equals(this.f17331c, iVar.f17331c) && this.e == iVar.e && Objects.equals(this.f, iVar.f) && Objects.equals(this.h, iVar.h);
    }

    @Override // com.netease.nimlib.v2.i.b.j
    public long g() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer
    public String getConversationId() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer
    public V2NIMConversationType getConversationType() {
        return this.e;
    }

    @Override // com.netease.nimlib.v2.i.b.j
    public SessionTypeEnum getConversationTypeV1() {
        return com.netease.nimlib.v2.i.a.b.a(getConversationType());
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer
    public long getCreateTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer
    public String getMessageClientId() {
        return this.f17331c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer
    public String getMessageServerId() {
        long j = this.d;
        return j == 0 ? "" : String.valueOf(j);
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer
    public String getReceiverId() {
        return this.f17330b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer
    public String getSenderId() {
        return this.f17329a;
    }

    @Override // com.netease.nimlib.v2.i.b.j
    public MessageKey h() {
        return new MessageKey(com.netease.nimlib.v2.i.a.b.a(getConversationType()), getSenderId(), getReceiverId(), getCreateTime(), this.d, getMessageClientId());
    }

    public int hashCode() {
        return Objects.hash(this.f17329a, this.f17330b, this.f17331c, Long.valueOf(this.d), this.e, this.f, Long.valueOf(this.g), this.h);
    }

    public String toString() {
        return "V2NIMMessageReferImpl{senderId='" + this.f17329a + "', receiverId='" + this.f17330b + "', clientId='" + this.f17331c + "', serverId='" + this.d + "', conversationType=" + this.e + ", conversationId='" + this.f + "', createTime=" + this.g + '}';
    }

    public static i a(com.netease.nimlib.v2.i.a.a aVar) {
        return new i(aVar.getSenderId(), com.netease.nimlib.session.g.a(aVar, com.netease.nimlib.e.b()), aVar.getMessageClientId(), aVar.getServerIdV1(), com.netease.nimlib.v2.i.a.b.a(aVar.getConversationTypeV1()), aVar.getSessionId(), aVar.getCreateTime());
    }

    public String a() {
        return this.h;
    }

    public static boolean a(V2NIMMessageRefer v2NIMMessageRefer) {
        return (v2NIMMessageRefer == null || v2NIMMessageRefer.getMessageClientId() == null || v2NIMMessageRefer.getConversationType() == null || v2NIMMessageRefer.getConversationId() == null) ? false : true;
    }
}
