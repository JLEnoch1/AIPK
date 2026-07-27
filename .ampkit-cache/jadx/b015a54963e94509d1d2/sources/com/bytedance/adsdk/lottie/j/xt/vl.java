package com.bytedance.adsdk.lottie.j.xt;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class vl extends ae<com.bytedance.adsdk.lottie.m.r> {
    private final com.bytedance.adsdk.lottie.m.r r;

    public vl(List<com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.m.r>> list) {
        super(list);
        this.r = new com.bytedance.adsdk.lottie.m.r();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.bytedance.adsdk.lottie.j.xt.j
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.lottie.m.r j(com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.m.r> jVar, float f) {
        com.bytedance.adsdk.lottie.m.r rVar;
        com.bytedance.adsdk.lottie.m.r rVar2;
        com.bytedance.adsdk.lottie.m.r rVar3 = jVar.j;
        if (rVar3 == null || (rVar = jVar.xt) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.bytedance.adsdk.lottie.m.r rVar4 = rVar3;
        com.bytedance.adsdk.lottie.m.r rVar5 = rVar;
        com.bytedance.adsdk.lottie.m.cw<A> cwVar = this.cw;
        if (cwVar != 0 && (rVar2 = (com.bytedance.adsdk.lottie.m.r) cwVar.j(jVar.m, jVar.ae.floatValue(), rVar4, rVar5, f, r(), tl())) != null) {
            return rVar2;
        }
        this.r.j(com.bytedance.adsdk.lottie.up.tl.j(rVar4.j(), rVar5.j(), f), com.bytedance.adsdk.lottie.up.tl.j(rVar4.xt(), rVar5.xt(), f));
        return this.r;
    }
}
