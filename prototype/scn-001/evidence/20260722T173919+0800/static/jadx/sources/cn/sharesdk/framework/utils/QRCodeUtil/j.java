package cn.sharesdk.framework.utils.QRCodeUtil;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.mob.MobSDK;
import com.mob.tools.utils.BitmapHelper;
import java.io.FileInputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private float C;
    private Bitmap G;
    private boolean H;
    private float[] J;
    private float[] K;
    private float[] L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Bitmap f2853a;
    private Point B = new Point();
    private int D = 400;
    private int E = 400;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Point f2854b = new Point();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Point f2855c = new Point(400, 400);
    protected String d = null;
    protected int e = 1;
    protected String f = null;
    protected boolean g = true;
    protected int h = 0;
    protected Bitmap i = null;
    protected Drawable j = null;
    protected String k = null;
    protected String l = null;
    protected int n = 6;
    protected boolean o = true;
    protected int p = 0;
    protected Bitmap q = null;
    protected Drawable r = null;
    protected String s = null;
    protected String t = null;
    protected int u = 6;
    protected boolean v = true;
    private boolean I = true;
    private int y = 400;
    private int w = 400;
    private int x = 400;
    private int z = 0;
    private int A = 80;
    protected int m = -1;
    private int F = ViewCompat.MEASURED_STATE_MASK;
    private k M = new k();

    public j() {
        e();
    }

    private void e() {
        Point point = this.f2855c;
        int i = point.x;
        Point point2 = this.f2854b;
        int i2 = i - point2.x;
        int i3 = point.y - point2.y;
        int iSqrt = (int) (Math.sqrt(((i2 * i2) + (i3 * i3)) * 2) / 2.0d);
        this.y = iSqrt;
        Point point3 = this.B;
        Point point4 = this.f2855c;
        int i4 = point4.x;
        Point point5 = this.f2854b;
        point3.x = (i4 + point5.x) / 2;
        point3.y = (point4.y + point5.y) / 2;
        this.A = (int) (((double) iSqrt) * 0.2d);
        this.C = (float) (Math.toDegrees(Math.atan2(i3, i2)) - 45.0d);
    }

    public void a(int i, int i2) {
        if (this.H) {
            return;
        }
        this.w = i;
        this.x = i2;
        this.I = true;
    }

    public void b(String str) {
        String str2;
        if (this.H) {
            return;
        }
        if (this.e == 2 && (str2 = this.f) != null && str2.equals(str)) {
            return;
        }
        this.f = str;
        this.e = 2;
        this.g = true;
        this.I = true;
    }

    public void c(String str, boolean z) {
        if (str == null || str.length() == 0 || this.H) {
            return;
        }
        if (z || this.u >= 4) {
            String str2 = this.s;
            if (str2 != null && str2.equals(str) && this.u == 4) {
                return;
            }
            this.s = str;
            this.u = 4;
            this.v = true;
            this.I = true;
        }
    }

    public void d(String str, boolean z) {
        if (str == null || str.length() == 0 || this.H) {
            return;
        }
        if (z || this.u >= 5) {
            String str2 = this.t;
            if (str2 != null && str2.equals(str) && this.u == 5) {
                return;
            }
            this.t = str;
            this.u = 5;
            this.v = true;
            this.I = true;
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        if (this.H) {
            return;
        }
        Point point = this.f2854b;
        point.x = i;
        point.y = i2;
        Point point2 = this.f2855c;
        point2.x = i3;
        point2.y = i4;
        e();
        this.I = true;
    }

    public void b(String str, boolean z) {
        if (str == null || str.length() == 0 || this.H) {
            return;
        }
        if (z || this.n >= 5) {
            String str2 = this.l;
            if (str2 != null && str2.equals(str) && this.n == 5) {
                return;
            }
            this.l = str;
            this.n = 5;
            this.o = true;
            this.I = true;
        }
    }

    private int d(int i, int i2) {
        float[] fArr = this.L;
        int width = (int) (i * fArr[0]);
        int height = (int) (i2 * fArr[1]);
        if (width >= this.q.getWidth()) {
            width = this.q.getWidth() - 1;
        }
        if (height >= this.q.getHeight()) {
            height = this.q.getHeight() - 1;
        }
        return this.q.getPixel(width, height);
    }

    public void c(int i) {
        if ((i >>> 24) == 0) {
            i |= ViewCompat.MEASURED_STATE_MASK;
        }
        if (this.H || this.F == i) {
            return;
        }
        this.F = i;
        this.I = true;
    }

    private int c(int i, int i2) {
        float[] fArr = this.K;
        if (fArr == null) {
            return this.F;
        }
        return this.G.getPixel((int) (i * fArr[0]), (int) (i2 * fArr[1]));
    }

    public void a(String str) {
        String str2;
        if (this.H) {
            return;
        }
        if (this.e == 1 && (str2 = this.d) != null && str2.equals(str)) {
            return;
        }
        this.d = str;
        this.e = 1;
        this.g = true;
        this.I = true;
    }

    public void b(int i) {
        if (i <= 0 || this.H) {
            return;
        }
        if (this.p == i && this.u == 1) {
            return;
        }
        this.p = i;
        this.u = 1;
        this.v = true;
        this.I = true;
    }

    private void d() throws Throwable {
        int i;
        int i2;
        if (this.o && (i2 = this.n) != 6) {
            if (i2 == 1) {
                this.i = BitmapFactory.decodeResource(MobSDK.getContext().getResources(), this.h);
            } else if (i2 == 3) {
                this.i = a(this.j);
            } else if (i2 == 4) {
                this.i = BitmapFactory.decodeStream(new FileInputStream(this.k));
            } else if (i2 == 5) {
                this.i = BitmapFactory.decodeStream(new FileInputStream(BitmapHelper.downloadBitmap(MobSDK.getContext(), this.l)));
            }
            this.o = false;
        }
        if (!this.v || (i = this.u) == 6) {
            return;
        }
        if (i == 1) {
            this.q = BitmapFactory.decodeResource(MobSDK.getContext().getResources(), this.p);
        } else if (i == 3) {
            this.q = a(this.r);
        } else if (i == 4) {
            this.q = BitmapFactory.decodeStream(new FileInputStream(this.s));
        } else if (i == 5) {
            this.q = BitmapFactory.decodeStream(new FileInputStream(BitmapHelper.downloadBitmap(MobSDK.getContext(), this.t)));
        }
        this.v = false;
    }

    private void c() throws Throwable {
        if (this.g && this.e == 1) {
            this.f = this.d;
        }
    }

    public void a(int i) {
        if (i <= 0 || this.H) {
            return;
        }
        if (this.h == i && this.n == 1) {
            return;
        }
        this.h = i;
        this.o = true;
        this.n = 1;
        this.I = true;
    }

    public void b(Bitmap bitmap, boolean z) {
        if (bitmap == null || this.H) {
            return;
        }
        if (z || this.u >= 2) {
            if (this.q == bitmap && this.u == 2) {
                return;
            }
            this.q = bitmap;
            this.u = 2;
            this.v = true;
            this.I = true;
        }
    }

    public void a(Bitmap bitmap, boolean z) {
        if (bitmap == null || this.H) {
            return;
        }
        if (z || this.n >= 2) {
            if (this.i == bitmap && this.n == 2) {
                return;
            }
            this.i = bitmap;
            this.n = 2;
            this.o = true;
            this.I = true;
        }
    }

    public void b(Drawable drawable, boolean z) {
        if (drawable == null || this.H) {
            return;
        }
        if (z || this.u >= 3) {
            if (this.r == drawable && this.u == 3) {
                return;
            }
            this.r = drawable;
            this.u = 3;
            this.v = true;
            this.I = true;
        }
    }

    public void a(Drawable drawable, boolean z) {
        if (drawable == null || this.H) {
            return;
        }
        if (z || this.n >= 3) {
            if (this.j != drawable || this.n < 3) {
                this.j = drawable;
                this.n = 3;
                this.o = true;
                this.I = true;
            }
        }
    }

    public synchronized Bitmap b() throws Throwable {
        if (this.I) {
            this.H = true;
            c();
            if (this.f != null) {
                d();
                Bitmap bitmap = this.i;
                if (bitmap != null) {
                    int width = bitmap.getWidth();
                    int width2 = this.D;
                    if (width >= width2) {
                        width2 = this.i.getWidth();
                    }
                    this.w = width2;
                    int height = this.i.getHeight();
                    int height2 = this.E;
                    if (height >= height2) {
                        height2 = this.i.getHeight();
                    }
                    this.x = height2;
                }
                int i = this.w;
                int i2 = this.x;
                Bitmap bitmap2 = this.i;
                this.f2853a = Bitmap.createBitmap(i, i2, bitmap2 == null ? Bitmap.Config.ARGB_8888 : bitmap2.getConfig());
                Canvas canvas = new Canvas(this.f2853a);
                a(canvas);
                b(canvas);
                this.H = false;
                this.I = false;
            } else {
                throw new Error("content can not be null,please set url or uri before generate qrcode!");
            }
        }
        return this.f2853a;
    }

    public void a(String str, boolean z) {
        if (str == null || str.length() == 0 || this.H) {
            return;
        }
        if (z || this.n >= 4) {
            String str2 = this.k;
            if (str2 != null && str2.equals(str) && this.n == 4) {
                return;
            }
            this.k = str;
            this.n = 4;
            this.o = true;
            this.I = true;
        }
    }

    public Bitmap a() {
        return this.f2853a;
    }

    private void a(Canvas canvas) {
        if (this.i != null) {
            float height = this.i.getHeight();
            int i = this.x;
            this.J = new float[]{r0.getWidth() / this.w, height / i};
            int[] iArr = new int[this.w * i];
            int i2 = 0;
            while (true) {
                int i3 = this.x;
                if (i2 >= i3) {
                    Bitmap bitmap = this.f2853a;
                    int i4 = this.w;
                    bitmap.setPixels(iArr, 0, i4, 0, 0, i4, i3);
                    return;
                } else {
                    int i5 = 0;
                    while (true) {
                        int i6 = this.w;
                        if (i5 < i6) {
                            iArr[(i6 * i2) + i5] = b(i5, i2);
                            i5++;
                        }
                    }
                    i2++;
                }
            }
        } else {
            canvas.drawColor(this.m);
        }
    }

    private int b(int i, int i2) {
        float[] fArr = this.J;
        if (fArr == null) {
            return this.m;
        }
        return this.i.getPixel((int) (i * fArr[0]), (int) (i2 * fArr[1]));
    }

    private Bitmap a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void b(Canvas canvas) throws Throwable {
        if (this.G != null) {
            this.K = new float[]{r0.getWidth() / this.y, this.G.getHeight() / this.y};
        }
        l lVar = new l();
        HashMap map = new HashMap();
        map.put(e.CHARACTER_SET, "utf-8");
        map.put(e.MARGIN, Integer.valueOf(this.z));
        map.put(e.ERROR_CORRECTION, f.H);
        String str = this.f;
        a aVar = a.QR_CODE;
        int i = this.y;
        c cVarEncode = lVar.encode(str, aVar, i, i, map);
        int i2 = this.y;
        int[] iArr = new int[i2 * i2];
        for (int i3 = 0; i3 < this.y; i3++) {
            for (int i4 = 0; i4 < this.y; i4++) {
                if (cVarEncode.a(i4, i3)) {
                    iArr[(this.y * i3) + i4] = c(i4, i3);
                } else {
                    iArr[(this.y * i3) + i4] = 0;
                }
            }
        }
        if (this.q != null) {
            float height = this.q.getHeight();
            int i5 = this.A;
            this.L = new float[]{r0.getWidth() / this.A, height / i5};
            int i6 = this.y;
            int i7 = (i6 - i5) / 2;
            int i8 = (i6 + i5) / 2;
            for (int i9 = i7; i9 < i8; i9++) {
                for (int i10 = i7; i10 < i8; i10++) {
                    iArr[(this.y * i9) + i10] = d(i10 - i7, i9 - i7);
                }
            }
        }
        int i11 = this.y;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, i11, i11, Bitmap.Config.ARGB_8888);
        Point point = this.B;
        canvas.translate(point.x, point.y);
        canvas.rotate(this.C);
        int i12 = this.y;
        canvas.translate((-i12) / 2, (-i12) / 2);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
    }
}
