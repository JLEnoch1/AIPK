package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatRemoveChannelCategoryMemberRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class cd extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16304c;
    private final String d;

    public cd(QChatRemoveChannelCategoryMemberRoleParam qChatRemoveChannelCategoryMemberRoleParam) {
        this.f16303b = qChatRemoveChannelCategoryMemberRoleParam.getServerId().longValue();
        this.f16304c = qChatRemoveChannelCategoryMemberRoleParam.getCategoryId().longValue();
        this.d = qChatRemoveChannelCategoryMemberRoleParam.getAccid();
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16303b);
        bVar.a(this.f16304c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************ QChatRemoveChannelCategoryMemberRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16303b);
        com.netease.nimlib.log.b.a(b(), c(), "categoryId = " + this.f16304c);
        com.netease.nimlib.log.b.a(b(), c(), "accid = " + this.d);
        com.netease.nimlib.log.b.J("************ QChatRemoveChannelCategoryMemberRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 88;
    }
}
