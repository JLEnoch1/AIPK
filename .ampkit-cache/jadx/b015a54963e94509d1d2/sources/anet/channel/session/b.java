package anet.channel.session;

import android.os.Build;
import android.util.Pair;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.a;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.c;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import com.taobao.accs.common.Constants;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class b {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f1644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Map<String, List<String>> f1645c;
        public int d;
        public boolean e;
    }

    private b() {
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02ab A[Catch: all -> 0x028e, TryCatch #21 {all -> 0x028e, blocks: (B:12:0x0033, B:14:0x003d, B:22:0x00a3, B:24:0x00a8, B:26:0x00b1, B:28:0x00b7, B:30:0x0119, B:32:0x0123, B:34:0x0129, B:36:0x0132, B:96:0x0296, B:98:0x029c, B:100:0x02a3, B:102:0x02ab, B:104:0x02bf, B:103:0x02ba, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227, B:129:0x033c, B:131:0x0367, B:140:0x03a4, B:142:0x03cf, B:112:0x02e0, B:120:0x0315, B:150:0x0409, B:158:0x0431, B:166:0x0457, B:174:0x047d), top: B:211:0x0033, inners: #27, #31, #32, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ba A[Catch: all -> 0x028e, TryCatch #21 {all -> 0x028e, blocks: (B:12:0x0033, B:14:0x003d, B:22:0x00a3, B:24:0x00a8, B:26:0x00b1, B:28:0x00b7, B:30:0x0119, B:32:0x0123, B:34:0x0129, B:36:0x0132, B:96:0x0296, B:98:0x029c, B:100:0x02a3, B:102:0x02ab, B:104:0x02bf, B:103:0x02ba, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227, B:129:0x033c, B:131:0x0367, B:140:0x03a4, B:142:0x03cf, B:112:0x02e0, B:120:0x0315, B:150:0x0409, B:158:0x0431, B:166:0x0457, B:174:0x047d), top: B:211:0x0033, inners: #27, #31, #32, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0367 A[Catch: all -> 0x028e, TRY_LEAVE, TryCatch #21 {all -> 0x028e, blocks: (B:12:0x0033, B:14:0x003d, B:22:0x00a3, B:24:0x00a8, B:26:0x00b1, B:28:0x00b7, B:30:0x0119, B:32:0x0123, B:34:0x0129, B:36:0x0132, B:96:0x0296, B:98:0x029c, B:100:0x02a3, B:102:0x02ab, B:104:0x02bf, B:103:0x02ba, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227, B:129:0x033c, B:131:0x0367, B:140:0x03a4, B:142:0x03cf, B:112:0x02e0, B:120:0x0315, B:150:0x0409, B:158:0x0431, B:166:0x0457, B:174:0x047d), top: B:211:0x0033, inners: #27, #31, #32, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03cf A[Catch: all -> 0x028e, TRY_LEAVE, TryCatch #21 {all -> 0x028e, blocks: (B:12:0x0033, B:14:0x003d, B:22:0x00a3, B:24:0x00a8, B:26:0x00b1, B:28:0x00b7, B:30:0x0119, B:32:0x0123, B:34:0x0129, B:36:0x0132, B:96:0x0296, B:98:0x029c, B:100:0x02a3, B:102:0x02ab, B:104:0x02bf, B:103:0x02ba, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227, B:129:0x033c, B:131:0x0367, B:140:0x03a4, B:142:0x03cf, B:112:0x02e0, B:120:0x0315, B:150:0x0409, B:158:0x0431, B:166:0x0457, B:174:0x047d), top: B:211:0x0033, inners: #27, #31, #32, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x038d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0220 A[Catch: Exception -> 0x0276, SSLException -> 0x0278, SSLHandshakeException -> 0x027b, all -> 0x028e, IOException -> 0x02dc, CancellationException -> 0x0311, ConnectException -> 0x0405, ConnectTimeoutException -> 0x042d, SocketTimeoutException -> 0x0453, UnknownHostException -> 0x0479, TryCatch #3 {Exception -> 0x0276, blocks: (B:36:0x0132, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227), top: B:197:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0246 A[Catch: Exception -> 0x0276, SSLException -> 0x0278, SSLHandshakeException -> 0x027b, all -> 0x028e, IOException -> 0x02dc, CancellationException -> 0x0311, ConnectException -> 0x0405, ConnectTimeoutException -> 0x042d, SocketTimeoutException -> 0x0453, UnknownHostException -> 0x0479, TRY_ENTER, TryCatch #3 {Exception -> 0x0276, blocks: (B:36:0x0132, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227), top: B:197:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x025f A[Catch: Exception -> 0x0276, SSLException -> 0x0278, SSLHandshakeException -> 0x027b, all -> 0x028e, IOException -> 0x02dc, CancellationException -> 0x0311, ConnectException -> 0x0405, ConnectTimeoutException -> 0x042d, SocketTimeoutException -> 0x0453, UnknownHostException -> 0x0479, TRY_LEAVE, TryCatch #3 {Exception -> 0x0276, blocks: (B:36:0x0132, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227), top: B:197:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x029c A[Catch: all -> 0x028e, TryCatch #21 {all -> 0x028e, blocks: (B:12:0x0033, B:14:0x003d, B:22:0x00a3, B:24:0x00a8, B:26:0x00b1, B:28:0x00b7, B:30:0x0119, B:32:0x0123, B:34:0x0129, B:36:0x0132, B:96:0x0296, B:98:0x029c, B:100:0x02a3, B:102:0x02ab, B:104:0x02bf, B:103:0x02ba, B:43:0x0196, B:45:0x01ad, B:47:0x01cf, B:56:0x01e2, B:58:0x01fd, B:60:0x020b, B:61:0x0212, B:65:0x022f, B:68:0x0246, B:70:0x025f, B:63:0x0220, B:64:0x0227, B:129:0x033c, B:131:0x0367, B:140:0x03a4, B:142:0x03cf, B:112:0x02e0, B:120:0x0315, B:150:0x0409, B:158:0x0431, B:166:0x0457, B:174:0x047d), top: B:211:0x0033, inners: #27, #31, #32, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a a(Request request, RequestCb requestCb) {
        String str;
        String str2;
        String str3;
        String str4;
        SSLException sSLException;
        SSLHandshakeException sSLHandshakeException;
        Exception exc;
        String str5;
        RequestStatistic requestStatistic;
        int i;
        String singleHeaderFieldByKey;
        String str6 = "hostnameVerifier";
        String str7 = "sslSocketFactory";
        String str8 = "SSL Error Info.";
        String str9 = "";
        a aVar = new a();
        Throwable th = null;
        if (request == null || request.getUrl() == null) {
            if (requestCb != null) {
                requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), new RequestStatistic(null, null));
            }
            return aVar;
        }
        Request requestBuild = request;
        HttpURLConnection httpURLConnectionA = null;
        while (NetworkStatusHelper.isConnected()) {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        httpURLConnectionA = a(requestBuild);
                                        if (ALog.isPrintLog(2)) {
                                            try {
                                                ALog.i("awcn.HttpConnector", str9, requestBuild.getSeq(), "request URL", httpURLConnectionA.getURL().toString());
                                                ALog.i("awcn.HttpConnector", str9, requestBuild.getSeq(), "request Method", httpURLConnectionA.getRequestMethod());
                                                ALog.i("awcn.HttpConnector", str9, requestBuild.getSeq(), "request headers", httpURLConnectionA.getRequestProperties().toString());
                                            } catch (SSLHandshakeException e) {
                                                sSLHandshakeException = e;
                                                str = str6;
                                                str2 = str7;
                                                str3 = str8;
                                                c.a.f1690a.b(requestBuild.getHost());
                                                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, sSLHandshakeException);
                                                ALog.e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), sSLHandshakeException);
                                                if (httpURLConnectionA instanceof HttpsURLConnection) {
                                                    ALog.e("awcn.HttpConnector", str3, requestBuild.getSeq(), str2, ((HttpsURLConnection) httpURLConnectionA).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionA).getHostnameVerifier());
                                                }
                                                if (httpURLConnectionA != null) {
                                                    try {
                                                        httpURLConnectionA.disconnect();
                                                    } catch (Exception e2) {
                                                        ALog.e("awcn.HttpConnector", "http disconnect", null, e2, new Object[0]);
                                                    }
                                                }
                                            } catch (SSLException e3) {
                                                sSLException = e3;
                                                str = str6;
                                                str2 = str7;
                                                str3 = str8;
                                                c.a.f1690a.b(requestBuild.getHost());
                                                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, sSLException);
                                                ALog.e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), sSLException);
                                                if (httpURLConnectionA instanceof HttpsURLConnection) {
                                                    ALog.e("awcn.HttpConnector", str3, requestBuild.getSeq(), str2, ((HttpsURLConnection) httpURLConnectionA).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionA).getHostnameVerifier());
                                                }
                                                if (httpURLConnectionA != null) {
                                                    try {
                                                        httpURLConnectionA.disconnect();
                                                    } catch (Exception e4) {
                                                        ALog.e("awcn.HttpConnector", "http disconnect", null, e4, new Object[0]);
                                                    }
                                                }
                                            } catch (Exception e5) {
                                                exc = e5;
                                                str4 = str9;
                                                if ((exc.getMessage() == null ? exc.getMessage() : str4).contains("not verified")) {
                                                }
                                                ALog.e("awcn.HttpConnector", "HTTP Exception", requestBuild.getSeq(), exc, new Object[0]);
                                                if (httpURLConnectionA != null) {
                                                }
                                            }
                                        }
                                        str5 = str6;
                                        str2 = str7;
                                        try {
                                            requestBuild.f1624a.sendStart = System.currentTimeMillis();
                                            requestStatistic = requestBuild.f1624a;
                                            str3 = str8;
                                        } catch (SSLHandshakeException e6) {
                                            e = e6;
                                            str3 = str8;
                                        } catch (SSLException e7) {
                                            e = e7;
                                            str3 = str8;
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        str4 = str9;
                                    }
                                } finally {
                                }
                            } catch (ConnectException e9) {
                                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_CONNECT_EXCEPTION, e9);
                                ALog.e("awcn.HttpConnector", "HTTP Connect Exception", requestBuild.getSeq(), e9, new Object[0]);
                                NetworkStatusHelper.printNetworkDetail();
                                if (httpURLConnectionA != null) {
                                    try {
                                        httpURLConnectionA.disconnect();
                                    } catch (Exception e10) {
                                        ALog.e("awcn.HttpConnector", "http disconnect", null, e10, new Object[0]);
                                    }
                                }
                            }
                        } catch (IOException e11) {
                            a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_IO_EXCEPTION, e11);
                            ALog.e("awcn.HttpConnector", "IO Exception", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), e11);
                            NetworkStatusHelper.printNetworkDetail();
                            if (httpURLConnectionA != null) {
                                try {
                                    httpURLConnectionA.disconnect();
                                } catch (Exception e12) {
                                    ALog.e("awcn.HttpConnector", "http disconnect", null, e12, new Object[0]);
                                }
                            }
                        }
                    } catch (UnknownHostException e13) {
                        a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_UNKNOWN_HOST_EXCEPTION, e13);
                        ALog.e("awcn.HttpConnector", "Unknown Host Exception", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), e13);
                        NetworkStatusHelper.printNetworkDetail();
                        if (httpURLConnectionA != null) {
                            try {
                                httpURLConnectionA.disconnect();
                            } catch (Exception e14) {
                                ALog.e("awcn.HttpConnector", "http disconnect", null, e14, new Object[0]);
                            }
                        }
                    } catch (ConnectTimeoutException e15) {
                        a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_CONN_TIME_OUT, e15);
                        ALog.e("awcn.HttpConnector", "HTTP Connect Timeout", requestBuild.getSeq(), e15, new Object[0]);
                        NetworkStatusHelper.printNetworkDetail();
                        if (httpURLConnectionA != null) {
                            try {
                                httpURLConnectionA.disconnect();
                            } catch (Exception e16) {
                                ALog.e("awcn.HttpConnector", "http disconnect", null, e16, new Object[0]);
                            }
                        }
                    }
                } catch (SSLHandshakeException e17) {
                    e = e17;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                } catch (SSLException e18) {
                    e = e18;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                }
            } catch (SocketTimeoutException e19) {
                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SOCKET_TIME_OUT, e19);
                ALog.e("awcn.HttpConnector", "HTTP Socket Timeout", requestBuild.getSeq(), e19, new Object[0]);
                NetworkStatusHelper.printNetworkDetail();
                if (httpURLConnectionA != null) {
                    try {
                        httpURLConnectionA.disconnect();
                    } catch (Exception e20) {
                        ALog.e("awcn.HttpConnector", "http disconnect", null, e20, new Object[0]);
                    }
                }
            } catch (CancellationException e21) {
                a(requestBuild, aVar, requestCb, -204, e21);
                ALog.e("awcn.HttpConnector", "HTTP Request Cancel", requestBuild.getSeq(), e21, new Object[0]);
                if (httpURLConnectionA != null) {
                    try {
                        httpURLConnectionA.disconnect();
                    } catch (Exception e22) {
                        ALog.e("awcn.HttpConnector", "http disconnect", null, e22, new Object[0]);
                    }
                }
            }
            try {
                str = str5;
            } catch (SSLHandshakeException e23) {
                e = e23;
                str = str5;
                sSLHandshakeException = e;
                c.a.f1690a.b(requestBuild.getHost());
                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, sSLHandshakeException);
                ALog.e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), sSLHandshakeException);
                if (httpURLConnectionA instanceof HttpsURLConnection) {
                }
                if (httpURLConnectionA != null) {
                }
                return aVar;
            } catch (SSLException e24) {
                e = e24;
                str = str5;
                sSLException = e;
                c.a.f1690a.b(requestBuild.getHost());
                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, sSLException);
                ALog.e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), sSLException);
                if (httpURLConnectionA instanceof HttpsURLConnection) {
                }
                if (httpURLConnectionA != null) {
                }
                return aVar;
            }
            try {
                requestStatistic.processTime = requestStatistic.sendStart - requestBuild.f1624a.start;
                httpURLConnectionA.connect();
                a(httpURLConnectionA, requestBuild);
                requestBuild.f1624a.sendEnd = System.currentTimeMillis();
                RequestStatistic requestStatistic2 = requestBuild.f1624a;
                requestStatistic2.sendDataTime = requestStatistic2.sendEnd - requestBuild.f1624a.sendStart;
                aVar.f1643a = httpURLConnectionA.getResponseCode();
                aVar.f1645c = HttpHelper.cloneMap(httpURLConnectionA.getHeaderFields());
                ALog.i("awcn.HttpConnector", str9, requestBuild.getSeq(), "response code", Integer.valueOf(aVar.f1643a));
                ALog.i("awcn.HttpConnector", str9, requestBuild.getSeq(), "response headers", aVar.f1645c);
            } catch (SSLHandshakeException e25) {
                e = e25;
                sSLHandshakeException = e;
                c.a.f1690a.b(requestBuild.getHost());
                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, sSLHandshakeException);
                ALog.e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), sSLHandshakeException);
                if (httpURLConnectionA instanceof HttpsURLConnection) {
                }
                if (httpURLConnectionA != null) {
                }
            } catch (SSLException e26) {
                e = e26;
                sSLException = e;
                c.a.f1690a.b(requestBuild.getHost());
                a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, sSLException);
                ALog.e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), Constants.KEY_HOST, requestBuild.getHost(), sSLException);
                if (httpURLConnectionA instanceof HttpsURLConnection) {
                }
                if (httpURLConnectionA != null) {
                }
            }
            if (!HttpHelper.checkRedirect(requestBuild, aVar.f1643a) || (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(aVar.f1645c, "Location")) == null) {
                str4 = str9;
                requestBuild.f1624a.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(aVar.f1645c, "Content-Encoding");
                requestBuild.f1624a.contentType = HttpHelper.getSingleHeaderFieldByKey(aVar.f1645c, "Content-Type");
                if (!Request.Method.HEAD.equals(requestBuild.getMethod()) || (i = aVar.f1643a) == 304 || i == 204 || (i >= 100 && i < 200)) {
                    if (requestCb != null) {
                        requestCb.onResponseCode(aVar.f1643a, aVar.f1645c);
                    }
                    requestBuild.f1624a.rspStart = System.currentTimeMillis();
                } else {
                    int contentLength = HttpHelper.parseContentLength(aVar.f1645c);
                    aVar.d = contentLength;
                    requestBuild.f1624a.contentLength = contentLength;
                    boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(requestBuild.f1624a.contentEncoding);
                    aVar.e = zEqualsIgnoreCase;
                    if (zEqualsIgnoreCase) {
                        aVar.f1645c.remove("Content-Encoding");
                        aVar.f1645c.remove("Content-Length");
                    }
                    if (requestCb != null) {
                        requestCb.onResponseCode(aVar.f1643a, aVar.f1645c);
                    }
                    requestBuild.f1624a.rspStart = System.currentTimeMillis();
                    a(httpURLConnectionA, requestBuild, aVar, requestCb);
                }
                RequestStatistic requestStatistic3 = requestBuild.f1624a;
                requestStatistic3.firstDataTime = requestStatistic3.rspStart - requestBuild.f1624a.sendEnd;
                if (!requestBuild.f1624a.isDone.get()) {
                    requestBuild.f1624a.ret = 1;
                    requestBuild.f1624a.statusCode = aVar.f1643a;
                    requestBuild.f1624a.msg = HttpConstant.SUCCESS;
                    requestBuild.f1624a.rspEnd = System.currentTimeMillis();
                }
                if (requestCb != null) {
                    requestCb.onFinish(aVar.f1643a, HttpConstant.SUCCESS, requestBuild.f1624a);
                }
                try {
                    httpURLConnectionA.disconnect();
                } catch (Exception e27) {
                    ALog.e("awcn.HttpConnector", "http disconnect", null, e27, new Object[0]);
                }
                return aVar;
            }
            HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
            if (httpUrl == null) {
                str4 = str9;
                ALog.e("awcn.HttpConnector", "redirect url is invalid!", requestBuild.getSeq(), "redirect url", singleHeaderFieldByKey);
                requestBuild.f1624a.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(aVar.f1645c, "Content-Encoding");
                requestBuild.f1624a.contentType = HttpHelper.getSingleHeaderFieldByKey(aVar.f1645c, "Content-Type");
                if (Request.Method.HEAD.equals(requestBuild.getMethod())) {
                    if (requestCb != null) {
                    }
                    requestBuild.f1624a.rspStart = System.currentTimeMillis();
                    RequestStatistic requestStatistic32 = requestBuild.f1624a;
                    requestStatistic32.firstDataTime = requestStatistic32.rspStart - requestBuild.f1624a.sendEnd;
                    if (!requestBuild.f1624a.isDone.get()) {
                    }
                    if (requestCb != null) {
                    }
                    httpURLConnectionA.disconnect();
                }
                return aVar;
            }
            str4 = str9;
            try {
                ALog.i("awcn.HttpConnector", "redirect", requestBuild.getSeq(), "to url", httpUrl.toString());
                requestBuild = requestBuild.newBuilder().setMethod("GET").setBody(null).setUrl(httpUrl).setRedirectTimes(requestBuild.getRedirectTimes() + 1).setSslSocketFactory(null).setHostnameVerifier(null).build();
                requestBuild.f1624a.recordRedirect(aVar.f1643a, httpUrl.simpleUrlString());
                requestBuild.f1624a.locationUrl = singleHeaderFieldByKey;
                try {
                    httpURLConnectionA.disconnect();
                } catch (Exception e28) {
                    ALog.e("awcn.HttpConnector", "http disconnect", null, e28, new Object[0]);
                }
                str8 = str3;
                str7 = str2;
                str6 = str;
                str9 = str4;
                th = null;
            } catch (Exception e29) {
                e = e29;
                exc = e;
                if ((exc.getMessage() == null ? exc.getMessage() : str4).contains("not verified")) {
                    a(requestBuild, aVar, requestCb, -101, exc);
                } else {
                    c.a.f1690a.b(requestBuild.getHost());
                    a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_HOST_NOT_VERIFY_ERROR, exc);
                }
                ALog.e("awcn.HttpConnector", "HTTP Exception", requestBuild.getSeq(), exc, new Object[0]);
                if (httpURLConnectionA != null) {
                    try {
                        httpURLConnectionA.disconnect();
                    } catch (Exception e30) {
                        ALog.e("awcn.HttpConnector", "http disconnect", null, e30, new Object[0]);
                    }
                }
                return aVar;
            }
        }
        a(requestBuild, aVar, requestCb, -200, th);
        return aVar;
    }

    private static void a(Request request, a aVar, RequestCb requestCb, int i, Throwable th) {
        String errMsg = ErrorConstant.getErrMsg(i);
        ALog.e("awcn.HttpConnector", "onException", request.getSeq(), "errorCode", Integer.valueOf(i), "errMsg", errMsg, "url", request.getUrlString(), Constants.KEY_HOST, request.getHost());
        if (aVar != null) {
            aVar.f1643a = i;
        }
        if (!request.f1624a.isDone.get()) {
            request.f1624a.statusCode = i;
            request.f1624a.msg = errMsg;
            request.f1624a.rspEnd = System.currentTimeMillis();
            if (i != -204) {
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(i, errMsg, request.f1624a, th));
            }
        }
        if (requestCb != null) {
            requestCb.onFinish(i, errMsg, request.f1624a);
        }
    }

    private static HttpURLConnection a(Request request) throws IOException {
        HttpURLConnection httpURLConnection;
        Pair<String, Integer> wifiProxy = NetworkStatusHelper.getWifiProxy();
        Proxy proxy = wifiProxy != null ? new Proxy(Proxy.Type.HTTP, new InetSocketAddress((String) wifiProxy.first, ((Integer) wifiProxy.second).intValue())) : null;
        anet.channel.util.g gVarA = anet.channel.util.g.a();
        if (NetworkStatusHelper.getStatus().isMobile() && gVarA != null) {
            proxy = gVarA.b();
        }
        URL url = request.getUrl();
        if (proxy != null) {
            httpURLConnection = (HttpURLConnection) url.openConnection(proxy);
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setConnectTimeout(request.getConnectTimeout());
        httpURLConnection.setReadTimeout(request.getReadTimeout());
        httpURLConnection.setRequestMethod(request.getMethod());
        if (request.containsBody()) {
            httpURLConnection.setDoOutput(true);
        }
        Map<String, String> headers = request.getHeaders();
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
        }
        String host = headers.get("Host");
        if (host == null) {
            host = request.getHost();
        }
        String strConcatString = request.getHttpUrl().containsNonDefaultPort() ? StringUtils.concatString(host, com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR, String.valueOf(request.getHttpUrl().getPort())) : host;
        httpURLConnection.setRequestProperty("Host", strConcatString);
        if (NetworkStatusHelper.getApn().equals("cmwap")) {
            httpURLConnection.setRequestProperty(HttpConstant.X_ONLINE_HOST, strConcatString);
        }
        if (!headers.containsKey("Accept-Encoding")) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        }
        if (gVarA != null) {
            httpURLConnection.setRequestProperty(HttpConstant.AUTHORIZATION, gVarA.c());
        }
        if (url.getProtocol().equalsIgnoreCase("https")) {
            a(httpURLConnection, request, host);
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }

    private static void a(HttpURLConnection httpURLConnection, Request request, String str) {
        if (Integer.parseInt(Build.VERSION.SDK) < 8) {
            ALog.e("awcn.HttpConnector", "supportHttps", "[supportHttps]Froyo 以下版本不支持https", new Object[0]);
            return;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        if (request.getSslSocketFactory() != null) {
            httpsURLConnection.setSSLSocketFactory(request.getSslSocketFactory());
        } else {
            SSLSocketFactory sSLSocketFactory = anet.channel.util.b.f1749a;
            if (sSLSocketFactory != null) {
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                if (ALog.isPrintLog(2)) {
                    ALog.i("awcn.HttpConnector", "HttpSslUtil", request.getSeq(), "SslSocketFactory", anet.channel.util.b.f1749a);
                }
            }
        }
        if (request.getHostnameVerifier() != null) {
            httpsURLConnection.setHostnameVerifier(request.getHostnameVerifier());
            return;
        }
        HostnameVerifier hostnameVerifier = anet.channel.util.b.f1750b;
        if (hostnameVerifier != null) {
            httpsURLConnection.setHostnameVerifier(hostnameVerifier);
            if (ALog.isPrintLog(2)) {
                ALog.i("awcn.HttpConnector", "HttpSslUtil", request.getSeq(), "HostnameVerifier", anet.channel.util.b.f1750b);
                return;
            }
            return;
        }
        httpsURLConnection.setHostnameVerifier(new c(str));
    }

    private static int a(HttpURLConnection httpURLConnection, Request request) {
        int i = 0;
        if (request.containsBody()) {
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = httpURLConnection.getOutputStream();
                    int iPostBody = request.postBody(outputStream);
                    if (outputStream != null) {
                        try {
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e) {
                            ALog.e("awcn.HttpConnector", "postData", request.getSeq(), e, new Object[0]);
                        }
                    }
                    i = iPostBody;
                } catch (Exception e2) {
                    ALog.e("awcn.HttpConnector", "postData error", request.getSeq(), e2, new Object[0]);
                    if (outputStream != null) {
                        try {
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e3) {
                            ALog.e("awcn.HttpConnector", "postData", request.getSeq(), e3, new Object[0]);
                        }
                    }
                }
                long j = i;
                request.f1624a.reqBodyInflateSize = j;
                request.f1624a.reqBodyDeflateSize = j;
                request.f1624a.sendDataSize = j;
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                    } catch (IOException e4) {
                        ALog.e("awcn.HttpConnector", "postData", request.getSeq(), e4, new Object[0]);
                    }
                }
                throw th;
            }
        }
        return i;
    }

    private static void a(HttpURLConnection httpURLConnection, Request request, a aVar, RequestCb requestCb) throws Throwable {
        InputStream errorStream;
        ByteArrayOutputStream byteArrayOutputStream;
        httpURLConnection.getURL().toString();
        anet.channel.util.a aVar2 = null;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException e) {
            if (e instanceof FileNotFoundException) {
                ALog.w("awcn.HttpConnector", "File not found", request.getSeq(), "url", request.getUrlString());
            }
            try {
                errorStream = httpURLConnection.getErrorStream();
            } catch (Exception e2) {
                ALog.e("awcn.HttpConnector", "get error stream failed.", request.getSeq(), e2, new Object[0]);
                errorStream = null;
            }
        }
        if (errorStream == null) {
            a(request, aVar, requestCb, ErrorConstant.ERROR_IO_EXCEPTION, null);
            return;
        }
        if (requestCb == null) {
            int i = aVar.d;
            if (i <= 0) {
                i = 1024;
            } else if (aVar.e) {
                i *= 2;
            }
            byteArrayOutputStream = new ByteArrayOutputStream(i);
        } else {
            byteArrayOutputStream = null;
        }
        try {
            anet.channel.util.a aVar3 = new anet.channel.util.a(errorStream);
            try {
                InputStream gZIPInputStream = aVar.e ? new GZIPInputStream(aVar3) : aVar3;
                ByteArray byteArrayA = null;
                while (!Thread.currentThread().isInterrupted()) {
                    if (byteArrayA == null) {
                        byteArrayA = a.C0014a.f1519a.a(2048);
                    }
                    int from = byteArrayA.readFrom(gZIPInputStream);
                    if (from != -1) {
                        if (byteArrayOutputStream != null) {
                            byteArrayA.writeTo(byteArrayOutputStream);
                        } else {
                            requestCb.onDataReceive(byteArrayA, false);
                            byteArrayA = null;
                        }
                        long j = from;
                        request.f1624a.recDataSize += j;
                        request.f1624a.rspBodyInflateSize += j;
                    } else {
                        if (byteArrayOutputStream != null) {
                            byteArrayA.recycle();
                        } else {
                            requestCb.onDataReceive(byteArrayA, true);
                        }
                        if (byteArrayOutputStream != null) {
                            aVar.f1644b = byteArrayOutputStream.toByteArray();
                        }
                        request.f1624a.recDataTime = System.currentTimeMillis() - request.f1624a.rspStart;
                        request.f1624a.rspBodyDeflateSize = aVar3.a();
                        try {
                            gZIPInputStream.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                }
                throw new CancellationException("task cancelled");
            } catch (Throwable th) {
                th = th;
                aVar2 = aVar3;
                request.f1624a.recDataTime = System.currentTimeMillis() - request.f1624a.rspStart;
                request.f1624a.rspBodyDeflateSize = aVar2.a();
                try {
                    errorStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
