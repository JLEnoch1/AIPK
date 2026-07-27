package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatChannelMember;

/* JADX INFO: loaded from: classes4.dex */
public class h implements QChatChannelMember {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16567c;
    private final String d;
    private final String e;
    private final long f;
    private final long g;

    public h(long j, long j2, String str, String str2, String str3, long j3, long j4) {
        this.f16565a = j;
        this.f16566b = j2;
        this.f16567c = str;
        this.d = str2;
        this.e = str3;
        this.f = j3;
        this.g = j4;
    }

    public static h a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        return new h(cVar.e(1), cVar.e(2), cVar.c(3), cVar.c(4), cVar.c(5), cVar.e(6), cVar.e(7));
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelMember
    public String getAccid() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelMember
    public String getAvatar() {
        return this.f16567c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelMember
    public long getChannelId() {
        return this.f16566b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelMember
    public long getCreateTime() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelMember
    public String getNick() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelMember
    public long getServerId() {
        return this.f16565a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelMember
    public long getUpdateTime() {
        return this.g;
    }

    public String toString() {
        return "QChatChannelMemberImpl{serverId=" + this.f16565a + ", channelId=" + this.f16566b + ", avatar='" + this.f16567c + "', accid='" + this.d + "', nick='" + this.e + "', createTime=" + this.f + ", updateTime=" + this.g + '}';
    }
}
