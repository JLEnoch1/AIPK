package defpackage;

import java.lang.reflect.Method;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
final class xb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xb2 f27712a = new xb2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f27713b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f27714c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f27715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f27716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f27717c;

        public a(Method method, Method method2, Method method3) {
            this.f27715a = method;
            this.f27716b = method2;
            this.f27717c = method3;
        }
    }

    private xb2() {
    }

    private final a a(BaseContinuationImpl baseContinuationImpl) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f27714c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f27713b;
            f27714c = aVar2;
            return aVar2;
        }
    }

    public final String b(BaseContinuationImpl baseContinuationImpl) {
        pn1.f(baseContinuationImpl, "continuation");
        a aVarA = f27714c;
        if (aVarA == null) {
            aVarA = a(baseContinuationImpl);
        }
        if (aVarA == f27713b) {
            return null;
        }
        Method method = aVarA.f27715a;
        Object objInvoke = method != null ? method.invoke(baseContinuationImpl.getClass(), new Object[0]) : null;
        if (objInvoke == null) {
            return null;
        }
        Method method2 = aVarA.f27716b;
        Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, new Object[0]) : null;
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = aVarA.f27717c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
