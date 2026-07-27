package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.text.StringsKt__StringsKt;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class bm2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f2184a = Logger.getLogger("okio.Okio");

    public static final im3 b(File file) throws FileNotFoundException {
        pn1.f(file, "$this$appendingSink");
        return am2.h(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        pn1.f(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? StringsKt__StringsKt.C(message, "getsockname failed", false, 2, null) : false;
    }

    public static final im3 d(File file, boolean z) throws FileNotFoundException {
        pn1.f(file, "$this$sink");
        return am2.h(new FileOutputStream(file, z));
    }

    public static final im3 e(OutputStream outputStream) {
        pn1.f(outputStream, "$this$sink");
        return new bp2(outputStream, new b());
    }

    public static final im3 f(Socket socket) throws IOException {
        pn1.f(socket, "$this$sink");
        zm3 zm3Var = new zm3(socket);
        OutputStream outputStream = socket.getOutputStream();
        pn1.e(outputStream, "getOutputStream()");
        return zm3Var.sink(new bp2(outputStream, zm3Var));
    }

    public static /* synthetic */ im3 g(File file, boolean z, int i, Object obj) throws FileNotFoundException {
        if ((i & 1) != 0) {
            z = false;
        }
        return am2.g(file, z);
    }

    public static final in3 h(File file) throws FileNotFoundException {
        pn1.f(file, "$this$source");
        return am2.l(new FileInputStream(file));
    }

    public static final in3 i(InputStream inputStream) {
        pn1.f(inputStream, "$this$source");
        return new pl1(inputStream, new b());
    }

    public static final in3 j(Socket socket) throws IOException {
        pn1.f(socket, "$this$source");
        zm3 zm3Var = new zm3(socket);
        InputStream inputStream = socket.getInputStream();
        pn1.e(inputStream, "getInputStream()");
        return zm3Var.source(new pl1(inputStream, zm3Var));
    }
}
