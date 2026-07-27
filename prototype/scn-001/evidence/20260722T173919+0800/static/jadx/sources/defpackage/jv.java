package defpackage;

import freemarker.core.Environment;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class jv implements qu3 {

    class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f23171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Writer f23172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f23173c;
        final /* synthetic */ Environment d;
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ l g;

        a(StringBuilder sb, Writer writer, boolean z, Environment environment, String str, boolean z2, l lVar) {
            this.f23171a = sb;
            this.f23172b = writer;
            this.f23173c = z;
            this.d = environment;
            this.e = str;
            this.f = z2;
            this.g = lVar;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            SimpleScalar simpleScalar = new SimpleScalar(this.f23171a.toString());
            try {
                if (this.f23173c) {
                    this.d.P3(this.e, simpleScalar);
                    return;
                }
                if (this.f) {
                    this.d.N3(this.e, simpleScalar);
                    return;
                }
                l lVar = this.g;
                if (lVar == null) {
                    this.d.S3(this.e, simpleScalar);
                } else {
                    ((Environment.Namespace) lVar).put(this.e, simpleScalar);
                }
            } catch (IllegalStateException e) {
                throw new IOException("Could not set variable " + this.e + ": " + e.getMessage());
            }
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f23172b.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            this.f23171a.append(cArr, i, i2);
        }
    }

    @Override // defpackage.qu3
    public Writer a(Writer writer, Map map) throws TemplateModelException {
        boolean z;
        boolean z2;
        boolean z3;
        if (map == null) {
            throw new TemplateModelException("Must specify the name of the variable in which to capture the output with the 'var' or 'local' or 'global' parameter.");
        }
        l lVar = (l) map.get("namespace");
        Object obj = map.get("var");
        boolean z4 = false;
        if (obj == null) {
            obj = map.get(AgooConstants.MESSAGE_LOCAL);
            if (obj == null) {
                obj = map.get("global");
                z3 = true;
            } else {
                z4 = true;
                z3 = false;
            }
            if (obj == null) {
                throw new TemplateModelException("Must specify the name of the variable in which to capture the output with the 'var' or 'local' or 'global' parameter.");
            }
            z = z4;
            z2 = z3;
        } else {
            z = false;
            z2 = false;
        }
        if (map.size() == 2) {
            if (lVar == null) {
                throw new TemplateModelException("Second parameter can only be namespace");
            }
            if (z) {
                throw new TemplateModelException("Cannot specify namespace for a local assignment");
            }
            if (z2) {
                throw new TemplateModelException("Cannot specify namespace for a global assignment");
            }
            if (!(lVar instanceof Environment.Namespace)) {
                throw new TemplateModelException("namespace parameter does not specify a namespace. It is a " + lVar.getClass().getName());
            }
        } else if (map.size() != 1) {
            throw new TemplateModelException("Bad parameters. Use only one of 'var' or 'local' or 'global' parameters.");
        }
        if (!(obj instanceof nu3)) {
            throw new TemplateModelException("'var' or 'local' or 'global' parameter doesn't evaluate to a string");
        }
        String asString = ((nu3) obj).getAsString();
        if (asString != null) {
            return new a(new StringBuilder(), writer, z, Environment.f2(), asString, z2, lVar);
        }
        throw new TemplateModelException("'var' or 'local' or 'global' parameter evaluates to null string");
    }
}
