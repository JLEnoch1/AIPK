package t0;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Paint f13608a;

        private b() {
            this.f13608a = new Paint(1);
        }

        public Paint a() {
            return this.f13608a;
        }

        public b b(int i6) {
            this.f13608a.setColor(i6);
            return this;
        }

        public b c(Shader shader) {
            this.f13608a.setShader(shader);
            return this;
        }

        public b d(float f6) {
            this.f13608a.setStrokeWidth(f6);
            return this;
        }

        public b e(Paint.Style style) {
            this.f13608a.setStyle(style);
            return this;
        }

        public b f(PorterDuff.Mode mode) {
            this.f13608a.setXfermode(new PorterDuffXfermode(mode));
            return this;
        }
    }

    private static Bitmap a(int i6) {
        Paint paintA = c().a();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i6, i6, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int iRound = Math.round(i6 / 2.0f);
        for (int i7 = 0; i7 < 2; i7++) {
            for (int i8 = 0; i8 < 2; i8++) {
                paintA.setColor((i7 + i8) % 2 == 0 ? -1 : -3092272);
                canvas.drawRect(i7 * iRound, i8 * iRound, (i7 + 1) * iRound, r12 * iRound, paintA);
            }
        }
        return bitmapCreateBitmap;
    }

    public static Shader b(int i6) {
        Bitmap bitmapA = a(Math.max(8, (i6 / 2) * 2));
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        return new BitmapShader(bitmapA, tileMode, tileMode);
    }

    public static b c() {
        return new b();
    }
}
