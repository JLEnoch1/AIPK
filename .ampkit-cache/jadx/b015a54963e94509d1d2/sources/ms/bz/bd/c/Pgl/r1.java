package ms.bz.bd.c.Pgl;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import ms.bz.bd.c.Pgl.pblw;

/* JADX INFO: loaded from: classes5.dex */
public final class r1 extends pblx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLSocketFactory f24388a;

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(16:127|3|4|(5:120|6|(4:8|116|2f|14)|20|(1:22))|23|126|24|(1:28)|(1:32)|33|(4:35|36|108|37)(1:39)|118|40|41|112|42)|(9:44|129|(1:46)(1:47)|48|(4:49|(1:51)(1:131)|91|92)|52|(1:54)(1:55)|56|57)(1:60)|61|106|62|65|91|92|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x048f, code lost:
    
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "497bee", new byte[]{54, 51, 71, 41, 82, 99, 101});
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0547 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0581 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04f6 A[Catch: all -> 0x0572, TryCatch #8 {all -> 0x0572, blocks: (B:80:0x04ca, B:82:0x04f6, B:84:0x053c), top: B:121:0x04ca }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x053b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object[] h(String str, byte[] bArr, String str2, String str3, String str4, boolean z) throws Throwable {
        HttpURLConnection httpURLConnection;
        int responseCode;
        DataOutputStream dataOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        BufferedInputStream bufferedInputStream3;
        byte[] bArr2;
        byte[] byteArray;
        BufferedInputStream bufferedInputStream4;
        OutputStream fileOutputStream;
        byte[] bArr3;
        pblw.pgla pglaVar = new pblw.pgla();
        int i = -1;
        DataOutputStream dataOutputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                try {
                    try {
                        if (this.f24388a == null) {
                            try {
                                synchronized (r1.class) {
                                    if (this.f24388a == null) {
                                        SSLContext sSLContext = SSLContext.getInstance((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "8d3149", new byte[]{29, 74, 115}));
                                        sSLContext.init(null, null, null);
                                        this.f24388a = sSLContext.getSocketFactory();
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                bufferedInputStream = null;
                                dataOutputStream = dataOutputStream2;
                                bufferedInputStream3 = bufferedInputStream;
                                pblx.c(bufferedInputStream3);
                                pblx.d(dataOutputStream);
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Exception unused) {
                                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3edfef", new byte[]{Framer.STDOUT_FRAME_PREFIX, 111, 20, Framer.STDIN_FRAME_PREFIX, 82, 96, 98});
                                    }
                                }
                                throw th;
                            }
                        }
                        SSLSocketFactory sSLSocketFactory = this.f24388a;
                        if (sSLSocketFactory != null) {
                            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream2 = null;
                    bufferedInputStream = null;
                    dataOutputStream = dataOutputStream2;
                    bufferedInputStream3 = bufferedInputStream;
                    pblx.c(bufferedInputStream3);
                    pblx.d(dataOutputStream);
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            }
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setRequestProperty((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b716d7", new byte[]{82, 54, 65, 71, 75, 52}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "261558", new byte[]{105, 123, 8}));
                httpURLConnection.setRequestProperty((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "319f65", new byte[]{1, 60, 68, 28, 12, Framer.ENTER_FRAME_PREFIX, 36, 25, 103, 56}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "af5bb6", new byte[]{91, 97, 67, 6, 16, 0, 110, 78, 114, 55}));
                httpURLConnection.setRequestProperty((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3589ae", new byte[]{23, 36, 78, Framer.STDIN_REQUEST_FRAME_PREFIX, 19, 83, 55, 17, 103, 125}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "870bdf", new byte[]{11, 44, 87, 19, 127, 112, 53, 21, 100, 127, 4, 6, 112, Framer.STDERR_FRAME_PREFIX, 112}));
                httpURLConnection.setRequestProperty((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c64d7b", new byte[]{81, 59, 73, 4, ei.k, 123, 116, 90, 81, Framer.STDIN_FRAME_PREFIX, 98, Framer.STDOUT_FRAME_PREFIX}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "4fac0f", new byte[]{36, 116, 2, 27, 6, 114, 54, 83, 57, 60, 43, 43, 29, 20, 27, 116, 35, 10, 35, 39, 55, 97, 19, 26}));
                if (str2 != null && str2.trim().length() > 0) {
                    httpURLConnection.setRequestProperty((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "37a0bf", new byte[]{1, 58, 29, 79, 84, 116}), String.format((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2621e9", new byte[]{48, Framer.STDOUT_FRAME_PREFIX, 82, 86, 83, Framer.ENTER_FRAME_PREFIX, 63, 30, 103, 60, 102, 39}), str2));
                }
                if (str3 != null && str3.trim().length() > 0) {
                    httpURLConnection.setRequestProperty((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "99bb4d", new byte[]{48, 118, 5, 2, 70, 97, 63, 9, 38, 55, 59, 47, 92, 2, 10, 116}), str3);
                }
                pglaVar.a(str);
                if (z) {
                    httpURLConnection.setRequestMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "87bcf9", new byte[]{25, 26, 34, 35}));
                    httpURLConnection.setDoOutput(true);
                    dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    try {
                        try {
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                        } catch (Exception unused3) {
                            responseCode = i;
                            bufferedInputStream2 = null;
                            try {
                                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3e0183", new byte[]{Framer.STDOUT_FRAME_PREFIX, 111, 64, 122, ei.m, 53});
                                pglaVar.c(httpURLConnection != null ? httpURLConnection.getHeaderField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d55db8", new byte[]{109, 122, 82, 4, 16, 35, 104, 19, 109, 48})) : null, responseCode);
                                pblx.c(bufferedInputStream2);
                                pblx.d(dataOutputStream);
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Exception unused4) {
                                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e13a61", new byte[]{103, 59, 67, 42, 1, 55, 52});
                                    }
                                }
                                bArr2 = null;
                                return new Object[]{String.valueOf(responseCode), bArr2};
                            } catch (Throwable th3) {
                                th = th3;
                                dataOutputStream2 = dataOutputStream;
                                bufferedInputStream = bufferedInputStream2;
                                dataOutputStream = dataOutputStream2;
                                bufferedInputStream3 = bufferedInputStream;
                                pblx.c(bufferedInputStream3);
                                pblx.d(dataOutputStream);
                                if (httpURLConnection != null) {
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedInputStream3 = null;
                        pblx.c(bufferedInputStream3);
                        pblx.d(dataOutputStream);
                        if (httpURLConnection != null) {
                        }
                        throw th;
                    }
                } else {
                    dataOutputStream = null;
                }
                try {
                    responseCode = httpURLConnection.getResponseCode();
                    try {
                        pglaVar.b(httpURLConnection.getHeaderField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "67d3f7", new byte[]{63, Framer.EXIT_FRAME_PREFIX, 3, 83, 20, 44, 58, 17, 60, 103})), responseCode);
                    } catch (Exception unused5) {
                        i = responseCode;
                        responseCode = i;
                        bufferedInputStream2 = null;
                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3e0183", new byte[]{Framer.STDOUT_FRAME_PREFIX, 111, 64, 122, ei.m, 53});
                        pglaVar.c(httpURLConnection != null ? httpURLConnection.getHeaderField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d55db8", new byte[]{109, 122, 82, 4, 16, 35, 104, 19, 109, 48})) : null, responseCode);
                        pblx.c(bufferedInputStream2);
                        pblx.d(dataOutputStream);
                        if (httpURLConnection != null) {
                        }
                        bArr2 = null;
                        return new Object[]{String.valueOf(responseCode), bArr2};
                    }
                } catch (Exception unused6) {
                    responseCode = -1;
                    bufferedInputStream2 = null;
                    com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3e0183", new byte[]{Framer.STDOUT_FRAME_PREFIX, 111, 64, 122, ei.m, 53});
                    pglaVar.c(httpURLConnection != null ? httpURLConnection.getHeaderField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d55db8", new byte[]{109, 122, 82, 4, 16, 35, 104, 19, 109, 48})) : null, responseCode);
                    pblx.c(bufferedInputStream2);
                    pblx.d(dataOutputStream);
                    if (httpURLConnection != null) {
                    }
                    bArr2 = null;
                    return new Object[]{String.valueOf(responseCode), bArr2};
                }
            } catch (Exception unused7) {
                responseCode = -1;
                dataOutputStream = null;
                bufferedInputStream2 = null;
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3e0183", new byte[]{Framer.STDOUT_FRAME_PREFIX, 111, 64, 122, ei.m, 53});
                pglaVar.c(httpURLConnection != null ? httpURLConnection.getHeaderField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d55db8", new byte[]{109, 122, 82, 4, 16, 35, 104, 19, 109, 48})) : null, responseCode);
                pblx.c(bufferedInputStream2);
                pblx.d(dataOutputStream);
                if (httpURLConnection != null) {
                }
                bArr2 = null;
                return new Object[]{String.valueOf(responseCode), bArr2};
            }
        } catch (Exception unused8) {
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
        if (responseCode == 200) {
            bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                fileOutputStream = str4 != null ? new FileOutputStream(str4) : new ByteArrayOutputStream();
                bArr3 = new byte[256];
            } catch (Exception unused9) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3e0183", new byte[]{Framer.STDOUT_FRAME_PREFIX, 111, 64, 122, ei.m, 53});
                pglaVar.c(httpURLConnection != null ? httpURLConnection.getHeaderField((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d55db8", new byte[]{109, 122, 82, 4, 16, 35, 104, 19, 109, 48})) : null, responseCode);
                pblx.c(bufferedInputStream2);
                pblx.d(dataOutputStream);
                if (httpURLConnection != null) {
                }
                bArr2 = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedInputStream3 = bufferedInputStream2;
                pblx.c(bufferedInputStream3);
                pblx.d(dataOutputStream);
                if (httpURLConnection != null) {
                }
                throw th;
            }
            while (true) {
                int i2 = bufferedInputStream2.read(bArr3);
                if (i2 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr3, 0, i2);
                return new Object[]{String.valueOf(responseCode), bArr2};
            }
            fileOutputStream.flush();
            byteArray = fileOutputStream instanceof ByteArrayOutputStream ? ((ByteArrayOutputStream) fileOutputStream).toByteArray() : null;
            fileOutputStream.close();
            bufferedInputStream4 = bufferedInputStream2;
        } else {
            byteArray = null;
            bufferedInputStream4 = null;
        }
        pblx.c(bufferedInputStream4);
        pblx.d(dataOutputStream);
        httpURLConnection.disconnect();
        bArr2 = byteArray;
        return new Object[]{String.valueOf(responseCode), bArr2};
    }

    @Override // ms.bz.bd.c.Pgl.pblx
    public final Object[] e(String str, String str2, String str3) {
        return h(str, null, str2, str3, null, false);
    }

    @Override // ms.bz.bd.c.Pgl.pblx
    public final Object[] f(String str, byte[] bArr, String str2, String str3) {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9ada30", new byte[]{27, 122, 4, 1, 9, 42, 18, 84, Framer.ENTER_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, 11, 111, 30, 16, 2, 51, 122, 85, 39, 61, 104, 46, 90, 88, 76});
        return h(str, bArr, str2, str3, null, true);
    }

    @Override // ms.bz.bd.c.Pgl.pblx
    public final Object[] g(String str, String str2, String str3) {
        return h(str, null, null, str3, str2, false);
    }
}
