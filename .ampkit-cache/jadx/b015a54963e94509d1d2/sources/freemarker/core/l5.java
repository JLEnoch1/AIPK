package freemarker.core;

import defpackage.bj4;
import defpackage.bu3;
import defpackage.fj4;
import defpackage.fu3;
import defpackage.nu3;
import defpackage.qt3;
import defpackage.rt3;
import defpackage.vt3;
import defpackage.zi4;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.SimpleHash;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.k;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class l5 implements bu3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final l5 f21112b = new l5("get_optional_template");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final l5 f21113c = new l5("getOptionalTemplate");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21114a;

    class a implements rt3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Template f21115a;

        a(Template template) {
            this.f21115a = template;
        }

        @Override // defpackage.rt3
        public void c(Environment environment, Map map, freemarker.template.l[] lVarArr, qt3 qt3Var) throws TemplateException, IOException {
            if (!map.isEmpty()) {
                throw new TemplateException("This directive supports no parameters.", environment);
            }
            if (lVarArr.length != 0) {
                throw new TemplateException("This directive supports no loop variables.", environment);
            }
            if (qt3Var != null) {
                throw new TemplateException("This directive supports no nested content.", environment);
            }
            environment.o3(this.f21115a);
        }
    }

    class b implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Environment f21117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Template f21118b;

        b(Environment environment, Template template) {
            this.f21117a = environment;
            this.f21118b = template;
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            if (!list.isEmpty()) {
                throw new TemplateModelException("This method supports no parameters.");
            }
            try {
                return this.f21117a.j3(this.f21118b, null);
            } catch (TemplateException e) {
                throw new _TemplateModelException(e, "Failed to import loaded template; see cause exception");
            } catch (IOException e2) {
                throw new _TemplateModelException(e2, "Failed to import loaded template; see cause exception");
            }
        }
    }

    private l5(String str) {
        this.f21114a = "." + str;
    }

    private boolean b(String str, freemarker.template.l lVar) throws TemplateModelException {
        if (lVar instanceof freemarker.template.j) {
            return ((freemarker.template.j) lVar).getAsBoolean();
        }
        throw k8.r(this.f21114a, 1, "The value of the ", new fj4(str), " option must be a boolean, but it was ", new zi4(new bj4(lVar)), ".");
    }

    private String d(String str, freemarker.template.l lVar) throws TemplateModelException {
        if (lVar instanceof nu3) {
            return d5.q((nu3) lVar, null, null);
        }
        throw k8.r(this.f21114a, 1, "The value of the ", new fj4(str), " option must be a string, but it was ", new zi4(new bj4(lVar)), ".");
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        vt3 vt3Var;
        boolean zB;
        int size = list.size();
        if (size < 1 || size > 2) {
            throw k8.k(this.f21114a, size, 1, 2);
        }
        Environment environmentF2 = Environment.f2();
        if (environmentF2 == null) {
            throw new IllegalStateException("No freemarer.core.Environment is associated to the current thread.");
        }
        freemarker.template.l lVar = (freemarker.template.l) list.get(0);
        if (!(lVar instanceof nu3)) {
            throw k8.u(this.f21114a, 0, lVar);
        }
        String strD = null;
        try {
            String strV3 = environmentF2.V3(environmentF2.j2().W1(), d5.q((nu3) lVar, null, environmentF2));
            if (size > 1) {
                freemarker.template.l lVar2 = (freemarker.template.l) list.get(1);
                if (!(lVar2 instanceof vt3)) {
                    throw k8.s(this.f21114a, 1, lVar2);
                }
                vt3Var = (vt3) lVar2;
            } else {
                vt3Var = null;
            }
            if (vt3Var != null) {
                k.b bVarA = fu3.a(vt3Var);
                zB = true;
                while (bVarA.hasNext()) {
                    k.a next = bVarA.next();
                    freemarker.template.l key = next.getKey();
                    if (!(key instanceof nu3)) {
                        throw k8.r(this.f21114a, 1, "All keys in the options hash must be strings, but found ", new zi4(new bj4(key)));
                    }
                    String asString = ((nu3) key).getAsString();
                    freemarker.template.l value = next.getValue();
                    if ("encoding".equals(asString)) {
                        strD = d("encoding", value);
                    } else {
                        if (!"parse".equals(asString)) {
                            throw k8.r(this.f21114a, 1, "Unsupported option ", new fj4(asString), "; valid names are: ", new fj4("encoding"), ", ", new fj4("parse"), ".");
                        }
                        zB = b("parse", value);
                    }
                }
            } else {
                zB = true;
            }
            try {
                Template templateZ2 = environmentF2.Z2(strV3, strD, zB, true);
                SimpleHash simpleHash = new SimpleHash(environmentF2.Y());
                simpleHash.put("exists", templateZ2 != null);
                if (templateZ2 != null) {
                    simpleHash.put("include", new a(templateZ2));
                    simpleHash.put("import", new b(environmentF2, templateZ2));
                }
                return simpleHash;
            } catch (IOException e) {
                throw new _TemplateModelException(e, "I/O error when trying to load optional template ", new fj4(strV3), "; see cause exception");
            }
        } catch (MalformedTemplateNameException e2) {
            throw new _TemplateModelException(e2, "Failed to convert template path to full path; see cause exception.");
        }
    }
}
