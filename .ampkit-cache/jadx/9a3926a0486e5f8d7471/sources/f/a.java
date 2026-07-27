package f;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.t1;
import f.c;
import f.e;
import java.io.IOException;
import l.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class a extends f.e implements x.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f9848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f9849q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9850r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9851s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9852t;

    private static class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animatable f9853a;

        b(Animatable animatable) {
            super();
            this.f9853a = animatable;
        }

        @Override // f.a.g
        public void c() {
            this.f9853a.start();
        }

        @Override // f.a.g
        public void d() {
            this.f9853a.stop();
        }
    }

    static class c extends e.a {
        l.d K;
        h L;

        c(c cVar, a aVar, Resources resources) {
            h hVar;
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                hVar = cVar.L;
            } else {
                this.K = new l.d();
                hVar = new h();
            }
            this.L = hVar;
        }

        private static long D(int i6, int i7) {
            return ((long) i7) | (((long) i6) << 32);
        }

        int B(int[] iArr, Drawable drawable, int i6) {
            int iZ = super.z(iArr, drawable);
            this.L.i(iZ, Integer.valueOf(i6));
            return iZ;
        }

        int C(int i6, int i7, Drawable drawable, boolean z5) {
            int iA = super.a(drawable);
            long jD = D(i6, i7);
            long j6 = z5 ? 8589934592L : 0L;
            long j7 = iA;
            this.K.a(jD, Long.valueOf(j7 | j6));
            if (z5) {
                this.K.a(D(i7, i6), Long.valueOf(4294967296L | j7 | j6));
            }
            return iA;
        }

        int E(int i6) {
            if (i6 < 0) {
                return 0;
            }
            return ((Integer) this.L.f(i6, 0)).intValue();
        }

        int F(int[] iArr) {
            int iA = super.A(iArr);
            return iA >= 0 ? iA : super.A(StateSet.WILD_CARD);
        }

        int G(int i6, int i7) {
            return (int) ((Long) this.K.f(D(i6, i7), -1L)).longValue();
        }

        boolean H(int i6, int i7) {
            return (((Long) this.K.f(D(i6, i7), -1L)).longValue() & 4294967296L) != 0;
        }

        boolean I(int i6, int i7) {
            return (((Long) this.K.f(D(i6, i7), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // f.e.a, f.c.AbstractC0161c
        void r() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.b f9854a;

        d(androidx.vectordrawable.graphics.drawable.b bVar) {
            super();
            this.f9854a = bVar;
        }

        @Override // f.a.g
        public void c() {
            this.f9854a.start();
        }

        @Override // f.a.g
        public void d() {
            this.f9854a.stop();
        }
    }

    private static class e extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ObjectAnimator f9855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f9856b;

        e(AnimationDrawable animationDrawable, boolean z5, boolean z6) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i6 = z5 ? numberOfFrames - 1 : 0;
            int i7 = z5 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z5);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i6, i7);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(fVar.a());
            objectAnimatorOfInt.setInterpolator(fVar);
            this.f9856b = z6;
            this.f9855a = objectAnimatorOfInt;
        }

        @Override // f.a.g
        public boolean a() {
            return this.f9856b;
        }

        @Override // f.a.g
        public void b() {
            this.f9855a.reverse();
        }

        @Override // f.a.g
        public void c() {
            this.f9855a.start();
        }

        @Override // f.a.g
        public void d() {
            this.f9855a.cancel();
        }
    }

    private static class f implements TimeInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f9857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9859c;

        f(AnimationDrawable animationDrawable, boolean z5) {
            b(animationDrawable, z5);
        }

        int a() {
            return this.f9859c;
        }

        int b(AnimationDrawable animationDrawable, boolean z5) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f9858b = numberOfFrames;
            int[] iArr = this.f9857a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f9857a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f9857a;
            int i6 = 0;
            for (int i7 = 0; i7 < numberOfFrames; i7++) {
                int duration = animationDrawable.getDuration(z5 ? (numberOfFrames - i7) - 1 : i7);
                iArr2[i7] = duration;
                i6 += duration;
            }
            this.f9859c = i6;
            return i6;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            int i6 = (int) ((f6 * this.f9859c) + 0.5f);
            int i7 = this.f9858b;
            int[] iArr = this.f9857a;
            int i8 = 0;
            while (i8 < i7) {
                int i9 = iArr[i8];
                if (i6 < i9) {
                    break;
                }
                i6 -= i9;
                i8++;
            }
            return (i8 / i7) + (i8 < i7 ? i6 / this.f9859c : 0.0f);
        }
    }

    private static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public static a l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.m(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    p(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    q(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void o() {
        onStateChange(getState());
    }

    private int p(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayK = v.h.k(resources, theme, attributeSet, g.b.f10137h);
        int resourceId = typedArrayK.getResourceId(g.b.f10138i, 0);
        int resourceId2 = typedArrayK.getResourceId(g.b.f10139j, -1);
        Drawable drawableJ = resourceId2 > 0 ? t1.h().j(context, resourceId2) : null;
        typedArrayK.recycle();
        int[] iArrJ = j(attributeSet);
        if (drawableJ == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableJ = xmlPullParser.getName().equals("vector") ? androidx.vectordrawable.graphics.drawable.g.c(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableJ != null) {
            return this.f9848p.B(iArrJ, drawableJ, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayK = v.h.k(resources, theme, attributeSet, g.b.f10140k);
        int resourceId = typedArrayK.getResourceId(g.b.f10143n, -1);
        int resourceId2 = typedArrayK.getResourceId(g.b.f10142m, -1);
        int resourceId3 = typedArrayK.getResourceId(g.b.f10141l, -1);
        Drawable drawableJ = resourceId3 > 0 ? t1.h().j(context, resourceId3) : null;
        boolean z5 = typedArrayK.getBoolean(g.b.f10144o, false);
        typedArrayK.recycle();
        if (drawableJ == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableJ = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.b.a(context, resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableJ == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f9848p.C(resourceId, resourceId2, drawableJ, z5);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    private boolean r(int i6) {
        int iC;
        int iG;
        g bVar;
        g gVar = this.f9849q;
        if (gVar == null) {
            iC = c();
        } else {
            if (i6 == this.f9850r) {
                return true;
            }
            if (i6 == this.f9851s && gVar.a()) {
                gVar.b();
                this.f9850r = this.f9851s;
                this.f9851s = i6;
                return true;
            }
            iC = this.f9850r;
            gVar.d();
        }
        this.f9849q = null;
        this.f9851s = -1;
        this.f9850r = -1;
        c cVar = this.f9848p;
        int iE = cVar.E(iC);
        int iE2 = cVar.E(i6);
        if (iE2 == 0 || iE == 0 || (iG = cVar.G(iE, iE2)) < 0) {
            return false;
        }
        boolean zI = cVar.I(iE, iE2);
        g(iG);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.H(iE, iE2), zI);
        } else {
            if (!(current instanceof androidx.vectordrawable.graphics.drawable.b)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((androidx.vectordrawable.graphics.drawable.b) current);
        }
        bVar.c();
        this.f9849q = bVar;
        this.f9851s = iC;
        this.f9850r = i6;
        return true;
    }

    private void s(TypedArray typedArray) {
        c cVar = this.f9848p;
        cVar.f9877d |= typedArray.getChangingConfigurations();
        cVar.x(typedArray.getBoolean(g.b.f10133d, cVar.f9882i));
        cVar.t(typedArray.getBoolean(g.b.f10134e, cVar.f9885l));
        cVar.u(typedArray.getInt(g.b.f10135f, cVar.A));
        cVar.v(typedArray.getInt(g.b.f10136g, cVar.B));
        setDither(typedArray.getBoolean(g.b.f10131b, cVar.f9897x));
    }

    @Override // f.e, f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // f.e, f.c
    void h(c.AbstractC0161c abstractC0161c) {
        super.h(abstractC0161c);
        if (abstractC0161c instanceof c) {
            this.f9848p = (c) abstractC0161c;
        }
    }

    @Override // f.c, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f9849q;
        if (gVar != null) {
            gVar.d();
            this.f9849q = null;
            g(this.f9850r);
            this.f9850r = -1;
            this.f9851s = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // f.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public c b() {
        return new c(this.f9848p, this, null);
    }

    public void m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayK = v.h.k(resources, theme, attributeSet, g.b.f10130a);
        setVisible(typedArrayK.getBoolean(g.b.f10132c, true), true);
        s(typedArrayK);
        i(resources);
        typedArrayK.recycle();
        n(context, resources, xmlPullParser, attributeSet, theme);
        o();
    }

    @Override // f.e, f.c, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f9852t && super.mutate() == this) {
            this.f9848p.r();
            this.f9852t = true;
        }
        return this;
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i6) {
        return super.onLayoutDirectionChanged(i6);
    }

    @Override // f.e, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int iF = this.f9848p.F(iArr);
        boolean z5 = iF != c() && (r(iF) || g(iF));
        Drawable current = getCurrent();
        return current != null ? z5 | current.setState(iArr) : z5;
    }

    @Override // f.c, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        super.scheduleDrawable(drawable, runnable, j6);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i6) {
        super.setAlpha(i6);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z5) {
        super.setAutoMirrored(z5);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z5) {
        super.setDither(z5);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f6, float f7) {
        super.setHotspot(f6, f7);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i6, int i7, int i8, int i9) {
        super.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        g gVar = this.f9849q;
        if (gVar != null && (visible || z6)) {
            if (z5) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // f.c, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    a(c cVar, Resources resources) {
        super(null);
        this.f9850r = -1;
        this.f9851s = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
