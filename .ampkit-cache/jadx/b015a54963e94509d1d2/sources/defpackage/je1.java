package defpackage;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import defpackage.q70;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class je1 implements q70<InputStream> {

    @VisibleForTesting
    static final b g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ta1 f23044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f23046c;
    private HttpURLConnection d;
    private InputStream e;
    private volatile boolean f;

    private static class a implements b {
        a() {
        }

        @Override // je1.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public je1(ta1 ta1Var, int i) {
        this(ta1Var, i, g);
    }

    private HttpURLConnection c(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionA = this.f23046c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.f23045b);
            httpURLConnectionA.setReadTimeout(this.f23045b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e) {
            throw new HttpException("URL.openConnection threw", 0, e);
        }
    }

    private static int e(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    private InputStream f(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.e = l30.d(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.e = httpURLConnection.getInputStream();
            }
            return this.e;
        } catch (IOException e) {
            throw new HttpException("Failed to obtain InputStream", e(httpURLConnection), e);
        }
    }

    private static boolean g(int i) {
        return i / 100 == 2;
    }

    private static boolean h(int i) {
        return i / 100 == 3;
    }

    private InputStream i(URL url, int i, URL url2, Map<String, String> map) throws HttpException {
        if (i >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.d = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.e = this.d.getInputStream();
            if (this.f) {
                return null;
            }
            int iE = e(this.d);
            if (g(iE)) {
                return f(this.d);
            }
            if (!h(iE)) {
                if (iE == -1) {
                    throw new HttpException(iE);
                }
                try {
                    throw new HttpException(this.d.getResponseMessage(), iE);
                } catch (IOException e) {
                    throw new HttpException("Failed to get a response message", iE, e);
                }
            }
            String headerField = this.d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iE);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return i(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new HttpException("Bad redirect url: " + headerField, iE, e2);
            }
        } catch (IOException e3) {
            throw new HttpException("Failed to connect or obtain data", e(this.d), e3);
        }
    }

    @Override // defpackage.q70
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // defpackage.q70
    public void b() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    @Override // defpackage.q70
    public void cancel() {
        this.f = true;
    }

    @Override // defpackage.q70
    public void d(@NonNull Priority priority, @NonNull q70.a<? super InputStream> aVar) {
        StringBuilder sb;
        long jB = nz1.b();
        try {
            try {
                aVar.e(i(this.f23044a.h(), 0, null, this.f23044a.e()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                aVar.c(e);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(nz1.a(jB));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + nz1.a(jB));
            }
            throw th;
        }
    }

    @Override // defpackage.q70
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @VisibleForTesting
    je1(ta1 ta1Var, int i, b bVar) {
        this.f23044a = ta1Var;
        this.f23045b = i;
        this.f23046c = bVar;
    }
}
