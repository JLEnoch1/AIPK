package com.baidu.location.h;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.location.b.q;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static int dx = com.baidu.location.h.a.f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f4386a = "10.0.0.172";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f4387b = 80;
    protected static int dJ = 0;
    public String dy = null;
    public int dz = 1;
    public String dA = null;
    public Map<String, Object> dB = null;
    public String dC = null;
    public byte[] dD = null;
    public byte[] dE = null;
    public String dF = null;
    public boolean dG = false;
    public String dH = null;
    public long dI = 0;

    private static class a implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private URL f4405a;

        public a(URL url) {
            this.f4405a = url;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f4405a.getHost().equals(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        q qVarA;
        String str2;
        b();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.dH != null) {
            qVarA = q.a();
            str2 = this.dH;
        } else {
            qVarA = q.a();
            str2 = null;
        }
        qVarA.a(str2);
        q.a().a(this.dB, str, new q.a() { // from class: com.baidu.location.h.g.2
            @Override // com.baidu.location.b.q.a
            public void a(int i, String str3) {
                g gVar;
                boolean z;
                if (i == 200) {
                    g.this.dI = System.currentTimeMillis() - jCurrentTimeMillis;
                    gVar = g.this;
                    gVar.dA = str3;
                    z = true;
                } else {
                    gVar = g.this;
                    gVar.dA = null;
                    z = false;
                }
                gVar.a(z);
            }

            @Override // com.baidu.location.b.q.a
            public void b(int i, String str3) {
                g gVar = g.this;
                gVar.dA = null;
                gVar.a(false);
            }
        });
    }

    public void a(ExecutorService executorService) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.h.g.3
                /* JADX WARN: Removed duplicated region for block: B:115:? A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:73:0x010d  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:98:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    boolean z;
                    InputStream inputStream2;
                    g gVar = g.this;
                    gVar.dy = d.f4373c;
                    gVar.b();
                    int i = g.this.dz;
                    InputStream inputStream3 = null;
                    HttpsURLConnection httpsURLConnection = null;
                    while (i > 0) {
                        try {
                            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(g.this.dy).openConnection();
                            try {
                                httpsURLConnection2.setRequestMethod("GET");
                                httpsURLConnection2.setDoInput(true);
                                httpsURLConnection2.setDoOutput(true);
                                httpsURLConnection2.setUseCaches(false);
                                httpsURLConnection2.setConnectTimeout(com.baidu.location.h.a.f4344a);
                                httpsURLConnection2.setReadTimeout(com.baidu.location.h.a.f4344a);
                                httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection2.setRequestProperty("Accept-Charset", "UTF-8");
                                String str = i.aw;
                                if (str != null) {
                                    httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                                }
                                if (httpsURLConnection2.getResponseCode() == 200) {
                                    inputStream2 = httpsURLConnection2.getInputStream();
                                    try {
                                        String contentEncoding = httpsURLConnection2.getContentEncoding();
                                        if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                            inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                    } catch (Exception unused) {
                                        byteArrayOutputStream = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        byteArrayOutputStream = null;
                                    }
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i2 = inputStream2.read(bArr);
                                            if (i2 == -1) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i2);
                                            }
                                        }
                                        inputStream2.close();
                                        byteArrayOutputStream.close();
                                        g.this.dA = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                        g.this.a(true);
                                        httpsURLConnection2.disconnect();
                                        z = true;
                                    } catch (Exception unused2) {
                                        inputStream = inputStream2;
                                        httpsURLConnection = httpsURLConnection2;
                                        try {
                                            Log.d("baidu_location_service", "NetworkCommunicationException!");
                                            if (httpsURLConnection != null) {
                                                httpsURLConnection.disconnect();
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                            if (byteArrayOutputStream != null) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                } catch (Exception e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                            z = false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            inputStream3 = inputStream;
                                            if (httpsURLConnection != null) {
                                                httpsURLConnection.disconnect();
                                            }
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e3) {
                                                    e3.printStackTrace();
                                                }
                                            }
                                            if (byteArrayOutputStream != null) {
                                                throw th;
                                            }
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th;
                                            } catch (Exception e4) {
                                                e4.printStackTrace();
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream3 = inputStream2;
                                        httpsURLConnection = httpsURLConnection2;
                                        if (httpsURLConnection != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                    }
                                } else {
                                    httpsURLConnection2.disconnect();
                                    inputStream2 = null;
                                    byteArrayOutputStream = null;
                                    z = false;
                                }
                                httpsURLConnection2.disconnect();
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                httpsURLConnection = httpsURLConnection2;
                            } catch (Exception unused3) {
                                byteArrayOutputStream = null;
                                httpsURLConnection = httpsURLConnection2;
                                inputStream = null;
                            } catch (Throwable th4) {
                                th = th4;
                                byteArrayOutputStream = null;
                            }
                        } catch (Exception unused4) {
                            inputStream = null;
                            byteArrayOutputStream = null;
                        } catch (Throwable th5) {
                            th = th5;
                            byteArrayOutputStream = null;
                        }
                        if (z) {
                            break;
                        } else {
                            i--;
                        }
                    }
                    if (i > 0) {
                        g.dJ = 0;
                        return;
                    }
                    g.dJ++;
                    g gVar2 = g.this;
                    gVar2.dA = null;
                    gVar2.a(false);
                }
            });
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(ExecutorService executorService, final String str) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.h.g.8
                /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:127|3)|(10:145|4|(1:6)|7|(2:10|8)|148|11|(1:13)|14|(2:147|15))|(11:17|140|18|(1:22)|23|24|143|25|(5:26|(1:28)(1:149)|121|82|153)|29|30)(2:41|42)|43|128|44|(2:132|48)|(1:150)|121|82|153|(1:(0))) */
                /* JADX WARN: Code restructure failed: missing block: B:46:0x011d, code lost:
                
                    android.util.Log.d("baidu_location_service", "close os IOException!");
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:105:0x01b6  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:123:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:125:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:130:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:134:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:136:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:138:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:154:? A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x0196  */
                /* JADX WARN: Type inference failed for: r12v1 */
                /* JADX WARN: Type inference failed for: r12v12 */
                /* JADX WARN: Type inference failed for: r12v13 */
                /* JADX WARN: Type inference failed for: r12v15 */
                /* JADX WARN: Type inference failed for: r12v16 */
                /* JADX WARN: Type inference failed for: r12v18 */
                /* JADX WARN: Type inference failed for: r12v19 */
                /* JADX WARN: Type inference failed for: r12v2 */
                /* JADX WARN: Type inference failed for: r12v21, types: [java.io.ByteArrayOutputStream] */
                /* JADX WARN: Type inference failed for: r12v26 */
                /* JADX WARN: Type inference failed for: r12v5 */
                /* JADX WARN: Type inference failed for: r12v6 */
                /* JADX WARN: Type inference failed for: r12v7, types: [java.io.ByteArrayOutputStream] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    InputStream inputStream;
                    OutputStream outputStream;
                    ByteArrayOutputStream byteArrayOutputStream;
                    HttpsURLConnection httpsURLConnection;
                    ?? byteArrayOutputStream2;
                    StringBuffer stringBuffer;
                    byte[] bArr;
                    g.this.b();
                    g.this.dy = str;
                    HttpsURLConnection httpsURLConnection2 = null;
                    InputStream inputStream2 = null;
                    try {
                        try {
                            stringBuffer = new StringBuffer();
                            httpsURLConnection = (HttpsURLConnection) new URL(g.this.dy).openConnection();
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Error e) {
                        e = e;
                        inputStream = null;
                        httpsURLConnection = null;
                        outputStream = null;
                    } catch (Exception e2) {
                        e = e2;
                        inputStream = null;
                        httpsURLConnection = null;
                        outputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        outputStream = null;
                        byteArrayOutputStream = null;
                        if (httpsURLConnection2 != null) {
                        }
                        if (outputStream != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (byteArrayOutputStream != null) {
                        }
                    }
                    try {
                        try {
                            httpsURLConnection.setInstanceFollowRedirects(false);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setConnectTimeout(com.baidu.location.h.a.f4344a);
                            httpsURLConnection.setReadTimeout(com.baidu.location.h.a.f4345b);
                            httpsURLConnection.setRequestMethod("POST");
                            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                            httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                            String str2 = i.aw;
                            if (str2 != null) {
                                httpsURLConnection.setRequestProperty("bd-loc-android", str2);
                            }
                            for (Map.Entry<String, Object> entry : g.this.dB.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            outputStream = httpsURLConnection.getOutputStream();
                            try {
                                outputStream.write(stringBuffer.toString().getBytes());
                                outputStream.flush();
                            } catch (Error e3) {
                                e = e3;
                                inputStream = null;
                                byteArrayOutputStream2 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                inputStream = null;
                                byteArrayOutputStream2 = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                                byteArrayOutputStream = null;
                            }
                        } catch (Error e5) {
                            e = e5;
                            inputStream = null;
                            outputStream = null;
                            byteArrayOutputStream2 = outputStream;
                            e.printStackTrace();
                            Log.i("baidu_location_service", "https NetworkCommunicationError!");
                            g gVar = g.this;
                            gVar.dA = null;
                            gVar.a(false);
                            if (httpsURLConnection != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (byteArrayOutputStream2 == 0) {
                            }
                            byteArrayOutputStream2.close();
                            return;
                        } catch (Exception e6) {
                            e = e6;
                            inputStream = null;
                            outputStream = null;
                            byteArrayOutputStream2 = outputStream;
                            e.printStackTrace();
                            Log.i("baidu_location_service", "https NetworkCommunicationException!");
                            g gVar2 = g.this;
                            gVar2.dA = null;
                            gVar2.a(false);
                            if (httpsURLConnection != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (byteArrayOutputStream2 == 0) {
                            }
                            byteArrayOutputStream2.close();
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                            outputStream = null;
                            byteArrayOutputStream = null;
                        }
                        if (httpsURLConnection.getResponseCode() == 200) {
                            inputStream = httpsURLConnection.getInputStream();
                            try {
                                String contentEncoding = httpsURLConnection.getContentEncoding();
                                if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                    inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                }
                                byteArrayOutputStream2 = new ByteArrayOutputStream();
                            } catch (Error e7) {
                                e = e7;
                                byteArrayOutputStream2 = 0;
                            } catch (Exception e8) {
                                e = e8;
                                byteArrayOutputStream2 = 0;
                            } catch (Throwable th5) {
                                th = th5;
                                byteArrayOutputStream = null;
                                httpsURLConnection2 = httpsURLConnection;
                                if (httpsURLConnection2 != null) {
                                    httpsURLConnection2.disconnect();
                                }
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused2) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    throw th;
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Exception unused3) {
                                    Log.d("baidu_location_service", "close baos IOException!");
                                    throw th;
                                }
                            }
                            try {
                                bArr = new byte[1024];
                            } catch (Error e9) {
                                e = e9;
                                e.printStackTrace();
                                Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                g gVar3 = g.this;
                                gVar3.dA = null;
                                gVar3.a(false);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused4) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused5) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream2 == 0) {
                                    return;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                e.printStackTrace();
                                Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                g gVar22 = g.this;
                                gVar22.dA = null;
                                gVar22.a(false);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused6) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused7) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream2 == 0) {
                                    return;
                                }
                            }
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream2.write(bArr, 0, i);
                                }
                                byteArrayOutputStream2.close();
                                return;
                            }
                            g.this.dA = new String(byteArrayOutputStream2.toByteArray(), "utf-8");
                            g.this.a(true);
                            inputStream2 = inputStream;
                            byteArrayOutputStream2 = byteArrayOutputStream2;
                        } else {
                            g gVar4 = g.this;
                            gVar4.dA = null;
                            gVar4.a(false);
                            byteArrayOutputStream2 = 0;
                        }
                        byteArrayOutputStream2.close();
                        return;
                    } catch (Exception unused8) {
                        Log.d("baidu_location_service", "close baos IOException!");
                        return;
                    }
                    httpsURLConnection.disconnect();
                    outputStream.close();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception unused9) {
                            Log.d("baidu_location_service", "close is IOException!");
                        }
                    }
                    if (byteArrayOutputStream2 == 0) {
                    }
                }
            });
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(ExecutorService executorService, final boolean z, final String str) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.h.g.4
                /* JADX WARN: Removed duplicated region for block: B:104:0x01bd A[Catch: Exception -> 0x01c1, TRY_ENTER, TRY_LEAVE, TryCatch #26 {Exception -> 0x01c1, blocks: (B:87:0x0198, B:104:0x01bd), top: B:156:0x0198 }] */
                /* JADX WARN: Removed duplicated region for block: B:110:0x01c8 A[LOOP:0: B:3:0x001a->B:110:0x01c8, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:114:0x01d1  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:136:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:138:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:140:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:144:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:146:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:150:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:156:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:169:0x01f0 A[EDGE_INSN: B:169:0x01f0->B:128:0x01f0 BREAK  A[LOOP:0: B:3:0x001a->B:110:0x01c8], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:172:? A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:77:0x0181  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x01a6  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    OutputStream outputStream;
                    OutputStream outputStream2;
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    InputStream inputStream2;
                    boolean z2;
                    OutputStream outputStream3;
                    g gVar = g.this;
                    gVar.dy = d.f4373c;
                    gVar.b();
                    int i = g.this.dz;
                    HttpsURLConnection httpsURLConnection = null;
                    while (i > 0) {
                        try {
                            URL url = new URL(g.this.dy);
                            StringBuffer stringBuffer = new StringBuffer();
                            for (Map.Entry<String, Object> entry : g.this.dB.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                            try {
                                httpsURLConnection2.setRequestMethod("POST");
                                httpsURLConnection2.setDoInput(true);
                                httpsURLConnection2.setDoOutput(true);
                                httpsURLConnection2.setUseCaches(false);
                                httpsURLConnection2.setConnectTimeout(com.baidu.location.h.a.f4344a);
                                httpsURLConnection2.setReadTimeout(com.baidu.location.h.a.f4344a);
                                httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection2.setRequestProperty("Accept-Charset", "UTF-8");
                                httpsURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                                String str2 = i.aw;
                                if (str2 != null) {
                                    httpsURLConnection2.setRequestProperty("bd-loc-android", str2);
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    httpsURLConnection2.setRequestProperty("Host", str);
                                }
                                outputStream3 = httpsURLConnection2.getOutputStream();
                            } catch (Error unused) {
                                httpsURLConnection = httpsURLConnection2;
                                outputStream = null;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                try {
                                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused2) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused3) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Exception unused4) {
                                            Log.d("baidu_location_service", "close baos IOException!");
                                        }
                                    }
                                    z2 = false;
                                    if (z2) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream = inputStream2;
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused5) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused6) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th;
                                    } catch (Exception unused7) {
                                        Log.d("baidu_location_service", "close baos IOException!");
                                        throw th;
                                    }
                                }
                            } catch (Exception unused8) {
                                httpsURLConnection = httpsURLConnection2;
                                outputStream2 = null;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream2 != null) {
                                    try {
                                        outputStream2.close();
                                    } catch (Exception unused9) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused10) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                z2 = false;
                                if (z2) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                httpsURLConnection = httpsURLConnection2;
                                outputStream = null;
                                byteArrayOutputStream = null;
                                inputStream = null;
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (byteArrayOutputStream == null) {
                                }
                            }
                            try {
                                outputStream3.write(stringBuffer.toString().getBytes());
                                outputStream3.flush();
                                if (httpsURLConnection2.getResponseCode() == 200) {
                                    inputStream2 = httpsURLConnection2.getInputStream();
                                    try {
                                        String contentEncoding = httpsURLConnection2.getContentEncoding();
                                        if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                            inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int i2 = inputStream2.read(bArr);
                                                if (i2 == -1) {
                                                    break;
                                                } else {
                                                    byteArrayOutputStream.write(bArr, 0, i2);
                                                }
                                            }
                                            g.this.dA = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                            if (z) {
                                                g.this.dD = byteArrayOutputStream.toByteArray();
                                            }
                                            g.this.a(true);
                                            z2 = true;
                                        } catch (Error unused11) {
                                            outputStream = outputStream3;
                                            httpsURLConnection = httpsURLConnection2;
                                            Log.d("baidu_location_service", "NetworkCommunicationError!");
                                            if (httpsURLConnection != null) {
                                            }
                                            if (outputStream != null) {
                                            }
                                            if (inputStream2 != null) {
                                            }
                                            if (byteArrayOutputStream != null) {
                                            }
                                            z2 = false;
                                        } catch (Exception unused12) {
                                            outputStream2 = outputStream3;
                                            httpsURLConnection = httpsURLConnection2;
                                            Log.d("baidu_location_service", "NetworkCommunicationException!");
                                            if (httpsURLConnection != null) {
                                            }
                                            if (outputStream2 != null) {
                                            }
                                            if (inputStream2 != null) {
                                            }
                                            if (byteArrayOutputStream != null) {
                                            }
                                            z2 = false;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            outputStream = outputStream3;
                                            httpsURLConnection = httpsURLConnection2;
                                            inputStream = inputStream2;
                                            if (httpsURLConnection != null) {
                                            }
                                            if (outputStream != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            if (byteArrayOutputStream == null) {
                                            }
                                        }
                                    } catch (Error unused13) {
                                        outputStream = outputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        byteArrayOutputStream = null;
                                        Log.d("baidu_location_service", "NetworkCommunicationError!");
                                        if (httpsURLConnection != null) {
                                        }
                                        if (outputStream != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                        z2 = false;
                                        if (z2) {
                                        }
                                    } catch (Exception unused14) {
                                        outputStream2 = outputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        byteArrayOutputStream = null;
                                        Log.d("baidu_location_service", "NetworkCommunicationException!");
                                        if (httpsURLConnection != null) {
                                        }
                                        if (outputStream2 != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                        z2 = false;
                                        if (z2) {
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        outputStream = outputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        inputStream = inputStream2;
                                        byteArrayOutputStream = null;
                                        if (httpsURLConnection != null) {
                                        }
                                        if (outputStream != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                        if (byteArrayOutputStream == null) {
                                        }
                                    }
                                } else {
                                    z2 = false;
                                    inputStream2 = null;
                                    byteArrayOutputStream = null;
                                }
                                httpsURLConnection2.disconnect();
                                try {
                                    outputStream3.close();
                                } catch (Exception unused15) {
                                    Log.d("baidu_location_service", "close os IOException!");
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused16) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception unused17) {
                                        Log.d("baidu_location_service", "close baos IOException!");
                                    }
                                }
                                httpsURLConnection = httpsURLConnection2;
                            } catch (Error unused18) {
                                outputStream = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationError!");
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                z2 = false;
                                if (z2) {
                                }
                            } catch (Exception unused19) {
                                outputStream2 = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream2 != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                z2 = false;
                                if (z2) {
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                outputStream = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                byteArrayOutputStream = null;
                                inputStream = null;
                                if (httpsURLConnection != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (byteArrayOutputStream == null) {
                                }
                            }
                        } catch (Error unused20) {
                        } catch (Exception unused21) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (z2) {
                            break;
                        } else {
                            i--;
                        }
                    }
                    if (i > 0) {
                        g.dJ = 0;
                        return;
                    }
                    g.dJ++;
                    g gVar2 = g.this;
                    gVar2.dA = null;
                    gVar2.a(false);
                }
            });
        } catch (Throwable unused) {
            a(false);
        }
    }

    public abstract void a(boolean z);

    public void a(final boolean z, final String str) {
        try {
            new Thread() { // from class: com.baidu.location.h.g.5
                /* JADX WARN: Removed duplicated region for block: B:104:0x01ce A[Catch: Exception -> 0x01d2, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x01d2, blocks: (B:87:0x01a9, B:104:0x01ce), top: B:150:0x01a9 }] */
                /* JADX WARN: Removed duplicated region for block: B:110:0x01d9 A[LOOP:0: B:3:0x001a->B:110:0x01d9, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:114:0x01e2  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:138:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:140:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:144:0x01a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:148:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:150:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:152:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:154:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:169:0x0201 A[EDGE_INSN: B:169:0x0201->B:128:0x0201 BREAK  A[LOOP:0: B:3:0x001a->B:110:0x01d9], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:172:? A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:77:0x0192  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x01b7  */
                @Override // java.lang.Thread, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    OutputStream outputStream;
                    OutputStream outputStream2;
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    InputStream inputStream2;
                    boolean z2;
                    URL url;
                    StringBuffer stringBuffer;
                    HttpsURLConnection httpsURLConnection;
                    OutputStream outputStream3;
                    g gVar = g.this;
                    gVar.dy = d.f4373c;
                    gVar.b();
                    int i = g.this.dz;
                    HttpsURLConnection httpsURLConnection2 = null;
                    while (i > 0) {
                        try {
                            HttpsURLConnection.setDefaultSSLSocketFactory(i.k());
                            url = new URL(g.this.dy);
                            stringBuffer = new StringBuffer();
                            for (Map.Entry<String, Object> entry : g.this.dB.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            httpsURLConnection = (HttpsURLConnection) url.openConnection();
                        } catch (Error unused) {
                        } catch (Exception unused2) {
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            httpsURLConnection.setRequestMethod("POST");
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setUseCaches(false);
                            httpsURLConnection.setConnectTimeout(com.baidu.location.h.a.f4344a);
                            httpsURLConnection.setReadTimeout(com.baidu.location.h.a.f4344a);
                            httpsURLConnection.setHostnameVerifier(new a(url));
                            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                            httpsURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
                            httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                            String str2 = i.aw;
                            if (str2 != null) {
                                httpsURLConnection.setRequestProperty("bd-loc-android", str2);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                httpsURLConnection.setRequestProperty("Host", str);
                            }
                            outputStream3 = httpsURLConnection.getOutputStream();
                        } catch (Error unused3) {
                            httpsURLConnection2 = httpsURLConnection;
                            outputStream = null;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            try {
                                Log.d("baidu_location_service", "NetworkCommunicationError!");
                                if (httpsURLConnection2 != null) {
                                }
                                if (outputStream != null) {
                                }
                                if (inputStream2 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                z2 = false;
                                if (z2) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = inputStream2;
                                if (httpsURLConnection2 != null) {
                                    httpsURLConnection2.disconnect();
                                }
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused4) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused5) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    throw th;
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Exception unused6) {
                                    Log.d("baidu_location_service", "close baos IOException!");
                                    throw th;
                                }
                            }
                        } catch (Exception unused7) {
                            httpsURLConnection2 = httpsURLConnection;
                            outputStream2 = null;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            Log.d("baidu_location_service", "NetworkCommunicationException!");
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream2 != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            z2 = false;
                            if (z2) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            httpsURLConnection2 = httpsURLConnection;
                            outputStream = null;
                            byteArrayOutputStream = null;
                            inputStream = null;
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                        }
                        try {
                            outputStream3.write(stringBuffer.toString().getBytes());
                            outputStream3.flush();
                            if (httpsURLConnection.getResponseCode() == 200) {
                                inputStream2 = httpsURLConnection.getInputStream();
                                try {
                                    String contentEncoding = httpsURLConnection.getContentEncoding();
                                    if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                        inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                    }
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                } catch (Error unused8) {
                                    outputStream = outputStream3;
                                    httpsURLConnection2 = httpsURLConnection;
                                    byteArrayOutputStream = null;
                                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused9) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused10) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Exception unused11) {
                                            Log.d("baidu_location_service", "close baos IOException!");
                                        }
                                    }
                                    z2 = false;
                                    if (z2) {
                                    }
                                } catch (Exception unused12) {
                                    outputStream2 = outputStream3;
                                    httpsURLConnection2 = httpsURLConnection;
                                    byteArrayOutputStream = null;
                                    Log.d("baidu_location_service", "NetworkCommunicationException!");
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream2 != null) {
                                        try {
                                            outputStream2.close();
                                        } catch (Exception unused13) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused14) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    z2 = false;
                                    if (z2) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    outputStream = outputStream3;
                                    inputStream = inputStream2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    byteArrayOutputStream = null;
                                }
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i2 = inputStream2.read(bArr);
                                        if (i2 == -1) {
                                            break;
                                        } else {
                                            byteArrayOutputStream.write(bArr, 0, i2);
                                        }
                                    }
                                    g.this.dA = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                    if (z) {
                                        g.this.dD = byteArrayOutputStream.toByteArray();
                                    }
                                    g.this.a(true);
                                    z2 = true;
                                } catch (Error unused15) {
                                    outputStream = outputStream3;
                                    httpsURLConnection2 = httpsURLConnection;
                                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                                    if (httpsURLConnection2 != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                    z2 = false;
                                } catch (Exception unused16) {
                                    outputStream2 = outputStream3;
                                    httpsURLConnection2 = httpsURLConnection;
                                    Log.d("baidu_location_service", "NetworkCommunicationException!");
                                    if (httpsURLConnection2 != null) {
                                    }
                                    if (outputStream2 != null) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                    z2 = false;
                                } catch (Throwable th5) {
                                    th = th5;
                                    outputStream = outputStream3;
                                    inputStream = inputStream2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    if (httpsURLConnection2 != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                }
                            } else {
                                z2 = false;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                            }
                            httpsURLConnection.disconnect();
                            try {
                                outputStream3.close();
                            } catch (Exception unused17) {
                                Log.d("baidu_location_service", "close os IOException!");
                            }
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception unused18) {
                                    Log.d("baidu_location_service", "close is IOException!");
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused19) {
                                    Log.d("baidu_location_service", "close baos IOException!");
                                }
                            }
                            httpsURLConnection2 = httpsURLConnection;
                        } catch (Error unused20) {
                            outputStream = outputStream3;
                            httpsURLConnection2 = httpsURLConnection;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            Log.d("baidu_location_service", "NetworkCommunicationError!");
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            z2 = false;
                            if (z2) {
                            }
                        } catch (Exception unused21) {
                            outputStream2 = outputStream3;
                            httpsURLConnection2 = httpsURLConnection;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                            Log.d("baidu_location_service", "NetworkCommunicationException!");
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream2 != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            z2 = false;
                            if (z2) {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            outputStream = outputStream3;
                            httpsURLConnection2 = httpsURLConnection;
                            byteArrayOutputStream = null;
                            inputStream = null;
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                        }
                        if (z2) {
                            break;
                        } else {
                            i--;
                        }
                    }
                    if (i > 0) {
                        g.dJ = 0;
                        return;
                    }
                    g.dJ++;
                    g gVar2 = g.this;
                    gVar2.dA = null;
                    gVar2.a(false);
                }
            }.start();
        } catch (Throwable unused) {
            a(false);
        }
    }

    public abstract void b();

    public void c(final boolean z) {
        try {
            new Thread() { // from class: com.baidu.location.h.g.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:106:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:117:0x014d A[EDGE_INSN: B:117:0x014d->B:92:0x014d BREAK  A[LOOP:0: B:3:0x000f->B:91:0x0149], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:77:0x012e  */
                /* JADX WARN: Removed duplicated region for block: B:91:0x0149 A[LOOP:0: B:3:0x000f->B:91:0x0149, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:96:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r6v0 */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.io.ByteArrayOutputStream] */
                /* JADX WARN: Type inference failed for: r6v6 */
                /* JADX WARN: Type inference failed for: r6v7 */
                @Override // java.lang.Thread, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    ?? r6;
                    boolean z2;
                    InputStream inputStream2;
                    g gVar = g.this;
                    gVar.dy = d.f4373c;
                    gVar.b();
                    int i = g.this.dz;
                    InputStream inputStream3 = null;
                    HttpsURLConnection httpsURLConnection = null;
                    while (i > 0) {
                        try {
                            HttpsURLConnection.setDefaultSSLSocketFactory(i.k());
                            URL url = new URL(g.this.dy);
                            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                            try {
                                httpsURLConnection2.setRequestMethod("GET");
                                httpsURLConnection2.setDoInput(true);
                                httpsURLConnection2.setDoOutput(true);
                                httpsURLConnection2.setUseCaches(false);
                                httpsURLConnection2.setConnectTimeout(com.baidu.location.h.a.f4344a);
                                httpsURLConnection2.setReadTimeout(com.baidu.location.h.a.f4344a);
                                httpsURLConnection2.setHostnameVerifier(new a(url));
                                httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection2.setRequestProperty("Accept-Charset", "UTF-8");
                                if (z) {
                                    httpsURLConnection2.setRequestProperty("en", "1");
                                }
                                String str = i.aw;
                                if (str != null) {
                                    httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                                }
                                if (httpsURLConnection2.getResponseCode() == 200) {
                                    inputStream2 = httpsURLConnection2.getInputStream();
                                    try {
                                        String contentEncoding = httpsURLConnection2.getContentEncoding();
                                        if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                            inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                        }
                                        Map<String, List<String>> headerFields = httpsURLConnection2.getHeaderFields();
                                        if (headerFields != null && headerFields.containsKey("en")) {
                                            g.this.dG = true;
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int i2 = inputStream2.read(bArr);
                                                if (i2 == -1) {
                                                    break;
                                                } else {
                                                    byteArrayOutputStream.write(bArr, 0, i2);
                                                }
                                            }
                                            inputStream2.close();
                                            byteArrayOutputStream.close();
                                            g.this.dA = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                            g.this.a(true);
                                            httpsURLConnection2.disconnect();
                                            z2 = true;
                                        } catch (Exception unused) {
                                            inputStream = inputStream2;
                                            httpsURLConnection = httpsURLConnection2;
                                            r6 = byteArrayOutputStream;
                                            if (httpsURLConnection != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            if (r6 != 0) {
                                            }
                                            z2 = false;
                                        } catch (Throwable th) {
                                            th = th;
                                            inputStream3 = inputStream2;
                                            httpsURLConnection = httpsURLConnection2;
                                            if (httpsURLConnection != null) {
                                                httpsURLConnection.disconnect();
                                            }
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                            if (byteArrayOutputStream == null) {
                                                throw th;
                                            }
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th;
                                            } catch (Exception e2) {
                                                e2.printStackTrace();
                                                throw th;
                                            }
                                        }
                                    } catch (Exception unused2) {
                                        inputStream = inputStream2;
                                        httpsURLConnection = httpsURLConnection2;
                                        r6 = 0;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        byteArrayOutputStream = null;
                                    }
                                } else {
                                    httpsURLConnection2.disconnect();
                                    inputStream2 = null;
                                    byteArrayOutputStream = null;
                                    z2 = false;
                                }
                                httpsURLConnection2.disconnect();
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                httpsURLConnection = httpsURLConnection2;
                            } catch (Exception unused3) {
                                inputStream = null;
                                httpsURLConnection = httpsURLConnection2;
                                r6 = inputStream;
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                if (r6 != 0) {
                                    try {
                                        r6.close();
                                    } catch (Exception e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                z2 = false;
                                if (!z2) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                byteArrayOutputStream = null;
                            }
                        } catch (Exception unused4) {
                            inputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            byteArrayOutputStream = null;
                        }
                        if (!z2) {
                            break;
                        } else {
                            i--;
                        }
                    }
                    if (i > 0) {
                        g.dJ = 0;
                        return;
                    }
                    g.dJ++;
                    g gVar2 = g.this;
                    gVar2.dA = null;
                    gVar2.a(false);
                }
            }.start();
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void e(final String str) {
        if (com.baidu.location.b.c.a().dm != 1) {
            try {
                new Thread() { // from class: com.baidu.location.h.g.7
                    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(15:140|3|141|4|(1:6)|7|(1:9)|10|(2:13|11)|149|14|(1:16)|17|147|18)|(11:20|145|21|(1:25)|26|27|143|28|(5:29|(1:31)(1:150)|132|84|154)|32|33)(2:44|45)|46|138|47|(2:126|51)|(1:151)|132|84|154|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:49:0x0145, code lost:
                    
                        android.util.Log.d("baidu_location_service", "close os IOException!");
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:106:0x01e0  */
                    /* JADX WARN: Removed duplicated region for block: B:120:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:122:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:136:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:155:? A[SYNTHETIC] */
                    /* JADX WARN: Type inference failed for: r6v1, types: [long] */
                    /* JADX WARN: Type inference failed for: r6v10 */
                    /* JADX WARN: Type inference failed for: r6v13 */
                    /* JADX WARN: Type inference failed for: r6v18 */
                    /* JADX WARN: Type inference failed for: r6v2 */
                    /* JADX WARN: Type inference failed for: r6v25 */
                    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.ByteArrayOutputStream] */
                    /* JADX WARN: Type inference failed for: r6v6 */
                    @Override // java.lang.Thread, java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() throws Throwable {
                        ?? r6;
                        InputStream inputStream;
                        OutputStream outputStream;
                        ByteArrayOutputStream byteArrayOutputStream;
                        HttpsURLConnection httpsURLConnection;
                        byte[] bArr;
                        g.this.b();
                        ?? CurrentTimeMillis = System.currentTimeMillis();
                        g.this.dy = str;
                        HttpsURLConnection httpsURLConnection2 = null;
                        InputStream inputStream2 = null;
                        try {
                            try {
                                HttpsURLConnection.setDefaultSSLSocketFactory(i.k());
                                StringBuffer stringBuffer = new StringBuffer();
                                URL url = new URL(g.this.dy);
                                httpsURLConnection = (HttpsURLConnection) url.openConnection();
                                try {
                                    httpsURLConnection.setInstanceFollowRedirects(false);
                                    httpsURLConnection.setDoOutput(true);
                                    httpsURLConnection.setDoInput(true);
                                    httpsURLConnection.setConnectTimeout(com.baidu.location.h.a.f4344a);
                                    httpsURLConnection.setReadTimeout(com.baidu.location.h.a.f4345b);
                                    httpsURLConnection.setRequestMethod("POST");
                                    httpsURLConnection.setHostnameVerifier(new a(url));
                                    httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                    String str2 = g.this.dH;
                                    if (str2 != null) {
                                        httpsURLConnection.setRequestProperty("alwd", str2);
                                    }
                                    httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                                    String str3 = i.aw;
                                    if (str3 != null) {
                                        httpsURLConnection.setRequestProperty("bd-loc-android", str3);
                                    }
                                    for (Map.Entry<String, Object> entry : g.this.dB.entrySet()) {
                                        stringBuffer.append(entry.getKey());
                                        stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                        stringBuffer.append(entry.getValue());
                                        stringBuffer.append("&");
                                    }
                                    if (stringBuffer.length() > 0) {
                                        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                                    }
                                    outputStream = httpsURLConnection.getOutputStream();
                                    try {
                                        outputStream.write(stringBuffer.toString().getBytes());
                                        outputStream.flush();
                                    } catch (Error e) {
                                        e = e;
                                        byteArrayOutputStream = null;
                                        inputStream = null;
                                    } catch (Exception e2) {
                                        e = e2;
                                        byteArrayOutputStream = null;
                                        inputStream = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        CurrentTimeMillis = 0;
                                        inputStream = null;
                                    }
                                } catch (Error e3) {
                                    e = e3;
                                    byteArrayOutputStream = null;
                                    inputStream = null;
                                    outputStream = null;
                                } catch (Exception e4) {
                                    e = e4;
                                    byteArrayOutputStream = null;
                                    inputStream = null;
                                    outputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    CurrentTimeMillis = 0;
                                    inputStream = null;
                                    outputStream = null;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Error e5) {
                            e = e5;
                            byteArrayOutputStream = null;
                            inputStream = null;
                            outputStream = null;
                            httpsURLConnection = null;
                        } catch (Exception e6) {
                            e = e6;
                            byteArrayOutputStream = null;
                            inputStream = null;
                            outputStream = null;
                            httpsURLConnection = null;
                        } catch (Throwable th4) {
                            th = th4;
                            r6 = 0;
                            inputStream = null;
                            outputStream = null;
                            if (httpsURLConnection2 != null) {
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (r6 != 0) {
                            }
                        }
                        try {
                            if (httpsURLConnection.getResponseCode() == 200) {
                                inputStream = httpsURLConnection.getInputStream();
                                try {
                                    g.this.dI = System.currentTimeMillis() - CurrentTimeMillis;
                                    String contentEncoding = httpsURLConnection.getContentEncoding();
                                    if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                        inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                    }
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        bArr = new byte[1024];
                                    } catch (Error e7) {
                                        e = e7;
                                        e.printStackTrace();
                                        Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                        g gVar = g.this;
                                        gVar.dA = null;
                                        gVar.a(false);
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused) {
                                                Log.d("baidu_location_service", "close os IOException!");
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception unused2) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream == null) {
                                            return;
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        e.printStackTrace();
                                        Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                        g gVar2 = g.this;
                                        gVar2.dA = null;
                                        gVar2.a(false);
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused3) {
                                                Log.d("baidu_location_service", "close os IOException!");
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception unused4) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream == null) {
                                            return;
                                        }
                                    }
                                } catch (Error e9) {
                                    e = e9;
                                    byteArrayOutputStream = null;
                                } catch (Exception e10) {
                                    e = e10;
                                    byteArrayOutputStream = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    CurrentTimeMillis = 0;
                                    httpsURLConnection2 = httpsURLConnection;
                                    r6 = CurrentTimeMillis;
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused5) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused6) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (r6 != 0) {
                                        throw th;
                                    }
                                    try {
                                        r6.close();
                                        throw th;
                                    } catch (Exception unused7) {
                                        Log.d("baidu_location_service", "close baos IOException!");
                                        throw th;
                                    }
                                }
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                    byteArrayOutputStream.close();
                                    return;
                                }
                                g.this.dA = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                g.this.a(true);
                                inputStream2 = inputStream;
                            } else {
                                g gVar3 = g.this;
                                gVar3.dA = null;
                                gVar3.a(false);
                                byteArrayOutputStream = null;
                            }
                            byteArrayOutputStream.close();
                            return;
                        } catch (Exception unused8) {
                            Log.d("baidu_location_service", "close baos IOException!");
                            return;
                        }
                        httpsURLConnection.disconnect();
                        outputStream.close();
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Exception unused9) {
                                Log.d("baidu_location_service", "close is IOException!");
                            }
                        }
                        if (byteArrayOutputStream == null) {
                        }
                    }
                }.start();
            } catch (Throwable unused) {
                a(false);
            }
        } else if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            new Thread(new Runnable() { // from class: com.baidu.location.h.g.6
                @Override // java.lang.Runnable
                public void run() {
                    g.this.a(str);
                }
            }).start();
        } else {
            a(str);
        }
    }
}
