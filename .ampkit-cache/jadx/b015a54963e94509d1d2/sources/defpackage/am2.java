package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes5.dex */
public final class am2 {
    public static final im3 a(File file) throws FileNotFoundException {
        return bm2.b(file);
    }

    public static final im3 b() {
        return cm2.a();
    }

    public static final gq c(im3 im3Var) {
        return cm2.b(im3Var);
    }

    public static final hq d(in3 in3Var) {
        return cm2.c(in3Var);
    }

    public static final boolean e(AssertionError assertionError) {
        return bm2.c(assertionError);
    }

    public static final im3 f(File file) throws FileNotFoundException {
        return bm2.g(file, false, 1, null);
    }

    public static final im3 g(File file, boolean z) throws FileNotFoundException {
        return bm2.d(file, z);
    }

    public static final im3 h(OutputStream outputStream) {
        return bm2.e(outputStream);
    }

    public static final im3 i(Socket socket) throws IOException {
        return bm2.f(socket);
    }

    public static final in3 k(File file) throws FileNotFoundException {
        return bm2.h(file);
    }

    public static final in3 l(InputStream inputStream) {
        return bm2.i(inputStream);
    }

    public static final in3 m(Socket socket) throws IOException {
        return bm2.j(socket);
    }
}
