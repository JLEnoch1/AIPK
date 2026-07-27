package freemarker.ext.beans;

import defpackage.jt3;
import defpackage.rz1;
import defpackage.vt3;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class s0 implements vt3 {
    private static final rz1 d = rz1.j("freemarker.beans");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f21266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f21267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f21268c = new HashMap();

    s0(Class cls, f fVar) throws TemplateModelException {
        this.f21266a = cls;
        this.f21267b = fVar;
        b();
    }

    private void b() throws TemplateModelException {
        if (!Modifier.isPublic(this.f21266a.getModifiers())) {
            throw new TemplateModelException("Can't wrap the non-public class " + this.f21266a.getName());
        }
        if (this.f21267b.q() == 3) {
            return;
        }
        for (Field field : this.f21266a.getFields()) {
            int modifiers = field.getModifiers();
            if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                if (Modifier.isFinal(modifiers)) {
                    try {
                        this.f21268c.put(field.getName(), this.f21267b.t().b(field.get(null)));
                    } catch (IllegalAccessException unused) {
                    }
                } else {
                    this.f21268c.put(field.getName(), field);
                }
            }
        }
        if (this.f21267b.q() < 2) {
            for (Method method : this.f21266a.getMethods()) {
                int modifiers2 = method.getModifiers();
                if (Modifier.isPublic(modifiers2) && Modifier.isStatic(modifiers2) && this.f21267b.n().w(method)) {
                    String name = method.getName();
                    Object obj = this.f21268c.get(name);
                    if (obj instanceof Method) {
                        g0 g0Var = new g0(this.f21267b.x());
                        g0Var.f((Method) obj);
                        g0Var.f(method);
                        this.f21268c.put(name, g0Var);
                    } else if (obj instanceof g0) {
                        ((g0) obj).f(method);
                    } else {
                        if (obj != null) {
                            rz1 rz1Var = d;
                            if (rz1Var.r()) {
                                rz1Var.m("Overwriting value [" + obj + "] for  key '" + name + "' with [" + method + "] in static model for " + this.f21266a.getName());
                            }
                        }
                        this.f21268c.put(name, method);
                    }
                }
            }
            for (Map.Entry entry : this.f21268c.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Method) {
                    Method method2 = (Method) value;
                    entry.setValue(new r0(null, method2, method2.getParameterTypes(), this.f21267b));
                } else if (value instanceof g0) {
                    entry.setValue(new h0(null, (g0) value, this.f21267b));
                }
            }
        }
    }

    @Override // defpackage.ut3
    public freemarker.template.l get(String str) throws TemplateModelException {
        Object obj = this.f21268c.get(str);
        if (obj instanceof freemarker.template.l) {
            return (freemarker.template.l) obj;
        }
        if (!(obj instanceof Field)) {
            throw new TemplateModelException("No such key: " + str + " in class " + this.f21266a.getName());
        }
        try {
            return this.f21267b.t().b(((Field) obj).get(null));
        } catch (IllegalAccessException unused) {
            throw new TemplateModelException("Illegal access for field " + str + " of class " + this.f21266a.getName());
        }
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return this.f21268c.isEmpty();
    }

    @Override // defpackage.vt3
    public jt3 keys() throws TemplateModelException {
        return (jt3) this.f21267b.t().b(this.f21268c.keySet());
    }

    @Override // defpackage.vt3
    public int size() {
        return this.f21268c.size();
    }

    @Override // defpackage.vt3
    public jt3 values() throws TemplateModelException {
        return (jt3) this.f21267b.t().b(this.f21268c.values());
    }
}
