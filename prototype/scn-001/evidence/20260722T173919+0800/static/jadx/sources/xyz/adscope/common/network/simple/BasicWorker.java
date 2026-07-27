package xyz.adscope.common.network.simple;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.Callable;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.Kalle;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.exception.NoCacheError;
import xyz.adscope.common.network.exception.ParseError;
import xyz.adscope.common.network.simple.SimpleRequest;
import xyz.adscope.common.network.simple.cache.Cache;
import xyz.adscope.common.network.simple.cache.CacheMode;
import xyz.adscope.common.network.simple.cache.CacheStore;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
abstract class BasicWorker<T extends SimpleRequest, Succeed, Failed> implements Callable<SimpleResponse<Succeed, Failed>> {
    private static final long f = System.currentTimeMillis() + 3153600000000L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f28158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheStore f28159b = Kalle.getConfig().getCacheStore();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Converter f28160c;
    private final Type d;
    private final Type e;

    /* JADX INFO: renamed from: xyz.adscope.common.network.simple.BasicWorker$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28161a;

        static {
            int[] iArr = new int[CacheMode.values().length];
            f28161a = iArr;
            try {
                iArr[CacheMode.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28161a[CacheMode.HTTP_YES_THEN_WRITE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28161a[CacheMode.NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28161a[CacheMode.NETWORK_YES_THEN_HTTP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28161a[CacheMode.NETWORK_YES_THEN_WRITE_CACHE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28161a[CacheMode.NETWORK_NO_THEN_READ_CACHE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28161a[CacheMode.READ_CACHE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f28161a[CacheMode.READ_CACHE_NO_THEN_NETWORK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f28161a[CacheMode.READ_CACHE_NO_THEN_HTTP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    BasicWorker(T t, Type type, Type type2) {
        this.f28158a = t;
        this.d = type;
        this.e = type2;
        this.f28160c = t.converter() == null ? Kalle.getConfig().getConverter() : t.converter();
    }

    private void a() {
        Cache cache;
        int i = AnonymousClass1.f28161a[this.f28158a.cacheMode().ordinal()];
        if ((i == 1 || i == 2) && (cache = this.f28159b.get(this.f28158a.cacheKey())) != null) {
            a(cache.getHeaders());
        }
    }

    private Response b() throws NoCacheError {
        Cache cache;
        int i = AnonymousClass1.f28161a[this.f28158a.cacheMode().ordinal()];
        if (i == 1) {
            Cache cache2 = this.f28159b.get(this.f28158a.cacheKey());
            if (cache2 != null && cache2.getExpires() > System.currentTimeMillis()) {
                return a(cache2.getCode(), cache2.getHeaders(), cache2.getBody());
            }
        } else {
            if (i == 7) {
                Cache cache3 = this.f28159b.get(this.f28158a.cacheKey());
                if (cache3 != null) {
                    return a(cache3.getCode(), cache3.getHeaders(), cache3.getBody());
                }
                throw new NoCacheError("No cache found.");
            }
            if ((i == 8 || i == 9) && (cache = this.f28159b.get(this.f28158a.cacheKey())) != null) {
                return a(cache.getCode(), cache.getHeaders(), cache.getBody());
            }
        }
        return null;
    }

    protected abstract Response a(T t);

    public abstract void cancel();

    @Override // java.util.concurrent.Callable
    public final SimpleResponse<Succeed, Failed> call() throws NoCacheError {
        Response responseB = b();
        if (responseB != null) {
            return a(responseB, true);
        }
        a();
        try {
            try {
                Response responseA = a(this.f28158a);
                int iCode = responseA.code();
                if (iCode == 304) {
                    Response responseA2 = a(-1);
                    if (responseA2 != null) {
                        SimpleResponse<Succeed, Failed> simpleResponseA = a(responseA2, true);
                        IOUtils.closeQuietly(responseA);
                        return simpleResponseA;
                    }
                    SimpleResponse<Succeed, Failed> simpleResponseA2 = a(responseA, false);
                    IOUtils.closeQuietly(responseA);
                    return simpleResponseA2;
                }
                Headers headers = responseA.headers();
                byte[] bArrByteArray = new byte[0];
                if (iCode != 204 && iCode != 302) {
                    bArrByteArray = responseA.body().byteArray();
                }
                String strLocationUrl = responseA.locationUrl();
                IOUtils.closeQuietly(responseA);
                b(iCode, headers, bArrByteArray);
                Response responseA3 = a(iCode, headers, bArrByteArray, strLocationUrl);
                SimpleResponse<Succeed, Failed> simpleResponseA3 = a(responseA3, false);
                IOUtils.closeQuietly(responseA3);
                return simpleResponseA3;
            } catch (IOException e) {
                Response responseA4 = a(-1);
                if (responseA4 == null) {
                    throw e;
                }
                SimpleResponse<Succeed, Failed> simpleResponseA4 = a(responseA4, true);
                IOUtils.closeQuietly(responseB);
                return simpleResponseA4;
            }
        } catch (Throwable th) {
            IOUtils.closeQuietly(responseB);
            throw th;
        }
    }

    private Response a(int i) {
        Cache cache;
        Cache cache2;
        int i2 = AnonymousClass1.f28161a[this.f28158a.cacheMode().ordinal()];
        if (i2 == 1 || i2 == 2) {
            if (i != 304 || (cache = this.f28159b.get(this.f28158a.cacheKey())) == null) {
                return null;
            }
            return a(cache.getCode(), cache.getHeaders(), cache.getBody());
        }
        if (i2 == 6) {
            Cache cache3 = this.f28159b.get(this.f28158a.cacheKey());
            if (cache3 != null) {
                return a(cache3.getCode(), cache3.getHeaders(), cache3.getBody());
            }
            return null;
        }
        if (i2 == 9 && i == 304 && (cache2 = this.f28159b.get(this.f28158a.cacheKey())) != null) {
            return a(cache2.getCode(), cache2.getHeaders(), cache2.getBody());
        }
        return null;
    }

    private void b(int i, Headers headers, byte[] bArr) {
        int i2 = AnonymousClass1.f28161a[this.f28158a.cacheMode().ordinal()];
        if (i2 == 1) {
            long jAnalysisCacheExpires = Headers.analysisCacheExpires(headers);
            if (jAnalysisCacheExpires > 0 || headers.getLastModified() > 0) {
                a(i, headers, bArr, jAnalysisCacheExpires);
                return;
            }
            return;
        }
        if (i2 == 2) {
            a(i, headers, bArr, f);
            return;
        }
        if (i2 == 4) {
            long jAnalysisCacheExpires2 = Headers.analysisCacheExpires(headers);
            if (jAnalysisCacheExpires2 > 0 || headers.getLastModified() > 0) {
                a(i, headers, bArr, jAnalysisCacheExpires2);
                return;
            }
            return;
        }
        if (i2 == 5) {
            a(i, headers, bArr, f);
            return;
        }
        if (i2 != 9) {
            return;
        }
        long jAnalysisCacheExpires3 = Headers.analysisCacheExpires(headers);
        if (jAnalysisCacheExpires3 > 0 || headers.getLastModified() > 0) {
            a(i, headers, bArr, jAnalysisCacheExpires3);
        }
    }

    private void a(Headers headers) {
        Headers headers2 = this.f28158a.headers();
        String eTag = headers.getETag();
        if (eTag != null) {
            headers2.set("If-None-Match", eTag);
        }
        long lastModified = headers.getLastModified();
        if (lastModified > 0) {
            headers2.set("If-Modified-Since", Headers.formatMillisToGMT(lastModified));
        }
    }

    private void a(int i, Headers headers, byte[] bArr, long j) {
        String strCacheKey = this.f28158a.cacheKey();
        Cache cache = new Cache();
        cache.setKey(strCacheKey);
        cache.setCode(i);
        cache.setHeaders(headers);
        cache.setBody(bArr);
        cache.setExpires(j);
        this.f28159b.replace(strCacheKey, cache);
    }

    private Response a(int i, Headers headers, byte[] bArr, String str) {
        return Response.newBuilder().code(i).headers(headers).body(new ByteArrayBody(headers.getContentType(), bArr)).locationUrl(str).build();
    }

    private Response a(int i, Headers headers, byte[] bArr) {
        return Response.newBuilder().code(i).headers(headers).body(new ByteArrayBody(headers.getContentType(), bArr)).build();
    }

    private SimpleResponse<Succeed, Failed> a(Response response, boolean z) throws IOException {
        try {
            return this.f28160c.convert(this.d, this.e, response, z);
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new ParseError("An exception occurred while parsing the data.", e2);
        }
    }
}
