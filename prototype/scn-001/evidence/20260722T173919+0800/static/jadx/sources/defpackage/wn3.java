package defpackage;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Log;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class wn3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vn3 f27506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Interpolator f27507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27508c = -1;
    private long d = 2000;
    private int e = 0;
    private Map<String, b> f = new HashMap();

    class a extends b<Float> {
        public a(float[] fArr, Property property, Float[] fArr2) {
            super(fArr, property, fArr2);
        }
    }

    class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f27509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Property f27510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T[] f27511c;

        public b(float[] fArr, Property property, T[] tArr) {
            this.f27509a = fArr;
            this.f27510b = property;
            this.f27511c = tArr;
        }
    }

    class c extends b<Integer> {
        public c(float[] fArr, Property property, Integer[] numArr) {
            super(fArr, property, numArr);
        }
    }

    public wn3(vn3 vn3Var) {
        this.f27506a = vn3Var;
    }

    private void e(int i, int i2) {
        if (i != i2) {
            throw new IllegalStateException(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    private void f(float[] fArr, Property property, Float[] fArr2) {
        e(fArr.length, fArr2.length);
        this.f.put(property.getName(), new a(fArr, property, fArr2));
    }

    private void g(float[] fArr, Property property, Integer[] numArr) {
        e(fArr.length, numArr.length);
        this.f.put(property.getName(), new c(fArr, property, numArr));
    }

    public wn3 a(float[] fArr, Integer... numArr) {
        g(fArr, vn3.D, numArr);
        return this;
    }

    public ObjectAnimator b() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.f.size()];
        Iterator<Map.Entry<String, b>> it = this.f.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            b value = it.next().getValue();
            float[] fArr = value.f27509a;
            Keyframe[] keyframeArr = new Keyframe[fArr.length];
            int i2 = this.e;
            float f = fArr[i2];
            while (true) {
                int i3 = this.e;
                Object[] objArr = value.f27511c;
                if (i2 < objArr.length + i3) {
                    int i4 = i2 - i3;
                    int length = i2 % objArr.length;
                    float f2 = fArr[length] - f;
                    if (f2 < 0.0f) {
                        f2 += fArr[fArr.length - 1];
                    }
                    if (value instanceof c) {
                        keyframeArr[i4] = Keyframe.ofInt(f2, ((Integer) objArr[length]).intValue());
                    } else if (value instanceof a) {
                        keyframeArr[i4] = Keyframe.ofFloat(f2, ((Float) objArr[length]).floatValue());
                    } else {
                        keyframeArr[i4] = Keyframe.ofObject(f2, objArr[length]);
                    }
                    i2++;
                }
            }
            propertyValuesHolderArr[i] = PropertyValuesHolder.ofKeyframe(value.f27510b, keyframeArr);
            i++;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f27506a, propertyValuesHolderArr);
        objectAnimatorOfPropertyValuesHolder.setDuration(this.d);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(this.f27508c);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(this.f27507b);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public wn3 c(long j) {
        this.d = j;
        return this;
    }

    public wn3 d(float... fArr) {
        h(it1.a(fArr));
        return this;
    }

    public wn3 h(Interpolator interpolator) {
        this.f27507b = interpolator;
        return this;
    }

    public wn3 i(float[] fArr, Integer... numArr) {
        g(fArr, vn3.u, numArr);
        return this;
    }

    public wn3 j(float[] fArr, Integer... numArr) {
        g(fArr, vn3.t, numArr);
        return this;
    }

    public wn3 k(float[] fArr, Integer... numArr) {
        g(fArr, vn3.v, numArr);
        return this;
    }

    public wn3 l(float[] fArr, Float... fArr2) {
        f(fArr, vn3.C, fArr2);
        return this;
    }

    public wn3 m(float[] fArr, Float... fArr2) {
        f(fArr, vn3.B, fArr2);
        return this;
    }

    public wn3 n(int i) {
        if (i < 0) {
            Log.w("SpriteAnimatorBuilder", "startFrame should always be non-negative");
            i = 0;
        }
        this.e = i;
        return this;
    }

    public wn3 o(float[] fArr, Float... fArr2) {
        f(fArr, vn3.y, fArr2);
        return this;
    }

    public wn3 p(float[] fArr, Float... fArr2) {
        f(fArr, vn3.z, fArr2);
        return this;
    }
}
