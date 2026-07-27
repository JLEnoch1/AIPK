package com.facebook.imagepipeline.nativecode;

import defpackage.ay;
import defpackage.b73;
import defpackage.dk1;
import defpackage.ek1;
import defpackage.fk0;
import defpackage.io0;
import defpackage.jf0;
import defpackage.kz2;
import defpackage.n93;
import defpackage.nq1;
import defpackage.si1;
import defpackage.tk0;
import defpackage.xj1;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@fk0
public class NativeJpegTranscoder implements ek1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9095c;

    static {
        xj1.a();
    }

    public NativeJpegTranscoder(boolean z, int i, boolean z2) {
        this.f9093a = z;
        this.f9094b = i;
        this.f9095c = z2;
    }

    public static void d(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException {
        kz2.b(i2 >= 1);
        kz2.b(i2 <= 16);
        kz2.b(i3 >= 0);
        kz2.b(i3 <= 100);
        kz2.b(nq1.i(i));
        kz2.c((i2 == 8 && i == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg((InputStream) kz2.g(inputStream), (OutputStream) kz2.g(outputStream), i, i2, i3);
    }

    public static void e(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException {
        kz2.b(i2 >= 1);
        kz2.b(i2 <= 16);
        kz2.b(i3 >= 0);
        kz2.b(i3 <= 100);
        kz2.b(nq1.h(i));
        kz2.c((i2 == 8 && i == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation((InputStream) kz2.g(inputStream), (OutputStream) kz2.g(outputStream), i, i2, i3);
    }

    @fk0
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @fk0
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @Override // defpackage.ek1
    public boolean a(io0 io0Var, @Nullable n93 n93Var, @Nullable b73 b73Var) {
        if (n93Var == null) {
            n93Var = n93.a();
        }
        return nq1.e(n93Var, b73Var, io0Var, this.f9093a) < 8;
    }

    @Override // defpackage.ek1
    public boolean b(si1 si1Var) {
        return si1Var == jf0.f23052a;
    }

    @Override // defpackage.ek1
    public dk1 c(io0 io0Var, OutputStream outputStream, @Nullable n93 n93Var, @Nullable b73 b73Var, @Nullable si1 si1Var, @Nullable Integer num) throws IOException {
        if (num == null) {
            num = 85;
        }
        if (n93Var == null) {
            n93Var = n93.a();
        }
        int iB = tk0.b(n93Var, b73Var, io0Var, this.f9094b);
        try {
            int iE = nq1.e(n93Var, b73Var, io0Var, this.f9093a);
            int iA = nq1.a(iB);
            if (this.f9095c) {
                iE = iA;
            }
            InputStream inputStream = io0Var.getInputStream();
            if (nq1.f24626a.contains(Integer.valueOf(io0Var.E()))) {
                e(inputStream, outputStream, nq1.c(n93Var, io0Var), iE, num.intValue());
            } else {
                d(inputStream, outputStream, nq1.d(n93Var, io0Var), iE, num.intValue());
            }
            ay.b(inputStream);
            return new dk1(iB != 1 ? 0 : 1);
        } catch (Throwable th) {
            ay.b(null);
            throw th;
        }
    }

    @Override // defpackage.ek1
    public String getIdentifier() {
        return "NativeJpegTranscoder";
    }
}
