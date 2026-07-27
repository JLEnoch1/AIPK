package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatRemoveChannelCategoryRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class ce extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16306c;
    private final long d;

    public ce(QChatRemoveChannelCategoryRoleParam qChatRemoveChannelCategoryRoleParam) {
        this.f16305b = qChatRemoveChannelCategoryRoleParam.getServerId().longValue();
        this.f16306c = qChatRemoveChannelCategoryRoleParam.getCategoryId().longValue();
        this.d = qChatRemoveChannelCategoryRoleParam.getRoleId().longValue();
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16305b);
        bVar.a(this.f16306c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************ QChatRemoveChannelCategoryRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16305b);
        com.netease.nimlib.log.b.a(b(), c(), "categoryId = " + this.f16306c);
        com.netease.nimlib.log.b.a(b(), c(), "roleId = " + this.d);
        com.netease.nimlib.log.b.J("************ QChatRemoveChannelCategoryRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 84;
    }
}
