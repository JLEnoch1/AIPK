package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.Singleton;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes4.dex */
public class Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f11994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f11995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f11996c;
    private boolean d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Class<?> f11997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Class<?> f11998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f11999c;
        private boolean d;

        public Service build() {
            Class<?> cls = this.f11997a;
            if (cls == null) {
                throw new IllegalArgumentException("the interface parameter cannot be NULL");
            }
            Class<?> cls2 = this.f11998b;
            if (cls2 != null) {
                if (cls2.isInterface() || !Modifier.isPublic(this.f11998b.getModifiers())) {
                    throw new IllegalArgumentException("the clazz parameter cant be interface type or not public");
                }
                Service service = new Service((Class) this.f11997a, (Class) this.f11998b);
                service.d = this.d;
                return service;
            }
            Object obj = this.f11999c;
            if (obj == null) {
                throw new IllegalArgumentException("the clazz or object parameter must set one");
            }
            Service service2 = new Service(cls, obj);
            service2.d = this.d;
            return service2;
        }

        public Builder isSingleton(boolean z) {
            this.d = z;
            return this;
        }

        public Builder setClass(Class<?> cls) {
            this.f11998b = cls;
            return this;
        }

        public Builder setInterface(Class<?> cls) {
            this.f11997a = cls;
            return this;
        }

        public Builder setObject(Object obj) {
            this.f11999c = obj;
            return this;
        }
    }

    private Service(Class<?> cls, Class<?> cls2) {
        this.f11994a = cls;
        this.f11995b = cls2;
        this.f11996c = null;
    }

    private Service(Class<?> cls, Object obj) {
        this.f11994a = cls;
        this.f11995b = null;
        this.f11996c = obj;
    }

    public static Builder builder(Class<?> cls) {
        return new Builder().setInterface(cls).setClass(cls).isSingleton(cls.isAnnotationPresent(Singleton.class));
    }

    public static Builder builder(Class<?> cls, Class<?> cls2) {
        return new Builder().setInterface(cls).setClass(cls2).isSingleton(cls2.isAnnotationPresent(Singleton.class));
    }

    public static Builder builder(Class<?> cls, Object obj) {
        return new Builder().setInterface(cls).setObject(obj).isSingleton(true);
    }

    public Object getInstance() {
        return this.f11996c;
    }

    public Class<?> getInterface() {
        return this.f11994a;
    }

    public Class<?> getType() {
        return this.f11995b;
    }

    public boolean isSingleton() {
        return this.d;
    }
}
