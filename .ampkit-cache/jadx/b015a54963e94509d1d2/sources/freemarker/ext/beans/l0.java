package freemarker.ext.beans;

import freemarker.template.TemplateModelException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
final class l0 extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Member f21240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Class[] f21241b;

    l0(Method method, Class[] clsArr) {
        this.f21240a = method;
        this.f21241b = clsArr;
    }

    @Override // freemarker.ext.beans.j
    String a() {
        return z0.n(this.f21240a);
    }

    @Override // freemarker.ext.beans.j
    Class[] b() {
        return this.f21241b;
    }

    @Override // freemarker.ext.beans.j
    Object c(f fVar, Object[] objArr) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        return ((Constructor) this.f21240a).newInstance(objArr);
    }

    @Override // freemarker.ext.beans.j
    freemarker.template.l d(f fVar, Object obj, Object[] objArr) throws IllegalAccessException, TemplateModelException, InvocationTargetException {
        return fVar.w(obj, (Method) this.f21240a, objArr);
    }

    @Override // freemarker.ext.beans.j
    boolean e() {
        return this.f21240a instanceof Constructor;
    }

    @Override // freemarker.ext.beans.j
    boolean f() {
        return (this.f21240a.getModifiers() & 8) != 0;
    }

    @Override // freemarker.ext.beans.j
    boolean g() {
        return z0.h(this.f21240a);
    }

    l0(Constructor constructor, Class[] clsArr) {
        this.f21240a = constructor;
        this.f21241b = clsArr;
    }
}
