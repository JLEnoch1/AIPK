package v0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import s0.h;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Paint f14072m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Paint f14073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f14074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f14075p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f14076q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Bitmap f14077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Canvas f14078s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.flask.colorpicker.a f14079t;

    public b(Context context) {
        super(context);
        this.f14072m = t0.d.c().a();
        this.f14073n = t0.d.c().a();
        this.f14074o = t0.d.c().a();
        this.f14075p = t0.d.c().b(-1).f(PorterDuff.Mode.CLEAR).a();
        this.f14076q = t0.d.c().a();
    }

    @Override // v0.a
    protected void a() {
        super.a();
        this.f14072m.setShader(t0.d.b(this.f14067h * 2));
        this.f14077r = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        this.f14078s = new Canvas(this.f14077r);
    }

    @Override // v0.a
    protected void b(Canvas canvas) {
        int width = canvas.getWidth();
        float height = canvas.getHeight();
        canvas.drawRect(0.0f, 0.0f, width, height, this.f14072m);
        int iMax = Math.max(2, width / 256);
        int i6 = 0;
        while (i6 <= width) {
            float f6 = i6;
            this.f14073n.setColor(this.f14071l);
            this.f14073n.setAlpha(Math.round((f6 / (width - 1)) * 255.0f));
            i6 += iMax;
            canvas.drawRect(f6, 0.0f, i6, height, this.f14073n);
        }
    }

    @Override // v0.a
    protected void c(Canvas canvas, float f6, float f7) {
        this.f14074o.setColor(this.f14071l);
        this.f14074o.setAlpha(Math.round(this.f14068i * 255.0f));
        if (this.f14069j) {
            canvas.drawCircle(f6, f7, this.f14066g, this.f14075p);
        }
        if (this.f14068i >= 1.0f) {
            canvas.drawCircle(f6, f7, this.f14066g * 0.75f, this.f14074o);
            return;
        }
        this.f14078s.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f14078s.drawCircle(f6, f7, (this.f14066g * 0.75f) + 4.0f, this.f14072m);
        this.f14078s.drawCircle(f6, f7, (this.f14066g * 0.75f) + 4.0f, this.f14074o);
        Paint paintA = t0.d.c().b(-1).e(Paint.Style.STROKE).d(6.0f).f(PorterDuff.Mode.CLEAR).a();
        this.f14076q = paintA;
        this.f14078s.drawCircle(f6, f7, (this.f14066g * 0.75f) + (paintA.getStrokeWidth() / 2.0f), this.f14076q);
        canvas.drawBitmap(this.f14077r, 0.0f, 0.0f, (Paint) null);
    }

    @Override // v0.a
    protected void f(float f6) {
        com.flask.colorpicker.a aVar = this.f14079t;
        if (aVar != null) {
            aVar.setAlphaValue(f6);
        }
    }

    public void setColor(int i6) {
        this.f14071l = i6;
        this.f14068i = h.d(i6);
        if (this.f14063d != null) {
            g();
            invalidate();
        }
    }

    public void setColorPicker(com.flask.colorpicker.a aVar) {
        this.f14079t = aVar;
    }
}
