package e3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import u2.j;
import v.f;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f9693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f9694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f9695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f9696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f9702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f9703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f9704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f9705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f9707o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f9708p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Typeface f9709q;

    class a extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f9710a;

        a(f fVar) {
            this.f9710a = fVar;
        }

        @Override // v.f.a
        public void d(int i6) {
            d.this.f9708p = true;
            this.f9710a.a(i6);
        }

        @Override // v.f.a
        public void e(Typeface typeface) {
            d dVar = d.this;
            dVar.f9709q = Typeface.create(typeface, dVar.f9698f);
            d.this.f9708p = true;
            this.f9710a.b(d.this.f9709q, false);
        }
    }

    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextPaint f9712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f9713b;

        b(TextPaint textPaint, f fVar) {
            this.f9712a = textPaint;
            this.f9713b = fVar;
        }

        @Override // e3.f
        public void a(int i6) {
            this.f9713b.a(i6);
        }

        @Override // e3.f
        public void b(Typeface typeface, boolean z5) {
            d.this.l(this.f9712a, typeface);
            this.f9713b.b(typeface, z5);
        }
    }

    public d(Context context, int i6) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i6, j.f13945n4);
        this.f9706n = typedArrayObtainStyledAttributes.getDimension(j.f13951o4, 0.0f);
        this.f9693a = c.a(context, typedArrayObtainStyledAttributes, j.f13969r4);
        this.f9694b = c.a(context, typedArrayObtainStyledAttributes, j.f13975s4);
        this.f9695c = c.a(context, typedArrayObtainStyledAttributes, j.f13981t4);
        this.f9698f = typedArrayObtainStyledAttributes.getInt(j.f13963q4, 0);
        this.f9699g = typedArrayObtainStyledAttributes.getInt(j.f13957p4, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, j.f14017z4, j.f14011y4);
        this.f9707o = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f9697e = typedArrayObtainStyledAttributes.getString(iE);
        this.f9700h = typedArrayObtainStyledAttributes.getBoolean(j.A4, false);
        this.f9696d = c.a(context, typedArrayObtainStyledAttributes, j.f13987u4);
        this.f9701i = typedArrayObtainStyledAttributes.getFloat(j.f13993v4, 0.0f);
        this.f9702j = typedArrayObtainStyledAttributes.getFloat(j.f13999w4, 0.0f);
        this.f9703k = typedArrayObtainStyledAttributes.getFloat(j.f14005x4, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i6, j.S2);
        int i7 = j.T2;
        this.f9704l = typedArrayObtainStyledAttributes2.hasValue(i7);
        this.f9705m = typedArrayObtainStyledAttributes2.getFloat(i7, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f9709q == null && (str = this.f9697e) != null) {
            this.f9709q = Typeface.create(str, this.f9698f);
        }
        if (this.f9709q == null) {
            int i6 = this.f9699g;
            this.f9709q = i6 != 1 ? i6 != 2 ? i6 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f9709q = Typeface.create(this.f9709q, this.f9698f);
        }
    }

    private boolean i(Context context) {
        if (e.a()) {
            return true;
        }
        int i6 = this.f9707o;
        return (i6 != 0 ? v.f.a(context, i6) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f9709q;
    }

    public Typeface f(Context context) {
        if (this.f9708p) {
            return this.f9709q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceC = v.f.c(context, this.f9707o);
                this.f9709q = typefaceC;
                if (typefaceC != null) {
                    this.f9709q = Typeface.create(typefaceC, this.f9698f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e6) {
                Log.d("TextAppearance", "Error loading font " + this.f9697e, e6);
            }
        }
        d();
        this.f9708p = true;
        return this.f9709q;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        l(textPaint, e());
        h(context, new b(textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (i(context)) {
            f(context);
        } else {
            d();
        }
        int i6 = this.f9707o;
        if (i6 == 0) {
            this.f9708p = true;
        }
        if (this.f9708p) {
            fVar.b(this.f9709q, true);
            return;
        }
        try {
            v.f.e(context, i6, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f9708p = true;
            fVar.a(1);
        } catch (Exception e6) {
            Log.d("TextAppearance", "Error loading font " + this.f9697e, e6);
            this.f9708p = true;
            fVar.a(-3);
        }
    }

    public void j(Context context, TextPaint textPaint, f fVar) {
        k(context, textPaint, fVar);
        ColorStateList colorStateList = this.f9693a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f6 = this.f9703k;
        float f7 = this.f9701i;
        float f8 = this.f9702j;
        ColorStateList colorStateList2 = this.f9696d;
        textPaint.setShadowLayer(f6, f7, f8, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void k(Context context, TextPaint textPaint, f fVar) {
        if (i(context)) {
            l(textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void l(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i6 = (~typeface.getStyle()) & this.f9698f;
        textPaint.setFakeBoldText((i6 & 1) != 0);
        textPaint.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f9706n);
        if (this.f9704l) {
            textPaint.setLetterSpacing(this.f9705m);
        }
    }
}
