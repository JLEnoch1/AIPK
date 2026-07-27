package freemarker.ext.beans;

import defpackage.aj4;
import defpackage.fj4;
import freemarker.core.BugException;
import freemarker.core._TemplateModelException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 {

    static class a extends aj4 {
        a(Object obj) {
            super(obj);
        }

        @Override // defpackage.aj4
        protected String a(Object obj) {
            return ((j) obj).a();
        }
    }

    private static void a(Class cls, Class cls2, Set set) {
        if (cls.isAssignableFrom(cls2)) {
            set.add(cls);
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            a(superclass, cls2, set);
        }
        for (Class<?> cls3 : cls.getInterfaces()) {
            a(cls3, cls2, set);
        }
    }

    public static Set b(Class cls, Class cls2) {
        HashSet hashSet = new HashSet();
        a(cls, cls2, hashSet);
        return hashSet;
    }

    public static String c(String str, Class<?> cls) {
        int i;
        if (str.startsWith("get")) {
            i = 3;
        } else {
            if (cls != Boolean.TYPE || !str.startsWith("is")) {
                return null;
            }
            i = 2;
        }
        int length = str.length();
        if (i == length) {
            return null;
        }
        char cCharAt = str.charAt(i);
        int i2 = i + 1;
        if (i2 < length && Character.isUpperCase(str.charAt(i2)) && Character.isUpperCase(cCharAt)) {
            return str.substring(i);
        }
        StringBuilder sb = new StringBuilder(length - i);
        sb.append(Character.toLowerCase(cCharAt));
        sb.append((CharSequence) str, i2, length);
        return sb.toString();
    }

    public static Class[] d(Member member) {
        if (member instanceof Method) {
            return ((Method) member).getParameterTypes();
        }
        if (member instanceof Constructor) {
            return ((Constructor) member).getParameterTypes();
        }
        throw new IllegalArgumentException("\"member\" must be Method or Constructor");
    }

    private static Object[] e(Object obj, boolean z) {
        Object[] objArr = new Object[3];
        objArr[0] = "Java ";
        objArr[1] = z ? "constructor " : "method ";
        objArr[2] = new fj4(obj);
        return objArr;
    }

    public static Object[] f(Member member) {
        return e(member, member instanceof Constructor);
    }

    public static int g(Class cls, Class cls2, boolean z, int i) {
        if (i >= 4) {
            return 0;
        }
        if (cls2.isAssignableFrom(cls)) {
            return cls2 == cls ? 1 : 4;
        }
        boolean zIsPrimitive = cls.isPrimitive();
        boolean zIsPrimitive2 = cls2.isPrimitive();
        if (!zIsPrimitive) {
            return (i < 3 && z && !zIsPrimitive2 && Number.class.isAssignableFrom(cls) && Number.class.isAssignableFrom(cls2) && i(cls, cls2)) ? 3 : 0;
        }
        if (zIsPrimitive2) {
            return (i < 3 && j(cls, cls2)) ? 3 : 0;
        }
        if (!z) {
            return 0;
        }
        Class clsN = ClassUtil.n(cls);
        if (clsN == cls2) {
            return 2;
        }
        if (cls2.isAssignableFrom(clsN)) {
            return 4;
        }
        return (i < 3 && Number.class.isAssignableFrom(clsN) && Number.class.isAssignableFrom(cls2) && i(clsN, cls2)) ? 3 : 0;
    }

    public static boolean h(Member member) {
        if (member instanceof Method) {
            return ((Method) member).isVarArgs();
        }
        if (member instanceof Constructor) {
            return ((Constructor) member).isVarArgs();
        }
        throw new BugException();
    }

    private static boolean i(Class cls, Class cls2) {
        if (cls2 == Short.class && cls == Byte.class) {
            return true;
        }
        if (cls2 == Integer.class && (cls == Short.class || cls == Byte.class)) {
            return true;
        }
        if (cls2 == Long.class && (cls == Integer.class || cls == Short.class || cls == Byte.class)) {
            return true;
        }
        if (cls2 == Float.class && (cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class)) {
            return true;
        }
        if (cls2 == Double.class) {
            return cls == Float.class || cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class;
        }
        return false;
    }

    private static boolean j(Class cls, Class cls2) {
        Class cls3 = Short.TYPE;
        if (cls2 == cls3 && cls == Byte.TYPE) {
            return true;
        }
        Class cls4 = Integer.TYPE;
        if (cls2 == cls4 && (cls == cls3 || cls == Byte.TYPE)) {
            return true;
        }
        Class cls5 = Long.TYPE;
        if (cls2 == cls5 && (cls == cls4 || cls == cls3 || cls == Byte.TYPE)) {
            return true;
        }
        Class cls6 = Float.TYPE;
        if (cls2 == cls6 && (cls == cls5 || cls == cls4 || cls == cls3 || cls == Byte.TYPE)) {
            return true;
        }
        if (cls2 == Double.TYPE) {
            return cls == cls6 || cls == cls5 || cls == cls4 || cls == cls3 || cls == Byte.TYPE;
        }
        return false;
    }

    public static TemplateModelException k(Object obj, j jVar, Throwable th) {
        return l(obj, new a(jVar), jVar.f(), jVar.e(), th);
    }

    private static TemplateModelException l(Object obj, Object obj2, boolean z, boolean z2, Throwable th) {
        Throwable targetException;
        while ((th instanceof InvocationTargetException) && (targetException = ((InvocationTargetException) th).getTargetException()) != null) {
            th = targetException;
        }
        Object[] objArr = new Object[4];
        objArr[0] = e(obj2, z2);
        objArr[1] = " threw an exception";
        objArr[2] = (z || z2) ? "" : new Object[]{" when invoked on ", obj.getClass(), " object ", new fj4(obj)};
        objArr[3] = "; see cause exception in the Java stack trace.";
        return new _TemplateModelException(th, objArr);
    }

    public static TemplateModelException m(Object obj, Member member, Throwable th) {
        return l(obj, member, (member.getModifiers() & 8) != 0, member instanceof Constructor, th);
    }

    public static String n(Member member) {
        if (!(member instanceof Method) && !(member instanceof Constructor)) {
            throw new IllegalArgumentException("\"member\" must be a Method or Constructor");
        }
        StringBuilder sb = new StringBuilder();
        if ((member.getModifiers() & 8) != 0) {
            sb.append("static ");
        }
        String strG = ClassUtil.g(member.getDeclaringClass());
        if (strG != null) {
            sb.append(strG);
            sb.append('.');
        }
        sb.append(member.getName());
        sb.append('(');
        Class[] clsArrD = d(member);
        for (int i = 0; i < clsArrD.length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            String strG2 = ClassUtil.g(clsArrD[i]);
            if (i == clsArrD.length - 1 && strG2.endsWith(StringUtil.EMPTY_LIST_STRING) && h(member)) {
                sb.append(strG2.substring(0, strG2.length() - 2));
                sb.append("...");
            } else {
                sb.append(strG2);
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
