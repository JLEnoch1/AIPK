package v0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import s0.h;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Paint f14081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Paint f14082n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f14083o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.flask.colorpicker.a f14084p;

    public c(Context context) {
        super(context);
        this.f14081m = t0.d.c().a();
        this.f14082n = t0.d.c().a();
        this.f14083o = t0.d.c().b(-1).f(PorterDuff.Mode.CLEAR).a();
    }

    @Override // v0.a
    protected void b(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        float[] fArr = new float[3];
        Color.colorToHSV(this.f14080l, fArr);
        int iMax = Math.max(2, width / 256);
        int i6 = 0;
        while (i6 <= width) {
            float f6 = i6;
            fArr[2] = f6 / (width - 1);
            this.f14081m.setColor(Color.HSVToColor(fArr));
            i6 += iMax;
            canvas.drawRect(f6, 0.0f, i6, height, this.f14081m);
        }
    }

    @Override // v0.a
    protected void c(Canvas canvas, float f6, float f7) {
        this.f14082n.setColor(h.c(this.f14080l, this.f14068i));
        if (this.f14069j) {
            canvas.drawCircle(f6, f7, this.f14066g, this.f14083o);
        }
        canvas.drawCircle(f6, f7, this.f14066g * 0.75f, this.f14082n);
    }

    @Override // v0.a
    protected void f(float f6) {
        com.flask.colorpicker.a aVar = this.f14084p;
        if (aVar != null) {
            aVar.setLightness(f6);
        }
    }

    public void setColor(int i6) {
        this.f14080l = i6;
        this.f14068i = h.f(i6);
        if (this.f14063d != null) {
            g();
            invalidate();
        }
    }

    public void setColorPicker(com.flask.colorpicker.a aVar) {
        this.f14084p = aVar;
    }
}
