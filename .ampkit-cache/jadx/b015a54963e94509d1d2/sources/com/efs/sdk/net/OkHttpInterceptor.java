package com.efs.sdk.net;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.net.a.a.e;
import com.efs.sdk.net.a.a.f;
import com.efs.sdk.net.a.a.g;
import com.efs.sdk.net.a.a.h;
import defpackage.am2;
import defpackage.gq;
import defpackage.hq;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.InflaterOutputStream;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
public class OkHttpInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f8859a = g.b();

    static class a extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ResponseBody f8860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final hq f8861b;

        public a(ResponseBody responseBody, InputStream inputStream) {
            this.f8860a = responseBody;
            this.f8861b = am2.d(am2.l(inputStream));
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.f8860a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.f8860a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public final hq source() {
            return this.f8861b;
        }
    }

    static class b implements f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Request f8863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f8864c;

        public b(String str, Request request, h hVar) {
            this.f8862a = str;
            this.f8863b = request;
            this.f8864c = hVar;
        }

        @Override // com.efs.sdk.net.a.a.f.c
        public final String a() {
            return this.f8862a;
        }

        @Override // com.efs.sdk.net.a.a.f.b
        public final String b() {
            return this.f8863b.url().toString();
        }

        @Override // com.efs.sdk.net.a.a.f.b
        public final String c() {
            return this.f8863b.method();
        }

        @Override // com.efs.sdk.net.a.a.f.b
        public final byte[] d() throws IOException {
            RequestBody requestBodyBody = this.f8863b.body();
            if (requestBodyBody == null) {
                return null;
            }
            h hVar = this.f8864c;
            String strHeader = this.f8863b.header("Content-Encoding");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            com.efs.sdk.net.a.a.a aVar = new com.efs.sdk.net.a.a.a("gzip".equals(strHeader) ? e.a(byteArrayOutputStream) : "deflate".equals(strHeader) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream);
            hVar.f8891c = aVar;
            hVar.f8890b = byteArrayOutputStream;
            gq gqVarC = am2.c(am2.h(aVar));
            try {
                requestBodyBody.writeTo(gqVarC);
                gqVarC.close();
                h hVar2 = this.f8864c;
                hVar2.b();
                return hVar2.f8890b.toByteArray();
            } catch (Throwable th) {
                gqVarC.close();
                throw th;
            }
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final int e() {
            return this.f8863b.headers().size();
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final String a(int i) {
            return this.f8863b.headers().name(i);
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final String b(int i) {
            return this.f8863b.headers().value(i);
        }
    }

    static class c implements f.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Request f8866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Response f8867c;
        private final Connection d;

        public c(String str, Request request, Response response, Connection connection) {
            this.f8865a = str;
            this.f8866b = request;
            this.f8867c = response;
            this.d = connection;
        }

        @Override // com.efs.sdk.net.a.a.f.e
        public final String a() {
            return this.f8865a;
        }

        @Override // com.efs.sdk.net.a.a.f.e
        public final int b() {
            return this.f8867c.code();
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final int e() {
            return this.f8867c.headers().size();
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final String a(int i) {
            return this.f8867c.headers().name(i);
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final String b(int i) {
            return this.f8867c.headers().value(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035 A[Catch: all -> 0x002d, TryCatch #4 {all -> 0x002d, blocks: (B:7:0x001d, B:10:0x0024, B:14:0x0035, B:16:0x0050, B:18:0x005a, B:15:0x004b), top: B:64:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b A[Catch: all -> 0x002d, TryCatch #4 {all -> 0x002d, blocks: (B:7:0x001d, B:10:0x0024, B:14:0x0035, B:16:0x0050, B:18:0x005a, B:15:0x004b), top: B:64:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a A[Catch: all -> 0x002d, TryCatch #4 {all -> 0x002d, blocks: (B:7:0x001d, B:10:0x0024, B:14:0x0035, B:16:0x0050, B:18:0x005a, B:15:0x004b), top: B:64:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0 A[Catch: all -> 0x00b3, TryCatch #1 {all -> 0x00b3, blocks: (B:32:0x00ac, B:38:0x00b7, B:40:0x00bd, B:41:0x00ca, B:43:0x00d0, B:45:0x00e0, B:47:0x00eb, B:49:0x00ef, B:50:0x00f3, B:52:0x0106, B:53:0x0119, B:54:0x0120), top: B:59:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119 A[Catch: all -> 0x00b3, TryCatch #1 {all -> 0x00b3, blocks: (B:32:0x00ac, B:38:0x00b7, B:40:0x00bd, B:41:0x00ca, B:43:0x00d0, B:45:0x00e0, B:47:0x00eb, B:49:0x00ef, B:50:0x00f3, B:52:0x0106, B:53:0x0119, B:54:0x0120), top: B:59:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(Interceptor.Chain chain) throws IOException {
        h hVar;
        String str;
        boolean z;
        h hVar2;
        boolean zEnableTracer;
        String str2;
        Connection connection;
        MediaType mediaTypeContentType;
        InputStream inputStreamByteStream;
        Request request = chain.request();
        try {
            Log.d("NetTrace-Interceptor", "begin intercept");
            zEnableTracer = NetManager.getNetConfigManager() != null ? NetManager.getNetConfigManager().enableTracer() : false;
            if (zEnableTracer) {
                if (request == null) {
                }
                com.efs.sdk.net.a.f fVarA = com.efs.sdk.net.a.e.a(chain.call());
                if (fVarA == null) {
                }
                Log.d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(str2)));
                com.efs.sdk.net.a.a.a().a(str2).f8898c = request.url().toString();
                hVar2 = new h(this.f8859a, str2);
                this.f8859a.a(new b(str2, request, hVar2));
            } else {
                try {
                    if (IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                        if (request == null) {
                            Log.d("NetTrace-Interceptor", "intercept request is " + request.toString());
                        } else {
                            Log.d("NetTrace-Interceptor", "intercept request is null~");
                        }
                        com.efs.sdk.net.a.f fVarA2 = com.efs.sdk.net.a.e.a(chain.call());
                        str2 = fVarA2 == null ? fVarA2.f8903a : "unknown";
                        try {
                            Log.d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(str2)));
                            com.efs.sdk.net.a.a.a().a(str2).f8898c = request.url().toString();
                            hVar2 = new h(this.f8859a, str2);
                            try {
                                this.f8859a.a(new b(str2, request, hVar2));
                            } catch (Throwable th) {
                                boolean z2 = zEnableTracer;
                                hVar = hVar2;
                                th = th;
                                str = str2;
                                z = z2;
                                th.printStackTrace();
                                hVar2 = hVar;
                                zEnableTracer = z;
                                str2 = str;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            str = str2;
                            z = zEnableTracer;
                            hVar = null;
                        }
                    } else {
                        Log.d("NetTrace-Interceptor", "net enable is false~");
                        hVar2 = null;
                        str2 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = null;
                    z = zEnableTracer;
                    hVar = null;
                    th.printStackTrace();
                    hVar2 = hVar;
                    zEnableTracer = z;
                    str2 = str;
                    Response responseProceed = chain.proceed(request);
                    if (!zEnableTracer) {
                    }
                    if (hVar2 != null) {
                        hVar2.b();
                        f fVar = hVar2.f8889a;
                        hVar2.f8890b.size();
                        fVar.a();
                    }
                    connection = chain.connection();
                    if (connection != null) {
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            hVar = null;
            str = null;
            z = false;
        }
        Response responseProceed2 = chain.proceed(request);
        if (!zEnableTracer) {
            try {
                if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                    return responseProceed2;
                }
            } catch (Throwable th5) {
                th5.printStackTrace();
                return responseProceed2;
            }
        }
        if (hVar2 != null && hVar2.a()) {
            hVar2.b();
            f fVar2 = hVar2.f8889a;
            hVar2.f8890b.size();
            fVar2.a();
        }
        connection = chain.connection();
        if (connection != null) {
            throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
        }
        this.f8859a.a(new c(str2, request, responseProceed2, connection));
        ResponseBody responseBodyBody = responseProceed2.body();
        if (responseBodyBody != null) {
            mediaTypeContentType = responseBodyBody.contentType();
            inputStreamByteStream = responseBodyBody.byteStream();
        } else {
            mediaTypeContentType = null;
            inputStreamByteStream = null;
        }
        f fVar3 = this.f8859a;
        String string = mediaTypeContentType != null ? mediaTypeContentType.toString() : null;
        String strHeader = responseProceed2.header("Content-Encoding");
        new com.efs.sdk.net.a.a.c(this.f8859a, str2);
        InputStream inputStreamA = fVar3.a(str2, string, strHeader, inputStreamByteStream);
        return inputStreamA != null ? responseProceed2.newBuilder().body(new a(responseBodyBody, inputStreamA)).build() : responseProceed2;
    }
}
