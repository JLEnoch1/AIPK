package com.beizi.ad.internal.i;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class h implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.beizi.ad.internal.i.b.c f6702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f6703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HttpURLConnection f6704c;
    private InputStream d;

    public h(String str) {
        this(str, com.beizi.ad.internal.i.b.d.a());
    }

    private void e() throws Throwable {
        HttpURLConnection httpURLConnectionA;
        InputStream inputStream = null;
        try {
            httpURLConnectionA = a(0, 10000);
        } catch (IOException unused) {
            httpURLConnectionA = null;
        } catch (Throwable th) {
            th = th;
            httpURLConnectionA = null;
        }
        try {
            int contentLength = httpURLConnectionA.getContentLength();
            String contentType = httpURLConnectionA.getContentType();
            inputStream = httpURLConnectionA.getInputStream();
            p pVar = new p(this.f6703b.f6713a, contentLength, contentType);
            this.f6703b = pVar;
            this.f6702a.a(pVar.f6713a, pVar);
            n.a(inputStream);
        } catch (IOException unused2) {
            n.a(inputStream);
            if (httpURLConnectionA == null) {
                return;
            }
        } catch (Throwable th2) {
            th = th2;
            n.a(inputStream);
            if (httpURLConnectionA != null) {
                httpURLConnectionA.disconnect();
            }
            throw th;
        }
        httpURLConnectionA.disconnect();
    }

    @Override // com.beizi.ad.internal.i.o
    public synchronized int a() throws m {
        if (this.f6703b.f6714b == Integer.MIN_VALUE) {
            e();
        }
        return this.f6703b.f6714b;
    }

    @Override // com.beizi.ad.internal.i.o
    public void b() throws m {
        HttpURLConnection httpURLConnection = this.f6704c;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (IllegalArgumentException | NullPointerException e) {
                throw new RuntimeException("Wait... but why? WTF!? ", e);
            }
        }
    }

    public synchronized String c() throws m {
        if (TextUtils.isEmpty(this.f6703b.f6715c)) {
            e();
        }
        return this.f6703b.f6715c;
    }

    public String d() {
        return this.f6703b.f6713a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f6703b + "}";
    }

    public h(String str, com.beizi.ad.internal.i.b.c cVar) {
        this.f6702a = (com.beizi.ad.internal.i.b.c) k.a(cVar);
        p pVarA = cVar.a(str);
        this.f6703b = pVarA == null ? new p(str, Integer.MIN_VALUE, n.a(str)) : pVarA;
    }

    @Override // com.beizi.ad.internal.i.o
    public void a(int i) throws m {
        try {
            HttpURLConnection httpURLConnectionA = a(i, -1);
            this.f6704c = httpURLConnectionA;
            String contentType = httpURLConnectionA.getContentType();
            this.d = new BufferedInputStream(this.f6704c.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f6704c;
            p pVar = new p(this.f6703b.f6713a, a(httpURLConnection, i, httpURLConnection.getResponseCode()), contentType);
            this.f6703b = pVar;
            this.f6702a.a(pVar.f6713a, pVar);
        } catch (IOException e) {
            throw new m("Error opening connection for " + this.f6703b.f6713a + " with offset " + i, e);
        }
    }

    public h(h hVar) {
        this.f6703b = hVar.f6703b;
        this.f6702a = hVar.f6702a;
    }

    private int a(HttpURLConnection httpURLConnection, int i, int i2) throws IOException {
        int contentLength = httpURLConnection.getContentLength();
        return i2 == 200 ? contentLength : i2 == 206 ? contentLength + i : this.f6703b.f6714b;
    }

    @Override // com.beizi.ad.internal.i.o
    public int a(byte[] bArr) throws m {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new i("Reading source " + this.f6703b.f6713a + " is interrupted", e);
            } catch (IOException e2) {
                throw new m("Error reading data failFrom " + this.f6703b.f6713a, e2);
            }
        }
        throw new m("Error reading data failFrom " + this.f6703b.f6713a + ": connection is absent!");
    }

    private HttpURLConnection a(int i, int i2) throws m, IOException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.f6703b.f6713a;
        int i3 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            if (i > 0) {
                httpURLConnection.setRequestProperty(Headers.KEY_RANGE, "bytes=" + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            if (i2 > 0) {
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField("Location");
                i3++;
                httpURLConnection.disconnect();
            }
            if (i3 > 5) {
                throw new m("Too many redirects: " + i3);
            }
        } while (z);
        return httpURLConnection;
    }
}
