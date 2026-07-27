package com.netease.nimlib.v2.c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import java.util.Date;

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
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.lang.String r30, java.lang.String r31, java.lang.String r32, com.netease.nimlib.v2.c.a r33, long r34, java.lang.String r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.v2.c.d.a(java.lang.String, java.lang.String, java.lang.String, com.netease.nimlib.v2.c.a, long, java.lang.String):boolean");
    }
}
