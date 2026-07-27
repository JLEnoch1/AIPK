package freemarker.ext.beans;

import defpackage.bj4;
import defpackage.e5;
import defpackage.hj4;
import defpackage.jt3;
import defpackage.lu3;
import defpackage.mb2;
import defpackage.nb2;
import defpackage.nl2;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.pt3;
import defpackage.rg4;
import defpackage.rz1;
import defpackage.tg4;
import defpackage.ut3;
import defpackage.xn1;
import defpackage.y83;
import defpackage.yo0;
import freemarker.core.BugException;
import freemarker.core._TemplateModelException;
import freemarker.ext.beans.OverloadedNumberUtil;
import freemarker.template.TemplateModelException;
import freemarker.template.Version;
import freemarker.template.utility.ClassUtil;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class f implements y83, tg4 {
    private static volatile boolean x;
    private final Object e;
    private n f;
    private final t0 g;
    private final l h;
    private final mb2 i;
    private final i j;
    private final i k;
    private volatile boolean l;
    private freemarker.template.l m;
    private int n;
    private freemarker.template.h o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private final Version t;
    private final nb2 u;
    private static final rz1 v = rz1.j("freemarker.beans");

    @Deprecated
    static final Object w = nl2.f24598a;
    private static final nb2 y = new d();
    private static final nb2 z = new e();

    class a extends freemarker.ext.beans.g {
        a(Version version) {
            super(version);
        }
    }

    class b implements b0 {
        b() {
        }

        @Override // freemarker.ext.beans.b0
        public void a(g gVar, C0676f c0676f) {
            f.this.l(gVar.a(), gVar.b(), c0676f);
        }
    }

    class c implements nb2 {
        c() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return ((Boolean) obj).booleanValue() ? f.this.k : f.this.j;
        }
    }

    static class d implements nb2 {
        d() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new xn1((Iterator) obj, (f) hVar);
        }
    }

    static class e implements nb2 {
        e() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new yo0((Enumeration) obj, (f) hVar);
        }
    }

    /* JADX INFO: renamed from: freemarker.ext.beans.f$f, reason: collision with other inner class name */
    public static final class C0676f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PropertyDescriptor f21217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f21219c;
        private boolean d;

        public PropertyDescriptor a() {
            return this.f21217a;
        }

        public String b() {
            return this.f21219c;
        }

        public boolean c() {
            return this.d;
        }

        public boolean d() {
            return this.f21218b;
        }

        void e(Method method) {
            this.f21217a = null;
            this.f21218b = false;
            this.f21219c = method.getName();
            this.d = true;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f21220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Class<?> f21221b;

        public Class a() {
            return this.f21221b;
        }

        public Method b() {
            return this.f21220a;
        }

        void c(Class<?> cls) {
            this.f21221b = cls;
        }

        void d(Method method) {
            this.f21220a = method;
        }
    }

    @Deprecated
    public f() {
        this(freemarker.template.a.Q0);
    }

    static boolean A(Version version) {
        return version.intValue() >= freemarker.template.n.g;
    }

    protected static Version G(Version version) {
        freemarker.template.n.a(version);
        if (version.intValue() >= freemarker.template.n.f21330a) {
            return version.intValue() >= freemarker.template.n.j ? freemarker.template.a.N0 : version.intValue() == freemarker.template.n.i ? freemarker.template.a.M0 : A(version) ? freemarker.template.a.K0 : y(version) ? freemarker.template.a.H0 : freemarker.template.a.E0;
        }
        throw new IllegalArgumentException("Version must be at least 2.3.0.");
    }

    private void H() {
        t0 t0Var = this.g;
        if (t0Var != null) {
            this.f.G(t0Var);
        }
        l lVar = this.h;
        if (lVar != null) {
            this.f.G(lVar);
        }
        mb2 mb2Var = this.i;
        if (mb2Var != null) {
            this.f.F(mb2Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0172, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x018c, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01cd, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x01ea, code lost:
    
        return java.lang.Boolean.valueOf(((freemarker.template.j) r7).getAsBoolean());
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0208, code lost:
    
        return new freemarker.ext.beans.v((defpackage.ut3) r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0225, code lost:
    
        return new freemarker.ext.beans.n0((defpackage.ou3) r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0242, code lost:
    
        return new freemarker.ext.beans.o0((defpackage.jt3) r7, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object N(freemarker.template.l lVar, Class<?> cls, int i, Map<Object, Object> map) throws TemplateModelException {
        Number numberM;
        if (lVar == null || lVar == this.m) {
            return null;
        }
        boolean zX = x();
        if (zX && cls.isPrimitive()) {
            cls = ClassUtil.n(cls);
        }
        if (lVar instanceof e5) {
            Object adaptedObject = ((e5) lVar).getAdaptedObject(cls);
            if (cls == Object.class || cls.isInstance(adaptedObject) || (cls != Object.class && (adaptedObject instanceof Number) && ClassUtil.l(cls) && (adaptedObject = m((Number) adaptedObject, cls, zX)) != null)) {
                return adaptedObject;
            }
        }
        if (lVar instanceof rg4) {
            Object wrappedObject = ((rg4) lVar).getWrappedObject();
            if (cls == Object.class || cls.isInstance(wrappedObject) || (cls != Object.class && (wrappedObject instanceof Number) && ClassUtil.l(cls) && (wrappedObject = m((Number) wrappedObject, cls, zX)) != null)) {
                return wrappedObject;
            }
        }
        if (cls != Object.class) {
            if (String.class == cls) {
                return lVar instanceof nu3 ? ((nu3) lVar).getAsString() : nl2.f24598a;
            }
            if (ClassUtil.l(cls) && (lVar instanceof lu3) && (numberM = m(((lu3) lVar).getAsNumber(), cls, zX)) != null) {
                return numberM;
            }
            if (Boolean.TYPE == cls || Boolean.class == cls) {
                return lVar instanceof freemarker.template.j ? Boolean.valueOf(((freemarker.template.j) lVar).getAsBoolean()) : nl2.f24598a;
            }
            if (Map.class == cls && (lVar instanceof ut3)) {
                return new v((ut3) lVar, this);
            }
            if (List.class == cls && (lVar instanceof ou3)) {
                return new n0((ou3) lVar, this);
            }
            if (Set.class == cls && (lVar instanceof jt3)) {
                return new o0((jt3) lVar, this);
            }
            if (Collection.class == cls || Iterable.class == cls) {
                if (lVar instanceof jt3) {
                    return new p((jt3) lVar, this);
                }
                if (lVar instanceof ou3) {
                    return new n0((ou3) lVar, this);
                }
            }
            if (cls.isArray()) {
                return lVar instanceof ou3 ? P((ou3) lVar, cls, true, map) : nl2.f24598a;
            }
            if (Character.TYPE == cls || cls == Character.class) {
                if (lVar instanceof nu3) {
                    String asString = ((nu3) lVar).getAsString();
                    if (asString.length() == 1) {
                        return Character.valueOf(asString.charAt(0));
                    }
                }
                return nl2.f24598a;
            }
            if (Date.class.isAssignableFrom(cls) && (lVar instanceof pt3)) {
                Date dateK = ((pt3) lVar).k();
                if (cls.isInstance(dateK)) {
                    return dateK;
                }
            }
        }
        while (true) {
            if ((i == 0 || (i & 2048) != 0) && (lVar instanceof lu3)) {
                Number asNumber = ((lu3) lVar).getAsNumber();
                if (i != 0 || cls.isInstance(asNumber)) {
                    break;
                }
            }
            if ((i == 0 || (i & 4096) != 0) && (lVar instanceof pt3)) {
                Date dateK2 = ((pt3) lVar).k();
                if (i != 0 || cls.isInstance(dateK2)) {
                    break;
                }
            }
            if ((i == 0 || (532480 & i) != 0) && (lVar instanceof nu3) && (i != 0 || cls.isAssignableFrom(String.class))) {
                String asString2 = ((nu3) lVar).getAsString();
                if (i != 0 && (524288 & i) != 0) {
                    if (asString2.length() != 1) {
                        if ((i & 8192) != 0) {
                            break;
                        }
                    } else {
                        return (i & 8192) != 0 ? new k(asString2) : Character.valueOf(asString2.charAt(0));
                    }
                } else {
                    break;
                }
            }
            if ((i == 0 || (i & 16384) != 0) && (lVar instanceof freemarker.template.j) && (i != 0 || cls.isAssignableFrom(Boolean.class))) {
                break;
            }
            if ((i == 0 || (32768 & i) != 0) && (lVar instanceof ut3) && (i != 0 || cls.isAssignableFrom(v.class))) {
                break;
            }
            if ((i == 0 || (65536 & i) != 0) && (lVar instanceof ou3) && (i != 0 || cls.isAssignableFrom(n0.class))) {
                break;
            }
            if ((i == 0 || (131072 & i) != 0) && (lVar instanceof jt3) && (i != 0 || cls.isAssignableFrom(o0.class))) {
                break;
            }
            if ((262144 & i) != 0 && (lVar instanceof ou3)) {
                return new n0((ou3) lVar, this);
            }
            if (i == 0) {
                return cls.isInstance(lVar) ? lVar : nl2.f24598a;
            }
            i = 0;
        }
    }

    public static Object i(BigDecimal bigDecimal, Class<?> cls) {
        return (cls == Integer.TYPE || cls == Integer.class) ? Integer.valueOf(bigDecimal.intValue()) : (cls == Double.TYPE || cls == Double.class) ? Double.valueOf(bigDecimal.doubleValue()) : (cls == Long.TYPE || cls == Long.class) ? Long.valueOf(bigDecimal.longValue()) : (cls == Float.TYPE || cls == Float.class) ? Float.valueOf(bigDecimal.floatValue()) : (cls == Short.TYPE || cls == Short.class) ? Short.valueOf(bigDecimal.shortValue()) : (cls == Byte.TYPE || cls == Byte.class) ? Byte.valueOf(bigDecimal.byteValue()) : BigInteger.class.isAssignableFrom(cls) ? bigDecimal.toBigInteger() : bigDecimal;
    }

    public static void j(Class<?>[] clsArr, Object[] objArr) {
        int length = clsArr.length;
        int length2 = objArr.length;
        int iMin = Math.min(length, length2);
        for (int i = 0; i < iMin; i++) {
            Object obj = objArr[i];
            if (obj instanceof BigDecimal) {
                objArr[i] = i((BigDecimal) obj, clsArr[i]);
            }
        }
        if (length2 > length) {
            Class<?> cls = clsArr[length - 1];
            while (length < length2) {
                Object obj2 = objArr[length];
                if (obj2 instanceof BigDecimal) {
                    objArr[length] = i((BigDecimal) obj2, cls);
                }
                length++;
            }
        }
    }

    static Number m(Number number, Class<?> cls, boolean z2) {
        if (cls == number.getClass()) {
            return number;
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return number instanceof Integer ? (Integer) number : Integer.valueOf(number.intValue());
        }
        if (cls == Long.TYPE || cls == Long.class) {
            return number instanceof Long ? (Long) number : Long.valueOf(number.longValue());
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return number instanceof Double ? (Double) number : Double.valueOf(number.doubleValue());
        }
        if (cls == BigDecimal.class) {
            return number instanceof BigDecimal ? number : number instanceof BigInteger ? new BigDecimal((BigInteger) number) : number instanceof Long ? BigDecimal.valueOf(number.longValue()) : new BigDecimal(number.doubleValue());
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return number instanceof Float ? (Float) number : Float.valueOf(number.floatValue());
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return number instanceof Byte ? (Byte) number : Byte.valueOf(number.byteValue());
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return number instanceof Short ? (Short) number : Short.valueOf(number.shortValue());
        }
        if (cls == BigInteger.class) {
            return number instanceof BigInteger ? number : z2 ? number instanceof OverloadedNumberUtil.IntegerBigDecimal ? ((OverloadedNumberUtil.IntegerBigDecimal) number).bigIntegerValue() : number instanceof BigDecimal ? ((BigDecimal) number).toBigInteger() : BigInteger.valueOf(number.longValue()) : new BigInteger(number.toString());
        }
        if (number instanceof OverloadedNumberUtil.NumberWithFallbackType) {
            number = ((OverloadedNumberUtil.NumberWithFallbackType) number).getSourceNumber();
        }
        if (cls.isInstance(number)) {
            return number;
        }
        return null;
    }

    @Deprecated
    public static final f p() {
        return h.f21228a;
    }

    static boolean y(Version version) {
        return version.intValue() >= freemarker.template.n.d;
    }

    boolean B() {
        return this.p;
    }

    public boolean C() {
        return this.r;
    }

    public boolean D() {
        return this.l;
    }

    Object E(List<?> list, Class<?> cls, Map<Object, Object> map) throws TemplateModelException {
        if (list instanceof n0) {
            return P(((n0) list).c(), cls, false, map);
        }
        if (map != null) {
            Object obj = map.get(list);
            if (obj != null) {
                return obj;
            }
        } else {
            map = new IdentityHashMap<>();
        }
        Class<?> componentType = cls.getComponentType();
        Object objNewInstance = Array.newInstance(componentType, list.size());
        map.put(list, objNewInstance);
        try {
            Iterator<?> it = list.iterator();
            boolean z2 = false;
            boolean zL = false;
            boolean zIsAssignableFrom = false;
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null && !componentType.isInstance(next)) {
                    if (!z2) {
                        zL = ClassUtil.l(componentType);
                        zIsAssignableFrom = List.class.isAssignableFrom(componentType);
                        z2 = true;
                    }
                    if (zL && (next instanceof Number)) {
                        next = m((Number) next, componentType, true);
                    } else if (componentType == String.class && (next instanceof Character)) {
                        next = String.valueOf(((Character) next).charValue());
                    } else if ((componentType == Character.class || componentType == Character.TYPE) && (next instanceof String)) {
                        String str = (String) next;
                        if (str.length() == 1) {
                            next = Character.valueOf(str.charAt(0));
                        }
                    } else if (componentType.isArray()) {
                        if (next instanceof List) {
                            next = E((List) next, componentType, map);
                        } else if (next instanceof ou3) {
                            next = P((ou3) next, componentType, false, map);
                        }
                    } else if (zIsAssignableFrom && next.getClass().isArray()) {
                        next = g(next);
                    }
                }
                try {
                    Array.set(objNewInstance, i, next);
                    i++;
                } catch (IllegalArgumentException e2) {
                    throw new TemplateModelException("Failed to convert " + ClassUtil.i(list) + " object to " + ClassUtil.i(objNewInstance) + ": Problematic List item at index " + i + " with value type: " + ClassUtil.i(next), (Exception) e2);
                }
            }
            return objNewInstance;
        } finally {
            map.remove(list);
        }
    }

    public Object F(Class<?> cls, List list) throws TemplateModelException {
        try {
            Object obj = this.f.k(cls).get(n.s);
            if (obj == null) {
                throw new TemplateModelException("Class " + cls.getName() + " has no public constructors.");
            }
            if (obj instanceof q0) {
                q0 q0Var = (q0) obj;
                Constructor constructor = (Constructor) q0Var.e();
                try {
                    return constructor.newInstance(q0Var.g(list, this));
                } catch (Exception e2) {
                    if (e2 instanceof TemplateModelException) {
                        throw ((TemplateModelException) e2);
                    }
                    throw z0.m(null, constructor, e2);
                }
            }
            if (!(obj instanceof g0)) {
                throw new BugException();
            }
            a0 a0VarG = ((g0) obj).g(list, this);
            try {
                return a0VarG.b(this);
            } catch (Exception e3) {
                if (e3 instanceof TemplateModelException) {
                    throw ((TemplateModelException) e3);
                }
                throw z0.k(null, a0VarG.a(), e3);
            }
        } catch (TemplateModelException e4) {
            throw e4;
        } catch (Exception e5) {
            throw new TemplateModelException("Error while creating new instance of class " + cls.getName() + "; see cause exception", e5);
        }
    }

    public void I(boolean z2) {
        h();
        this.r = z2;
    }

    public void J(boolean z2) {
        h();
        this.i.g(z2);
    }

    protected String K() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("simpleMapWrapper=");
        sb.append(this.q);
        sb.append(", exposureLevel=");
        sb.append(this.f.p());
        sb.append(", exposeFields=");
        sb.append(this.f.o());
        sb.append(", preferIndexedReadMethod=");
        sb.append(this.s);
        sb.append(", treatDefaultMethodsAsBeanMembers=");
        sb.append(this.f.v());
        sb.append(", sharedClassIntrospCache=");
        if (this.f.x()) {
            str = "@" + System.identityHashCode(this.f);
        } else {
            str = "none";
        }
        sb.append(str);
        return sb.toString();
    }

    public Object L(freemarker.template.l lVar, Class<?> cls) throws TemplateModelException {
        return M(lVar, cls, 0);
    }

    Object M(freemarker.template.l lVar, Class<?> cls, int i) throws TemplateModelException {
        Object objN = N(lVar, cls, i, null);
        return ((i & 1) == 0 || !(objN instanceof Number)) ? objN : OverloadedNumberUtil.a((Number) objN, i);
    }

    public Object O(freemarker.template.l lVar, Class<?> cls) throws TemplateModelException {
        Object objL = L(lVar, cls);
        if (objL != nl2.f24598a) {
            return objL;
        }
        throw new TemplateModelException("Can not unwrap model of type " + lVar.getClass().getName() + " to type " + cls.getName());
    }

    Object P(ou3 ou3Var, Class<?> cls, boolean z2, Map<Object, Object> map) throws TemplateModelException {
        if (map != null) {
            Object obj = map.get(ou3Var);
            if (obj != null) {
                return obj;
            }
        } else {
            map = new IdentityHashMap<>();
        }
        Class<?> componentType = cls.getComponentType();
        int size = ou3Var.size();
        Object objNewInstance = Array.newInstance(componentType, size);
        map.put(ou3Var, objNewInstance);
        for (int i = 0; i < size; i++) {
            try {
                freemarker.template.l lVar = ou3Var.get(i);
                Object objN = N(lVar, componentType, 0, map);
                Object obj2 = nl2.f24598a;
                if (objN == obj2) {
                    if (z2) {
                        return obj2;
                    }
                    throw new _TemplateModelException("Failed to convert ", new bj4(ou3Var), " object to ", new hj4(objNewInstance.getClass()), ": Problematic sequence item at index ", Integer.valueOf(i), " with value type: ", new bj4(lVar));
                }
                Array.set(objNewInstance, i, objN);
            } finally {
                map.remove(ou3Var);
            }
        }
        return objNewInstance;
    }

    @Override // defpackage.ol2
    public ut3 a(Object obj) throws TemplateModelException {
        return new freemarker.ext.beans.a(obj, this);
    }

    @Override // freemarker.template.h
    public freemarker.template.l b(Object obj) throws TemplateModelException {
        return obj == null ? this.m : this.i.c(obj);
    }

    @Override // defpackage.nl2
    public Object c(freemarker.template.l lVar) throws TemplateModelException {
        return O(lVar, Object.class);
    }

    @Override // defpackage.tg4
    public void d() {
        this.l = true;
    }

    List<?> g(Object obj) throws TemplateModelException {
        if (!(obj instanceof Object[])) {
            return Array.getLength(obj) == 0 ? Collections.EMPTY_LIST : new k0(obj);
        }
        Object[] objArr = (Object[]) obj;
        return objArr.length == 0 ? Collections.EMPTY_LIST : new d0(objArr);
    }

    protected void h() {
        if (this.l) {
            throw new IllegalStateException("Can't modify the " + getClass().getName() + " object, as it was write protected.");
        }
    }

    protected void k(boolean z2) {
        if (z2) {
            d();
        }
        H();
    }

    @Deprecated
    protected void l(Class<?> cls, Method method, C0676f c0676f) {
    }

    n n() {
        return this.f;
    }

    public int o() {
        return this.n;
    }

    public int q() {
        return this.f.p();
    }

    public Version r() {
        return this.t;
    }

    protected nb2 s(Class<?> cls) {
        return Map.class.isAssignableFrom(cls) ? this.q ? p0.f21259b : x.h : Collection.class.isAssignableFrom(cls) ? q.h : Number.class.isAssignableFrom(cls) ? e0.g : Date.class.isAssignableFrom(cls) ? r.h : Boolean.class == cls ? this.u : ResourceBundle.class.isAssignableFrom(cls) ? m0.h : Iterator.class.isAssignableFrom(cls) ? y : Enumeration.class.isAssignableFrom(cls) ? z : cls.isArray() ? freemarker.ext.beans.c.h : u0.g;
    }

    public freemarker.template.h t() {
        return this.o;
    }

    public String toString() {
        String str;
        String strK = K();
        StringBuilder sb = new StringBuilder();
        sb.append(ClassUtil.i(this));
        sb.append("@");
        sb.append(System.identityHashCode(this));
        sb.append("(");
        sb.append(this.t);
        sb.append(", ");
        if (strK.length() != 0) {
            str = strK + ", ...";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.s;
    }

    Object v() {
        return this.e;
    }

    freemarker.template.l w(Object obj, Method method, Object[] objArr) throws IllegalAccessException, TemplateModelException, InvocationTargetException {
        return method.getReturnType() == Void.TYPE ? freemarker.template.l.m0 : t().b(method.invoke(obj, objArr));
    }

    boolean x() {
        return y(r());
    }

    boolean z() {
        return A(r());
    }

    public f(Version version) {
        this(new a(version), false);
    }

    protected f(freemarker.ext.beans.g gVar, boolean z2) {
        this(gVar, z2, true);
    }

    protected f(freemarker.ext.beans.g gVar, boolean z2, boolean z3) {
        boolean z4;
        this.m = null;
        this.o = this;
        this.p = true;
        this.u = new c();
        if (gVar.e() == null) {
            Class<?> superclass = getClass();
            boolean z5 = false;
            while (!z5 && superclass != freemarker.template.b.class && superclass != f.class && superclass != freemarker.template.i.class) {
                try {
                    try {
                        superclass.getDeclaredMethod("finetuneMethodAppearance", Class.class, Method.class, C0676f.class);
                        z5 = true;
                    } catch (NoSuchMethodException unused) {
                        superclass = superclass.getSuperclass();
                    }
                } catch (Throwable th) {
                    v.n("Failed to check if finetuneMethodAppearance is overidden in " + superclass.getName() + "; acting like if it was, but this way it won't utilize the shared class introspection cache.", th);
                    z4 = true;
                    z5 = true;
                }
            }
            z4 = false;
            if (z5) {
                if (!z4 && !x) {
                    v.y("Overriding " + f.class.getName() + ".finetuneMethodAppearance is deprecated and will be banned sometimes in the future. Use setMethodAppearanceFineTuner instead.");
                    x = true;
                }
                gVar = (freemarker.ext.beans.g) gVar.a(false);
                gVar.l(new b());
            }
        }
        this.t = gVar.d();
        this.q = gVar.i();
        this.s = gVar.g();
        this.n = gVar.c();
        this.o = gVar.f() != null ? gVar.f() : this;
        this.r = gVar.k();
        if (!z2) {
            Object obj = new Object();
            this.e = obj;
            this.f = new n(x0.d(gVar), obj);
        } else {
            n nVarA = x0.d(gVar).a();
            this.f = nVarA;
            this.e = nVarA.u();
        }
        this.j = new i(Boolean.FALSE, this);
        this.k = new i(Boolean.TRUE, this);
        this.g = new t0(this);
        this.h = new y0(this);
        this.i = new freemarker.ext.beans.e(this);
        J(gVar.h());
        k(z2);
    }
}
