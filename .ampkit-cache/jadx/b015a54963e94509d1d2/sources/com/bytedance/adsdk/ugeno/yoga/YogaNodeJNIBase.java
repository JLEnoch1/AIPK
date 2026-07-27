package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@com.bytedance.adsdk.ugeno.yoga.j.j
public abstract class YogaNodeJNIBase extends oq implements Cloneable {
    private boolean ae;

    @com.bytedance.adsdk.ugeno.yoga.j.j
    private float[] arr;
    private List<YogaNodeJNIBase> cw;
    protected long j;
    private Object m;

    @com.bytedance.adsdk.ugeno.yoga.j.j
    private int mLayoutDirection;
    private ae r;
    private xt up;
    private YogaNodeJNIBase xt;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.ae = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.j = j;
    }

    @com.bytedance.adsdk.ugeno.yoga.j.j
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.cw;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i);
        this.cw.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.xt = this;
        return yogaNodeJNIBase.j;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void ae(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.j, f);
    }

    @com.bytedance.adsdk.ugeno.yoga.j.j
    public final float baseline(float f, float f2) {
        return this.up.j(this, f, f2);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase j(int i) {
        List<YogaNodeJNIBase> list = this.cw;
        if (list != null) {
            return list.get(i);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void g(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void m(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.j, f);
    }

    @com.bytedance.adsdk.ugeno.yoga.j.j
    public final long measure(float f, int i, float f2, int i2) {
        if (vl()) {
            return this.r.j(this, f, tl.j(i), f2, tl.j(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void oq(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    /* JADX INFO: renamed from: qv, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase xt() {
        return this.xt;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase xt(int i) {
        List<YogaNodeJNIBase> list = this.cw;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i);
        yogaNodeJNIBaseRemove.xt = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.j, yogaNodeJNIBaseRemove.j);
        return yogaNodeJNIBaseRemove;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void tl(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void up(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void vl(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public float ae() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public float g() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public int j() {
        List<YogaNodeJNIBase> list = this.cw;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public float m() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public Object oq() {
        return this.m;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void qv(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public float tl() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void up() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.j);
    }

    public boolean vl() {
        return this.r != null;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(oq oqVar, int i) {
        if (oqVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) oqVar;
            if (yogaNodeJNIBase.xt == null) {
                if (this.cw == null) {
                    this.cw = new ArrayList(4);
                }
                this.cw.add(i, yogaNodeJNIBase);
                yogaNodeJNIBase.xt = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.j, yogaNodeJNIBase.j, i);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void xt(j jVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.j, jVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void cw(j jVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.j, jVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void xt(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void cw(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void xt(r rVar, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.j, rVar.j(), f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void cw() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.j);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void r(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.j, f);
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void cw(r rVar, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.j, rVar.j(), f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void r() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.j);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public int j(oq oqVar) {
        List<YogaNodeJNIBase> list = this.cw;
        if (list == null) {
            return -1;
        }
        return list.indexOf(oqVar);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(float f, float f2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            List<YogaNodeJNIBase> list = ((YogaNodeJNIBase) arrayList.get(i)).cw;
            if (list != null) {
                Iterator<YogaNodeJNIBase> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].j;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.j, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(cw cwVar) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.j, cwVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(up upVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.j, upVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(m mVar) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.j, mVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(j jVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.j, jVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(jy jyVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.j, jyVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(ws wsVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.j, wsVar.j());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.j, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(r rVar, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.j, rVar.j(), f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(ae aeVar) {
        this.r = aeVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.j, aeVar != null);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(boolean z) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.j, z);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.oq
    public void j(Object obj) {
        this.m = obj;
    }
}
