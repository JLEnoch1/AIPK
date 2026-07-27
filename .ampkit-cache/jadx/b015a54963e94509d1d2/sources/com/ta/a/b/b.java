package com.ta.a.b;

import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f17867a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static f f149a;

    static {
        System.setProperty("http.keepAlive", RequestConstant.TRUE);
        f149a = null;
        f17867a = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a a(String str, String str2, boolean z) throws Throwable {
        DataOutputStream dataOutputStream;
        Throwable th;
        DataInputStream dataInputStream;
        a aVar = new a();
        if (TextUtils.isEmpty(str)) {
            return aVar;
        }
        try {
            URL url = new URL(str);
            if (TextUtils.isEmpty(url.getHost())) {
                return aVar;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                if (f149a == null) {
                    f149a = new f(url.getHost());
                }
                if (f17867a == null) {
                    f17867a = new d(url.getHost());
                }
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f149a);
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f17867a);
            }
            if (httpURLConnection != null) {
                httpURLConnection.setDoInput(true);
                if (z) {
                    httpURLConnection.setDoOutput(true);
                    try {
                        httpURLConnection.setRequestMethod("POST");
                    } catch (ProtocolException e) {
                        com.ta.a.c.f.a("", e, new Object[0]);
                        return aVar;
                    }
                } else {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                    } catch (ProtocolException e2) {
                        com.ta.a.c.f.a("", e2, new Object[0]);
                    }
                }
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("Content-Type", Headers.VALUE_APPLICATION_URLENCODED);
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                StringBuilder sb = new StringBuilder();
                httpURLConnection.setRequestProperty("x-audid-appkey", "");
                String packageName = com.ta.a.a.a().getContext().getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    try {
                        httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                        sb.append(packageName);
                    } catch (Exception unused) {
                    }
                }
                httpURLConnection.setRequestProperty("x-audid-sdk", "2.5.3-mini");
                sb.append("2.5.3-mini");
                String strM133a = com.ta.a.a.a().m133a();
                httpURLConnection.setRequestProperty("x-audid-timestamp", strM133a);
                com.ta.a.c.f.m136a("", "timestamp:" + strM133a);
                sb.append(strM133a);
                sb.append(str2);
                httpURLConnection.setRequestProperty(com.umeng.ccg.a.A, com.ta.utdid2.a.a.a.encodeToString(com.ta.a.c.b.d(sb.toString()).getBytes(), 2));
                long jCurrentTimeMillis = System.currentTimeMillis();
                DataOutputStream dataOutputStream2 = null;
                dataInputStream = null;
                DataInputStream dataInputStream2 = null;
                try {
                    httpURLConnection.connect();
                    if (str2 == null || str2.length() <= 0) {
                        dataOutputStream = null;
                    } else {
                        dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        try {
                            dataOutputStream.writeBytes(str2);
                            dataOutputStream.flush();
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream2 = dataOutputStream;
                            try {
                                com.ta.a.c.f.m136a("", th);
                                aVar.f17866b = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e3) {
                                        com.ta.a.c.f.m136a("", e3);
                                    }
                                }
                                return aVar;
                            } finally {
                            }
                        }
                    }
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e4) {
                            com.ta.a.c.f.m136a("", e4);
                        }
                    }
                    try {
                        aVar.f17865a = httpURLConnection.getResponseCode();
                        aVar.f148a = httpURLConnection.getHeaderField(com.umeng.ccg.a.A);
                    } catch (Exception e5) {
                        com.ta.a.c.f.m136a("", e5);
                    }
                    try {
                        aVar.timestamp = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                        com.ta.a.c.f.m136a("", "repsonse.timestamp:" + aVar.timestamp);
                        long jM132a = com.ta.a.a.a().m132a();
                        long j = aVar.timestamp;
                        if (j > 0 && (j > jM132a + 1800000 || j < jM132a - 1800000)) {
                            com.ta.a.a.a().a(aVar.timestamp);
                        }
                    } catch (Exception unused2) {
                    }
                    aVar.f17866b = System.currentTimeMillis() - jCurrentTimeMillis;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                        } catch (IOException e6) {
                            e = e6;
                        }
                        try {
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i = dataInputStream.read(bArr, 0, 2048);
                                    if (i != -1) {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    } else {
                                        try {
                                            break;
                                        } catch (Exception e7) {
                                            com.ta.a.c.f.m136a("", e7);
                                        }
                                    }
                                }
                                dataInputStream.close();
                            } catch (IOException e8) {
                                e = e8;
                                dataInputStream2 = dataInputStream;
                                com.ta.a.c.f.m136a("", e);
                                try {
                                    dataInputStream = new DataInputStream(httpURLConnection.getErrorStream());
                                    try {
                                        byte[] bArr2 = new byte[2048];
                                        while (true) {
                                            int i2 = dataInputStream.read(bArr2, 0, 2048);
                                            if (i2 != -1) {
                                                byteArrayOutputStream.write(bArr2, 0, i2);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e9) {
                                                    com.ta.a.c.f.m136a("", e9);
                                                }
                                            }
                                        }
                                        dataInputStream.close();
                                    } catch (Exception e10) {
                                        e = e10;
                                        dataInputStream2 = dataInputStream;
                                        com.ta.a.c.f.m136a("", e);
                                        if (dataInputStream2 != null) {
                                            try {
                                                dataInputStream2.close();
                                            } catch (Exception e11) {
                                                com.ta.a.c.f.m136a("", e11);
                                            }
                                        }
                                        return aVar;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                }
                            }
                            if (byteArrayOutputStream.size() > 0) {
                                aVar.data = byteArrayOutputStream.toByteArray();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                throw th;
                            }
                            try {
                                dataInputStream2.close();
                                throw th;
                            } catch (Exception e13) {
                                com.ta.a.c.f.m136a("", e13);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        if (dataInputStream2 != null) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            return aVar;
        } catch (MalformedURLException e14) {
            com.ta.a.c.f.a("", e14, new Object[0]);
            return aVar;
        } catch (IOException e15) {
            com.ta.a.c.f.a("", e15, new Object[0]);
            return aVar;
        } catch (Throwable th6) {
            com.ta.a.c.f.a("", th6, new Object[0]);
            return aVar;
        }
    }
}
