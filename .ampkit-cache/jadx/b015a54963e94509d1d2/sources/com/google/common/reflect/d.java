package com.google.common.reflect;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.reflect.Types;
import defpackage.lq1;
import defpackage.nz2;
import defpackage.sl2;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11517a;

    class a extends com.google.common.reflect.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f11518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f11519c;

        a(Map map, Type type) {
            this.f11518b = map;
            this.f11519c = type;
        }

        @Override // com.google.common.reflect.e
        void b(Class<?> cls) {
            if (this.f11519c instanceof WildcardType) {
                return;
            }
            String strValueOf = String.valueOf(cls);
            String strValueOf2 = String.valueOf(this.f11519c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25 + strValueOf2.length());
            sb.append("No type mapping from ");
            sb.append(strValueOf);
            sb.append(" to ");
            sb.append(strValueOf2);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // com.google.common.reflect.e
        void c(GenericArrayType genericArrayType) {
            Type type = this.f11519c;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeJ = Types.j(type);
            nz2.k(typeJ != null, "%s is not an array type.", this.f11519c);
            d.g(this.f11518b, genericArrayType.getGenericComponentType(), typeJ);
        }

        @Override // com.google.common.reflect.e
        void d(ParameterizedType parameterizedType) {
            Type type = this.f11519c;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType2 = (ParameterizedType) d.e(ParameterizedType.class, type);
            if (parameterizedType.getOwnerType() != null && parameterizedType2.getOwnerType() != null) {
                d.g(this.f11518b, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            nz2.l(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, this.f11519c);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            nz2.l(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i = 0; i < actualTypeArguments.length; i++) {
                d.g(this.f11518b, actualTypeArguments[i], actualTypeArguments2[i]);
            }
        }

        @Override // com.google.common.reflect.e
        void e(TypeVariable<?> typeVariable) {
            this.f11518b.put(new C0468d(typeVariable), this.f11519c);
        }

        @Override // com.google.common.reflect.e
        void f(WildcardType wildcardType) {
            Type type = this.f11519c;
            if (type instanceof WildcardType) {
                WildcardType wildcardType2 = (WildcardType) type;
                Type[] upperBounds = wildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType2.getUpperBounds();
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                nz2.l(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, this.f11519c);
                for (int i = 0; i < upperBounds.length; i++) {
                    d.g(this.f11518b, upperBounds[i], upperBounds2[i]);
                }
                for (int i2 = 0; i2 < lowerBounds.length; i2++) {
                    d.g(this.f11518b, lowerBounds[i2], lowerBounds2[i2]);
                }
            }
        }
    }

    private static final class b extends com.google.common.reflect.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<C0468d, Type> f11520b = Maps.p();

        private b() {
        }

        static ImmutableMap<C0468d, Type> g(Type type) {
            nz2.p(type);
            b bVar = new b();
            bVar.a(type);
            return ImmutableMap.copyOf((Map) bVar.f11520b);
        }

        private void h(C0468d c0468d, Type type) {
            if (this.f11520b.containsKey(c0468d)) {
                return;
            }
            Type type2 = type;
            while (type2 != null) {
                if (c0468d.a(type2)) {
                    while (type != null) {
                        type = this.f11520b.remove(C0468d.c(type));
                    }
                    return;
                }
                type2 = this.f11520b.get(C0468d.c(type2));
            }
            this.f11520b.put(c0468d, type);
        }

        @Override // com.google.common.reflect.e
        void b(Class<?> cls) {
            a(cls.getGenericSuperclass());
            a(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.e
        void d(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            nz2.v(typeParameters.length == actualTypeArguments.length);
            for (int i = 0; i < typeParameters.length; i++) {
                h(new C0468d(typeParameters[i]), actualTypeArguments[i]);
            }
            a(cls);
            a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.e
        void e(TypeVariable<?> typeVariable) {
            a(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.e
        void f(WildcardType wildcardType) {
            a(wildcardType.getUpperBounds());
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.d$d, reason: collision with other inner class name */
    static final class C0468d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TypeVariable<?> f11524a;

        C0468d(TypeVariable<?> typeVariable) {
            this.f11524a = (TypeVariable) nz2.p(typeVariable);
        }

        private boolean b(TypeVariable<?> typeVariable) {
            return this.f11524a.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.f11524a.getName().equals(typeVariable.getName());
        }

        @CheckForNull
        static C0468d c(Type type) {
            if (type instanceof TypeVariable) {
                return new C0468d((TypeVariable) type);
            }
            return null;
        }

        boolean a(Type type) {
            if (type instanceof TypeVariable) {
                return b((TypeVariable) type);
            }
            return false;
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof C0468d) {
                return b(((C0468d) obj).f11524a);
            }
            return false;
        }

        public int hashCode() {
            return sl2.b(this.f11524a.getGenericDeclaration(), this.f11524a.getName());
        }

        public String toString() {
            return this.f11524a.toString();
        }
    }

    private static class e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f11525b = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f11526a;

        class a extends e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TypeVariable f11527c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, AtomicInteger atomicInteger, TypeVariable typeVariable) {
                super(atomicInteger, null);
                this.f11527c = typeVariable;
            }

            @Override // com.google.common.reflect.d.e
            TypeVariable<?> b(Type[] typeArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                linkedHashSet.addAll(Arrays.asList(this.f11527c.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.b((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        /* synthetic */ e(AtomicInteger atomicInteger, a aVar) {
            this(atomicInteger);
        }

        @CheckForNull
        private Type c(@CheckForNull Type type) {
            if (type == null) {
                return null;
            }
            return a(type);
        }

        private e d(TypeVariable<?> typeVariable) {
            return new a(this, this.f11526a, typeVariable);
        }

        private e e() {
            return new e(this.f11526a);
        }

        final Type a(Type type) {
            nz2.p(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return Types.k(e().a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? b(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable<?>[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i = 0; i < actualTypeArguments.length; i++) {
                actualTypeArguments[i] = d(typeParameters[i]).a(actualTypeArguments[i]);
            }
            return Types.n(e().c(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        TypeVariable<?> b(Type[] typeArr) {
            int iIncrementAndGet = this.f11526a.incrementAndGet();
            String strF = lq1.g('&').f(typeArr);
            StringBuilder sb = new StringBuilder(String.valueOf(strF).length() + 33);
            sb.append("capture#");
            sb.append(iIncrementAndGet);
            sb.append("-of ? extends ");
            sb.append(strF);
            return Types.l(e.class, sb.toString(), typeArr);
        }

        private e() {
            this(new AtomicInteger());
        }

        private e(AtomicInteger atomicInteger) {
            this.f11526a = atomicInteger;
        }
    }

    /* synthetic */ d(c cVar, a aVar) {
        this(cVar);
    }

    static d d(Type type) {
        return new d().o(b.g(type));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T e(Class<T> cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            String strValueOf = String.valueOf(obj);
            String simpleName = cls.getSimpleName();
            StringBuilder sb = new StringBuilder(strValueOf.length() + 10 + simpleName.length());
            sb.append(strValueOf);
            sb.append(" is not a ");
            sb.append(simpleName);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    static d f(Type type) {
        return new d().o(b.g(e.f11525b.a(type)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Map<C0468d, Type> map, Type type, Type type2) {
        if (type.equals(type2)) {
            return;
        }
        new a(map, type2).a(type);
    }

    private Type h(GenericArrayType genericArrayType) {
        return Types.k(j(genericArrayType.getGenericComponentType()));
    }

    private ParameterizedType i(ParameterizedType parameterizedType) {
        Type ownerType = parameterizedType.getOwnerType();
        return Types.n(ownerType == null ? null : j(ownerType), (Class) j(parameterizedType.getRawType()), k(parameterizedType.getActualTypeArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Type[] k(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            typeArr2[i] = j(typeArr[i]);
        }
        return typeArr2;
    }

    private WildcardType m(WildcardType wildcardType) {
        return new Types.WildcardTypeImpl(k(wildcardType.getLowerBounds()), k(wildcardType.getUpperBounds()));
    }

    public Type j(Type type) {
        nz2.p(type);
        return type instanceof TypeVariable ? this.f11517a.a((TypeVariable) type) : type instanceof ParameterizedType ? i((ParameterizedType) type) : type instanceof GenericArrayType ? h((GenericArrayType) type) : type instanceof WildcardType ? m((WildcardType) type) : type;
    }

    Type[] l(Type[] typeArr) {
        for (int i = 0; i < typeArr.length; i++) {
            typeArr[i] = j(typeArr[i]);
        }
        return typeArr;
    }

    public d n(Type type, Type type2) {
        HashMap mapP = Maps.p();
        g(mapP, (Type) nz2.p(type), (Type) nz2.p(type2));
        return o(mapP);
    }

    d o(Map<C0468d, ? extends Type> map) {
        return new d(this.f11517a.c(map));
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap<C0468d, Type> f11521a;

        class a extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TypeVariable f11522b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f11523c;

            a(c cVar, TypeVariable typeVariable, c cVar2) {
                this.f11522b = typeVariable;
                this.f11523c = cVar2;
            }

            @Override // com.google.common.reflect.d.c
            public Type b(TypeVariable<?> typeVariable, c cVar) {
                return typeVariable.getGenericDeclaration().equals(this.f11522b.getGenericDeclaration()) ? typeVariable : this.f11523c.b(typeVariable, cVar);
            }
        }

        c() {
            this.f11521a = ImmutableMap.of();
        }

        final Type a(TypeVariable<?> typeVariable) {
            return b(typeVariable, new a(this, typeVariable, this));
        }

        Type b(TypeVariable<?> typeVariable, c cVar) {
            Type type = this.f11521a.get(new C0468d(typeVariable));
            a aVar = null;
            if (type != null) {
                return new d(cVar, aVar).j(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length == 0) {
                return typeVariable;
            }
            Type[] typeArrK = new d(cVar, aVar).k(bounds);
            return (Types.c.f11507a && Arrays.equals(bounds, typeArrK)) ? typeVariable : Types.l(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrK);
        }

        final c c(Map<C0468d, ? extends Type> map) {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            bVarBuilder.g(this.f11521a);
            for (Map.Entry<C0468d, ? extends Type> entry : map.entrySet()) {
                C0468d key = entry.getKey();
                Type value = entry.getValue();
                nz2.k(!key.a(value), "Type variable %s bound to itself", key);
                bVarBuilder.d(key, value);
            }
            return new c(bVarBuilder.a());
        }

        private c(ImmutableMap<C0468d, Type> immutableMap) {
            this.f11521a = immutableMap;
        }
    }

    public d() {
        this.f11517a = new c();
    }

    private d(c cVar) {
        this.f11517a = cVar;
    }
}
