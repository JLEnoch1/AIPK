package defpackage;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class s14 {
    public static Collection a(Object obj) {
        if ((obj instanceof os1) && !(obj instanceof ps1)) {
            l(obj, "kotlin.collections.MutableCollection");
        }
        return e(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof os1) && !(obj instanceof qs1)) {
            l(obj, "kotlin.collections.MutableIterable");
        }
        return f(obj);
    }

    public static Map c(Object obj) {
        if ((obj instanceof os1) && !(obj instanceof rs1)) {
            l(obj, "kotlin.collections.MutableMap");
        }
        return g(obj);
    }

    public static Object d(Object obj, int i) {
        if (obj != null && !i(obj, i)) {
            l(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    public static Collection e(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw k(e);
        }
    }

    public static Iterable f(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e) {
            throw k(e);
        }
    }

    public static Map g(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            throw k(e);
        }
    }

    public static int h(Object obj) {
        if (obj instanceof c41) {
            return ((c41) obj).getArity();
        }
        if (obj instanceof c31) {
            return 0;
        }
        if (obj instanceof e31) {
            return 1;
        }
        if (obj instanceof s31) {
            return 2;
        }
        if (obj instanceof t31) {
            return 3;
        }
        if (obj instanceof u31) {
            return 4;
        }
        if (obj instanceof v31) {
            return 5;
        }
        if (obj instanceof w31) {
            return 6;
        }
        if (obj instanceof x31) {
            return 7;
        }
        if (obj instanceof y31) {
            return 8;
        }
        if (obj instanceof z31) {
            return 9;
        }
        if (obj instanceof d31) {
            return 10;
        }
        if (obj instanceof f31) {
            return 11;
        }
        if (obj instanceof g31) {
            return 12;
        }
        if (obj instanceof h31) {
            return 13;
        }
        if (obj instanceof i31) {
            return 14;
        }
        if (obj instanceof j31) {
            return 15;
        }
        if (obj instanceof k31) {
            return 16;
        }
        if (obj instanceof l31) {
            return 17;
        }
        if (obj instanceof m31) {
            return 18;
        }
        if (obj instanceof n31) {
            return 19;
        }
        if (obj instanceof p31) {
            return 20;
        }
        if (obj instanceof q31) {
            return 21;
        }
        return obj instanceof r31 ? 22 : -1;
    }

    public static boolean i(Object obj, int i) {
        return (obj instanceof Function2) && h(obj) == i;
    }

    private static <T extends Throwable> T j(T t) {
        return (T) pn1.n(t, s14.class.getName());
    }

    public static ClassCastException k(ClassCastException classCastException) {
        throw ((ClassCastException) j(classCastException));
    }

    public static void l(Object obj, String str) {
        m((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void m(String str) {
        throw k(new ClassCastException(str));
    }
}
