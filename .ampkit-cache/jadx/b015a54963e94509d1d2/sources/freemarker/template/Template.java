package freemarker.template;

import defpackage.ap2;
import defpackage.fq2;
import defpackage.r90;
import freemarker.core.BugException;
import freemarker.core.Configurable;
import freemarker.core.FMParser;
import freemarker.core.ParseException;
import freemarker.core.TokenMgrError;
import freemarker.core.a8;
import freemarker.core.i8;
import freemarker.core.n6;
import freemarker.core.s6;
import freemarker.core.w7;
import java.io.BufferedReader;
import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class Template extends Configurable {
    private Map N;
    private List O;
    private w7 P;
    private String Q;
    private String R;
    private Object S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private ap2 X;
    private final String Y;
    private final String Z;
    private final ArrayList k0;
    private final fq2 n0;
    private Map o0;
    private Map p0;
    private Version q0;

    public static class WrongEncodingException extends ParseException {
        private static final long serialVersionUID = 1;
        private final String constructorSpecifiedEncoding;

        @Deprecated
        public String specifiedEncoding;

        @Deprecated
        public WrongEncodingException(String str) {
            this(str, null);
        }

        public String getConstructorSpecifiedEncoding() {
            return this.constructorSpecifiedEncoding;
        }

        @Override // freemarker.core.ParseException, java.lang.Throwable
        public String getMessage() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Encoding specified inside the template (");
            sb.append(this.specifiedEncoding);
            sb.append(") doesn't match the encoding specified for the Template constructor");
            if (this.constructorSpecifiedEncoding != null) {
                str = " (" + this.constructorSpecifiedEncoding + ").";
            } else {
                str = ".";
            }
            sb.append(str);
            return sb.toString();
        }

        public String getTemplateSpecifiedEncoding() {
            return this.specifiedEncoding;
        }

        public WrongEncodingException(String str, String str2) {
            this.specifiedEncoding = str;
            this.constructorSpecifiedEncoding = str2;
        }
    }

    private Template(String str, String str2, freemarker.template.a aVar, fq2 fq2Var) {
        super(k2(aVar));
        this.N = new HashMap();
        this.O = new Vector();
        this.k0 = new ArrayList();
        this.o0 = new HashMap();
        this.p0 = new HashMap();
        this.Y = str;
        this.Z = str2;
        this.q0 = f2(k2(aVar).n());
        this.n0 = fq2Var == null ? R1() : fq2Var;
    }

    public static Template Z1(String str, String str2, String str3, freemarker.template.a aVar) {
        try {
            Template template = new Template(str, str2, new StringReader("X"), aVar);
            i8.i((a8) template.P, str3);
            r90.b(template);
            return template;
        } catch (IOException e) {
            throw new BugException("Plain text template creation failed", e);
        }
    }

    private static Version f2(Version version) {
        n.a(version);
        int iIntValue = version.intValue();
        return iIntValue < n.f21331b ? freemarker.template.a.E0 : iIntValue > n.d ? freemarker.template.a.H0 : version;
    }

    private static freemarker.template.a k2(freemarker.template.a aVar) {
        return aVar != null ? aVar : freemarker.template.a.U1();
    }

    @Deprecated
    public void M1(n6 n6Var) {
        this.O.add(n6Var);
    }

    @Deprecated
    public void N1(s6 s6Var) {
        this.N.put(s6Var.u0(), s6Var);
    }

    @Deprecated
    public void O1(String str, String str2) {
        if (str2.length() == 0) {
            throw new IllegalArgumentException("Cannot map empty string URI");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("Cannot map empty string prefix");
        }
        if (str.equals("N")) {
            throw new IllegalArgumentException("The prefix: " + str + " cannot be registered, it's reserved for special internal use.");
        }
        if (this.o0.containsKey(str)) {
            throw new IllegalArgumentException("The prefix: '" + str + "' was repeated. This is illegal.");
        }
        if (this.p0.containsKey(str2)) {
            throw new IllegalArgumentException("The namespace URI: " + str2 + " cannot be mapped to 2 different prefixes.");
        }
        if (str.equals("D")) {
            this.R = str2;
        } else {
            this.o0.put(str, str2);
            this.p0.put(str2, str);
        }
    }

    public void P1(Writer writer) throws IOException {
        writer.write(this.P.n());
    }

    public int Q1() {
        return this.U;
    }

    public freemarker.template.a R1() {
        return (freemarker.template.a) a0();
    }

    public Object S1() {
        return this.S;
    }

    public String T1() {
        return this.R;
    }

    public String U1() {
        return this.Q;
    }

    @Deprecated
    public Map V1() {
        return this.N;
    }

    public String W1() {
        return this.Y;
    }

    public String X1(String str) {
        if (!str.equals("")) {
            return (String) this.o0.get(str);
        }
        String str2 = this.R;
        return str2 == null ? "" : str2;
    }

    public fq2 Y1() {
        return this.n0;
    }

    public String a2(String str) {
        if (str == null) {
            return null;
        }
        return str.length() == 0 ? this.R == null ? "" : "N" : str.equals(this.R) ? "" : (String) this.p0.get(str);
    }

    @Deprecated
    public w7 b2() {
        return this.P;
    }

    public String c2(int i, int i2, int i3, int i4) {
        if (i2 < 1 || i4 < 1) {
            return null;
        }
        int i5 = i - 1;
        int i6 = i3 - 1;
        int i7 = i4 - 1;
        StringBuilder sb = new StringBuilder();
        for (int i8 = i2 - 1; i8 <= i7; i8++) {
            if (i8 < this.k0.size()) {
                sb.append(this.k0.get(i8));
            }
        }
        int length = (this.k0.get(i7).toString().length() - i6) - 1;
        sb.delete(0, i5);
        sb.delete(sb.length() - length, sb.length());
        return sb.toString();
    }

    public String d2() {
        String str = this.Z;
        return str != null ? str : W1();
    }

    Version e2() {
        return this.q0;
    }

    public ap2 f() {
        return this.X;
    }

    void g2(boolean z) {
        this.W = z;
    }

    public void h2(Object obj) {
        this.S = obj;
    }

    @Deprecated
    public void i2(String str) {
        this.Q = str;
    }

    void j2(ap2 ap2Var) {
        this.X = ap2Var;
    }

    public int o() {
        return this.T;
    }

    public String toString() {
        StringWriter stringWriter = new StringWriter();
        try {
            P1(stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private class a extends FilterReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final StringBuilder f21316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21317c;
        boolean d;
        private Exception e;

        a(Reader reader, fq2 fq2Var) {
            super(reader);
            this.f21316b = new StringBuilder();
            this.f21315a = fq2Var.i();
        }

        private void b(int i) {
            int i2;
            if (i == 10 || i == 13) {
                if (this.f21317c == 13 && i == 10) {
                    int size = Template.this.k0.size() - 1;
                    String str = (String) Template.this.k0.get(size);
                    Template.this.k0.set(size, str + '\n');
                } else {
                    this.f21316b.append((char) i);
                    Template.this.k0.add(this.f21316b.toString());
                    this.f21316b.setLength(0);
                }
            } else if (i != 9 || (i2 = this.f21315a) == 1) {
                this.f21316b.append((char) i);
            } else {
                int length = i2 - (this.f21316b.length() % this.f21315a);
                for (int i3 = 0; i3 < length; i3++) {
                    this.f21316b.append(' ');
                }
            }
            this.f21317c = i;
        }

        private IOException m(Exception exc) throws IOException {
            if (!this.d) {
                this.e = exc;
            }
            if (exc instanceof IOException) {
                return (IOException) exc;
            }
            if (exc instanceof RuntimeException) {
                throw ((RuntimeException) exc);
            }
            throw new UndeclaredThrowableException(exc);
        }

        @Override // java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f21316b.length() > 0) {
                Template.this.k0.add(this.f21316b.toString());
                this.f21316b.setLength(0);
            }
            super.close();
            this.d = true;
        }

        public boolean h() {
            return this.e != null;
        }

        public void q() throws IOException {
            Exception exc = this.e;
            if (exc != null) {
                if (exc instanceof IOException) {
                    throw ((IOException) exc);
                }
                if (!(exc instanceof RuntimeException)) {
                    throw new UndeclaredThrowableException(this.e);
                }
                throw ((RuntimeException) exc);
            }
        }

        @Override // java.io.FilterReader, java.io.Reader
        public int read() throws IOException {
            try {
                int i = ((FilterReader) this).in.read();
                b(i);
                return i;
            } catch (Exception e) {
                throw m(e);
            }
        }

        @Override // java.io.FilterReader, java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            try {
                int i3 = ((FilterReader) this).in.read(cArr, i, i2);
                for (int i4 = i; i4 < i + i3; i4++) {
                    b(cArr[i4]);
                }
                return i3;
            } catch (Exception e) {
                throw m(e);
            }
        }
    }

    public Template(String str, String str2, Reader reader, freemarker.template.a aVar) throws IOException {
        this(str, str2, reader, aVar, null);
    }

    public Template(String str, String str2, Reader reader, freemarker.template.a aVar, String str3) throws IOException {
        this(str, str2, reader, aVar, null, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [freemarker.template.Template$a, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public Template(String str, String str2, Reader reader, freemarker.template.a aVar, fq2 fq2Var, String str3) throws Throwable {
        fq2 fq2VarY1;
        ?? r3;
        ?? aVar2;
        this(str, str2, aVar, fq2Var);
        i2(str3);
        try {
            try {
                fq2VarY1 = Y1();
                boolean z = reader instanceof BufferedReader;
                aVar2 = z;
                r3 = reader;
                if (!z) {
                    boolean z2 = reader instanceof StringReader;
                    aVar2 = z2;
                    r3 = reader;
                    if (!z2) {
                        BufferedReader bufferedReader = new BufferedReader(reader, 4096);
                        r3 = bufferedReader;
                        aVar2 = bufferedReader;
                    }
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (ParseException e) {
            e = e;
        }
        try {
            aVar2 = new a(r3, fq2VarY1);
            try {
                FMParser fMParser = new FMParser(this, aVar2, fq2VarY1);
                if (aVar != null) {
                    i8.j(fMParser, aVar.p2());
                }
                try {
                    this.P = fMParser.m0();
                } catch (IndexOutOfBoundsException e2) {
                    if (aVar2.h()) {
                        this.P = null;
                    } else {
                        throw e2;
                    }
                }
                this.U = fMParser.E0();
                this.T = fq2VarY1.o();
                this.V = fMParser.D0();
                aVar2.close();
                aVar2.q();
                r90.b(this);
                this.p0 = Collections.unmodifiableMap(this.p0);
                this.o0 = Collections.unmodifiableMap(this.o0);
            } catch (TokenMgrError e3) {
                throw e3.toParseException(this);
            }
        } catch (ParseException e4) {
            e = e4;
            e.setTemplateName(d2());
            throw e;
        } catch (Throwable th2) {
            th = th2;
            reader = aVar2;
            reader.close();
            throw th;
        }
    }
}
