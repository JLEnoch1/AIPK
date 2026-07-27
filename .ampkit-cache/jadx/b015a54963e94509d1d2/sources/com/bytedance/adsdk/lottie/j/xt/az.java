package com.bytedance.adsdk.lottie.j.xt;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class az extends ae<com.bytedance.adsdk.lottie.model.xt> {
    public az(List<com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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
    public com.bytedance.adsdk.lottie.model.xt j(com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt> jVar, float f) {
        com.bytedance.adsdk.lottie.model.xt xtVar;
        com.bytedance.adsdk.lottie.m.cw<A> cwVar = this.cw;
        if (cwVar == 0) {
            return (f != 1.0f || (xtVar = jVar.xt) == null) ? jVar.j : xtVar;
        }
        float f2 = jVar.m;
        Float f3 = jVar.ae;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        com.bytedance.adsdk.lottie.model.xt xtVar2 = jVar.j;
        com.bytedance.adsdk.lottie.model.xt xtVar3 = jVar.xt;
        return (com.bytedance.adsdk.lottie.model.xt) cwVar.j(f2, fFloatValue, xtVar2, xtVar3 == null ? xtVar2 : xtVar3, f, up(), tl());
    }
}
