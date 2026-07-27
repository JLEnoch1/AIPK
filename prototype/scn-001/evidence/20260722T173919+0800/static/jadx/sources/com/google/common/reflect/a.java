package com.google.common.reflect;

import defpackage.nz2;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, R> implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibleObject f11513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Member f11514b;

    /* JADX INFO: renamed from: com.google.common.reflect.a$a, reason: collision with other inner class name */
    static class C0467a<T> extends a<T, T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Constructor<?> f11515c;

        C0467a(Constructor<?> constructor) {
            super(constructor);
            this.f11515c = constructor;
        }

        private boolean c() {
            Class<?> declaringClass = this.f11515c.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            return declaringClass.getEnclosingMethod() != null ? !Modifier.isStatic(r1.getModifiers()) : (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }

        Type[] b() {
            Type[] genericParameterTypes = this.f11515c.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !c()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.f11515c.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }
    }

    static class b<T> extends a<T, Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Method f11516c;

        b(Method method) {
            super(method);
            this.f11516c = method;
        }
    }

    <M extends AccessibleObject & Member> a(M m) {
        nz2.p(m);
        this.f11513a = m;
        this.f11514b = m;
    }

    public TypeToken<T> a() {
        return TypeToken.of((Class) getDeclaringClass());
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return a().equals(aVar.a()) && this.f11514b.equals(aVar.f11514b);
    }

    @Override // java.lang.reflect.AnnotatedElement
    @CheckForNull
    public final <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.f11513a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f11513a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f11513a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) this.f11514b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f11514b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f11514b.getName();
    }

    public int hashCode() {
        return this.f11514b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class<? extends Annotation> cls) {
        return this.f11513a.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f11514b.isSynthetic();
    }

    public String toString() {
        return this.f11514b.toString();
    }
}
