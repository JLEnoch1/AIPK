package defpackage;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes4.dex */
public class r02 extends Scroller {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Interpolator f25772b = new Interpolator() { // from class: q02
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return r02.b(f);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25773a;

    public r02(Context context) {
        this(context, f25772b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float b(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }

    public void c(boolean z) {
        this.f25773a = z;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (this.f25773a) {
            super.startScroll(i, i2, i3, i4, 0);
        } else {
            super.startScroll(i, i2, i3, i4, i5);
        }
    }

    public r02(Context context, Interpolator interpolator) {
        super(context, interpolator);
    }
}
