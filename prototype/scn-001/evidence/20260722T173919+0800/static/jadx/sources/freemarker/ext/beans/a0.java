package freemarker.ext.beans;

import freemarker.template.TemplateModelException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
class a0 extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f21204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f21205b;

    a0(j jVar, Object[] objArr) {
        this.f21204a = jVar;
        this.f21205b = objArr;
    }

    j a() {
        return this.f21204a;
    }

    Object b(f fVar) throws IllegalAccessException, TemplateModelException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        return this.f21204a.c(fVar, this.f21205b);
    }

    freemarker.template.l c(f fVar, Object obj) throws IllegalAccessException, TemplateModelException, InvocationTargetException {
        return this.f21204a.d(fVar, obj, this.f21205b);
    }
}
