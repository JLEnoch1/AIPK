package com.baidu.location.h;

import android.os.Looper;
import com.baidu.location.b.q;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HostnameVerifier;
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
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 311
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.h.g.AnonymousClass3.run():void");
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
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 469
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.h.g.AnonymousClass8.run():void");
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
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 517
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.h.g.AnonymousClass4.run():void");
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
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 534
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.h.g.AnonymousClass5.run():void");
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
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 351
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.h.g.AnonymousClass1.run():void");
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
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void run() throws java.lang.Throwable {
                        /*
                            Method dump skipped, instruction units count: 511
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.h.g.AnonymousClass7.run():void");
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
