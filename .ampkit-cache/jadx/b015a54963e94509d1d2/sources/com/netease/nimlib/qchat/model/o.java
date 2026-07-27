package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import com.netease.nimlib.sdk.qchat.model.QChatMemberRole;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class o implements QChatMemberRole {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16587c;
    private long d;
    private Map<QChatRoleResource, QChatRoleOption> e;
    private long f;
    private long g;
    private String h;
    private String i;
    private String j;
    private QChatMemberType k = QChatMemberType.Normal;
    private Long l;
    private String m;

    public static o a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        o oVar = new o();
        oVar.f16585a = cVar.e(1);
        oVar.f16586b = cVar.e(2);
        oVar.f16587c = cVar.c(3);
        oVar.d = cVar.e(4);
        oVar.e = com.netease.nimlib.qchat.d.a.a(cVar.c(5));
        oVar.f = cVar.e(6);
        oVar.g = cVar.e(7);
        oVar.h = cVar.c(8);
        oVar.i = cVar.c(9);
        oVar.j = cVar.c(10);
        oVar.k = QChatMemberType.typeOfValue(cVar.d(11));
        oVar.l = Long.valueOf(cVar.e(12));
        oVar.m = cVar.c(13);
        return oVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public String getAccid() {
        return this.f16587c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public String getAvatar() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public long getChannelId() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public long getCreateTime() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public String getCustom() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public long getId() {
        return this.f16586b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public String getInviter() {
        return this.m;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public Long getJointime() {
        return this.l;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public String getNick() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public Map<QChatRoleResource, QChatRoleOption> getResourceAuths() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public long getServerId() {
        return this.f16585a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public QChatMemberType getType() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMemberRole
    public long getUpdateTime() {
        return this.g;
    }
}
