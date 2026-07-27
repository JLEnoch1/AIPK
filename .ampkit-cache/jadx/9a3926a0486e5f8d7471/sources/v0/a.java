package v0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import s0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Bitmap f14061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Canvas f14062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Bitmap f14063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Canvas f14064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f14065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f14066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f14067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float f14068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f14069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14070k;

    public a(Context context) {
        super(context);
        this.f14066g = 20;
        this.f14067h = 5;
        this.f14068i = 1.0f;
        this.f14069j = false;
        this.f14070k = false;
        e(context, null);
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, g.f13365a, 0, 0);
        try {
            this.f14070k = typedArrayObtainStyledAttributes.getBoolean(g.f13366b, this.f14070k);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    protected void a() {
        int width;
        int height;
        if (this.f14070k) {
            width = getHeight();
            height = getWidth();
        } else {
            width = getWidth();
            height = getHeight();
        }
        this.f14063d = Bitmap.createBitmap(Math.max(width - (this.f14065f * 2), 1), this.f14067h, Bitmap.Config.ARGB_8888);
        this.f14064e = new Canvas(this.f14063d);
        Bitmap bitmap = this.f14061b;
        if (bitmap != null && bitmap.getWidth() == width && this.f14061b.getHeight() == height) {
            return;
        }
        Bitmap bitmap2 = this.f14061b;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f14061b = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f14062c = new Canvas(this.f14061b);
    }

    protected abstract void b(Canvas canvas);

    protected abstract void c(Canvas canvas, float f6, float f7);

    protected int d(int i6) {
        return getResources().getDimensionPixelSize(i6);
    }

    protected abstract void f(float f6);

    protected void g() {
        this.f14066g = d(s0.d.f13357c);
        this.f14067h = d(s0.d.f13356b);
        this.f14065f = this.f14066g;
        if (this.f14063d == null) {
            a();
        }
        b(this.f14064e);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int height;
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.f14070k) {
            width = getHeight();
            height = getWidth();
            canvas.rotate(-90.0f);
            canvas.translate(-width, 0.0f);
        } else {
            width = getWidth();
            height = getHeight();
        }
        if (this.f14063d == null || (canvas2 = this.f14062c) == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f14062c.drawBitmap(this.f14063d, this.f14065f, (height - r4.getHeight()) / 2, (Paint) null);
        c(this.f14062c, this.f14066g + (this.f14068i * (width - (r3 * 2))), height / 2.0f);
        canvas.drawBitmap(this.f14061b, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != 0) {
            i6 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i6) : 0;
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        if (mode2 != 0) {
            i7 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? View.MeasureSpec.getSize(i7) : 0;
        }
        setMeasuredDimension(i6, i7);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float fMax;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.f14063d != null) {
                this.f14068i = this.f14070k ? 1.0f - ((motionEvent.getY() - this.f14065f) / this.f14063d.getWidth()) : (motionEvent.getX() - this.f14065f) / this.f14063d.getWidth();
                fMax = Math.max(0.0f, Math.min(this.f14068i, 1.0f));
                this.f14068i = fMax;
                f(fMax);
                invalidate();
            }
        } else if (action == 1) {
            fMax = this.f14068i;
            f(fMax);
            invalidate();
        } else if (action == 2) {
        }
        return true;
    }

    public void setOnValueChangedListener(d dVar) {
    }

    public void setShowBorder(boolean z5) {
        this.f14069j = z5;
    }
}
