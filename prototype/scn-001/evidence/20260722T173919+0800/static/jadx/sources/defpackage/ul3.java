package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.OutputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ul3 implements ek1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f26837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26838b;

    public ul3(boolean z, int i) {
        this.f26837a = z;
        this.f26838b = i;
    }

    private static Bitmap.CompressFormat d(@Nullable si1 si1Var) {
        return si1Var == null ? Bitmap.CompressFormat.JPEG : si1Var == jf0.f23052a ? Bitmap.CompressFormat.JPEG : si1Var == jf0.f23053b ? Bitmap.CompressFormat.PNG : jf0.a(si1Var) ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
    }

    private int e(io0 io0Var, n93 n93Var, @Nullable b73 b73Var) {
        if (this.f26837a) {
            return tk0.b(n93Var, b73Var, io0Var, this.f26838b);
        }
        return 1;
    }

    @Override // defpackage.ek1
    public boolean a(io0 io0Var, @Nullable n93 n93Var, @Nullable b73 b73Var) {
        if (n93Var == null) {
            n93Var = n93.a();
        }
        return this.f26837a && tk0.b(n93Var, b73Var, io0Var, this.f26838b) > 1;
    }

    @Override // defpackage.ek1
    public boolean b(si1 si1Var) {
        return si1Var == jf0.k || si1Var == jf0.f23052a;
    }

    @Override // defpackage.ek1
    public dk1 c(io0 io0Var, OutputStream outputStream, @Nullable n93 n93Var, @Nullable b73 b73Var, @Nullable si1 si1Var, @Nullable Integer num) throws Throwable {
        ul3 ul3Var;
        n93 n93VarA;
        Bitmap bitmapCreateBitmap;
        Throwable th;
        OutOfMemoryError e;
        Integer num2 = num == null ? 85 : num;
        if (n93Var == null) {
            n93VarA = n93.a();
            ul3Var = this;
        } else {
            ul3Var = this;
            n93VarA = n93Var;
        }
        int iE = ul3Var.e(io0Var, n93VarA, b73Var);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iE;
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(io0Var.getInputStream(), null, options);
            if (bitmapDecodeStream == null) {
                su0.g("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new dk1(2);
            }
            Matrix matrixF = nq1.f(io0Var, n93VarA);
            if (matrixF != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrixF, false);
                } catch (OutOfMemoryError e2) {
                    e = e2;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    su0.h("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    dk1 dk1Var = new dk1(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return dk1Var;
                } catch (Throwable th2) {
                    th = th2;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
            try {
                try {
                    bitmapCreateBitmap.compress(d(si1Var), num2.intValue(), outputStream);
                    dk1 dk1Var2 = new dk1(iE > 1 ? 0 : 1);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return dk1Var2;
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    su0.h("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    dk1 dk1Var3 = new dk1(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return dk1Var3;
                }
            } catch (Throwable th3) {
                th = th3;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
        } catch (OutOfMemoryError e4) {
            su0.h("SimpleImageTranscoder", "Out-Of-Memory during transcode", e4);
            return new dk1(2);
        }
    }

    @Override // defpackage.ek1
    public String getIdentifier() {
        return "SimpleImageTranscoder";
    }
}
