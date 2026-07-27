package com.bytedance.adsdk.lottie.j.xt;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends ae<Integer> {
    public xt(List<com.bytedance.adsdk.lottie.m.j<Integer>> list) {
        super(list);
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
    public int cw(com.bytedance.adsdk.lottie.m.j<Integer> jVar, float f) {
        Integer num;
        if (jVar.j == null || jVar.xt == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.bytedance.adsdk.lottie.m.cw<A> cwVar = this.cw;
        return (cwVar == 0 || (num = (Integer) cwVar.j(jVar.m, jVar.ae.floatValue(), jVar.j, jVar.xt, f, r(), tl())) == null) ? com.bytedance.adsdk.lottie.up.cw.j(com.bytedance.adsdk.lottie.up.tl.xt(f, 0.0f, 1.0f), jVar.j.intValue(), jVar.xt.intValue()) : num.intValue();
    }

    public int g() {
        return cw(cw(), up());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.lottie.j.xt.j
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public Integer j(com.bytedance.adsdk.lottie.m.j<Integer> jVar, float f) {
        return Integer.valueOf(cw(jVar, f));
    }
}
