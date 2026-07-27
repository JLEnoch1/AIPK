package defpackage;

import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;

/* JADX INFO: loaded from: classes5.dex */
public class t43 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w43 f26382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ks1[] f26383b;

    static {
        w43 w43Var = null;
        try {
            w43Var = (w43) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (w43Var == null) {
            w43Var = new w43();
        }
        f26382a = w43Var;
        f26383b = new ks1[0];
    }

    public static ns1 a(FunctionReference functionReference) {
        return f26382a.a(functionReference);
    }

    public static ks1 b(Class cls) {
        return f26382a.b(cls);
    }

    public static ms1 c(Class cls) {
        return f26382a.c(cls, "");
    }

    public static ts1 d(MutablePropertyReference0 mutablePropertyReference0) {
        return f26382a.d(mutablePropertyReference0);
    }

    public static us1 e(MutablePropertyReference1 mutablePropertyReference1) {
        return f26382a.e(mutablePropertyReference1);
    }

    public static vs1 f(MutablePropertyReference2 mutablePropertyReference2) {
        return f26382a.f(mutablePropertyReference2);
    }

    public static xs1 g(PropertyReference0 propertyReference0) {
        return f26382a.g(propertyReference0);
    }

    public static ys1 h(PropertyReference1 propertyReference1) {
        return f26382a.h(propertyReference1);
    }

    public static zs1 i(PropertyReference2 propertyReference2) {
        return f26382a.i(propertyReference2);
    }

    public static String j(c41 c41Var) {
        return f26382a.j(c41Var);
    }

    public static String k(Lambda lambda) {
        return f26382a.k(lambda);
    }
}
