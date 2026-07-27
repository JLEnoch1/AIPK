package com.netease.nimlib.v2.c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.n.b.h;
import com.netease.nimlib.n.b.j;
import com.netease.nimlib.n.b.m;
import com.netease.nimlib.n.n;
import com.netease.nimlib.plugin.interact.IV2ChatRoomInteract;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16929b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f16930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.netease.nimlib.v2.c.a f16932c;
        private long d;
        private b e;
        private String f;

        /* JADX INFO: renamed from: com.netease.nimlib.v2.c.d$a$a, reason: collision with other inner class name */
        public static class C0583a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f16933a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f16934b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private com.netease.nimlib.v2.c.a f16935c = null;
            private long d = -1;
            private b e = b.UNKNOWN;
            private String f;

            public C0583a(String str, String str2) {
                this.f16933a = str;
                this.f16934b = str2;
            }

            public C0583a a(com.netease.nimlib.v2.c.a aVar) {
                this.f16935c = aVar;
                return this;
            }

            public C0583a a(long j) {
                this.d = j;
                return this;
            }

            public C0583a a(String str) {
                this.f = str;
                return this;
            }

            public a a() {
                return new a(this.f16933a, this.f, this.f16934b, this.f16935c, this.d, this.e);
            }
        }

        public enum b {
            UNKNOWN,
            IMAGE,
            AUDIO,
            VIDEO
        }

        private a(String str, String str2, String str3, com.netease.nimlib.v2.c.a aVar, long j, b bVar) {
            this.f16930a = str;
            this.f16931b = str3;
            this.f16932c = aVar;
            this.d = j;
            this.e = bVar;
            this.f = str2;
        }
    }

    private d(int i) {
        this.f16929b = i;
    }

    public static final d a(int i) {
        return new d(i);
    }

    private boolean b(String str, String str2, String str3, com.netease.nimlib.v2.c.a aVar, long j, a.b bVar) {
        for (int i = 0; i < 3; i++) {
            if (a(str2, str, str3, aVar, j, "")) {
                return true;
            }
            SystemClock.sleep(PushUIConfig.dismissTime);
            com.netease.nimlib.log.b.q("V2 HTTPDownload USUAL RETRY " + i);
        }
        return false;
    }

    public final void a() {
        this.f16928a = true;
    }

    public final boolean a(a aVar) {
        return a(aVar.f16930a, aVar.f, aVar.f16931b, aVar.f16932c, aVar.d, aVar.e);
    }

    private static final long b() {
        return new Date().getTime();
    }

    private final boolean a(String str, String str2, String str3, com.netease.nimlib.v2.c.a aVar, long j, a.b bVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            if (aVar != null) {
                aVar.a(str, "url or file path is empty");
            }
            return false;
        }
        String strA = com.netease.nimlib.net.a.c.d.a(str, str2);
        boolean z = !strA.equals(str);
        String str4 = !TextUtils.isEmpty(str2) ? str2 : str;
        if (b(strA, str4, str3, aVar, j, bVar)) {
            return true;
        }
        if (aVar != null) {
            if (c.c(str)) {
                aVar.b(str4, "file is expire");
            } else {
                aVar.a(str4, "");
                if (z) {
                    com.netease.nimlib.net.a.b.a.a.a().c();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x043f, code lost:
    
        r26 = r4;
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0446, code lost:
    
        if (r33 == null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0448, code lost:
    
        r33.b(r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x044b, code lost:
    
        com.netease.nimlib.n.e.a(r30);
        com.netease.nimlib.n.n.a().b(r30, com.netease.nimlib.n.b.h.kSucceed.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x045b, code lost:
    
        r2 = b();
        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + r2);
        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (r2 - r16));
        com.netease.nimlib.net.a.c.b.b(r26);
        r15.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x048b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x048c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x048e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x04a4, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x025d: MOVE (r3 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:89:0x025b */
    /* JADX WARN: Removed duplicated region for block: B:113:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a7 A[Catch: Exception -> 0x0384, all -> 0x039a, TRY_ENTER, TRY_LEAVE, TryCatch #34 {all -> 0x039a, blocks: (B:115:0x0380, B:119:0x038d, B:127:0x03a7, B:136:0x03cd), top: B:260:0x0380 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03c0 A[Catch: all -> 0x0494, Exception -> 0x049b, TRY_LEAVE, TryCatch #39 {Exception -> 0x049b, all -> 0x0494, blocks: (B:131:0x03ba, B:133:0x03c0, B:146:0x0423), top: B:274:0x03ba }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x060f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0380 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x043f A[EDGE_INSN: B:287:0x043f->B:149:0x043f BREAK  A[LOOP:1: B:130:0x03b5->B:148:0x0432], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0275  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v2, types: [long] */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26, types: [long] */
    /* JADX WARN: Type inference failed for: r16v27, types: [long] */
    /* JADX WARN: Type inference failed for: r16v29 */
    /* JADX WARN: Type inference failed for: r16v3, types: [long] */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v32 */
    /* JADX WARN: Type inference failed for: r16v33 */
    /* JADX WARN: Type inference failed for: r16v34 */
    /* JADX WARN: Type inference failed for: r16v35 */
    /* JADX WARN: Type inference failed for: r16v36 */
    /* JADX WARN: Type inference failed for: r16v37 */
    /* JADX WARN: Type inference failed for: r16v38 */
    /* JADX WARN: Type inference failed for: r16v39 */
    /* JADX WARN: Type inference failed for: r16v40 */
    /* JADX WARN: Type inference failed for: r16v41 */
    /* JADX WARN: Type inference failed for: r16v42 */
    /* JADX WARN: Type inference failed for: r16v43 */
    /* JADX WARN: Type inference failed for: r16v44 */
    /* JADX WARN: Type inference failed for: r16v45 */
    /* JADX WARN: Type inference failed for: r16v46 */
    /* JADX WARN: Type inference failed for: r16v8, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(String str, String str2, String str3, com.netease.nimlib.v2.c.a aVar, long j, String str4) throws Throwable {
        ?? r16;
        RandomAccessFile randomAccessFile;
        Throwable th;
        String str5;
        HttpURLConnection httpURLConnection;
        ?? r15;
        ?? r162;
        String str6;
        ?? r6;
        ?? r152;
        ?? r4;
        HttpURLConnection httpURLConnectionA;
        long j2;
        long j3;
        String str7;
        ?? r18;
        ?? r163;
        File file;
        String str8;
        long j4;
        String str9;
        String str10;
        String str11;
        String str12;
        ?? r164;
        ?? r165;
        String str13;
        ?? r42;
        ?? r166;
        ?? r43;
        String str14;
        long j5;
        long length;
        boolean z;
        String str15;
        long j6;
        String str16;
        String str17;
        int responseCode;
        InputStream inputStream;
        long j7;
        InputStream inputStream2;
        byte[] bArr;
        int i;
        long j8;
        byte[] bArr2;
        String str18;
        String string;
        IV2ChatRoomInteract iV2ChatRoomInteract;
        String strD = str2;
        com.netease.nimlib.log.b.r("V2 HTTPDownload GET  URL " + com.netease.nimlib.log.b.a.a(strD, com.netease.nimlib.c.f().logDesensitizationConfig));
        String strB = com.netease.nimlib.e.b();
        if (this.f16929b != 0 && (iV2ChatRoomInteract = (IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class)) != null) {
            strB = iV2ChatRoomInteract.getAccountByRoomClientId(this.f16929b);
        }
        n.a().a(strB, str, m.kResourceDownlaodWayNOS.a());
        long jB = b();
        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT START " + jB);
        if (aVar != null) {
            aVar.a(str);
        }
        com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.g.CDN);
        try {
            try {
                strD = c.d(str2);
            } catch (Exception e) {
                e = e;
            }
            try {
                httpURLConnectionA = com.netease.nimlib.net.a.c.b.a(strD, "GET");
                try {
                    r18 = 30000;
                    r163 = httpURLConnectionA;
                    com.netease.nimlib.net.a.c.b.a(r163, "NIM-Android-RES-DOWN-V10.2.6-beta", 30000, 30000, null, str4);
                    file = new File(str3);
                    try {
                        Map<String, List<String>> requestProperties = httpURLConnectionA.getRequestProperties();
                        if (requestProperties != null) {
                            Set<String> setKeySet = requestProperties.keySet();
                            str8 = strD;
                            try {
                                JSONObject jSONObject = new JSONObject();
                                Iterator<String> it = setKeySet.iterator();
                                while (it.hasNext()) {
                                    Iterator<String> it2 = it;
                                    String next = it.next();
                                    j4 = jB;
                                    try {
                                        String requestProperty = httpURLConnectionA.getRequestProperty(next);
                                        if (next == null) {
                                            next = "";
                                        }
                                        jSONObject.put(next, requestProperty);
                                        it = it2;
                                        jB = j4;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            try {
                                                th.printStackTrace();
                                                str10 = null;
                                                str9 = str8;
                                                long j9 = 0;
                                                try {
                                                    if (file.exists()) {
                                                    }
                                                    responseCode = httpURLConnectionA.getResponseCode();
                                                    if (responseCode == 200) {
                                                    }
                                                    randomAccessFile = null;
                                                    try {
                                                        inputStream = httpURLConnectionA.getInputStream();
                                                        if (responseCode == 200) {
                                                        }
                                                        if (aVar != null) {
                                                        }
                                                        try {
                                                            j9 = length + Long.parseLong(httpURLConnectionA.getHeaderField("Content-Length"));
                                                        } catch (Exception unused) {
                                                        }
                                                        j7 = j9;
                                                        if (aVar != null) {
                                                        }
                                                        try {
                                                            bArr = new byte[4096];
                                                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str3, "rws");
                                                            while (true) {
                                                                long j10 = j7;
                                                                try {
                                                                    i = inputStream.read(bArr, 0, 4096);
                                                                    if (i <= 0) {
                                                                    }
                                                                    n.a().a(str, j8, j10);
                                                                    j7 = j10;
                                                                    bArr = bArr2;
                                                                    inputStream = inputStream2;
                                                                    length = j8;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    inputStream2 = inputStream;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    inputStream2 = inputStream;
                                                                }
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            inputStream2 = inputStream;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            inputStream2 = inputStream;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        httpURLConnection = httpURLConnectionA;
                                                        r4 = str11;
                                                        r6 = str10;
                                                        r152 = randomAccessFile;
                                                        r162 = r163;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        th = th;
                                                        httpURLConnection = httpURLConnectionA;
                                                        r15 = randomAccessFile;
                                                        str5 = str6;
                                                        r16 = r163;
                                                    }
                                                } catch (Exception e5) {
                                                    e = e5;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j2 = j4;
                                                randomAccessFile = null;
                                                th = th;
                                                str5 = "V2 HTTPDownload FAILED CLOSE EX ";
                                                httpURLConnection = httpURLConnectionA;
                                                r15 = 0;
                                                r16 = j2;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                                            j3 = j4;
                                            randomAccessFile = null;
                                            httpURLConnection = httpURLConnectionA;
                                            str7 = str8;
                                            RandomAccessFile randomAccessFile3 = randomAccessFile;
                                            r152 = randomAccessFile3;
                                            r4 = str7;
                                            r6 = randomAccessFile3;
                                            r162 = j3;
                                        }
                                    }
                                }
                                j4 = jB;
                                string = jSONObject.toString();
                                str18 = str8;
                            } catch (Throwable th7) {
                                th = th7;
                                j4 = jB;
                                th.printStackTrace();
                                str10 = null;
                                str9 = str8;
                                long j92 = 0;
                                if (file.exists()) {
                                }
                                responseCode = httpURLConnectionA.getResponseCode();
                                if (responseCode == 200) {
                                }
                                randomAccessFile = null;
                                inputStream = httpURLConnectionA.getInputStream();
                                if (responseCode == 200) {
                                }
                                if (aVar != null) {
                                }
                                j92 = length + Long.parseLong(httpURLConnectionA.getHeaderField("Content-Length"));
                                j7 = j92;
                                if (aVar != null) {
                                }
                                bArr = new byte[4096];
                                RandomAccessFile randomAccessFile22 = new RandomAccessFile(str3, "rws");
                                while (true) {
                                    long j102 = j7;
                                    i = inputStream.read(bArr, 0, 4096);
                                    if (i <= 0) {
                                    }
                                    n.a().a(str, j8, j102);
                                    j7 = j102;
                                    bArr = bArr2;
                                    inputStream = inputStream2;
                                    length = j8;
                                }
                            }
                        } else {
                            str18 = strD;
                            j4 = jB;
                            string = null;
                        }
                        str10 = string;
                        str9 = str18;
                    } catch (Throwable th8) {
                        th = th8;
                        str8 = strD;
                    }
                    try {
                        long j922 = 0;
                        try {
                        } catch (Throwable th9) {
                            th = th9;
                            httpURLConnection = httpURLConnectionA;
                            str5 = str12;
                            r164 = r163;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                        r163 = j4;
                        randomAccessFile = null;
                        str11 = str9;
                    }
                } catch (Exception e8) {
                    e = e8;
                    j3 = jB;
                    str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                    randomAccessFile = null;
                    httpURLConnection = httpURLConnectionA;
                    str7 = strD;
                } catch (Throwable th10) {
                    th = th10;
                    j2 = jB;
                }
            } catch (Exception e9) {
                e = e9;
                r162 = jB;
                str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                randomAccessFile = null;
                r6 = 0;
                httpURLConnection = null;
                r152 = 0;
                r4 = strD;
            }
        } catch (Throwable th11) {
            r16 = jB;
            randomAccessFile = null;
            th = th11;
            str5 = "V2 HTTPDownload FAILED CLOSE EX ";
            httpURLConnection = null;
            r15 = 0;
        }
        if (file.exists()) {
            try {
                try {
                    length = file.length();
                    if (j > 0 && length >= j) {
                        try {
                            str16 = "V2 HTTPDownload FAILED MISMATCH OFFSET " + length + " SIZE " + j;
                            com.netease.nimlib.log.b.q(str16);
                            file.delete();
                            str17 = str9;
                            str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                            str15 = str17;
                            j6 = j4;
                        } catch (Exception e10) {
                            e = e10;
                            str15 = str9;
                            str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                            j6 = j4;
                        }
                        try {
                            com.netease.nimlib.n.e.a(str, j.kGet, str17, 0, str10, "downloadTargetPath = " + str3, str16);
                            long jB2 = b();
                            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB2);
                            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB2 - j6));
                            com.netease.nimlib.net.a.c.b.b((InputStream) null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            return false;
                        } catch (Exception e11) {
                            e = e11;
                            httpURLConnection = httpURLConnectionA;
                            str13 = str10;
                            r42 = str15;
                            r165 = j6;
                            r152 = 0;
                            randomAccessFile = null;
                            r4 = r42;
                            r6 = str13;
                            r162 = r165;
                            e.printStackTrace();
                            com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED URL " + com.netease.nimlib.log.b.a.a(r4, com.netease.nimlib.c.f().logDesensitizationConfig) + " EX " + e.getMessage());
                            j jVar = j.kGet;
                            StringBuilder sb = new StringBuilder();
                            sb.append("downloadTargetPath = ");
                            sb.append(str3);
                            com.netease.nimlib.n.e.a(str, jVar, r4, 0, r6, sb.toString(), "V2 HTTPDownload exception = " + e);
                            n.a().b(str, h.kFailed.a());
                            long jB3 = b();
                            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB3);
                            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB3 - r162));
                            com.netease.nimlib.net.a.c.b.b((InputStream) r152);
                            if (randomAccessFile != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                        }
                    } else {
                        String str19 = str9;
                        str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                        j5 = j4;
                        z = false;
                        try {
                            str14 = str19;
                        } catch (Exception e12) {
                            e = e12;
                            str14 = str19;
                        }
                        try {
                            n.a().a(str14, length);
                            httpURLConnectionA.setRequestProperty(Headers.KEY_RANGE, String.format("bytes=%d-", Long.valueOf(length)));
                            com.netease.nimlib.log.b.q("V2 HTTPDownload RANGE OFFSET " + length);
                            str11 = str14;
                            r163 = j5;
                        } catch (Exception e13) {
                            e = e13;
                            r43 = str14;
                            httpURLConnection = httpURLConnectionA;
                            r166 = j5;
                            str13 = str10;
                            r42 = r43;
                            r165 = r166;
                            r152 = 0;
                            randomAccessFile = null;
                            r4 = r42;
                            r6 = str13;
                            r162 = r165;
                        }
                    }
                } catch (Exception e14) {
                    e = e14;
                    str14 = str9;
                    str6 = "V2 HTTPDownload FAILED CLOSE EX ";
                    j5 = j4;
                }
            } catch (Throwable th12) {
                r164 = j4;
                th = th12;
                str5 = "V2 HTTPDownload FAILED CLOSE EX ";
                httpURLConnection = httpURLConnectionA;
                r15 = 0;
                randomAccessFile = null;
                r16 = r164;
            }
            long jB4 = b();
            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB4);
            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB4 - r16));
            com.netease.nimlib.net.a.c.b.b((InputStream) r15);
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th13) {
                    com.netease.nimlib.log.b.q(str5 + th13.toString());
                }
            }
            if (httpURLConnection == null) {
                httpURLConnection.disconnect();
                throw th;
            }
            throw th;
        }
        String str20 = str9;
        str6 = "V2 HTTPDownload FAILED CLOSE EX ";
        r163 = j4;
        z = false;
        try {
            try {
                if (com.netease.nimlib.net.a.c.a.a(str3) == null) {
                    try {
                        String str21 = "V2 HTTPDownload FAILED CREATE PATH " + str3;
                        com.netease.nimlib.log.b.q(str21);
                        com.netease.nimlib.n.e.a(str, j.kGet, str20, 0, str10, "downloadTargetPath = " + str3, str21);
                        long jB5 = b();
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB5);
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB5 - r163));
                        com.netease.nimlib.net.a.c.b.b((InputStream) null);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        return false;
                    } catch (Exception e15) {
                        e = e15;
                        r18 = str20;
                        httpURLConnection = httpURLConnectionA;
                        r43 = r18;
                        r166 = r163;
                        str13 = str10;
                        r42 = r43;
                        r165 = r166;
                        r152 = 0;
                        randomAccessFile = null;
                        r4 = r42;
                        r6 = str13;
                        r162 = r165;
                        e.printStackTrace();
                        com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED URL " + com.netease.nimlib.log.b.a.a(r4, com.netease.nimlib.c.f().logDesensitizationConfig) + " EX " + e.getMessage());
                        j jVar2 = j.kGet;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("downloadTargetPath = ");
                        sb2.append(str3);
                        com.netease.nimlib.n.e.a(str, jVar2, r4, 0, r6, sb2.toString(), "V2 HTTPDownload exception = " + e);
                        n.a().b(str, h.kFailed.a());
                        long jB32 = b();
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB32);
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB32 - r162));
                        com.netease.nimlib.net.a.c.b.b((InputStream) r152);
                        if (randomAccessFile != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                    }
                } else {
                    str11 = str20;
                    length = 0;
                    r163 = r163;
                }
            } catch (Throwable th14) {
                th = th14;
                randomAccessFile = null;
                th = th;
                httpURLConnection = httpURLConnectionA;
                r15 = randomAccessFile;
                str5 = str6;
                r16 = r163;
                long jB42 = b();
                com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB42);
                com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB42 - r16));
                com.netease.nimlib.net.a.c.b.b((InputStream) r15);
                if (randomAccessFile != null) {
                }
                if (httpURLConnection == null) {
                }
            }
        } catch (Exception e16) {
            e = e16;
            str11 = str20;
            randomAccessFile = null;
            httpURLConnection = httpURLConnectionA;
            r4 = str11;
            r6 = str10;
            r152 = randomAccessFile;
            r162 = r163;
            e.printStackTrace();
            com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED URL " + com.netease.nimlib.log.b.a.a(r4, com.netease.nimlib.c.f().logDesensitizationConfig) + " EX " + e.getMessage());
            j jVar22 = j.kGet;
            StringBuilder sb22 = new StringBuilder();
            sb22.append("downloadTargetPath = ");
            sb22.append(str3);
            com.netease.nimlib.n.e.a(str, jVar22, r4, 0, r6, sb22.toString(), "V2 HTTPDownload exception = " + e);
            n.a().b(str, h.kFailed.a());
            long jB322 = b();
            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB322);
            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB322 - r162));
            com.netease.nimlib.net.a.c.b.b((InputStream) r152);
            if (randomAccessFile != null) {
            }
            if (httpURLConnection != null) {
            }
        }
        try {
            responseCode = httpURLConnectionA.getResponseCode();
            if (responseCode == 200 && responseCode != 206) {
                if (responseCode == 416) {
                    com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED REASON REQUESTED_RANGE_NOT_SATISFIABLE:" + com.netease.nimlib.net.a.c.b.a(httpURLConnectionA.getErrorStream()));
                    com.netease.nimlib.net.a.c.a.b(str3);
                    com.netease.nimlib.n.e.a(str, j.kGet, str11, responseCode, str10, "downloadTargetPath = " + str3, "V2 HTTPDownload failed reason requested_range_not_satisfiable");
                    n.a().b(str, h.kFailed.a());
                    long jB6 = b();
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB6);
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB6 - r163));
                    com.netease.nimlib.net.a.c.b.b((InputStream) null);
                    httpURLConnectionA.disconnect();
                    return z;
                }
                com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED REASON: " + com.netease.nimlib.net.a.c.b.a(httpURLConnectionA.getErrorStream()));
                com.netease.nimlib.n.e.a(str, j.kGet, str11, responseCode, str10, "downloadTargetPath = " + str3, "V2 HTTPDownload failed");
                n.a().b(str, h.kFailed.a());
                long jB7 = b();
                com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB7);
                com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB7 - r163));
                com.netease.nimlib.net.a.c.b.b((InputStream) null);
                httpURLConnectionA.disconnect();
                return z;
            }
            randomAccessFile = null;
            inputStream = httpURLConnectionA.getInputStream();
            if (responseCode == 200) {
                length = 0;
            }
            if (aVar != null) {
                try {
                    try {
                        aVar.a(str, length);
                    } catch (Throwable th15) {
                        th = th15;
                        httpURLConnection = httpURLConnectionA;
                        str5 = str6;
                        r15 = inputStream;
                        r16 = r163;
                        long jB422 = b();
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB422);
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB422 - r16));
                        com.netease.nimlib.net.a.c.b.b((InputStream) r15);
                        if (randomAccessFile != null) {
                        }
                        if (httpURLConnection == null) {
                        }
                    }
                } catch (Exception e17) {
                    e = e17;
                    httpURLConnection = httpURLConnectionA;
                    r6 = str10;
                    r152 = inputStream;
                    r4 = str11;
                    r162 = r163;
                    e.printStackTrace();
                    com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED URL " + com.netease.nimlib.log.b.a.a(r4, com.netease.nimlib.c.f().logDesensitizationConfig) + " EX " + e.getMessage());
                    j jVar222 = j.kGet;
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append("downloadTargetPath = ");
                    sb222.append(str3);
                    com.netease.nimlib.n.e.a(str, jVar222, r4, 0, r6, sb222.toString(), "V2 HTTPDownload exception = " + e);
                    n.a().b(str, h.kFailed.a());
                    long jB3222 = b();
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB3222);
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB3222 - r162));
                    com.netease.nimlib.net.a.c.b.b((InputStream) r152);
                    if (randomAccessFile != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                }
            }
            j922 = length + Long.parseLong(httpURLConnectionA.getHeaderField("Content-Length"));
            j7 = j922;
            if (aVar != null) {
                aVar.b(str, j7);
            }
            bArr = new byte[4096];
            RandomAccessFile randomAccessFile222 = new RandomAccessFile(str3, "rws");
            while (true) {
                long j1022 = j7;
                i = inputStream.read(bArr, 0, 4096);
                if (i <= 0) {
                    break;
                }
                randomAccessFile222.seek(length);
                randomAccessFile222.write(bArr, 0, i);
                if (this.f16928a) {
                    randomAccessFile222.close();
                    com.netease.nimlib.n.e.a(str);
                    n.a().b(str, h.kCanceled.a());
                    long jB8 = b();
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB8);
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB8 - r163));
                    com.netease.nimlib.net.a.c.b.b(inputStream);
                    httpURLConnectionA.disconnect();
                    return true;
                }
                j8 = length + ((long) i);
                if (aVar != null) {
                    try {
                        aVar.a(str, j8);
                    } catch (Exception e18) {
                        e = e18;
                        randomAccessFile = randomAccessFile222;
                        httpURLConnection = httpURLConnectionA;
                        r6 = str10;
                        r152 = inputStream;
                        r4 = str11;
                        r162 = r163;
                        e.printStackTrace();
                        com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED URL " + com.netease.nimlib.log.b.a.a(r4, com.netease.nimlib.c.f().logDesensitizationConfig) + " EX " + e.getMessage());
                        j jVar2222 = j.kGet;
                        StringBuilder sb2222 = new StringBuilder();
                        sb2222.append("downloadTargetPath = ");
                        sb2222.append(str3);
                        com.netease.nimlib.n.e.a(str, jVar2222, r4, 0, r6, sb2222.toString(), "V2 HTTPDownload exception = " + e);
                        n.a().b(str, h.kFailed.a());
                        long jB32222 = b();
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB32222);
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB32222 - r162));
                        com.netease.nimlib.net.a.c.b.b((InputStream) r152);
                        if (randomAccessFile != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                    } catch (Throwable th16) {
                        th = th16;
                        randomAccessFile = randomAccessFile222;
                        httpURLConnection = httpURLConnectionA;
                        str5 = str6;
                        r15 = inputStream;
                        r16 = r163;
                        long jB4222 = b();
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB4222);
                        com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB4222 - r16));
                        com.netease.nimlib.net.a.c.b.b((InputStream) r15);
                        if (randomAccessFile != null) {
                        }
                        if (httpURLConnection == null) {
                        }
                    }
                }
                inputStream2 = inputStream;
                bArr2 = bArr;
                try {
                    n.a().a(str, j8, j1022);
                    j7 = j1022;
                    bArr = bArr2;
                    inputStream = inputStream2;
                    length = j8;
                } catch (Exception e19) {
                    e = e19;
                    randomAccessFile = randomAccessFile222;
                    httpURLConnection = httpURLConnectionA;
                    r4 = str11;
                    r6 = str10;
                    r152 = inputStream2;
                    r162 = r163;
                    e.printStackTrace();
                    com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED URL " + com.netease.nimlib.log.b.a.a(r4, com.netease.nimlib.c.f().logDesensitizationConfig) + " EX " + e.getMessage());
                    j jVar22222 = j.kGet;
                    StringBuilder sb22222 = new StringBuilder();
                    sb22222.append("downloadTargetPath = ");
                    sb22222.append(str3);
                    com.netease.nimlib.n.e.a(str, jVar22222, r4, 0, r6, sb22222.toString(), "V2 HTTPDownload exception = " + e);
                    n.a().b(str, h.kFailed.a());
                    long jB322222 = b();
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB322222);
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB322222 - r162));
                    com.netease.nimlib.net.a.c.b.b((InputStream) r152);
                    if (randomAccessFile != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                } catch (Throwable th17) {
                    th = th17;
                    th = th;
                    randomAccessFile = randomAccessFile222;
                    httpURLConnection = httpURLConnectionA;
                    str5 = str6;
                    r15 = inputStream2;
                    r16 = r163;
                    long jB42222 = b();
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB42222);
                    com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB42222 - r16));
                    com.netease.nimlib.net.a.c.b.b((InputStream) r15);
                    if (randomAccessFile != null) {
                    }
                    if (httpURLConnection == null) {
                    }
                }
            }
        } catch (Exception e20) {
            e = e20;
            randomAccessFile = null;
        }
        httpURLConnection = httpURLConnectionA;
        r4 = str11;
        r6 = str10;
        r152 = randomAccessFile;
        r162 = r163;
        try {
            e.printStackTrace();
            com.netease.nimlib.log.b.q("V2 HTTPDownload FAILED URL " + com.netease.nimlib.log.b.a.a(r4, com.netease.nimlib.c.f().logDesensitizationConfig) + " EX " + e.getMessage());
            j jVar222222 = j.kGet;
            StringBuilder sb222222 = new StringBuilder();
            sb222222.append("downloadTargetPath = ");
            sb222222.append(str3);
            com.netease.nimlib.n.e.a(str, jVar222222, r4, 0, r6, sb222222.toString(), "V2 HTTPDownload exception = " + e);
            n.a().b(str, h.kFailed.a());
            long jB3222222 = b();
            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT END " + jB3222222);
            com.netease.nimlib.log.b.r("V2 HTTPDownload STAT COST " + (jB3222222 - r162));
            com.netease.nimlib.net.a.c.b.b((InputStream) r152);
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th18) {
                    com.netease.nimlib.log.b.q(str6 + th18.toString());
                }
            }
            if (httpURLConnection != null) {
                return false;
            }
            httpURLConnection.disconnect();
            return false;
        } catch (Throwable th19) {
            str5 = str6;
            th = th19;
            r15 = r152;
            r16 = r162;
        }
    }
}
