package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class pj4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f25258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kj4 f25259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f25260c;
    public static final mj4 d;

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0080, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    static {
        /*
            java.lang.String r0 = "java.version"
            r1 = 0
            java.lang.String r2 = defpackage.rd3.c(r0, r1)
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L26
            freemarker.template.Version r5 = new freemarker.template.Version     // Catch: java.lang.Exception -> L25
            r5.<init>(r2)     // Catch: java.lang.Exception -> L25
            int r6 = r5.getMajor()     // Catch: java.lang.Exception -> L25
            if (r6 != r3) goto L1d
            int r6 = r5.getMinor()     // Catch: java.lang.Exception -> L25
            r7 = 6
            if (r6 >= r7) goto L23
        L1d:
            int r5 = r5.getMajor()     // Catch: java.lang.Exception -> L25
            if (r5 <= r3) goto L26
        L23:
            r5 = 1
            goto L27
        L25:
        L26:
            r5 = 0
        L27:
            if (r2 != 0) goto L31
            java.lang.String r2 = "java.util.ServiceLoader"
            java.lang.Class.forName(r2)     // Catch: java.lang.Exception -> L30
            r5 = 1
            goto L31
        L30:
        L31:
            defpackage.pj4.f25258a = r5
            java.lang.String r2 = "freemarker.runtime"
            java.lang.String r6 = "INSTANCE"
            if (r5 == 0) goto L54
            java.lang.Class<lj4> r5 = defpackage.lj4.class
            kj4 r7 = defpackage.lj4.f23935a     // Catch: java.lang.Exception -> L48
            java.lang.reflect.Field r5 = r5.getField(r6)     // Catch: java.lang.Exception -> L48
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Exception -> L48
            kj4 r5 = (defpackage.kj4) r5     // Catch: java.lang.Exception -> L48
            goto L55
        L48:
            r5 = move-exception
            rz1 r7 = defpackage.rz1.j(r2)     // Catch: java.lang.Exception -> L53
            java.lang.String r8 = "Failed to access Java 6 functionality"
            r7.g(r8, r5)     // Catch: java.lang.Exception -> L53
            goto L54
        L53:
        L54:
            r5 = r1
        L55:
            defpackage.pj4.f25259b = r5
            java.lang.String r0 = defpackage.rd3.c(r0, r1)
            if (r0 == 0) goto L79
            freemarker.template.Version r5 = new freemarker.template.Version     // Catch: java.lang.Exception -> L77
            r5.<init>(r0)     // Catch: java.lang.Exception -> L77
            int r0 = r5.getMajor()     // Catch: java.lang.Exception -> L77
            if (r0 != r3) goto L70
            int r0 = r5.getMinor()     // Catch: java.lang.Exception -> L77
            r7 = 8
            if (r0 >= r7) goto L80
        L70:
            int r0 = r5.getMajor()     // Catch: java.lang.Exception -> L77
            if (r0 <= r3) goto L7f
            goto L80
        L77:
            goto L7f
        L79:
            java.lang.String r0 = "java.time.Instant"
            java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L77
            goto L80
        L7f:
            r3 = 0
        L80:
            defpackage.pj4.f25260c = r3
            if (r3 == 0) goto L9e
            java.lang.Class<oj4> r0 = defpackage.oj4.class
            mj4 r3 = defpackage.oj4.f24855a     // Catch: java.lang.Exception -> L94
            java.lang.reflect.Field r0 = r0.getField(r6)     // Catch: java.lang.Exception -> L94
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L94
            mj4 r0 = (defpackage.mj4) r0     // Catch: java.lang.Exception -> L94
            r1 = r0
            goto L9e
        L94:
            r0 = move-exception
            rz1 r2 = defpackage.rz1.j(r2)     // Catch: java.lang.Exception -> L9e
            java.lang.String r3 = "Failed to access Java 8 functionality"
            r2.g(r3, r0)     // Catch: java.lang.Exception -> L9e
        L9e:
            defpackage.pj4.d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj4.<clinit>():void");
    }
}
