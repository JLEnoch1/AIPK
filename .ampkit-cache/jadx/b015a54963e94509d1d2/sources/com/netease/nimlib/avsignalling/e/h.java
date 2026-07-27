package com.netease.nimlib.avsignalling.e;

import com.netease.nimlib.sdk.avsignalling.model.SignallingPushConfig;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14282b;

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
    public h(com.netease.nimlib.avsignalling.d.c cVar) {
        com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
        this.f14282b = cVar2;
        cVar2.a(3, cVar.a());
        this.f14282b.a(11, cVar.b());
        this.f14282b.a(12, cVar.c());
        this.f14282b.a(20, cVar.d());
        this.f14282b.a(21, cVar.e() ? 1 : 0);
        SignallingPushConfig signallingPushConfigF = cVar.f();
        if (signallingPushConfigF != null) {
            this.f14282b.a(13, signallingPushConfigF.needPush() ? 1 : 0);
            this.f14282b.a(14, signallingPushConfigF.getPushTitle());
            this.f14282b.a(15, signallingPushConfigF.getPushContent());
            this.f14282b.a(16, signallingPushConfigF.getPushPayload());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14282b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 6;
    }
}
