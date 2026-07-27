package com.netease.nimlib.avsignalling.e;

import com.netease.nimlib.sdk.avsignalling.model.JoinAndAcceptParam;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14283b;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public i(JoinAndAcceptParam joinAndAcceptParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14283b = cVar;
        cVar.a(3, joinAndAcceptParam.getChannelId());
        this.f14283b.a(11, joinAndAcceptParam.getAccountId());
        this.f14283b.a(12, joinAndAcceptParam.getRequestId());
        if (joinAndAcceptParam.getCustomInfo() != null) {
            this.f14283b.a(20, joinAndAcceptParam.getCustomInfo());
        }
        if (joinAndAcceptParam.getOfflineEnable() != null) {
            this.f14283b.a(21, joinAndAcceptParam.getOfflineEnable().booleanValue() ? 1 : 0);
        }
        if (joinAndAcceptParam.getSelfUid() != null) {
            this.f14283b.a(23, joinAndAcceptParam.getSelfUid().longValue());
        }
        if (joinAndAcceptParam.getNertcChannelName() != null) {
            this.f14283b.a(25, joinAndAcceptParam.getNertcChannelName());
        }
        if (joinAndAcceptParam.getNertcTokenTtl() != null) {
            this.f14283b.a(26, joinAndAcceptParam.getNertcTokenTtl().longValue());
        }
        if (joinAndAcceptParam.getNertcJoinRoomQueryParamMap() != null) {
            this.f14283b.a(28, joinAndAcceptParam.getNertcJoinRoomQueryParamMap());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14283b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 17;
    }
}
