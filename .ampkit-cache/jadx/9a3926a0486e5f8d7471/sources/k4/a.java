package k4;

import java.lang.reflect.Method;
import kotlin.collections.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    private static final class C0183a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0183a f11485a = new C0183a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f11486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f11487c;

        /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            l.c(methods, "throwableMethods");
            int length = methods.length;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                method = null;
                if (i7 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i7];
                if (l.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    l.c(parameterTypes, "it.parameterTypes");
                    boolean z5 = l.a(j.u(parameterTypes), Throwable.class);
                    if (z5) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            f11486b = method2;
            int length2 = methods.length;
            while (true) {
                if (i6 >= length2) {
                    break;
                }
                Method method3 = methods[i6];
                if (l.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i6++;
            }
            f11487c = method;
        }

        private C0183a() {
        }
    }

    public void a(Throwable th, Throwable th2) {
        l.d(th, "cause");
        l.d(th2, "exception");
        Method method = C0183a.f11486b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
