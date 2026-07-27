package b1;

import android.net.Uri;
import com.google.android.exoplayer2.r0;
import com.google.android.exoplayer2.util.s0;
import com.google.common.base.k;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.internal._BufferKt;
import q2.a0;
import q2.f;
import q2.m;
import q2.o;

/* JADX INFO: loaded from: classes.dex */
public class a extends f implements a0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f3018s;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Call.Factory f3019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0.f f3020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f3021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CacheControl f3022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a0.f f3023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f3024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private o f3025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Response f3026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private InputStream f3027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3028n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f3029o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f3030p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f3031q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f3032r;

    static {
        r0.a("goog.exo.okhttp");
        f3018s = new byte[_BufferKt.SEGMENTING_THRESHOLD];
    }

    public a(Call.Factory factory, String str, CacheControl cacheControl, a0.f fVar) {
        super(true);
        this.f3019e = (Call.Factory) com.google.android.exoplayer2.util.a.e(factory);
        this.f3021g = str;
        this.f3022h = cacheControl;
        this.f3023i = fVar;
        this.f3020f = new a0.f();
    }

    private void u() {
        Response response = this.f3026l;
        if (response != null) {
            ((ResponseBody) com.google.android.exoplayer2.util.a.e(response.body())).close();
            this.f3026l = null;
        }
        this.f3027m = null;
    }

    private Request v(o oVar) throws a0.c {
        long j6 = oVar.f13028g;
        long j7 = oVar.f13029h;
        HttpUrl httpUrl = HttpUrl.parse(oVar.f13022a.toString());
        if (httpUrl == null) {
            throw new a0.c("Malformed URL", oVar, 1);
        }
        Request.Builder builderUrl = new Request.Builder().url(httpUrl);
        CacheControl cacheControl = this.f3022h;
        if (cacheControl != null) {
            builderUrl.cacheControl(cacheControl);
        }
        HashMap map = new HashMap();
        a0.f fVar = this.f3023i;
        if (fVar != null) {
            map.putAll(fVar.a());
        }
        map.putAll(this.f3020f.a());
        map.putAll(oVar.f13026e);
        for (Map.Entry entry : map.entrySet()) {
            builderUrl.header((String) entry.getKey(), (String) entry.getValue());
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
            builderUrl.addHeader("Range", string);
        }
        String str = this.f3021g;
        if (str != null) {
            builderUrl.addHeader("User-Agent", str);
        }
        if (!oVar.d(1)) {
            builderUrl.addHeader("Accept-Encoding", "identity");
        }
        byte[] bArr = oVar.f13025d;
        RequestBody requestBodyCreate = null;
        if (bArr != null) {
            requestBodyCreate = RequestBody.create((MediaType) null, bArr);
        } else if (oVar.f13024c == 2) {
            requestBodyCreate = RequestBody.create((MediaType) null, s0.f4806f);
        }
        builderUrl.method(oVar.b(), requestBodyCreate);
        return builderUrl.build();
    }

    private int w(byte[] bArr, int i6, int i7) throws IOException {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f3030p;
        if (j6 != -1) {
            long j7 = j6 - this.f3032r;
            if (j7 == 0) {
                return -1;
            }
            i7 = (int) Math.min(i7, j7);
        }
        int i8 = ((InputStream) s0.j(this.f3027m)).read(bArr, i6, i7);
        if (i8 == -1) {
            if (this.f3030p == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.f3032r += (long) i8;
        q(i8);
        return i8;
    }

    private void x() throws IOException {
        if (this.f3031q == this.f3029o) {
            return;
        }
        while (true) {
            long j6 = this.f3031q;
            long j7 = this.f3029o;
            if (j6 == j7) {
                return;
            }
            long j8 = j7 - j6;
            int i6 = ((InputStream) s0.j(this.f3027m)).read(f3018s, 0, (int) Math.min(j8, r0.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (i6 == -1) {
                throw new EOFException();
            }
            this.f3031q += (long) i6;
            q(i6);
        }
    }

    @Override // q2.l
    public long b(o oVar) throws a0.c {
        this.f3025k = oVar;
        long j6 = 0;
        this.f3032r = 0L;
        this.f3031q = 0L;
        s(oVar);
        try {
            Response responseExecute = this.f3019e.newCall(v(oVar)).execute();
            this.f3026l = responseExecute;
            ResponseBody responseBody = (ResponseBody) com.google.android.exoplayer2.util.a.e(responseExecute.body());
            this.f3027m = responseBody.byteStream();
            int iCode = responseExecute.code();
            if (!responseExecute.isSuccessful()) {
                try {
                    byte[] bArrQ0 = s0.Q0((InputStream) com.google.android.exoplayer2.util.a.e(this.f3027m));
                    Map<String, List<String>> multimap = responseExecute.headers().toMultimap();
                    u();
                    a0.e eVar = new a0.e(iCode, responseExecute.message(), multimap, oVar, bArrQ0);
                    if (iCode != 416) {
                        throw eVar;
                    }
                    eVar.initCause(new m(0));
                    throw eVar;
                } catch (IOException e6) {
                    throw new a0.c("Error reading non-2xx response body", e6, oVar, 1);
                }
            }
            MediaType mediaTypeContentType = responseBody.contentType();
            String string = mediaTypeContentType != null ? mediaTypeContentType.toString() : HttpUrl.FRAGMENT_ENCODE_SET;
            k kVar = this.f3024j;
            if (kVar != null && !kVar.apply(string)) {
                u();
                throw new a0.d(string, oVar);
            }
            if (iCode == 200) {
                long j7 = oVar.f13028g;
                if (j7 != 0) {
                    j6 = j7;
                }
            }
            this.f3029o = j6;
            long j8 = oVar.f13029h;
            if (j8 != -1) {
                this.f3030p = j8;
            } else {
                long jContentLength = responseBody.contentLength();
                this.f3030p = jContentLength != -1 ? jContentLength - this.f3029o : -1L;
            }
            this.f3028n = true;
            t(oVar);
            return this.f3030p;
        } catch (IOException e7) {
            throw new a0.c("Unable to connect", e7, oVar, 1);
        }
    }

    @Override // q2.l
    public void close() {
        if (this.f3028n) {
            this.f3028n = false;
            r();
            u();
        }
    }

    @Override // q2.f, q2.l
    public Map f() {
        Response response = this.f3026l;
        return response == null ? Collections.emptyMap() : response.headers().toMultimap();
    }

    @Override // q2.l
    public Uri k() {
        Response response = this.f3026l;
        if (response == null) {
            return null;
        }
        return Uri.parse(response.request().url().toString());
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws a0.c {
        try {
            x();
            return w(bArr, i6, i7);
        } catch (IOException e6) {
            throw new a0.c(e6, (o) com.google.android.exoplayer2.util.a.e(this.f3025k), 2);
        }
    }
}
