package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
final class ee1 {
    private static final Charset e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Proxy f20461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p63 f20462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SentryOptions f20463c;
    private final c43 d;

    public ee1(SentryOptions sentryOptions, p63 p63Var, c43 c43Var) {
        this(sentryOptions, p63Var, ti.a(), c43Var);
    }

    private void a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
        httpURLConnection.disconnect();
    }

    private HttpURLConnection b() throws IOException {
        HttpURLConnection httpURLConnectionE = e();
        for (Map.Entry<String, String> entry : this.f20462b.a().entrySet()) {
            httpURLConnectionE.setRequestProperty(entry.getKey(), entry.getValue());
        }
        httpURLConnectionE.setRequestMethod("POST");
        httpURLConnectionE.setDoOutput(true);
        httpURLConnectionE.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnectionE.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnectionE.setRequestProperty("Accept", "application/json");
        httpURLConnectionE.setRequestProperty("Connection", "close");
        httpURLConnectionE.setConnectTimeout(this.f20463c.getConnectionTimeoutMillis());
        httpURLConnectionE.setReadTimeout(this.f20463c.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = this.f20463c.getSslSocketFactory();
        if ((httpURLConnectionE instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnectionE).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnectionE.connect();
        return httpURLConnectionE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String c(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader;
        StringBuilder sb;
        boolean z;
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(errorStream, e));
                try {
                    sb = new StringBuilder();
                    z = true;
                } finally {
                }
            } finally {
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (!z) {
                    sb.append("\n");
                }
                sb.append(line);
                z = false;
            }
            String string = sb.toString();
            bufferedReader.close();
            if (errorStream != null) {
                errorStream.close();
            }
            return string;
        } catch (IOException unused) {
            return "Failed to obtain error message while analyzing send failure.";
        }
    }

    private boolean d(int i) {
        return i == 200;
    }

    private q04 f(HttpURLConnection httpURLConnection) {
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                i(httpURLConnection, responseCode);
                if (d(responseCode)) {
                    this.f20463c.getLogger().c(SentryLevel.DEBUG, "Envelope sent successfully.", new Object[0]);
                    return q04.e();
                }
                mf1 logger = this.f20463c.getLogger();
                SentryLevel sentryLevel = SentryLevel.ERROR;
                logger.c(sentryLevel, "Request failed, API returned %s", Integer.valueOf(responseCode));
                if (this.f20463c.isDebug()) {
                    this.f20463c.getLogger().c(sentryLevel, "%s", c(httpURLConnection));
                }
                return q04.b(responseCode);
            } catch (IOException e2) {
                this.f20463c.getLogger().a(SentryLevel.ERROR, e2, "Error reading and logging the response stream", new Object[0]);
                a(httpURLConnection);
                return q04.a();
            }
        } finally {
            a(httpURLConnection);
        }
    }

    private Proxy g(SentryOptions.i iVar) {
        if (iVar != null) {
            String strC = iVar.c();
            String strA = iVar.a();
            if (strC != null && strA != null) {
                try {
                    return new Proxy(iVar.getType() != null ? iVar.getType() : Proxy.Type.HTTP, new InetSocketAddress(strA, Integer.parseInt(strC)));
                } catch (NumberFormatException e2) {
                    this.f20463c.getLogger().a(SentryLevel.ERROR, e2, "Failed to parse Sentry Proxy port: " + iVar.c() + ". Proxy is ignored", new Object[0]);
                }
            }
        }
        return null;
    }

    HttpURLConnection e() throws IOException {
        return (HttpURLConnection) (this.f20461a == null ? this.f20462b.b().openConnection() : this.f20462b.b().openConnection(this.f20461a));
    }

    public q04 h(if3 if3Var) throws IOException {
        try {
            OutputStream outputStream = b().getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f20463c.getSerializer().a(if3Var, gZIPOutputStream);
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } finally {
                }
            } finally {
            }
        } finally {
            try {
                return f(r0);
            } finally {
            }
        }
        return f(r0);
    }

    public void i(HttpURLConnection httpURLConnection, int i) {
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        this.d.P(httpURLConnection.getHeaderField("X-Sentry-Rate-Limits"), headerField, i);
    }

    ee1(SentryOptions sentryOptions, p63 p63Var, ti tiVar, c43 c43Var) {
        this.f20462b = p63Var;
        this.f20463c = sentryOptions;
        this.d = c43Var;
        Proxy proxyG = g(sentryOptions.getProxy());
        this.f20461a = proxyG;
        if (proxyG == null || sentryOptions.getProxy() == null) {
            return;
        }
        String strD = sentryOptions.getProxy().d();
        String strB = sentryOptions.getProxy().b();
        if (strD == null || strB == null) {
            return;
        }
        tiVar.b(new h23(strD, strB));
    }
}
