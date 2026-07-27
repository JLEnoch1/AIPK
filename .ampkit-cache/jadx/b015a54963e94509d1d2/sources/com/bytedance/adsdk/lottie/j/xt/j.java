package com.bytedance.adsdk.lottie.j.xt;

import android.view.animation.Interpolator;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j<K, A> {
    protected com.bytedance.adsdk.lottie.m.cw<A> cw;
    private final cw<K> up;
    final List<InterfaceC0194j> j = new ArrayList(1);
    private boolean r = false;
    protected float xt = 0.0f;
    private A m = null;
    private float ae = -1.0f;
    private float tl = -1.0f;

    private interface cw<T> {
        @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
        float cw();

        boolean j();

        boolean j(float f);

        @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
        float r();

        com.bytedance.adsdk.lottie.m.j<T> xt();

        boolean xt(float f);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.j.xt.j$j, reason: collision with other inner class name */
    public interface InterfaceC0194j {
        void j();
    }

    private static final class r<T> implements cw<T> {
        private final List<? extends com.bytedance.adsdk.lottie.m.j<T>> j;
        private com.bytedance.adsdk.lottie.m.j<T> cw = null;
        private float r = -1.0f;
        private com.bytedance.adsdk.lottie.m.j<T> xt = cw(0.0f);

        r(List<? extends com.bytedance.adsdk.lottie.m.j<T>> list) {
            this.j = list;
        }

        private com.bytedance.adsdk.lottie.m.j<T> cw(float f) {
            com.bytedance.adsdk.lottie.m.j<T> jVar = this.j.get(r0.size() - 1);
            if (f >= jVar.cw()) {
                return jVar;
            }
            for (int size = this.j.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.lottie.m.j<T> jVar2 = this.j.get(size);
                if (this.xt != jVar2 && jVar2.j(f)) {
                    return jVar2;
                }
            }
            return this.j.get(0);
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean j() {
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean j(float f) {
            if (this.xt.j(f)) {
                return !this.xt.up();
            }
            this.xt = cw(f);
            return true;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public float r() {
            return this.j.get(r0.size() - 1).r();
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public com.bytedance.adsdk.lottie.m.j<T> xt() {
            return this.xt;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean xt(float f) {
            com.bytedance.adsdk.lottie.m.j<T> jVar = this.cw;
            com.bytedance.adsdk.lottie.m.j<T> jVar2 = this.xt;
            if (jVar == jVar2 && this.r == f) {
                return true;
            }
            this.cw = jVar2;
            this.r = f;
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public float cw() {
            return this.j.get(0).cw();
        }
    }

    private static final class up<T> implements cw<T> {
        private final com.bytedance.adsdk.lottie.m.j<T> j;
        private float xt = -1.0f;

        up(List<? extends com.bytedance.adsdk.lottie.m.j<T>> list) {
            this.j = list.get(0);
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public float cw() {
            return this.j.cw();
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean j() {
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean j(float f) {
            return !this.j.up();
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public float r() {
            return this.j.r();
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public com.bytedance.adsdk.lottie.m.j<T> xt() {
            return this.j;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean xt(float f) {
            if (this.xt == f) {
                return true;
            }
            this.xt = f;
            return false;
        }
    }

    private static final class xt<T> implements cw<T> {
        private xt() {
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public float cw() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean j() {
            return true;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean j(float f) {
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public float r() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public com.bytedance.adsdk.lottie.m.j<T> xt() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.lottie.j.xt.j.cw
        public boolean xt(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    j(List<? extends com.bytedance.adsdk.lottie.m.j<K>> list) {
        this.up = j(list);
    }

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    private float g() {
        if (this.ae == -1.0f) {
            this.ae = this.up.cw();
        }
        return this.ae;
    }

    public A ae() {
        float fR = r();
        if (this.cw == null && this.up.xt(fR)) {
            return this.m;
        }
        com.bytedance.adsdk.lottie.m.j<K> jVarCw = cw();
        Interpolator interpolator = jVarCw.r;
        A aJ = (interpolator == null || jVarCw.up == null) ? j(jVarCw, up()) : j(jVarCw, fR, interpolator.getInterpolation(fR), jVarCw.up.getInterpolation(fR));
        this.m = aJ;
        return aJ;
    }

    protected com.bytedance.adsdk.lottie.m.j<K> cw() {
        com.bytedance.adsdk.lottie.up.j("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.lottie.m.j<K> jVarXt = this.up.xt();
        com.bytedance.adsdk.lottie.up.xt("BaseKeyframeAnimation#getCurrentKeyframe");
        return jVarXt;
    }

    abstract A j(com.bytedance.adsdk.lottie.m.j<K> jVar, float f);

    public void j() {
        this.r = true;
    }

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    float m() {
        if (this.tl == -1.0f) {
            this.tl = this.up.r();
        }
        return this.tl;
    }

    float r() {
        if (this.r) {
            return 0.0f;
        }
        com.bytedance.adsdk.lottie.m.j<K> jVarCw = cw();
        if (jVarCw.up()) {
            return 0.0f;
        }
        return (this.xt - jVarCw.cw()) / (jVarCw.r() - jVarCw.cw());
    }

    public float tl() {
        return this.xt;
    }

    protected float up() {
        com.bytedance.adsdk.lottie.m.j<K> jVarCw = cw();
        if (jVarCw == null || jVarCw.up()) {
            return 0.0f;
        }
        return jVarCw.cw.getInterpolation(r());
    }

    public void xt() {
        for (int i = 0; i < this.j.size(); i++) {
            this.j.get(i).j();
        }
    }

    public void j(InterfaceC0194j interfaceC0194j) {
        this.j.add(interfaceC0194j);
    }

    public void j(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        if (this.up.j()) {
            return;
        }
        if (f < g()) {
            f = g();
        } else if (f > m()) {
            f = m();
        }
        if (f == this.xt) {
            return;
        }
        this.xt = f;
        if (this.up.j(f)) {
            xt();
        }
    }

    protected A j(com.bytedance.adsdk.lottie.m.j<K> jVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> cw<T> j(List<? extends com.bytedance.adsdk.lottie.m.j<T>> list) {
        if (list.isEmpty()) {
            return new xt();
        }
        if (list.size() == 1) {
            return new up(list);
        }
        return new r(list);
    }
}
