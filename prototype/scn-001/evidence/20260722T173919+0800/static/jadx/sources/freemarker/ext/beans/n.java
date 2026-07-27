package freemarker.ext.beans;

import anetwork.channel.util.RequestConstant;
import defpackage.mb2;
import defpackage.pj4;
import defpackage.rd3;
import defpackage.rz1;
import freemarker.core.BugException;
import freemarker.ext.beans.f;
import freemarker.template.utility.NullArgumentException;
import java.beans.BeanInfo;
import java.beans.IndexedPropertyDescriptor;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.MethodDescriptor;
import java.beans.PropertyDescriptor;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
class n {
    private static final rz1 o = rz1.j("freemarker.beans");
    static final boolean p = RequestConstant.TRUE.equals(rd3.c("freemarker.development", RequestConstant.FALSE));
    private static final m q;
    private static final Object r;
    static final Object s;
    static final Object t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f21242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f21243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b0 f21244c;
    final boolean d;
    final boolean e;
    private final boolean f;
    private final boolean g;
    private final Object h;
    private final Map<Class<?>, Map<Object, Object>> i;
    private final Set<String> j;
    private final Set<Class<?>> k;
    private final List<WeakReference<Object>> l;
    private final ReferenceQueue<Object> m;
    private int n;

    static {
        boolean z;
        try {
            Class.forName("org.zeroturnaround.javarebel.ClassEventListener");
            z = true;
        } catch (Throwable th) {
            try {
                if (!(th instanceof ClassNotFoundException)) {
                    o.g("Error initializing JRebel integration. JRebel integration disabled.", th);
                }
            } catch (Throwable unused) {
            }
            z = false;
        }
        m mVar = null;
        if (z) {
            try {
                mVar = (m) w.class.newInstance();
            } catch (Throwable th2) {
                try {
                    o.g("Error initializing JRebel integration. JRebel integration disabled.", th2);
                } catch (Throwable unused2) {
                }
            }
        }
        q = mVar;
        r = new Object();
        s = new Object();
        t = new Object();
    }

    n(o oVar, Object obj) {
        this(oVar, obj, false, false);
    }

    private void A(LinkedHashMap<String, Object> linkedHashMap, PropertyDescriptor propertyDescriptor) {
        String name = propertyDescriptor.getName();
        Object objPut = linkedHashMap.put(name, propertyDescriptor);
        if (objPut != null) {
            E(linkedHashMap, name, objPut, new b(propertyDescriptor));
        }
    }

    private void B(LinkedHashMap<String, Object> linkedHashMap, String str, Method method) {
        Object objPut = linkedHashMap.put(str, method);
        if (objPut != null) {
            E(linkedHashMap, str, objPut, new b(method, null));
        }
    }

    private void C(LinkedHashMap<String, Object> linkedHashMap, String str, b bVar) {
        Object objPut = linkedHashMap.put(str, bVar);
        if (objPut != null) {
            E(linkedHashMap, str, objPut, bVar);
        }
    }

    private void D(String str) {
        rz1 rz1Var = o;
        if (rz1Var.r()) {
            rz1Var.m("Detected multiple classes with the same name, \"" + str + "\". Assuming it was a class-reloading. Clearing class introspection caches to release old data.");
        }
        j();
    }

    private void E(LinkedHashMap<String, Object> linkedHashMap, String str, Object obj, b bVar) {
        b bVarD = b.d(b.c(obj), bVar);
        if (bVarD.equals(bVar)) {
            return;
        }
        linkedHashMap.put(str, bVarD);
    }

    private void H(Object obj) {
        synchronized (this.h) {
            this.l.add(new WeakReference<>(obj, this.m));
            I();
        }
    }

    private void I() {
        while (true) {
            Reference<? extends Object> referencePoll = this.m.poll();
            if (referencePoll == null) {
                return;
            }
            synchronized (this.h) {
                Iterator<WeakReference<Object>> it = this.l.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next() == referencePoll) {
                        it.remove();
                        break;
                    }
                }
            }
        }
    }

    private void J(List<MethodDescriptor> list) {
    }

    private void a(Map<Object, Object> map, Class<?> cls, Map<a, List<Method>> map2) throws IntrospectionException {
        BeanInfo beanInfo = Introspector.getBeanInfo(cls);
        List<PropertyDescriptor> listT = t(beanInfo, cls);
        for (int size = listT.size() - 1; size >= 0; size--) {
            e(map, listT.get(size), cls, map2);
        }
        if (this.f21242a < 2) {
            f.C0676f c0676f = new f.C0676f();
            List<MethodDescriptor> listS = s(beanInfo, cls);
            J(listS);
            f.g gVar = null;
            IdentityHashMap identityHashMap = null;
            for (int size2 = listS.size() - 1; size2 >= 0; size2--) {
                Method methodR = r(listS.get(size2).getMethod(), map2);
                if (methodR != null && w(methodR)) {
                    c0676f.e(methodR);
                    if (this.f21244c != null) {
                        if (gVar == null) {
                            gVar = new f.g();
                        }
                        gVar.c(cls);
                        gVar.d(methodR);
                        this.f21244c.a(gVar, c0676f);
                    }
                    PropertyDescriptor propertyDescriptorA = c0676f.a();
                    if (propertyDescriptorA != null && (c0676f.d() || !(map.get(propertyDescriptorA.getName()) instanceof u))) {
                        e(map, propertyDescriptorA, cls, map2);
                    }
                    Object objB = c0676f.b();
                    if (objB != null) {
                        Object obj = map.get(objB);
                        if (obj instanceof Method) {
                            g0 g0Var = new g0(this.e);
                            g0Var.f((Method) obj);
                            g0Var.f(methodR);
                            map.put(objB, g0Var);
                            if (identityHashMap == null || !identityHashMap.containsKey(obj)) {
                                m(map).remove(obj);
                            }
                        } else if (obj instanceof g0) {
                            ((g0) obj).f(methodR);
                        } else if (c0676f.c() || !(obj instanceof u)) {
                            map.put(objB, methodR);
                            if (m(map).put(methodR, methodR.getParameterTypes()) != null) {
                                if (identityHashMap == null) {
                                    identityHashMap = new IdentityHashMap();
                                }
                                identityHashMap.put(methodR, null);
                            }
                        }
                    }
                }
            }
        }
    }

    private void b(Map<Object, Object> map, Class<?> cls) {
        try {
            Constructor<?>[] constructors = cls.getConstructors();
            if (constructors.length == 1) {
                Constructor<?> constructor = constructors[0];
                map.put(s, new q0(constructor, constructor.getParameterTypes()));
            } else if (constructors.length > 1) {
                g0 g0Var = new g0(this.e);
                for (Constructor<?> constructor2 : constructors) {
                    g0Var.d(constructor2);
                }
                map.put(s, g0Var);
            }
        } catch (SecurityException e) {
            o.z("Can't discover constructors for class " + cls.getName(), e);
        }
    }

    private void c(Map<Object, Object> map, Class<?> cls) throws SecurityException {
        for (Field field : cls.getFields()) {
            if ((field.getModifiers() & 8) == 0) {
                map.put(field.getName(), field);
            }
        }
    }

    private void d(Map<Object, Object> map, Map<a, List<Method>> map2) {
        Method methodQ = q(a.f21245c, map2);
        if (methodQ == null) {
            methodQ = q(a.d, map2);
        }
        if (methodQ != null) {
            map.put(t, methodQ);
        }
    }

    private void e(Map<Object, Object> map, PropertyDescriptor propertyDescriptor, Class<?> cls, Map<a, List<Method>> map2) {
        Method methodR = r(propertyDescriptor.getReadMethod(), map2);
        if (methodR != null && !w(methodR)) {
            methodR = null;
        }
        if (propertyDescriptor instanceof IndexedPropertyDescriptor) {
            Method methodR2 = r(((IndexedPropertyDescriptor) propertyDescriptor).getIndexedReadMethod(), map2);
            method = (methodR2 == null || w(methodR2)) ? methodR2 : null;
            if (method != null) {
                m(map).put(method, method.getParameterTypes());
            }
        }
        if (methodR == null && method == null) {
            return;
        }
        map.put(propertyDescriptor.getName(), new u(methodR, method));
    }

    private boolean f(List<Method> list, Method method) {
        if (list == null) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        Iterator<Method> it = list.iterator();
        while (it.hasNext()) {
            if (Arrays.equals(it.next().getParameterTypes(), parameterTypes)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    private Map<Object, Object> g(Class<?> cls) {
        HashMap map = new HashMap();
        if (this.f21243b) {
            c(map, cls);
        }
        Map<a, List<Method>> mapH = h(cls);
        d(map, mapH);
        if (this.f21242a != 3) {
            try {
                a(map, cls, mapH);
            } catch (IntrospectionException e) {
                o.z("Couldn't properly perform introspection for class " + cls, e);
                map.clear();
            }
        }
        b(map, cls);
        if (map.size() > 1) {
            return map;
        }
        if (map.size() == 0) {
            return Collections.emptyMap();
        }
        Map.Entry<Object, Object> next = map.entrySet().iterator().next();
        return Collections.singletonMap(next.getKey(), next.getValue());
    }

    private static Map<a, List<Method>> h(Class<?> cls) {
        HashMap map = new HashMap();
        i(cls, map);
        return map;
    }

    private static void i(Class<?> cls, Map<a, List<Method>> map) {
        if (Modifier.isPublic(cls.getModifiers())) {
            try {
                for (Method method : cls.getMethods()) {
                    a aVar = new a(method);
                    List<Method> linkedList = map.get(aVar);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                        map.put(aVar, linkedList);
                    }
                    linkedList.add(method);
                }
                return;
            } catch (SecurityException e) {
                o.z("Could not discover accessible methods of class " + cls.getName() + ", attemping superclasses/interfaces.", e);
            }
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            i(cls2, map);
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            i(superclass, map);
        }
    }

    private void j() {
        synchronized (this.h) {
            this.i.clear();
            this.j.clear();
            this.n++;
            Iterator<WeakReference<Object>> it = this.l.iterator();
            while (it.hasNext()) {
                Object obj = it.next().get();
                if (obj != null) {
                    if (obj instanceof l) {
                        ((l) obj).b();
                    } else {
                        if (!(obj instanceof mb2)) {
                            throw new BugException();
                        }
                        ((mb2) obj).a();
                    }
                }
            }
            I();
        }
    }

    static Class<?>[] l(Map<Object, Object> map, Method method) {
        return (Class[]) ((Map) map.get(r)).get(method);
    }

    private static Map<Method, Class<?>[]> m(Map<Object, Object> map) {
        Object obj = r;
        Map<Method, Class<?>[]> map2 = (Map) map.get(obj);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap();
        map.put(obj, map3);
        return map3;
    }

    private static Method q(a aVar, Map<a, List<Method>> map) {
        List<Method> list = map.get(aVar);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private static Method r(Method method, Map<a, List<Method>> map) {
        List<Method> list;
        if (method == null || (list = map.get(new a(method))) == null) {
            return null;
        }
        for (Method method2 : list) {
            if (method2.getReturnType() == method.getReturnType()) {
                return method2;
            }
        }
        return null;
    }

    private List<MethodDescriptor> s(BeanInfo beanInfo, Class<?> cls) {
        MethodDescriptor[] methodDescriptors = beanInfo.getMethodDescriptors();
        List<MethodDescriptor> listEmptyList = (methodDescriptors == null || methodDescriptors.length == 0) ? Collections.emptyList() : Arrays.asList(methodDescriptors);
        if (!this.d || pj4.d == null) {
            return listEmptyList;
        }
        HashMap map = null;
        for (Method method : cls.getMethods()) {
            if (pj4.d.a(method) && !method.isBridge()) {
                if (map == null) {
                    map = new HashMap();
                }
                List arrayList = (List) map.get(method.getName());
                if (arrayList == null) {
                    arrayList = new ArrayList(0);
                    map.put(method.getName(), arrayList);
                }
                arrayList.add(method);
            }
        }
        if (map == null) {
            return listEmptyList;
        }
        ArrayList arrayList2 = new ArrayList(listEmptyList.size() + 16);
        for (MethodDescriptor methodDescriptor : listEmptyList) {
            Method method2 = methodDescriptor.getMethod();
            if (!f((List) map.get(method2.getName()), method2)) {
                arrayList2.add(methodDescriptor);
            }
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                arrayList2.add(new MethodDescriptor((Method) it2.next()));
            }
        }
        return arrayList2;
    }

    private List<PropertyDescriptor> t(BeanInfo beanInfo, Class<?> cls) {
        Method method;
        Method method2;
        PropertyDescriptor indexedPropertyDescriptor;
        String strC;
        PropertyDescriptor[] propertyDescriptors = beanInfo.getPropertyDescriptors();
        List<PropertyDescriptor> listAsList = propertyDescriptors != null ? Arrays.asList(propertyDescriptors) : Collections.emptyList();
        if (this.d && pj4.d != null) {
            LinkedHashMap<String, Object> linkedHashMap = null;
            for (Method method3 : cls.getMethods()) {
                if (pj4.d.a(method3) && method3.getReturnType() != Void.TYPE && !method3.isBridge()) {
                    Class<?>[] parameterTypes = method3.getParameterTypes();
                    if ((parameterTypes.length == 0 || (parameterTypes.length == 1 && parameterTypes[0] == Integer.TYPE)) && (strC = z0.c(method3.getName(), method3.getReturnType())) != null) {
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        }
                        if (parameterTypes.length == 0) {
                            B(linkedHashMap, strC, method3);
                        } else {
                            C(linkedHashMap, strC, new b(null, method3));
                        }
                    }
                }
            }
            if (linkedHashMap == null) {
                return listAsList;
            }
            Iterator<PropertyDescriptor> it = listAsList.iterator();
            while (it.hasNext()) {
                A(linkedHashMap, it.next());
            }
            listAsList = new ArrayList<>(linkedHashMap.size());
            for (Map.Entry<String, Object> entry : linkedHashMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof PropertyDescriptor) {
                    listAsList.add((PropertyDescriptor) value);
                } else {
                    if (value instanceof Method) {
                        method2 = (Method) value;
                        method = null;
                    } else {
                        if (!(value instanceof b)) {
                            throw new BugException();
                        }
                        b bVar = (b) value;
                        Method method4 = bVar.f21248a;
                        Method method5 = bVar.f21249b;
                        if (method4 != null && method5 != null && method5.getReturnType() != method4.getReturnType().getComponentType()) {
                            method5 = null;
                        }
                        method = method5;
                        method2 = method4;
                    }
                    if (method != null) {
                        try {
                            indexedPropertyDescriptor = new IndexedPropertyDescriptor(key, method2, (Method) null, method, (Method) null);
                        } catch (IntrospectionException e) {
                            rz1 rz1Var = o;
                            if (rz1Var.s()) {
                                rz1Var.z("Failed creating property descriptor for " + cls.getName() + " property " + key, e);
                            }
                        }
                    } else {
                        indexedPropertyDescriptor = new PropertyDescriptor(key, method2, (Method) null);
                    }
                    listAsList.add(indexedPropertyDescriptor);
                }
            }
        }
        return listAsList;
    }

    void F(mb2 mb2Var) {
        H(mb2Var);
    }

    void G(l lVar) {
        H(lVar);
    }

    Map<Object, Object> k(Class<?> cls) {
        Map<Object, Object> map = this.i.get(cls);
        if (map != null) {
            return map;
        }
        synchronized (this.h) {
            Map<Object, Object> map2 = this.i.get(cls);
            if (map2 != null) {
                return map2;
            }
            String name = cls.getName();
            if (this.j.contains(name)) {
                D(name);
            }
            while (map2 == null && this.k.contains(cls)) {
                try {
                    this.h.wait();
                    map2 = this.i.get(cls);
                } catch (InterruptedException e) {
                    throw new RuntimeException("Class inrospection data lookup aborded: " + e);
                }
            }
            if (map2 != null) {
                return map2;
            }
            this.k.add(cls);
            try {
                Map<Object, Object> mapG = g(cls);
                synchronized (this.h) {
                    this.i.put(cls, mapG);
                    this.j.add(name);
                }
                synchronized (this.h) {
                    this.k.remove(cls);
                    this.h.notifyAll();
                }
                return mapG;
            } catch (Throwable th) {
                synchronized (this.h) {
                    this.k.remove(cls);
                    this.h.notifyAll();
                    throw th;
                }
            }
        }
    }

    int n() {
        int i;
        synchronized (this.h) {
            i = this.n;
        }
        return i;
    }

    boolean o() {
        return this.f21243b;
    }

    int p() {
        return this.f21242a;
    }

    Object u() {
        return this.h;
    }

    boolean v() {
        return this.d;
    }

    boolean w(Method method) {
        return this.f21242a < 1 || !w0.c(method);
    }

    boolean x() {
        return this.g;
    }

    int y(Class<?> cls) {
        Map<Object, Object> mapK = k(cls);
        int size = mapK.size();
        if (mapK.containsKey(s)) {
            size--;
        }
        if (mapK.containsKey(t)) {
            size--;
        }
        return mapK.containsKey(r) ? size - 1 : size;
    }

    Set<Object> z(Class<?> cls) {
        HashSet hashSet = new HashSet(k(cls).keySet());
        hashSet.remove(s);
        hashSet.remove(t);
        hashSet.remove(r);
        return hashSet;
    }

    n(o oVar, Object obj, boolean z, boolean z2) {
        this.i = new ConcurrentHashMap(0, 0.75f, 16);
        this.j = new HashSet(0);
        this.k = new HashSet(0);
        this.l = new LinkedList();
        this.m = new ReferenceQueue<>();
        NullArgumentException.check("sharedLock", obj);
        this.f21242a = oVar.c();
        this.f21243b = oVar.b();
        this.f21244c = oVar.d();
        oVar.e();
        this.d = oVar.f();
        this.e = oVar.g();
        this.h = obj;
        this.f = z;
        this.g = z2;
        m mVar = q;
        if (mVar != null) {
            mVar.a(this);
        }
    }

    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final a f21245c = new a("get", new Class[]{String.class});
        private static final a d = new a("get", new Class[]{Object.class});

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?>[] f21247b;

        private a(String str, Class<?>[] clsArr) {
            this.f21246a = str;
            this.f21247b = clsArr;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f21246a.equals(this.f21246a) && Arrays.equals(this.f21247b, aVar.f21247b);
        }

        public int hashCode() {
            return this.f21246a.hashCode() ^ this.f21247b.length;
        }

        a(Method method) {
            this(method.getName(), method.getParameterTypes());
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f21248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f21249b;

        b(Method method, Method method2) {
            this.f21248a = method;
            this.f21249b = method2;
        }

        static b c(Object obj) {
            if (obj instanceof b) {
                return (b) obj;
            }
            if (obj instanceof PropertyDescriptor) {
                return new b((PropertyDescriptor) obj);
            }
            if (obj instanceof Method) {
                return new b((Method) obj, null);
            }
            throw new BugException("Unexpected obj type: " + obj.getClass().getName());
        }

        static b d(b bVar, b bVar2) {
            Method method = bVar2.f21248a;
            if (method == null) {
                method = bVar.f21248a;
            }
            Method method2 = bVar2.f21249b;
            if (method2 == null) {
                method2 = bVar.f21249b;
            }
            return new b(method, method2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f21248a == this.f21248a && bVar.f21249b == this.f21249b;
        }

        public int hashCode() {
            Method method = this.f21249b;
            int iHashCode = ((method == null ? 0 : method.hashCode()) + 31) * 31;
            Method method2 = this.f21248a;
            return iHashCode + (method2 != null ? method2.hashCode() : 0);
        }

        b(PropertyDescriptor propertyDescriptor) {
            this(propertyDescriptor.getReadMethod(), propertyDescriptor instanceof IndexedPropertyDescriptor ? ((IndexedPropertyDescriptor) propertyDescriptor).getIndexedReadMethod() : null);
        }
    }
}
