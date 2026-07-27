package freemarker.core;

import defpackage.ap2;
import defpackage.dj4;
import defpackage.fq2;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.qu3;
import defpackage.sj4;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.StringReader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class x5 extends g7 {

    private class a implements qu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Template f21184a;

        /* JADX INFO: renamed from: freemarker.core.x5$a$a, reason: collision with other inner class name */
        class C0674a extends Writer {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Writer f21186a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0674a(Object obj, Writer writer) {
                super(obj);
                this.f21186a = writer;
            }

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() throws IOException {
                this.f21186a.flush();
            }

            @Override // java.io.Writer
            public void write(char[] cArr, int i, int i2) throws IOException {
                this.f21186a.write(cArr, i, i2);
            }
        }

        a(Template template) {
            this.f21184a = template;
        }

        @Override // defpackage.qu3
        public Writer a(Writer writer, Map map) throws TemplateModelException, IOException {
            try {
                Environment environmentF2 = Environment.f2();
                boolean zM3 = environmentF2.M3(false);
                try {
                    environmentF2.o3(this.f21184a);
                    return new C0674a(writer, writer);
                } finally {
                    environmentF2.M3(zM3);
                }
            } catch (Exception e) {
                throw new _TemplateModelException(e, "Template created with \"?", x5.this.h, "\" has stopped with this error:\n\n", "---begin-message---\n", new dj4(e), "\n---end-message---");
            }
        }
    }

    x5() {
    }

    @Override // freemarker.core.g7
    protected freemarker.template.l q0(Environment environment) throws TemplateException {
        f5 f5Var;
        freemarker.template.l lVarK = this.g.K(environment);
        String strL = "anonymous_interpreted";
        if (lVarK instanceof ou3) {
            f5Var = (f5) new a5(this.g, new c7(0)).e(this.g);
            if (((ou3) lVarK).size() > 1) {
                strL = ((f5) new a5(this.g, new c7(1)).e(this.g)).L(environment);
            }
        } else {
            if (!(lVarK instanceof nu3)) {
                throw new UnexpectedTypeException(this.g, lVarK, "sequence or string", new Class[]{ou3.class, nu3.class}, environment);
            }
            f5Var = this.g;
        }
        String strL2 = f5Var.L(environment);
        Template templateJ2 = environment.e2().n().intValue() >= freemarker.template.n.i ? environment.j2() : environment.M2();
        try {
            fq2 fq2VarY1 = templateJ2.Y1();
            ap2 ap2VarF = fq2VarY1.f();
            ap2 ap2Var = this.l;
            fq2 sj4Var = ap2VarF != ap2Var ? new sj4(fq2VarY1, ap2Var, Integer.valueOf(this.m)) : fq2VarY1;
            StringBuilder sb = new StringBuilder();
            sb.append(templateJ2.W1() != null ? templateJ2.W1() : "nameless_template");
            sb.append("->");
            sb.append(strL);
            Template template = new Template(sb.toString(), null, new StringReader(strL2), templateJ2.R1(), sj4Var, null);
            template.r1(environment.P());
            return new a(template);
        } catch (IOException e) {
            throw new _MiscTemplateException(this, e, environment, "Template parsing with \"?", this.h, "\" has failed with this error:\n\n", "---begin-message---\n", new dj4(e), "\n---end-message---", "\n\nThe failed expression:");
        }
    }
}
