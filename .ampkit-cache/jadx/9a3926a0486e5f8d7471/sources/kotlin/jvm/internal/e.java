package kotlin.jvm.internal;

import io.jsonwebtoken.JwtParser;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.d0;
import kotlin.collections.e0;
import kotlin.text.x;
import p4.w;

/* JADX INFO: loaded from: classes.dex */
public final class e implements s4.c, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f11519b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f11520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap f11521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f11522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f11523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map f11524g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f11525a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a(Class cls) {
            String str;
            l.d(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (!cls.isArray()) {
                String str3 = (String) e.f11523f.get(cls.getName());
                return str3 == null ? cls.getCanonicalName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) e.f11523f.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            return str2 == null ? "kotlin.Array" : str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
        
            if (r2 == null) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String b(Class cls) {
            String strS0;
            String str;
            l.d(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass()) {
                return null;
            }
            if (cls.isLocalClass()) {
                String simpleName = cls.getSimpleName();
                Method enclosingMethod = cls.getEnclosingMethod();
                if (enclosingMethod != null) {
                    l.c(simpleName, "name");
                    strS0 = x.s0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                }
                Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                l.c(simpleName, "name");
                if (enclosingConstructor == null) {
                    return x.r0(simpleName, '$', null, 2, null);
                }
                return x.s0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
            }
            if (!cls.isArray()) {
                String str3 = (String) e.f11524g.get(cls.getName());
                return str3 == null ? cls.getSimpleName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            strS0 = "Array";
            if (componentType.isPrimitive() && (str = (String) e.f11524g.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            if (str2 != null) {
                return str2;
            }
            return strS0;
        }

        public final boolean c(Object obj, Class cls) {
            l.d(cls, "jClass");
            Integer num = (Integer) e.f11520c.get(cls);
            if (num != null) {
                return v.e(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = o4.a.a(o4.a.b(cls));
            }
            return cls.isInstance(obj);
        }
    }

    static {
        int i6 = 0;
        List listI = kotlin.collections.n.i(p4.a.class, p4.l.class, p4.p.class, p4.q.class, p4.r.class, p4.s.class, p4.t.class, p4.u.class, p4.v.class, w.class, p4.b.class, p4.c.class, p4.d.class, p4.e.class, p4.f.class, p4.g.class, p4.h.class, p4.i.class, p4.j.class, p4.k.class, p4.m.class, p4.n.class, p4.o.class);
        ArrayList arrayList = new ArrayList(kotlin.collections.o.p(listI, 10));
        for (Object obj : listI) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                kotlin.collections.n.o();
            }
            arrayList.add(h4.n.a((Class) obj, Integer.valueOf(i6)));
            i6 = i7;
        }
        f11520c = e0.i(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f11521d = map;
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f11522e = map2;
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        l.c(collectionValues, "primitiveFqNames.values");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            l.c(str, "kotlinName");
            sb.append(x.u0(str, JwtParser.SEPARATOR_CHAR, null, 2, null));
            sb.append("CompanionObject");
            h4.j jVarA = h4.n.a(sb.toString(), str + ".Companion");
            map3.put(jVarA.getFirst(), jVarA.getSecond());
        }
        for (Map.Entry entry : f11520c.entrySet()) {
            map3.put(((Class) entry.getKey()).getName(), "kotlin.Function" + ((Number) entry.getValue()).intValue());
        }
        f11523f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(d0.a(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), x.u0((String) entry2.getValue(), JwtParser.SEPARATOR_CHAR, null, 2, null));
        }
        f11524g = linkedHashMap;
    }

    public e(Class cls) {
        l.d(cls, "jClass");
        this.f11525a = cls;
    }

    @Override // s4.c
    public String a() {
        return f11519b.a(b());
    }

    @Override // kotlin.jvm.internal.d
    public Class b() {
        return this.f11525a;
    }

    @Override // s4.c
    public boolean c(Object obj) {
        return f11519b.c(obj, b());
    }

    @Override // s4.c
    public String d() {
        return f11519b.b(b());
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && l.a(o4.a.a(this), o4.a.a((s4.c) obj));
    }

    public int hashCode() {
        return o4.a.a(this).hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
