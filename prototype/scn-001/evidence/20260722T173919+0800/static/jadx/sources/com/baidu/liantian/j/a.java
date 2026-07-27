package com.baidu.liantian.j;

import com.baidu.liantian.n.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f3987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f3988b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3989c = false;

    /* JADX INFO: renamed from: com.baidu.liantian.j.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3990a;

        static {
            int[] iArr = new int[b.a.values().length];
            f3990a = iArr;
            try {
                iArr[b.a.VIVO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3990a[b.a.XIAOMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3990a[b.a.HUA_WEI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3990a[b.a.UNSUPPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private a() {
    }

    public static a a() {
        if (f3987a == null) {
            synchronized (a.class) {
                if (f3987a == null) {
                    f3987a = new a();
                }
            }
        }
        return f3987a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:2:0x0000, B:5:0x0005, B:19:0x003a, B:21:0x003e, B:14:0x0022, B:15:0x0026, B:16:0x002b, B:17:0x002e, B:18:0x0034), top: B:26:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // com.baidu.liantian.j.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.content.Context r4, com.baidu.liantian.j.c r5) {
        /*
            r3 = this;
            boolean r0 = r3.f3989c     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r3.f3989c = r0     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L42
            com.baidu.liantian.n.b$a r1 = com.baidu.liantian.n.b.a.a(r1)     // Catch: java.lang.Throwable -> L42
            int[] r2 = com.baidu.liantian.j.a.AnonymousClass1.f3990a     // Catch: java.lang.Throwable -> L42
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L42
            r1 = r2[r1]     // Catch: java.lang.Throwable -> L42
            if (r1 == r0) goto L34
            r0 = 2
            if (r1 == r0) goto L2e
            r0 = 3
            if (r1 == r0) goto L26
            r0 = 4
            if (r1 == r0) goto L22
            goto L3a
        L22:
            r0 = 0
            r3.f3988b = r0     // Catch: java.lang.Throwable -> L42
            goto L3a
        L26:
            com.baidu.liantian.k.b r0 = new com.baidu.liantian.k.b     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
        L2b:
            r3.f3988b = r0     // Catch: java.lang.Throwable -> L42
            goto L3a
        L2e:
            com.baidu.liantian.m.b r0 = new com.baidu.liantian.m.b     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            goto L2b
        L34:
            com.baidu.liantian.l.c r0 = new com.baidu.liantian.l.c     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            goto L2b
        L3a:
            com.baidu.liantian.j.b r0 = r3.f3988b     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L41
            r0.a(r4, r5)     // Catch: java.lang.Throwable -> L42
        L41:
            return
        L42:
            r4 = move-exception
            r4.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.j.a.a(android.content.Context, com.baidu.liantian.j.c):void");
    }

    @Override // com.baidu.liantian.j.b
    public final String b() {
        b bVar = this.f3988b;
        if (bVar == null) {
            return null;
        }
        try {
            return bVar.b();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
