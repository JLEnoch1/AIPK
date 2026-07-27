package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelRole;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class i implements QChatChannelRole {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16570c;
    private long d;
    private String e;
    private String f;
    private String g;
    private Map<QChatRoleResource, QChatRoleOption> h;
    private QChatRoleType i;
    private long j;
    private long k;

    public static i a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        i iVar = new i();
        iVar.f16568a = cVar.e(1);
        iVar.d = cVar.e(4);
        iVar.f16569b = cVar.e(2);
        iVar.f16570c = cVar.e(3);
        iVar.e = cVar.c(5);
        iVar.f = cVar.c(6);
        iVar.g = cVar.c(7);
        iVar.h = com.netease.nimlib.qchat.d.a.a(cVar.c(8));
        iVar.i = QChatRoleType.typeOfValue(cVar.d(9));
        iVar.j = cVar.e(10);
        iVar.k = cVar.e(11);
        return iVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public long getChannelId() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public long getCreateTime() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public String getExt() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public String getIcon() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public String getName() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public long getParentRoleId() {
        return this.f16570c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public Map<QChatRoleResource, QChatRoleOption> getResourceAuths() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public long getRoleId() {
        return this.f16569b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public long getServerId() {
        return this.f16568a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public QChatRoleType getType() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelRole
    public long getUpdateTime() {
        return this.k;
    }
}
