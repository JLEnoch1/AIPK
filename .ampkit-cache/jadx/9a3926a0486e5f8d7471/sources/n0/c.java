package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c extends l {
    private static final String[] O = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property P = new b(PointF.class, "boundsOrigin");
    private static final Property Q = new C0196c(PointF.class, "topLeft");
    private static final Property R = new d(PointF.class, "bottomRight");
    private static final Property S = new e(PointF.class, "bottomRight");
    private static final Property T = new f(PointF.class, "topLeft");
    private static final Property U = new g(PointF.class, "position");
    private static n0.j V = new n0.j();
    private int[] L = new int[2];
    private boolean M = false;
    private boolean N = false;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f12268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f12270d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f6) {
            this.f12267a = viewGroup;
            this.f12268b = bitmapDrawable;
            this.f12269c = view;
            this.f12270d = f6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a0.b(this.f12267a).d(this.f12268b);
            a0.g(this.f12269c, this.f12270d);
        }
    }

    static class b extends Property {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f12272a;

        b(Class cls, String str) {
            super(cls, str);
            this.f12272a = new Rect();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f12272a);
            Rect rect = this.f12272a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f12272a);
            this.f12272a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f12272a);
        }
    }

    /* JADX INFO: renamed from: n0.c$c, reason: collision with other inner class name */
    static class C0196c extends Property {
        C0196c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    static class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    static class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            a0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    static class f extends Property {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            a0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    static class g extends Property {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            a0.f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f12273a;
        private k mViewBounds;

        h(k kVar) {
            this.f12273a = kVar;
            this.mViewBounds = kVar;
        }
    }

    class i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f12276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f12277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f12279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f12280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f12281g;

        i(View view, Rect rect, int i6, int i7, int i8, int i9) {
            this.f12276b = view;
            this.f12277c = rect;
            this.f12278d = i6;
            this.f12279e = i7;
            this.f12280f = i8;
            this.f12281g = i9;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12275a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f12275a) {
                return;
            }
            e0.b0.r0(this.f12276b, this.f12277c);
            a0.f(this.f12276b, this.f12278d, this.f12279e, this.f12280f, this.f12281g);
        }
    }

    class j extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f12283a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12284b;

        j(ViewGroup viewGroup) {
            this.f12284b = viewGroup;
        }

        @Override // n0.m, n0.l.f
        public void a(l lVar) {
            x.c(this.f12284b, true);
        }

        @Override // n0.l.f
        public void b(l lVar) {
            if (!this.f12283a) {
                x.c(this.f12284b, false);
            }
            lVar.O(this);
        }

        @Override // n0.m, n0.l.f
        public void c(l lVar) {
            x.c(this.f12284b, false);
        }

        @Override // n0.m, n0.l.f
        public void e(l lVar) {
            x.c(this.f12284b, false);
            this.f12283a = true;
        }
    }

    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f12289d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f12290e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12291f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f12292g;

        k(View view) {
            this.f12290e = view;
        }

        private void b() {
            a0.f(this.f12290e, this.f12286a, this.f12287b, this.f12288c, this.f12289d);
            this.f12291f = 0;
            this.f12292g = 0;
        }

        void a(PointF pointF) {
            this.f12288c = Math.round(pointF.x);
            this.f12289d = Math.round(pointF.y);
            int i6 = this.f12292g + 1;
            this.f12292g = i6;
            if (this.f12291f == i6) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f12286a = Math.round(pointF.x);
            this.f12287b = Math.round(pointF.y);
            int i6 = this.f12291f + 1;
            this.f12291f = i6;
            if (i6 == this.f12292g) {
                b();
            }
        }
    }

    private void b0(s sVar) {
        View view = sVar.f12386b;
        if (!e0.b0.R(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        sVar.f12385a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        sVar.f12385a.put("android:changeBounds:parent", sVar.f12386b.getParent());
        if (this.N) {
            sVar.f12386b.getLocationInWindow(this.L);
            sVar.f12385a.put("android:changeBounds:windowX", Integer.valueOf(this.L[0]));
            sVar.f12385a.put("android:changeBounds:windowY", Integer.valueOf(this.L[1]));
        }
        if (this.M) {
            sVar.f12385a.put("android:changeBounds:clip", e0.b0.u(view));
        }
    }

    private boolean c0(View view, View view2) {
        if (!this.N) {
            return true;
        }
        s sVarS = s(view, true);
        if (sVarS == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == sVarS.f12386b) {
            return true;
        }
        return false;
    }

    @Override // n0.l
    public String[] C() {
        return O;
    }

    @Override // n0.l
    public void f(s sVar) {
        b0(sVar);
    }

    @Override // n0.l
    public void i(s sVar) {
        b0(sVar);
    }

    @Override // n0.l
    public Animator m(ViewGroup viewGroup, s sVar, s sVar2) {
        int i6;
        View view;
        int i7;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        Path pathA;
        Property property;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map map = sVar.f12385a;
        Map map2 = sVar2.f12385a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f12386b;
        if (!c0(viewGroup2, viewGroup3)) {
            int iIntValue = ((Integer) sVar.f12385a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) sVar.f12385a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) sVar2.f12385a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) sVar2.f12385a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.L);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(bitmapCreateBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            float fC = a0.c(view2);
            a0.g(view2, 0.0f);
            a0.b(viewGroup).b(bitmapDrawable);
            n0.g gVarU = u();
            int[] iArr = this.L;
            int i8 = iArr[0];
            int i9 = iArr[1];
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, n0.h.a(P, gVarU.a(iIntValue - i8, iIntValue2 - i9, iIntValue3 - i8, iIntValue4 - i9)));
            objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fC));
            return objectAnimatorOfPropertyValuesHolder;
        }
        Rect rect2 = (Rect) sVar.f12385a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) sVar2.f12385a.get("android:changeBounds:bounds");
        int i10 = rect2.left;
        int i11 = rect3.left;
        int i12 = rect2.top;
        int i13 = rect3.top;
        int i14 = rect2.right;
        int i15 = rect3.right;
        int i16 = rect2.bottom;
        int i17 = rect3.bottom;
        int i18 = i14 - i10;
        int i19 = i16 - i12;
        int i20 = i15 - i11;
        int i21 = i17 - i13;
        Rect rect4 = (Rect) sVar.f12385a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) sVar2.f12385a.get("android:changeBounds:clip");
        if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
            i6 = 0;
        } else {
            i6 = (i10 == i11 && i12 == i13) ? 0 : 1;
            if (i14 != i15 || i16 != i17) {
                i6++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i6++;
        }
        if (i6 <= 0) {
            return null;
        }
        if (this.M) {
            view = view2;
            a0.f(view, i10, i12, Math.max(i18, i20) + i10, Math.max(i19, i21) + i12);
            ObjectAnimator objectAnimatorA = (i10 == i11 && i12 == i13) ? null : n0.f.a(view, U, u().a(i10, i12, i11, i13));
            if (rect4 == null) {
                i7 = 0;
                rect = new Rect(0, 0, i18, i19);
            } else {
                i7 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i7, i7, i20, i21) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                e0.b0.r0(view, rect);
                n0.j jVar = V;
                Object[] objArr = new Object[2];
                objArr[i7] = rect;
                objArr[1] = rect6;
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", jVar, objArr);
                objectAnimatorOfObject.addListener(new i(view, rect5, i11, i13, i15, i17));
                objectAnimator = objectAnimatorOfObject;
            }
            animatorC = r.c(objectAnimatorA, objectAnimator);
        } else {
            view = view2;
            a0.f(view, i10, i12, i14, i16);
            if (i6 == 2) {
                if (i18 == i20 && i19 == i21) {
                    pathA = u().a(i10, i12, i11, i13);
                    property = U;
                } else {
                    k kVar = new k(view);
                    ObjectAnimator objectAnimatorA2 = n0.f.a(kVar, Q, u().a(i10, i12, i11, i13));
                    ObjectAnimator objectAnimatorA3 = n0.f.a(kVar, R, u().a(i14, i16, i15, i17));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                    animatorSet.addListener(new h(kVar));
                    animatorC = animatorSet;
                }
            } else if (i10 == i11 && i12 == i13) {
                pathA = u().a(i14, i16, i15, i17);
                property = S;
            } else {
                pathA = u().a(i10, i12, i11, i13);
                property = T;
            }
            animatorC = n0.f.a(view, property, pathA);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            x.c(viewGroup4, true);
            a(new j(viewGroup4));
        }
        return animatorC;
    }
}
