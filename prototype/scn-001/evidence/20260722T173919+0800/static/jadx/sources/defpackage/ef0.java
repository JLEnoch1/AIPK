package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.collect.r;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.ef0;
import defpackage.x70;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes3.dex */
public class ef0 extends rk {
    private final boolean e;
    private final int f;
    private final int g;

    @Nullable
    private final String h;

    @Nullable
    private final fe1 i;
    private final fe1 j;
    private final boolean k;

    @Nullable
    private xz2<String> l;

    @Nullable
    private com.google.android.exoplayer2.upstream.a m;

    @Nullable
    private HttpURLConnection n;

    @Nullable
    private InputStream o;
    private boolean p;
    private int q;
    private long r;
    private long s;

    public static final class b implements x70.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private xz3 f20467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private xz2<String> f20468c;

        @Nullable
        private String d;
        private boolean g;
        private boolean h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final fe1 f20466a = new fe1();
        private int e = 8000;
        private int f = 8000;

        @Override // x70.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ef0 a() {
            ef0 ef0Var = new ef0(this.d, this.e, this.f, this.g, this.f20466a, this.f20468c, this.h);
            xz3 xz3Var = this.f20467b;
            if (xz3Var != null) {
                ef0Var.g(xz3Var);
            }
            return ef0Var;
        }

        @CanIgnoreReturnValue
        public b c(boolean z) {
            this.g = z;
            return this;
        }

        @CanIgnoreReturnValue
        public final b d(Map<String, String> map) {
            this.f20466a.a(map);
            return this;
        }

        @CanIgnoreReturnValue
        public b e(@Nullable String str) {
            this.d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends r<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, List<String>> f20469a;

        public c(Map<String, List<String>> map) {
            this.f20469a = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean e(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean i(String str) {
            return str != null;
        }

        @Override // com.google.common.collect.r, java.util.Map
        public boolean containsKey(@Nullable Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // com.google.common.collect.r, java.util.Map
        public boolean containsValue(@Nullable Object obj) {
            return super.standardContainsValue(obj);
        }

        @Override // com.google.common.collect.r, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return Sets.b(super.entrySet(), new xz2() { // from class: gf0
                @Override // defpackage.xz2
                public final boolean apply(Object obj) {
                    return ef0.c.e((Map.Entry) obj);
                }
            });
        }

        @Override // com.google.common.collect.r, java.util.Map
        public boolean equals(@Nullable Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        @Override // com.google.common.collect.r, java.util.Map
        public int hashCode() {
            return super.standardHashCode();
        }

        @Override // com.google.common.collect.r, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // com.google.common.collect.r, java.util.Map
        public Set<String> keySet() {
            return Sets.b(super.keySet(), new xz2() { // from class: ff0
                @Override // defpackage.xz2
                public final boolean apply(Object obj) {
                    return ef0.c.i((String) obj);
                }
            });
        }

        @Override // com.google.common.collect.r, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.r, com.google.common.collect.u
        public Map<String, List<String>> delegate() {
            return this.f20469a;
        }

        @Override // com.google.common.collect.r, java.util.Map
        @Nullable
        public List<String> get(@Nullable Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }
    }

    private int A(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.r;
        if (j != -1) {
            long j2 = j - this.s;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = ((InputStream) p54.j(this.o)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.s += (long) i3;
        p(i3);
        return i3;
    }

    private void B(long j, com.google.android.exoplayer2.upstream.a aVar) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int i = ((InputStream) p54.j(this.o)).read(bArr, 0, (int) Math.min(j, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), aVar, 2000, 1);
            }
            if (i == -1) {
                throw new HttpDataSource$HttpDataSourceException(aVar, 2008, 1);
            }
            j -= (long) i;
            p(i);
        }
    }

    private void t() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                yy1.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.n = null;
        }
    }

    private URL u(URL url, @Nullable String str, com.google.android.exoplayer2.upstream.a aVar) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", aVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource$HttpDataSourceException("Unsupported protocol redirect: " + protocol, aVar, 2001, 1);
            }
            if (this.e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", aVar, 2001, 1);
        } catch (MalformedURLException e) {
            throw new HttpDataSource$HttpDataSourceException(e, aVar, 2001, 1);
        }
    }

    private static boolean v(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection w(com.google.android.exoplayer2.upstream.a aVar) throws IOException {
        HttpURLConnection httpURLConnectionX;
        URL url;
        URL url2 = new URL(aVar.f10131a.toString());
        int i = aVar.f10133c;
        byte[] bArr = aVar.d;
        long j = aVar.g;
        long j2 = aVar.h;
        boolean zD = aVar.d(1);
        if (!this.e && !this.k) {
            return x(url2, i, bArr, j, j2, zD, true, aVar.e);
        }
        URL urlU = url2;
        int i2 = i;
        byte[] bArr2 = bArr;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i4), aVar, 2001, 1);
            }
            long j3 = j;
            long j4 = j;
            int i5 = i2;
            URL url3 = urlU;
            long j5 = j2;
            httpURLConnectionX = x(urlU, i2, bArr2, j3, j2, zD, false, aVar.e);
            int responseCode = httpURLConnectionX.getResponseCode();
            String headerField = httpURLConnectionX.getHeaderField("Location");
            if ((i5 == 1 || i5 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionX.disconnect();
                urlU = u(url3, headerField, aVar);
                i2 = i5;
            } else {
                if (i5 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionX.disconnect();
                if (this.k && responseCode == 302) {
                    i2 = i5;
                    url = url3;
                } else {
                    bArr2 = null;
                    url = url3;
                    i2 = 1;
                }
                urlU = u(url, headerField, aVar);
            }
            i3 = i4;
            j = j4;
            j2 = j5;
        }
        return httpURLConnectionX;
    }

    private HttpURLConnection x(URL url, int i, @Nullable byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionZ = z(url);
        httpURLConnectionZ.setConnectTimeout(this.f);
        httpURLConnectionZ.setReadTimeout(this.g);
        HashMap map2 = new HashMap();
        fe1 fe1Var = this.i;
        if (fe1Var != null) {
            map2.putAll(fe1Var.b());
        }
        map2.putAll(this.j.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionZ.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = ke1.a(j, j2);
        if (strA != null) {
            httpURLConnectionZ.setRequestProperty(Headers.KEY_RANGE, strA);
        }
        String str = this.h;
        if (str != null) {
            httpURLConnectionZ.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionZ.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnectionZ.setInstanceFollowRedirects(z2);
        httpURLConnectionZ.setDoOutput(bArr != null);
        httpURLConnectionZ.setRequestMethod(com.google.android.exoplayer2.upstream.a.c(i));
        if (bArr != null) {
            httpURLConnectionZ.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionZ.connect();
            OutputStream outputStream = httpURLConnectionZ.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionZ.connect();
        }
        return httpURLConnectionZ;
    }

    private static void y(@Nullable HttpURLConnection httpURLConnection, long j) {
        int i;
        if (httpURLConnection == null || (i = p54.f25124a) < 19 || i > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) mf.e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.x70
    public long a(final com.google.android.exoplayer2.upstream.a aVar) throws HttpDataSource$HttpDataSourceException {
        byte[] bArrC1;
        this.m = aVar;
        long j = 0;
        this.s = 0L;
        this.r = 0L;
        r(aVar);
        try {
            HttpURLConnection httpURLConnectionW = w(aVar);
            this.n = httpURLConnectionW;
            this.q = httpURLConnectionW.getResponseCode();
            String responseMessage = httpURLConnectionW.getResponseMessage();
            int i = this.q;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionW.getHeaderFields();
                if (this.q == 416) {
                    if (aVar.g == ke1.c(httpURLConnectionW.getHeaderField(Headers.KEY_CONTENT_RANGE))) {
                        this.p = true;
                        s(aVar);
                        long j2 = aVar.h;
                        if (j2 != -1) {
                            return j2;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionW.getErrorStream();
                try {
                    bArrC1 = errorStream != null ? p54.c1(errorStream) : p54.f;
                } catch (IOException unused) {
                    bArrC1 = p54.f;
                }
                byte[] bArr = bArrC1;
                t();
                throw new HttpDataSource$InvalidResponseCodeException(this.q, responseMessage, this.q == 416 ? new DataSourceException(2008) : null, headerFields, aVar, bArr);
            }
            final String contentType = httpURLConnectionW.getContentType();
            xz2<String> xz2Var = this.l;
            if (xz2Var != null && !xz2Var.apply(contentType)) {
                t();
                throw new HttpDataSource$HttpDataSourceException(contentType, aVar) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException
                    public final String contentType;

                    {
                        super("Invalid content type: " + contentType, aVar, 2003, 1);
                        this.contentType = contentType;
                    }
                };
            }
            if (this.q == 200) {
                long j3 = aVar.g;
                if (j3 != 0) {
                    j = j3;
                }
            }
            boolean zV = v(httpURLConnectionW);
            if (zV) {
                this.r = aVar.h;
            } else {
                long j4 = aVar.h;
                if (j4 != -1) {
                    this.r = j4;
                } else {
                    long jB = ke1.b(httpURLConnectionW.getHeaderField("Content-Length"), httpURLConnectionW.getHeaderField(Headers.KEY_CONTENT_RANGE));
                    this.r = jB != -1 ? jB - j : -1L;
                }
            }
            try {
                this.o = httpURLConnectionW.getInputStream();
                if (zV) {
                    this.o = new GZIPInputStream(this.o);
                }
                this.p = true;
                s(aVar);
                try {
                    B(j, aVar);
                    return this.r;
                } catch (IOException e) {
                    t();
                    if (e instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e, aVar, 2000, 1);
                }
            } catch (IOException e2) {
                t();
                throw new HttpDataSource$HttpDataSourceException(e2, aVar, 2000, 1);
            }
        } catch (IOException e3) {
            t();
            throw HttpDataSource$HttpDataSourceException.createForIOException(e3, aVar, 1);
        }
    }

    @Override // defpackage.x70
    public void close() throws HttpDataSource$HttpDataSourceException {
        try {
            InputStream inputStream = this.o;
            if (inputStream != null) {
                long j = this.r;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.s;
                }
                y(this.n, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new HttpDataSource$HttpDataSourceException(e, (com.google.android.exoplayer2.upstream.a) p54.j(this.m), 2000, 3);
                }
            }
        } finally {
            this.o = null;
            t();
            if (this.p) {
                this.p = false;
                q();
            }
        }
    }

    @Override // defpackage.rk, defpackage.x70
    public Map<String, List<String>> d() {
        HttpURLConnection httpURLConnection = this.n;
        return httpURLConnection == null ? ImmutableMap.of() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource$HttpDataSourceException {
        try {
            return A(bArr, i, i2);
        } catch (IOException e) {
            throw HttpDataSource$HttpDataSourceException.createForIOException(e, (com.google.android.exoplayer2.upstream.a) p54.j(this.m), 2);
        }
    }

    @VisibleForTesting
    HttpURLConnection z(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    private ef0(@Nullable String str, int i, int i2, boolean z, @Nullable fe1 fe1Var, @Nullable xz2<String> xz2Var, boolean z2) {
        super(true);
        this.h = str;
        this.f = i;
        this.g = i2;
        this.e = z;
        this.i = fe1Var;
        this.l = xz2Var;
        this.j = new fe1();
        this.k = z2;
    }
}
