package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f11511a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f11512b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f11513c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f11514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f11515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f11516c;

        public a(Method method, Method method2, Method method3) {
            this.f11514a = method;
            this.f11515b = method2;
            this.f11516c = method3;
        }
    }

    private h() {
    }

    private final a a(kotlin.coroutines.jvm.internal.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f11513c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f11512b;
            f11513c = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.coroutines.jvm.internal.a aVar) {
        l.d(aVar, "continuation");
        a aVarA = f11513c;
        if (aVarA == null) {
            aVarA = a(aVar);
        }
        if (aVarA == f11512b) {
            return null;
        }
        Method method = aVarA.f11514a;
        Object objInvoke = method != null ? method.invoke(aVar.getClass(), new Object[0]) : null;
        if (objInvoke == null) {
            return null;
        }
        Method method2 = aVarA.f11515b;
        Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, new Object[0]) : null;
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = aVarA.f11516c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
