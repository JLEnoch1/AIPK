package com.netease.nimlib.v2.conversation.b;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMConversationGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17097c = "";
    private long d;
    private long e;

    public void a(String str) {
        this.f17095a = str;
    }

    public void b(String str) {
        this.f17096b = str;
    }

    public void c(String str) {
        if (str == null) {
            this.f17097c = "";
        } else {
            this.f17097c = str;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.d == aVar.d && this.e == aVar.e && Objects.equals(this.f17095a, aVar.f17095a) && Objects.equals(this.f17096b, aVar.f17096b) && Objects.equals(this.f17097c, aVar.f17097c);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup
    public long getCreateTime() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup
    public String getGroupId() {
        return this.f17095a;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup
    public String getName() {
        return this.f17096b;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup
    public String getServerExtension() {
        return this.f17097c;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup
    public long getUpdateTime() {
        return this.e;
    }

    public int hashCode() {
        return Objects.hash(this.f17095a, this.f17096b, this.f17097c, Long.valueOf(this.d), Long.valueOf(this.e));
    }

    public String toString() {
        return "V2NIMConversationGroupImpl{groupId='" + this.f17095a + "', name='" + this.f17096b + "', serverExtension='" + this.f17097c + "', createTime=" + this.d + ", updateTime=" + this.e + '}';
    }

    public void a(long j) {
        this.d = j;
    }

    public void b(long j) {
        this.e = j;
    }

    public static a a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        a aVar = new a();
        aVar.a(cVar.c(1));
        aVar.b(cVar.c(2));
        aVar.c(cVar.c(3));
        aVar.a(cVar.e(4));
        aVar.b(cVar.e(5));
        return aVar;
    }
}
