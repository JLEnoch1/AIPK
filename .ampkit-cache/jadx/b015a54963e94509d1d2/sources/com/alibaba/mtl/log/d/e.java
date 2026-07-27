package com.alibaba.mtl.log.d;

import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.http.HttpClient;
import com.huawei.hms.framework.common.ContainerUtils;
import com.ut.mini.internal.CustomDNS;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static w f3276a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static x f63a;

    public static class a {
        public int F = -1;
        public byte[] data = null;
    }

    static {
        System.setProperty("http.keepAlive", RequestConstant.TRUE);
        f63a = null;
        f3276a = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0249 A[Catch: IOException -> 0x0264, all -> 0x027b, LOOP:0: B:126:0x0242->B:128:0x0249, LOOP_END, TRY_LEAVE, TryCatch #19 {IOException -> 0x0264, blocks: (B:125:0x023b, B:126:0x0242, B:128:0x0249), top: B:211:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x024d A[EDGE_INSN: B:203:0x024d->B:130:0x024d BREAK  A[LOOP:0: B:126:0x0242->B:128:0x0249], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x027f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a a(int i, String str, Map<String, Object> map, boolean z) throws Throwable {
        String str2;
        byte[] byteArray;
        Throwable th;
        DataOutputStream dataOutputStream;
        Throwable th2;
        DataOutputStream dataOutputStream2;
        InputStream gZIPInputStream;
        Throwable th3;
        InputStream inputStream;
        byte[] bArr;
        int i2;
        a aVar = new a();
        if (TextUtils.isEmpty(str)) {
            return aVar;
        }
        String str3 = str;
        String[] strArrResolveUrl = CustomDNS.instance().resolveUrl(str3);
        char c2 = 1;
        if (strArrResolveUrl == null || strArrResolveUrl.length < 2) {
            str2 = null;
        } else {
            str3 = strArrResolveUrl[0];
            str2 = strArrResolveUrl[1];
        }
        try {
            URL url = new URL(str3);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection != null) {
                if (httpURLConnection instanceof HttpsURLConnection) {
                    String host = url.getHost();
                    if (TextUtils.isEmpty(host)) {
                        return aVar;
                    }
                    x xVar = f63a;
                    if (xVar == null || !host.equals(xVar.getHost())) {
                        i.a("UrlWrapper", "new SslSocketFactory");
                        f63a = new x(host);
                    }
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f63a);
                    w wVar = f3276a;
                    if (wVar == null || !host.equals(wVar.getHost())) {
                        i.a("UrlWrapper", "new HostnameVerifier");
                        f3276a = new w(host);
                    }
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f3276a);
                    return aVar;
                }
                if (i == 2 || i == 3) {
                    httpURLConnection.setDoOutput(true);
                }
                httpURLConnection.setDoInput(true);
                try {
                    if (i == 2 || i == 3) {
                        httpURLConnection.setRequestMethod("POST");
                    } else {
                        httpURLConnection.setRequestMethod("GET");
                    }
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(60000);
                    httpURLConnection.setRequestProperty("Connection", "close");
                    if (z) {
                        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip,deflate");
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        httpURLConnection.setRequestProperty("Host", str2);
                    }
                    httpURLConnection.setInstanceFollowRedirects(true);
                    if (i == 2 || i == 3) {
                        if (i == 2) {
                            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=GJircTeP");
                        } else if (i == 3) {
                            httpURLConnection.setRequestProperty("Content-Type", Headers.VALUE_APPLICATION_URLENCODED);
                        }
                        if (map == null || map.size() <= 0) {
                            byteArray = null;
                        } else {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            Set<String> setKeySet = map.keySet();
                            String[] strArr = new String[setKeySet.size()];
                            setKeySet.toArray(strArr);
                            String[] strArrA = g.a().a(strArr, true);
                            int length = strArrA.length;
                            int i3 = 0;
                            while (i3 < length) {
                                String str4 = strArrA[i3];
                                if (i == 2) {
                                    byte[] bArr2 = (byte[]) map.get(str4);
                                    if (bArr2 != null) {
                                        try {
                                            Object[] objArr = new Object[2];
                                            objArr[0] = str4;
                                            objArr[c2] = str4;
                                            byteArrayOutputStream.write(String.format("--GJircTeP\r\nContent-Disposition: form-data; name=\"%s\"; filename=\"%s\"\r\nContent-Type: application/octet-stream \r\n\r\n", objArr).getBytes());
                                            byteArrayOutputStream.write(bArr2);
                                            byteArrayOutputStream.write(HttpClient.NEWLINE.getBytes());
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                } else if (i == 3) {
                                    String str5 = (String) map.get(str4);
                                    if (byteArrayOutputStream.size() > 0) {
                                        try {
                                            byteArrayOutputStream.write(("&" + str4 + ContainerUtils.KEY_VALUE_DELIMITER + str5).getBytes());
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                        }
                                    } else {
                                        try {
                                            byteArrayOutputStream.write((str4 + ContainerUtils.KEY_VALUE_DELIMITER + str5).getBytes());
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                }
                                i3++;
                                c2 = 1;
                            }
                            if (i == 2) {
                                try {
                                    byteArrayOutputStream.write("--GJircTeP--\r\n".getBytes());
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(byteArray != null ? byteArray.length : 0));
                    } else {
                        byteArray = null;
                    }
                    try {
                        httpURLConnection.connect();
                        if ((i == 2 || i == 3) && byteArray != null && byteArray.length > 0) {
                            dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                            try {
                                dataOutputStream2.write(byteArray);
                                dataOutputStream2.flush();
                            } catch (Exception e5) {
                                e = e5;
                                dataOutputStream = dataOutputStream2;
                                try {
                                    e.printStackTrace();
                                    i.a("UtAnalytics", "http", e);
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (IOException e6) {
                                            e6.printStackTrace();
                                        }
                                    }
                                    return aVar;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    th = th2;
                                    if (dataOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        dataOutputStream.close();
                                        throw th;
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                                dataOutputStream = dataOutputStream2;
                                th = th2;
                                if (dataOutputStream == null) {
                                }
                            }
                        } else {
                            dataOutputStream2 = null;
                        }
                        if (dataOutputStream2 != null) {
                            try {
                                dataOutputStream2.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        try {
                            int responseCode = httpURLConnection.getResponseCode();
                            aVar.F = responseCode;
                            i.a("UtAnalytics", "responseCode:", Integer.valueOf(responseCode));
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            try {
                                if (z) {
                                    try {
                                        if ("gzip".equals(httpURLConnection.getContentEncoding())) {
                                            gZIPInputStream = new GZIPInputStream(httpURLConnection.getInputStream());
                                        }
                                        inputStream = gZIPInputStream;
                                        System.currentTimeMillis();
                                        bArr = new byte[2048];
                                        while (true) {
                                            i2 = inputStream.read(bArr, 0, 2048);
                                            if (i2 == -1) {
                                                byteArrayOutputStream2.write(bArr, 0, i2);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e10) {
                                                    e10.printStackTrace();
                                                }
                                            }
                                        }
                                        inputStream.close();
                                        if (byteArrayOutputStream2.size() > 0) {
                                            aVar.data = byteArrayOutputStream2.toByteArray();
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                        inputStream = null;
                                        e.printStackTrace();
                                        if (inputStream != null) {
                                        }
                                        return aVar;
                                    } catch (Throwable th6) {
                                        th3 = th6;
                                        inputStream = null;
                                        if (inputStream != null) {
                                        }
                                    }
                                }
                                System.currentTimeMillis();
                                bArr = new byte[2048];
                                while (true) {
                                    i2 = inputStream.read(bArr, 0, 2048);
                                    if (i2 == -1) {
                                    }
                                    byteArrayOutputStream2.write(bArr, 0, i2);
                                }
                                inputStream.close();
                                if (byteArrayOutputStream2.size() > 0) {
                                }
                            } catch (IOException e12) {
                                e = e12;
                                e.printStackTrace();
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                return aVar;
                            }
                        } catch (Throwable th7) {
                            th3 = th7;
                            if (inputStream != null) {
                                throw th3;
                            }
                            try {
                                inputStream.close();
                                throw th3;
                            } catch (Exception e14) {
                                e14.printStackTrace();
                                throw th3;
                            }
                        }
                        gZIPInputStream = new DataInputStream(httpURLConnection.getInputStream());
                        inputStream = gZIPInputStream;
                    } catch (Exception e15) {
                        e = e15;
                        dataOutputStream = null;
                    } catch (Throwable th8) {
                        th = th8;
                        dataOutputStream = null;
                        if (dataOutputStream == null) {
                        }
                    }
                } catch (ProtocolException e16) {
                    e16.printStackTrace();
                }
            } else {
                i.a("UtAnalytics", "conn", httpURLConnection);
            }
            return aVar;
        } catch (MalformedURLException e17) {
            e17.printStackTrace();
            return aVar;
        } catch (IOException e18) {
            e18.printStackTrace();
            return aVar;
        }
    }
}
