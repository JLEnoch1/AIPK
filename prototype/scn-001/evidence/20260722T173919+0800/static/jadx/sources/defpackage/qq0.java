package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class qq0 {
    public static void a(Throwable th, Throwable th2) {
        pn1.f(th, "<this>");
        pn1.f(th2, "exception");
        if (th != th2) {
            uw2.f26914a.a(th, th2);
        }
    }

    public static String b(Throwable th) {
        pn1.f(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        pn1.e(string, "sw.toString()");
        return string;
    }
}
