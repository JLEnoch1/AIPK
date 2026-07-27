package freemarker.ext.beans;

import freemarker.template.TemplateModelException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
abstract class j extends y {
    j() {
    }

    abstract String a();

    abstract Class[] b();

    abstract Object c(f fVar, Object[] objArr) throws IllegalAccessException, TemplateModelException, InstantiationException, IllegalArgumentException, InvocationTargetException;

    abstract freemarker.template.l d(f fVar, Object obj, Object[] objArr) throws IllegalAccessException, TemplateModelException, InvocationTargetException;

    abstract boolean e();

    abstract boolean f();

    abstract boolean g();
}
