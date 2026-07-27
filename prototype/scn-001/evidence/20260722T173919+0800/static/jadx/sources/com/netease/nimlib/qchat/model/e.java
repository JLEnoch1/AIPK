package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class e implements QChatChannelCategoryMemberRole {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16558c;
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

    public static e a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        e eVar = new e();
        eVar.f16556a = cVar.e(5);
        eVar.f16557b = cVar.e(1);
        eVar.f16558c = cVar.c(3);
        eVar.d = cVar.e(4);
        eVar.e = com.netease.nimlib.qchat.d.a.a(cVar.c(9));
        eVar.f = cVar.e(7);
        eVar.g = cVar.e(8);
        eVar.h = cVar.c(10);
        eVar.i = cVar.c(11);
        eVar.j = cVar.c(12);
        eVar.k = QChatMemberType.typeOfValue(cVar.d(13));
        eVar.l = Long.valueOf(cVar.e(14));
        eVar.m = cVar.c(15);
        return eVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public String getAccid() {
        return this.f16558c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public String getAvatar() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public long getCategoryId() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public long getCreateTime() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public String getCustom() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public long getId() {
        return this.f16557b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public String getInviter() {
        return this.m;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public Long getJoinTime() {
        return this.l;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public String getNick() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public Map<QChatRoleResource, QChatRoleOption> getResourceAuths() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public long getServerId() {
        return this.f16556a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public QChatMemberType getType() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole
    public long getUpdateTime() {
        return this.g;
    }
}
