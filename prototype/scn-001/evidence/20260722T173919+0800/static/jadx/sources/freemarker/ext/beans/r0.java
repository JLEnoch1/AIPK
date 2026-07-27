package freemarker.ext.beans;

import defpackage.bj4;
import defpackage.bu3;
import defpackage.ij4;
import defpackage.ou3;
import defpackage.vj4;
import freemarker.core._TemplateModelException;
import freemarker.core.j8;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends q0 implements bu3, ou3, vj4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f21263c;
    private final f d;

    r0(Object obj, Method method, Class[] clsArr, f fVar) {
        super(method, clsArr);
        this.f21263c = obj;
        this.d = fVar;
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        try {
            return this.d.w(this.f21263c, (Method) e(), g(list, this.d));
        } catch (TemplateModelException e) {
            throw e;
        } catch (Exception e2) {
            throw z0.m(this.f21263c, e(), e2);
        }
    }

    @Override // defpackage.vj4
    public Object[] explainTypeError(Class[] clsArr) {
        Method method;
        Class<?> returnType;
        Member memberE = e();
        if (!(memberE instanceof Method) || (returnType = (method = (Method) memberE).getReturnType()) == null || returnType == Void.TYPE || returnType == Void.class) {
            return null;
        }
        String name = method.getName();
        if (name.startsWith("get") && name.length() > 3 && Character.isUpperCase(name.charAt(3)) && method.getParameterTypes().length == 0) {
            return new Object[]{"Maybe using obj.something instead of obj.getSomething will yield the desired value."};
        }
        if (name.startsWith("is") && name.length() > 2 && Character.isUpperCase(name.charAt(2)) && method.getParameterTypes().length == 0) {
            return new Object[]{"Maybe using obj.something instead of obj.isSomething will yield the desired value."};
        }
        Object[] objArr = new Object[3];
        objArr[0] = "Maybe using obj.something(";
        objArr[1] = method.getParameterTypes().length != 0 ? "params" : "";
        objArr[2] = ") instead of obj.something will yield the desired value";
        return objArr;
    }

    @Override // defpackage.ou3
    public freemarker.template.l get(int i) throws TemplateModelException {
        return (freemarker.template.l) exec(Collections.singletonList(new SimpleNumber(Integer.valueOf(i))));
    }

    @Override // defpackage.ou3
    public int size() throws TemplateModelException {
        throw new _TemplateModelException(new j8("Getting the number of items or listing the items is not supported on this ", new bj4(this), " value, because this value wraps the following Java method, not a real listable value: ", new ij4(e())).j("Maybe you should to call this method first and then do something with its return value.", "obj.someMethod(i) and obj.someMethod[i] does the same for this method, hence it's a \"+sequence\"."));
    }

    public String toString() {
        return e().toString();
    }
}
