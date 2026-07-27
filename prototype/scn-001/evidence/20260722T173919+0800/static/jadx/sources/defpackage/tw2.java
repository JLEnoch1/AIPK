package defpackage;

import java.lang.reflect.Method;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes5.dex */
public class tw2 {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f26607a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f26608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f26609c;

        /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
        static {
            /*
                tw2$a r0 = new tw2$a
                r0.<init>()
                tw2.a.f26607a = r0
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableMethods"
                defpackage.pn1.e(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            L15:
                r5 = 0
                if (r4 >= r2) goto L42
                r6 = r1[r4]
                java.lang.String r7 = r6.getName()
                java.lang.String r8 = "addSuppressed"
                boolean r7 = defpackage.pn1.a(r7, r8)
                if (r7 == 0) goto L3b
                java.lang.Class[] r7 = r6.getParameterTypes()
                java.lang.String r8 = "it.parameterTypes"
                defpackage.pn1.e(r7, r8)
                java.lang.Object r7 = kotlin.collections.g.A(r7)
                boolean r7 = defpackage.pn1.a(r7, r0)
                if (r7 == 0) goto L3b
                r7 = 1
                goto L3c
            L3b:
                r7 = 0
            L3c:
                if (r7 == 0) goto L3f
                goto L43
            L3f:
                int r4 = r4 + 1
                goto L15
            L42:
                r6 = r5
            L43:
                tw2.a.f26608b = r6
                int r0 = r1.length
            L46:
                if (r3 >= r0) goto L5b
                r2 = r1[r3]
                java.lang.String r4 = r2.getName()
                java.lang.String r6 = "getSuppressed"
                boolean r4 = defpackage.pn1.a(r4, r6)
                if (r4 == 0) goto L58
                r5 = r2
                goto L5b
            L58:
                int r3 = r3 + 1
                goto L46
            L5b:
                tw2.a.f26609c = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tw2.a.<clinit>():void");
        }

        private a() {
        }
    }

    public void a(Throwable th, Throwable th2) {
        pn1.f(th, "cause");
        pn1.f(th2, "exception");
        Method method = a.f26608b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public Random b() {
        return new yu0();
    }
}
