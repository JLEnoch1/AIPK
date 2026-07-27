package defpackage;

import android.net.Uri;
import defpackage.ie2;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public class ie1 extends al<cv0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f22200b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cv0 f22201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ie2.a f22202b;

        a(cv0 cv0Var, ie2.a aVar) {
            this.f22201a = cv0Var;
            this.f22202b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            ie1.this.h(this.f22201a, this.f22202b);
        }
    }

    class b extends dl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Future f22204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ie2.a f22205b;

        b(Future future, ie2.a aVar) {
            this.f22204a = future;
            this.f22205b = aVar;
        }

        @Override // defpackage.d13
        public void b() {
            if (this.f22204a.cancel(false)) {
                this.f22205b.a();
            }
        }
    }

    public ie1(int i) {
        this(Executors.newFixedThreadPool(3));
        this.f22199a = i;
    }

    private HttpURLConnection f(Uri uri, int i) throws IOException {
        HttpURLConnection httpURLConnectionK = k(uri);
        httpURLConnectionK.setConnectTimeout(this.f22199a);
        int responseCode = httpURLConnectionK.getResponseCode();
        if (j(responseCode)) {
            return httpURLConnectionK;
        }
        if (!i(responseCode)) {
            httpURLConnectionK.disconnect();
            throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
        }
        String headerField = httpURLConnectionK.getHeaderField("Location");
        httpURLConnectionK.disconnect();
        Uri uri2 = headerField == null ? null : Uri.parse(headerField);
        String scheme = uri.getScheme();
        if (i <= 0 || uri2 == null || uri2.getScheme().equals(scheme)) {
            throw new IOException(i == 0 ? g("URL %s follows too many redirects", uri.toString()) : g("URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode)));
        }
        return f(uri2, i - 1);
    }

    private static String g(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }

    private static boolean i(int i) {
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    private static boolean j(int i) {
        return i >= 200 && i < 300;
    }

    static HttpURLConnection k(Uri uri) throws IOException {
        return (HttpURLConnection) r44.m(uri).openConnection();
    }

    @Override // defpackage.ie2
    public cv0 a(w20<io0> w20Var, c13 c13Var) {
        return new cv0(w20Var, c13Var);
    }

    @Override // defpackage.ie2
    public void d(cv0 cv0Var, ie2.a aVar) {
        cv0Var.getContext().g(new b(this.f22200b.submit(new a(cv0Var, aVar)), aVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void h(cv0 cv0Var, ie2.a aVar) throws Throwable {
        HttpURLConnection httpURLConnectionF;
        InputStream inputStream = null;
        try {
            httpURLConnectionF = f(cv0Var.g(), 5);
            if (httpURLConnectionF != null) {
                try {
                    try {
                        inputStream = httpURLConnectionF.getInputStream();
                        aVar.b(inputStream, -1);
                    } catch (IOException e) {
                        e = e;
                        aVar.onFailure(e);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (httpURLConnectionF == null) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (httpURLConnectionF != null) {
                        throw th;
                    }
                    httpURLConnectionF.disconnect();
                    throw th;
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
            }
            if (httpURLConnectionF == null) {
                return;
            }
        } catch (IOException e2) {
            e = e2;
            httpURLConnectionF = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionF = null;
            if (inputStream != null) {
            }
            if (httpURLConnectionF != null) {
            }
        }
        httpURLConnectionF.disconnect();
    }

    ie1(ExecutorService executorService) {
        this.f22200b = executorService;
    }
}
