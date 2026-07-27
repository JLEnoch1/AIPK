package com.bytedance.adsdk.lottie.j.xt;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class oq extends ae<PointF> {
    private g ae;
    private final PathMeasure m;
    private final PointF r;
    private final float[] up;

    public oq(List<? extends com.bytedance.adsdk.lottie.m.j<PointF>> list) {
        super(list);
        this.r = new PointF();
        this.up = new float[2];
        this.m = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public PointF j(com.bytedance.adsdk.lottie.m.j<PointF> jVar, float f) {
        PointF pointF;
        g gVar = (g) jVar;
        Path pathXt = gVar.xt();
        if (pathXt == null) {
            return jVar.j;
        }
        com.bytedance.adsdk.lottie.m.cw<A> cwVar = this.cw;
        if (cwVar != 0 && (pointF = (PointF) cwVar.j(gVar.m, gVar.ae.floatValue(), gVar.j, gVar.xt, r(), f, tl())) != null) {
            return pointF;
        }
        if (this.ae != gVar) {
            this.m.setPath(pathXt, false);
            this.ae = gVar;
        }
        PathMeasure pathMeasure = this.m;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.up, null);
        PointF pointF2 = this.r;
        float[] fArr = this.up;
        pointF2.set(fArr[0], fArr[1]);
        return this.r;
    }
}
