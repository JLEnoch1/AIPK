package q2;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import okio.internal._BufferKt;
import q2.a0;

/* JADX INFO: loaded from: classes.dex */
public class u extends f implements a0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f13097u = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicReference f13098v = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f13099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f13100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f13101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f13102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a0.f f13103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a0.f f13104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.common.base.k f13105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private o f13106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HttpURLConnection f13107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private InputStream f13108n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f13109o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f13111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f13112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f13113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f13114t;

    public u(String str, int i6, int i7, boolean z5, a0.f fVar) {
        super(true);
        this.f13102h = com.google.android.exoplayer2.util.a.d(str);
        this.f13104j = new a0.f();
        this.f13100f = i6;
        this.f13101g = i7;
        this.f13099e = z5;
        this.f13103i = fVar;
    }

    private HttpURLConnection A(o oVar) throws IOException {
        HttpURLConnection httpURLConnectionZ;
        o oVar2 = oVar;
        URL url = new URL(oVar2.f13022a.toString());
        int i6 = oVar2.f13024c;
        byte[] bArr = oVar2.f13025d;
        long j6 = oVar2.f13028g;
        long j7 = oVar2.f13029h;
        boolean zD = oVar2.d(1);
        if (!this.f13099e) {
            return z(url, i6, bArr, j6, j7, zD, true, oVar2.f13026e);
        }
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            if (i7 > 20) {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Too many redirects: ");
                sb.append(i8);
                throw new NoRouteToHostException(sb.toString());
            }
            byte[] bArr2 = bArr;
            long j8 = j7;
            long j9 = j6;
            httpURLConnectionZ = z(url, i6, bArr, j6, j7, zD, false, oVar2.f13026e);
            int responseCode = httpURLConnectionZ.getResponseCode();
            String headerField = httpURLConnectionZ.getHeaderField("Location");
            if ((i6 == 1 || i6 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionZ.disconnect();
                url = x(url, headerField);
            } else {
                if (i6 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionZ.disconnect();
                url = x(url, headerField);
                bArr2 = null;
                i6 = 1;
            }
            i7 = i8;
            bArr = bArr2;
            j7 = j8;
            j6 = j9;
            oVar2 = oVar;
        }
        return httpURLConnectionZ;
    }

    private static void B(HttpURLConnection httpURLConnection, long j6) {
        int i6 = s0.f4801a;
        if (i6 == 19 || i6 == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j6 == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j6 <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
    }

    private int D(byte[] bArr, int i6, int i7) throws IOException {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f13112r;
        if (j6 != -1) {
            long j7 = j6 - this.f13114t;
            if (j7 == 0) {
                return -1;
            }
            i7 = (int) Math.min(i7, j7);
        }
        int i8 = this.f13108n.read(bArr, i6, i7);
        if (i8 == -1) {
            if (this.f13112r == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.f13114t += (long) i8;
        q(i8);
        return i8;
    }

    private void E() throws IOException {
        if (this.f13113s == this.f13111q) {
            return;
        }
        byte[] bArr = (byte[]) f13098v.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[_BufferKt.SEGMENTING_THRESHOLD];
        }
        while (true) {
            long j6 = this.f13113s;
            long j7 = this.f13111q;
            if (j6 == j7) {
                f13098v.set(bArr);
                return;
            }
            int i6 = this.f13108n.read(bArr, 0, (int) Math.min(j7 - j6, bArr.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (i6 == -1) {
                throw new EOFException();
            }
            this.f13113s += (long) i6;
            q(i6);
        }
    }

    private void v() {
        HttpURLConnection httpURLConnection = this.f13107m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e6) {
                com.google.android.exoplayer2.util.n.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e6);
            }
            this.f13107m = null;
        }
    }

    private static long w(HttpURLConnection httpURLConnection) {
        long j6;
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(headerField)) {
            j6 = -1;
        } else {
            try {
                j6 = Long.parseLong(headerField);
            } catch (NumberFormatException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(headerField).length() + 28);
                sb.append("Unexpected Content-Length [");
                sb.append(headerField);
                sb.append("]");
                com.google.android.exoplayer2.util.n.c("DefaultHttpDataSource", sb.toString());
                j6 = -1;
            }
        }
        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(headerField2)) {
            return j6;
        }
        Matcher matcher = f13097u.matcher(headerField2);
        if (!matcher.find()) {
            return j6;
        }
        try {
            long j7 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            if (j6 < 0) {
                return j7;
            }
            if (j6 == j7) {
                return j6;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(headerField).length() + 26 + String.valueOf(headerField2).length());
            sb2.append("Inconsistent headers [");
            sb2.append(headerField);
            sb2.append("] [");
            sb2.append(headerField2);
            sb2.append("]");
            com.google.android.exoplayer2.util.n.h("DefaultHttpDataSource", sb2.toString());
            return Math.max(j6, j7);
        } catch (NumberFormatException unused2) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(headerField2).length() + 27);
            sb3.append("Unexpected Content-Range [");
            sb3.append(headerField2);
            sb3.append("]");
            com.google.android.exoplayer2.util.n.c("DefaultHttpDataSource", sb3.toString());
            return j6;
        }
    }

    private static URL x(URL url, String str) throws ProtocolException {
        if (str == null) {
            throw new ProtocolException("Null location redirect");
        }
        URL url2 = new URL(url, str);
        String protocol = url2.getProtocol();
        if ("https".equals(protocol) || "http".equals(protocol)) {
            return url2;
        }
        String strValueOf = String.valueOf(protocol);
        throw new ProtocolException(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "));
    }

    private static boolean y(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection z(URL url, int i6, byte[] bArr, long j6, long j7, boolean z5, boolean z6, Map map) throws IOException {
        HttpURLConnection httpURLConnectionC = C(url);
        httpURLConnectionC.setConnectTimeout(this.f13100f);
        httpURLConnectionC.setReadTimeout(this.f13101g);
        HashMap map2 = new HashMap();
        a0.f fVar = this.f13103i;
        if (fVar != null) {
            map2.putAll(fVar.a());
        }
        map2.putAll(this.f13104j.a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionC.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j6 != 0 || j7 != -1) {
            StringBuilder sb = new StringBuilder(27);
            sb.append("bytes=");
            sb.append(j6);
            sb.append("-");
            String string = sb.toString();
            if (j7 != -1) {
                String strValueOf = String.valueOf(string);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20);
                sb2.append(strValueOf);
                sb2.append((j6 + j7) - 1);
                string = sb2.toString();
            }
            httpURLConnectionC.setRequestProperty("Range", string);
        }
        httpURLConnectionC.setRequestProperty("User-Agent", this.f13102h);
        httpURLConnectionC.setRequestProperty("Accept-Encoding", z5 ? "gzip" : "identity");
        httpURLConnectionC.setInstanceFollowRedirects(z6);
        httpURLConnectionC.setDoOutput(bArr != null);
        httpURLConnectionC.setRequestMethod(o.c(i6));
        if (bArr != null) {
            httpURLConnectionC.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionC.connect();
            OutputStream outputStream = httpURLConnectionC.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionC.connect();
        }
        return httpURLConnectionC;
    }

    HttpURLConnection C(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    @Override // q2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long b(o oVar) throws a0.c {
        this.f13106l = oVar;
        long j6 = 0;
        this.f13114t = 0L;
        this.f13113s = 0L;
        s(oVar);
        try {
            HttpURLConnection httpURLConnectionA = A(oVar);
            this.f13107m = httpURLConnectionA;
            try {
                this.f13110p = httpURLConnectionA.getResponseCode();
                String responseMessage = this.f13107m.getResponseMessage();
                int i6 = this.f13110p;
                if (i6 < 200 || i6 > 299) {
                    Map<String, List<String>> headerFields = this.f13107m.getHeaderFields();
                    InputStream errorStream = this.f13107m.getErrorStream();
                    try {
                        byte[] bArrQ0 = errorStream != null ? s0.Q0(errorStream) : s0.f4806f;
                        v();
                        a0.e eVar = new a0.e(this.f13110p, responseMessage, headerFields, oVar, bArrQ0);
                        oVar = this.f13110p;
                        if (oVar != 416) {
                            throw eVar;
                        }
                        eVar.initCause(new m(0));
                        throw eVar;
                    } catch (IOException e6) {
                        throw new a0.c("Error reading non-2xx response body", e6, oVar, 1);
                    }
                }
                String contentType = this.f13107m.getContentType();
                com.google.common.base.k kVar = this.f13105k;
                if (kVar != null && !kVar.apply(contentType)) {
                    v();
                    throw new a0.d(contentType, oVar);
                }
                if (this.f13110p == 200) {
                    long j7 = oVar.f13028g;
                    if (j7 != 0) {
                        j6 = j7;
                    }
                }
                this.f13111q = j6;
                boolean zY = y(this.f13107m);
                long j8 = oVar.f13029h;
                if (!zY) {
                    if (j8 != -1) {
                        this.f13112r = j8;
                    } else {
                        long jW = w(this.f13107m);
                        this.f13112r = jW != -1 ? jW - this.f13111q : -1L;
                    }
                }
                try {
                    this.f13108n = this.f13107m.getInputStream();
                    if (zY) {
                        this.f13108n = new GZIPInputStream(this.f13108n);
                    }
                    this.f13109o = true;
                    t(oVar);
                    return this.f13112r;
                } catch (IOException e7) {
                    v();
                    throw new a0.c(e7, oVar, 1);
                }
            } catch (IOException e8) {
                v();
                throw new a0.c("Unable to connect", e8, oVar, 1);
            }
        } catch (IOException e9) {
            throw new a0.c("Unable to connect", e9, oVar, 1);
        }
    }

    @Override // q2.l
    public void close() {
        try {
            if (this.f13108n != null) {
                B(this.f13107m, u());
                try {
                    this.f13108n.close();
                } catch (IOException e6) {
                    throw new a0.c(e6, this.f13106l, 3);
                }
            }
        } finally {
            this.f13108n = null;
            v();
            if (this.f13109o) {
                this.f13109o = false;
                r();
            }
        }
    }

    @Override // q2.f, q2.l
    public Map f() {
        HttpURLConnection httpURLConnection = this.f13107m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // q2.l
    public Uri k() {
        HttpURLConnection httpURLConnection = this.f13107m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws a0.c {
        try {
            E();
            return D(bArr, i6, i7);
        } catch (IOException e6) {
            throw new a0.c(e6, this.f13106l, 2);
        }
    }

    protected final long u() {
        long j6 = this.f13112r;
        return j6 == -1 ? j6 : j6 - this.f13114t;
    }
}
