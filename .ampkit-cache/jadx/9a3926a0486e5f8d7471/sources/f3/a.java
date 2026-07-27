package f3;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import h3.g;
import h3.k;
import h3.n;
import x.e;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements n, e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f10085b;

    static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f10086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f10087b;

        public b(b bVar) {
            this.f10086a = (g) bVar.f10086a.getConstantState().newDrawable();
            this.f10087b = bVar.f10087b;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(g gVar) {
            this.f10086a = gVar;
            this.f10087b = false;
        }
    }

    private a(b bVar) {
        this.f10085b = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f10085b = new b(this.f10085b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f10085b;
        if (bVar.f10087b) {
            bVar.f10086a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f10085b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f10085b.f10086a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f10085b.f10086a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f10085b.f10086a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zB = f3.b.b(iArr);
        b bVar = this.f10085b;
        if (bVar.f10087b == zB) {
            return zOnStateChange;
        }
        bVar.f10087b = zB;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f10085b.f10086a.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10085b.f10086a.setColorFilter(colorFilter);
    }

    @Override // h3.n
    public void setShapeAppearanceModel(k kVar) {
        this.f10085b.f10086a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        this.f10085b.f10086a.setTint(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10085b.f10086a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f10085b.f10086a.setTintMode(mode);
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }
}
