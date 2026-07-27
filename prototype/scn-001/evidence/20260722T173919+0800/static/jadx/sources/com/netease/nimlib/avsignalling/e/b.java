package com.netease.nimlib.avsignalling.e;

import com.netease.nimlib.sdk.avsignalling.model.CallExParam;
import com.netease.nimlib.sdk.avsignalling.model.SignallingPushConfig;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14275b;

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
    public b(CallExParam callExParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14275b = cVar;
        cVar.a(1, callExParam.getChannelType().getValue());
        this.f14275b.a(11, callExParam.getAccountId());
        this.f14275b.a(12, callExParam.getRequestId());
        if (callExParam.getChannelName() != null) {
            this.f14275b.a(2, callExParam.getChannelName());
        }
        if (callExParam.getChannelExt() != null) {
            this.f14275b.a(7, callExParam.getChannelExt());
        }
        if (callExParam.getCustomInfo() != null) {
            this.f14275b.a(20, callExParam.getCustomInfo());
        }
        if (callExParam.getOfflineEnable() != null) {
            this.f14275b.a(21, callExParam.getOfflineEnable().booleanValue() ? 1 : 0);
        }
        if (callExParam.getSelfUid() != null) {
            this.f14275b.a(23, callExParam.getSelfUid().longValue());
        }
        if (callExParam.getNertcChannelName() != null) {
            this.f14275b.a(25, callExParam.getNertcChannelName());
        }
        if (callExParam.getNertcTokenTtl() != null) {
            this.f14275b.a(26, callExParam.getNertcTokenTtl().longValue());
        }
        if (callExParam.getNertcJoinRoomQueryParamMap() != null) {
            this.f14275b.a(28, callExParam.getNertcJoinRoomQueryParamMap());
        }
        SignallingPushConfig pushConfig = callExParam.getPushConfig();
        if (pushConfig != null) {
            this.f14275b.a(13, pushConfig.needPush() ? 1 : 0);
            this.f14275b.a(17, pushConfig.needBadge() ? 1 : 0);
            this.f14275b.a(14, pushConfig.getPushTitle());
            this.f14275b.a(15, pushConfig.getPushContent());
            this.f14275b.a(16, pushConfig.getPushPayload());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14275b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 16;
    }
}
