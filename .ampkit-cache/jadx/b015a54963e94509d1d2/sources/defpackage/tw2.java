package defpackage;

import java.lang.reflect.Method;
import kotlin.collections.k;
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
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            pn1.e(methods, "throwableMethods");
            int length = methods.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                method = null;
                if (i2 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i2];
                if (pn1.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    pn1.e(parameterTypes, "it.parameterTypes");
                    boolean z = pn1.a(k.A(parameterTypes), Throwable.class);
                    if (z) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            f26608b = method2;
            int length2 = methods.length;
            while (true) {
                if (i >= length2) {
                    break;
                }
                Method method3 = methods[i];
                if (pn1.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i++;
            }
            f26609c = method;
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
