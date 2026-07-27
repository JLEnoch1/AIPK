package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember;

/* JADX INFO: loaded from: classes4.dex */
public class ab implements QChatServerRoleMember {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16536c;
    private long d;
    private long e;
    private String f;
    private String g;
    private String h;
    private QChatMemberType i;
    private Long j;
    private String k;

    public static ab a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        ab abVar = new ab();
        abVar.f16534a = cVar.e(1);
        abVar.f16535b = cVar.e(2);
        abVar.f16536c = cVar.c(3);
        abVar.d = cVar.e(4);
        abVar.e = cVar.e(5);
        abVar.f = cVar.c(6);
        abVar.g = cVar.c(7);
        abVar.h = cVar.c(8);
        abVar.i = QChatMemberType.typeOfValue(cVar.d(9));
        abVar.j = Long.valueOf(cVar.e(10));
        abVar.k = cVar.c(11);
        return abVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public String getAccid() {
        return this.f16536c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public String getAvatar() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public long getCreateTime() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public String getCustom() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public String getInviter() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public Long getJointime() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public String getNick() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public long getRoleId() {
        return this.f16535b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public long getServerId() {
        return this.f16534a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public QChatMemberType getType() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember
    public long getUpdateTime() {
        return this.e;
    }
}
