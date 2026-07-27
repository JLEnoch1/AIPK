package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatCreateServerRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class p extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatCreateServerRoleParam f16374b;

    public p(QChatCreateServerRoleParam qChatCreateServerRoleParam) {
        super(qChatCreateServerRoleParam.getAntiSpamConfig());
        this.f16374b = qChatCreateServerRoleParam;
    }

    @Override // com.netease.nimlib.qchat.d.b.h, com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatCreateServerRoleRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        com.netease.nimlib.log.b.J("************ QChatCreateServerRoleRequest end ****************");
        return bVarA;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 61;
    }

    @Override // com.netease.nimlib.qchat.d.b.h
    public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16374b.getServerId().longValue());
        cVar.a(3, this.f16374b.getName());
        cVar.a(7, this.f16374b.getType().getValue());
        if (this.f16374b.getIcon() != null) {
            cVar.a(4, this.f16374b.getIcon());
        }
        if (this.f16374b.getExtension() != null) {
            cVar.a(5, this.f16374b.getExtension());
        }
        if (this.f16374b.getPriority() != null) {
            cVar.a(9, this.f16374b.getPriority().longValue());
        }
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        bVar.a(cVar);
        return bVar;
    }
}
