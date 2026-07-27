package defpackage;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes3.dex */
public class tu0 implements vz1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final tu0 f26587c = new tu0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26588a = "unknown";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26589b = 5;

    private tu0() {
    }

    public static tu0 f() {
        return f26587c;
    }

    private static String g(String str, Throwable th) {
        return str + '\n' + h(th);
    }

    private static String h(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private String i(String str) {
        if (this.f26588a == null) {
            return str;
        }
        return this.f26588a + Constants.COLON_SEPARATOR + str;
    }

    private void j(int i, String str, String str2) {
        Log.println(i, i(str), str2);
    }

    private void k(int i, String str, String str2, Throwable th) {
        Log.println(i, i(str), g(str2, th));
    }

    @Override // defpackage.vz1
    public void a(String str, String str2) {
        j(6, str, str2);
    }

    @Override // defpackage.vz1
    public void b(String str, String str2, Throwable th) {
        k(6, str, str2, th);
    }

    @Override // defpackage.vz1
    public boolean c(int i) {
        return this.f26589b <= i;
    }

    @Override // defpackage.vz1
    public void d(String str, String str2) {
        j(3, str, str2);
    }

    @Override // defpackage.vz1
    public void e(String str, String str2) {
        j(6, str, str2);
    }

    @Override // defpackage.vz1
    public void v(String str, String str2) {
        j(2, str, str2);
    }

    @Override // defpackage.vz1
    public void w(String str, String str2) {
        j(5, str, str2);
    }

    @Override // defpackage.vz1
    public void d(String str, String str2, Throwable th) {
        k(3, str, str2, th);
    }

    @Override // defpackage.vz1
    public void e(String str, String str2, Throwable th) {
        k(6, str, str2, th);
    }

    @Override // defpackage.vz1
    public void w(String str, String str2, Throwable th) {
        k(5, str, str2, th);
    }
}
