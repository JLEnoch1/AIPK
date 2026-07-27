package g3;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f10676i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f10677j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f10678k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f10679l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f10680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f10681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f10682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f10686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f10687h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i6, float f6, float f7) {
        boolean z5 = f7 < 0.0f;
        Path path = this.f10686g;
        if (z5) {
            int[] iArr = f10678k;
            iArr[0] = 0;
            iArr[1] = this.f10685f;
            iArr[2] = this.f10684e;
            iArr[3] = this.f10683d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f6, f7);
            path.close();
            float f8 = -i6;
            rectF.inset(f8, f8);
            int[] iArr2 = f10678k;
            iArr2[0] = 0;
            iArr2[1] = this.f10683d;
            iArr2[2] = this.f10684e;
            iArr2[3] = this.f10685f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f9 = 1.0f - (i6 / fWidth);
        float[] fArr = f10679l;
        fArr[1] = f9;
        fArr[2] = ((1.0f - f9) / 2.0f) + f9;
        this.f10681b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f10678k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z5) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f10687h);
        }
        canvas.drawArc(rectF, f6, f7, true, this.f10681b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i6) {
        rectF.bottom += i6;
        rectF.offset(0.0f, -i6);
        int[] iArr = f10676i;
        iArr[0] = this.f10685f;
        iArr[1] = this.f10684e;
        iArr[2] = this.f10683d;
        Paint paint = this.f10682c;
        float f6 = rectF.left;
        paint.setShader(new LinearGradient(f6, rectF.top, f6, rectF.bottom, iArr, f10677j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f10682c);
        canvas.restore();
    }

    public Paint c() {
        return this.f10680a;
    }

    public void d(int i6) {
        this.f10683d = w.a.h(i6, 68);
        this.f10684e = w.a.h(i6, 20);
        this.f10685f = w.a.h(i6, 0);
        this.f10680a.setColor(this.f10683d);
    }

    public a(int i6) {
        this.f10686g = new Path();
        this.f10687h = new Paint();
        this.f10680a = new Paint();
        d(i6);
        this.f10687h.setColor(0);
        Paint paint = new Paint(4);
        this.f10681b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f10682c = new Paint(paint);
    }
}
