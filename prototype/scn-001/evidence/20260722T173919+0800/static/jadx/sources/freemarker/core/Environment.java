package freemarker.core;

import defpackage.aw1;
import defpackage.du3;
import defpackage.fj4;
import defpackage.hu3;
import defpackage.ij4;
import defpackage.iq3;
import defpackage.jt3;
import defpackage.ju3;
import defpackage.ku3;
import defpackage.lu3;
import defpackage.nt3;
import defpackage.nu3;
import defpackage.ot3;
import defpackage.ou3;
import defpackage.pt3;
import defpackage.qt3;
import defpackage.qu3;
import defpackage.rt3;
import defpackage.rz1;
import defpackage.st3;
import defpackage.ut3;
import defpackage.vk2;
import defpackage.vt3;
import freemarker.core.ReturnInstruction;
import freemarker.core.k;
import freemarker.core.s6;
import freemarker.core.s6.a;
import freemarker.core.z5;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.SimpleHash;
import freemarker.template.SimpleSequence;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.k;
import freemarker.template.utility.DateUtil;
import freemarker.template.utility.UndeclaredThrowableException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.Collator;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public final class Environment extends Configurable {
    private static final ThreadLocal I0 = new ThreadLocal();
    private static final rz1 J0 = rz1.j("freemarker.runtime");
    private static final rz1 K0 = rz1.j("freemarker.runtime.attempt");
    private static final DecimalFormat L0;
    private static final freemarker.template.l[] M0;
    private static final Writer N0;
    private ou3 A0;
    private int B0;
    private String C0;
    private String D0;
    private String E0;
    private boolean F0;
    private boolean G0;
    private IdentityHashMap<Object, Object> H0;
    private final freemarker.template.a N;
    private final boolean O;
    private final ut3 P;
    private w7[] Q;
    private int R;
    private final ArrayList S;
    private ju3 T;
    private Map<String, ju3> U;
    private nt3[] V;
    private HashMap<String, nt3>[] W;
    private Boolean X;
    private NumberFormat Y;
    private DateUtil.b Z;
    private Collator k0;
    private Writer n0;
    private s6.a o0;
    private q6 p0;
    private final Namespace q0;
    private Namespace r0;
    private Namespace s0;
    private HashMap<String, Namespace> t0;
    private Configurable u0;
    private boolean v0;
    private Throwable w0;
    private freemarker.template.l x0;
    private HashMap y0;
    private hu3 z0;

    private enum InitializationStatus {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZED,
        FAILED
    }

    class LazilyInitializedNamespace extends Namespace {
        private final Object customLookupCondition;
        private final String encoding;
        private final Locale locale;
        private InitializationStatus status;
        private final String templateName;

        /* synthetic */ LazilyInitializedNamespace(Environment environment, String str, a aVar) {
            this(str);
        }

        private void ensureInitializedRTE() {
            try {
                ensureInitializedTME();
            } catch (TemplateModelException e) {
                throw new RuntimeException(e.getMessage(), e.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ensureInitializedTME() throws TemplateModelException {
            InitializationStatus initializationStatus;
            InitializationStatus initializationStatus2 = this.status;
            InitializationStatus initializationStatus3 = InitializationStatus.INITIALIZED;
            if (initializationStatus2 == initializationStatus3 || initializationStatus2 == (initializationStatus = InitializationStatus.INITIALIZING)) {
                return;
            }
            if (initializationStatus2 == InitializationStatus.FAILED) {
                throw new TemplateModelException("Lazy initialization of the imported namespace for " + iq3.G(this.templateName) + " has already failed earlier; won't retry it.");
            }
            try {
                try {
                    this.status = initializationStatus;
                    initialize();
                    this.status = initializationStatus3;
                } catch (Exception e) {
                    throw new TemplateModelException("Lazy initialization of the imported namespace for " + iq3.G(this.templateName) + " has failed; see cause exception", e);
                }
            } catch (Throwable th) {
                if (this.status != InitializationStatus.INITIALIZED) {
                    this.status = InitializationStatus.FAILED;
                }
                throw th;
            }
        }

        private void initialize() throws TemplateException, IOException {
            setTemplate(Environment.this.N.t2(this.templateName, this.locale, this.customLookupCondition, this.encoding, true, false));
            Locale localeP = Environment.this.P();
            try {
                Environment.this.r1(this.locale);
                Environment.this.p3(this, getTemplate());
            } finally {
                Environment.this.r1(localeP);
            }
        }

        @Override // freemarker.template.SimpleHash
        public boolean containsKey(String str) {
            ensureInitializedRTE();
            return super.containsKey(str);
        }

        @Override // freemarker.template.SimpleHash
        protected Map copyMap(Map map) {
            ensureInitializedRTE();
            return super.copyMap(map);
        }

        @Override // freemarker.template.SimpleHash, defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            ensureInitializedTME();
            return super.get(str);
        }

        @Override // freemarker.core.Environment.Namespace
        public Template getTemplate() {
            ensureInitializedRTE();
            return super.getTemplate();
        }

        @Override // freemarker.template.SimpleHash, defpackage.ut3
        public boolean isEmpty() {
            ensureInitializedRTE();
            return super.isEmpty();
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.k
        public k.b keyValuePairIterator() {
            ensureInitializedRTE();
            return super.keyValuePairIterator();
        }

        @Override // freemarker.template.SimpleHash, defpackage.vt3
        public jt3 keys() {
            ensureInitializedRTE();
            return super.keys();
        }

        @Override // freemarker.template.SimpleHash
        public void put(String str, Object obj) {
            ensureInitializedRTE();
            super.put(str, obj);
        }

        @Override // freemarker.template.SimpleHash
        public void putAll(Map map) {
            ensureInitializedRTE();
            super.putAll(map);
        }

        @Override // freemarker.template.SimpleHash
        public void remove(String str) {
            ensureInitializedRTE();
            super.remove(str);
        }

        @Override // freemarker.template.SimpleHash, defpackage.vt3
        public int size() {
            ensureInitializedRTE();
            return super.size();
        }

        @Override // freemarker.template.SimpleHash
        public Map toMap() throws TemplateModelException {
            ensureInitializedTME();
            return super.toMap();
        }

        @Override // freemarker.template.SimpleHash
        public String toString() {
            ensureInitializedRTE();
            return super.toString();
        }

        @Override // freemarker.template.SimpleHash, defpackage.vt3
        public jt3 values() {
            ensureInitializedRTE();
            return super.values();
        }

        private LazilyInitializedNamespace(String str) {
            super(null);
            this.status = InitializationStatus.UNINITIALIZED;
            this.templateName = str;
            this.locale = Environment.this.P();
            this.encoding = Environment.this.w2();
            this.customLookupCondition = Environment.this.v2();
        }

        @Override // freemarker.template.SimpleHash
        public void put(String str, boolean z) {
            ensureInitializedRTE();
            super.put(str, z);
        }
    }

    class a implements aw1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f20965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ freemarker.template.l[] f20966b;

        a(List list, freemarker.template.l[] lVarArr) {
            this.f20965a = list;
            this.f20966b = lVarArr;
        }

        @Override // defpackage.aw1
        public Collection a() {
            return this.f20965a;
        }

        @Override // defpackage.aw1
        public freemarker.template.l b(String str) {
            int iIndexOf = this.f20965a.indexOf(str);
            if (iIndexOf != -1) {
                return this.f20966b[iIndexOf];
            }
            return null;
        }
    }

    class b implements vt3 {
        b() {
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            freemarker.template.l lVar = Environment.this.P.get(str);
            return lVar != null ? lVar : Environment.this.N.r2(str);
        }

        @Override // defpackage.ut3
        public boolean isEmpty() throws TemplateModelException {
            return false;
        }

        @Override // defpackage.vt3
        public jt3 keys() throws TemplateModelException {
            return ((vt3) Environment.this.P).keys();
        }

        @Override // defpackage.vt3
        public int size() throws TemplateModelException {
            return ((vt3) Environment.this.P).size();
        }

        @Override // defpackage.vt3
        public jt3 values() throws TemplateModelException {
            return ((vt3) Environment.this.P).values();
        }
    }

    class c implements ut3 {
        c() {
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            freemarker.template.l lVar = Environment.this.P.get(str);
            return lVar != null ? lVar : Environment.this.N.r2(str);
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return false;
        }
    }

    class d implements ut3 {
        d() {
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            freemarker.template.l lVar = Environment.this.s0.get(str);
            if (lVar == null) {
                lVar = Environment.this.P.get(str);
            }
            return lVar == null ? Environment.this.N.r2(str) : lVar;
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return false;
        }
    }

    static class e extends Writer {
        e() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            if (i2 > 0) {
                throw new IOException("This transform does not allow nested content.");
            }
        }
    }

    private static class f implements aw1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final freemarker.template.l f20972b;

        public f(String str, freemarker.template.l lVar) {
            this.f20971a = str;
            this.f20972b = lVar;
        }

        @Override // defpackage.aw1
        public Collection a() throws TemplateModelException {
            return Collections.singleton(this.f20971a);
        }

        @Override // defpackage.aw1
        public freemarker.template.l b(String str) throws TemplateModelException {
            if (str.equals(this.f20971a)) {
                return this.f20972b;
            }
            return null;
        }
    }

    final class g implements qt3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w7[] f20973a;

        /* synthetic */ g(Environment environment, w7[] w7VarArr, a aVar) {
            this(w7VarArr);
        }

        w7[] a() {
            return this.f20973a;
        }

        private g(w7[] w7VarArr) {
            this.f20973a = w7VarArr;
        }
    }

    static {
        DecimalFormat decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        L0 = decimalFormat;
        decimalFormat.setGroupingUsed(false);
        decimalFormat.setDecimalSeparatorAlwaysShown(false);
        M0 = new freemarker.template.l[0];
        N0 = new e();
    }

    private static boolean A3(Class cls) {
        return cls != Date.class && (cls == java.sql.Date.class || cls == Time.class || (cls != Timestamp.class && (java.sql.Date.class.isAssignableFrom(cls) || Time.class.isAssignableFrom(cls))));
    }

    private Object[] B3(hu3 hu3Var, String str, String str2) throws TemplateModelException {
        String str3;
        if (str != null) {
            str3 = str.length() > 0 ? " and namespace " : " and no namespace";
        } else {
            str = "";
            str3 = "";
        }
        return new Object[]{"No macro or directive is defined for node named ", new fj4(hu3Var.getNodeName()), str3, str, ", and there is no fallback handler called @", str2, " either."};
    }

    private static boolean C3(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    static void D3(w7[] w7VarArr, boolean z, Writer writer) {
        PrintWriter printWriter = (PrintWriter) (writer instanceof PrintWriter ? writer : null);
        try {
            if (w7VarArr == null) {
                writer.write("(The stack was empty)");
                if (printWriter != null) {
                    printWriter.println();
                    return;
                } else {
                    writer.write(10);
                    return;
                }
            }
            int length = w7VarArr.length;
            int i = (!z || length <= 10) ? length : 9;
            boolean z2 = false;
            boolean z3 = true;
            boolean z4 = z && i < length;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i2 < length) {
                w7 w7Var = w7VarArr[i2];
                boolean z5 = (i2 > 0 && (w7Var instanceof k)) || (i2 > 1 && (w7VarArr[i2 + (-1)] instanceof k));
                if (i5 >= i) {
                    i3++;
                } else if (z5 && z4) {
                    i4++;
                } else {
                    writer.write(i2 == 0 ? "\t- Failed at: " : z5 ? "\t~ Reached through: " : "\t- Reached through: ");
                    writer.write(q3(w7Var));
                    if (printWriter != null) {
                        printWriter.println();
                    } else {
                        writer.write(10);
                    }
                    i5++;
                }
                i2++;
            }
            if (i3 > 0) {
                writer.write("\t... (Had ");
                writer.write(String.valueOf(i3 + i4));
                writer.write(" more, hidden for tersenes)");
                z2 = true;
            }
            if (i4 > 0) {
                if (z2) {
                    writer.write(32);
                } else {
                    writer.write(9);
                }
                writer.write("(Hidden " + i4 + " \"~\" lines for terseness)");
                if (printWriter != null) {
                    printWriter.println();
                } else {
                    writer.write(10);
                }
            } else {
                z3 = z2;
            }
            if (z3) {
                if (printWriter != null) {
                    printWriter.println();
                } else {
                    writer.write(10);
                }
            }
        } catch (IOException e2) {
            J0.g("Failed to print FTL stack trace", e2);
        }
    }

    private void E3() {
        this.R--;
    }

    private void F3(w7 w7Var) {
        int i = this.R + 1;
        this.R = i;
        w7[] w7VarArr = this.Q;
        if (i > w7VarArr.length) {
            w7[] w7VarArr2 = new w7[i * 2];
            for (int i2 = 0; i2 < w7VarArr.length; i2++) {
                w7VarArr2[i2] = w7VarArr[i2];
            }
            this.Q = w7VarArr2;
            w7VarArr = w7VarArr2;
        }
        w7VarArr[i - 1] = w7Var;
    }

    private void G3(aw1 aw1Var) {
        if (this.p0 == null) {
            this.p0 = new q6();
        }
        this.p0.c(aw1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private freemarker.template.l H2(freemarker.core.Environment.Namespace r5, java.lang.String r6, java.lang.String r7) throws freemarker.template.TemplateException {
        /*
            r4 = this;
            r0 = 0
            if (r7 != 0) goto L14
            freemarker.template.l r5 = r5.get(r6)
            boolean r6 = r5 instanceof freemarker.core.s6
            if (r6 != 0) goto L11
            boolean r6 = r5 instanceof defpackage.qu3
            if (r6 != 0) goto L11
            goto La2
        L11:
            r0 = r5
            goto La2
        L14:
            freemarker.template.Template r1 = r5.getTemplate()
            java.lang.String r2 = r1.a2(r7)
            if (r2 != 0) goto L1f
            return r0
        L1f:
            int r3 = r2.length()
            if (r3 <= 0) goto L46
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r2)
            java.lang.String r1 = ":"
            r7.append(r1)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            freemarker.template.l r5 = r5.get(r6)
            boolean r6 = r5 instanceof freemarker.core.s6
            if (r6 != 0) goto L11
            boolean r6 = r5 instanceof defpackage.qu3
            if (r6 != 0) goto L11
            goto La2
        L46:
            int r2 = r7.length()
            if (r2 != 0) goto L69
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "N:"
            r2.append(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            freemarker.template.l r2 = r5.get(r2)
            boolean r3 = r2 instanceof freemarker.core.s6
            if (r3 != 0) goto L6a
            boolean r3 = r2 instanceof defpackage.qu3
            if (r3 != 0) goto L6a
        L69:
            r2 = r0
        L6a:
            java.lang.String r1 = r1.T1()
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L92
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r1 = "D:"
            r7.append(r1)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            freemarker.template.l r2 = r5.get(r7)
            boolean r7 = r2 instanceof freemarker.core.s6
            if (r7 != 0) goto L92
            boolean r7 = r2 instanceof defpackage.qu3
            if (r7 != 0) goto L92
            r2 = r0
        L92:
            if (r2 != 0) goto La1
            freemarker.template.l r5 = r5.get(r6)
            boolean r6 = r5 instanceof freemarker.core.s6
            if (r6 != 0) goto L11
            boolean r6 = r5 instanceof defpackage.qu3
            if (r6 != 0) goto L11
            goto La2
        La1:
            r0 = r2
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.Environment.H2(freemarker.core.Environment$Namespace, java.lang.String, java.lang.String):freemarker.template.l");
    }

    private freemarker.template.l I2(String str, String str2, int i) throws TemplateException {
        int size = this.A0.size();
        freemarker.template.l lVarH2 = null;
        while (i < size) {
            try {
                lVarH2 = H2((Namespace) this.A0.get(i), str, str2);
                if (lVarH2 != null) {
                    break;
                }
                i++;
            } catch (ClassCastException unused) {
                throw new _MiscTemplateException(this, "A \"using\" clause should contain a sequence of namespaces or strings that indicate the location of importable macro libraries.");
            }
        }
        if (lVarH2 != null) {
            this.B0 = i + 1;
            this.C0 = str;
            this.D0 = str2;
        }
        return lVarH2;
    }

    private final freemarker.template.l J2(String str) throws TemplateModelException {
        q6 q6Var = this.p0;
        if (q6Var != null) {
            for (int iD = q6Var.d() - 1; iD >= 0; iD--) {
                freemarker.template.l lVarB = this.p0.a(iD).b(str);
                if (lVarB != null) {
                    return lVarB;
                }
            }
        }
        s6.a aVar = this.o0;
        if (aVar == null) {
            return null;
        }
        return aVar.b(str);
    }

    static void K3(Environment environment) {
        I0.set(environment);
    }

    private nt3 Q2(int i, boolean z, boolean z2) throws TemplateValueFormatException {
        String strH0;
        if (i == 0) {
            throw new UnknownDateTypeFormattingUnsupportedException();
        }
        int iV2 = V2(i, z2, z);
        nt3[] nt3VarArr = this.V;
        if (nt3VarArr == null) {
            nt3VarArr = new nt3[16];
            this.V = nt3VarArr;
        }
        nt3 nt3Var = nt3VarArr[iV2];
        if (nt3Var != null) {
            return nt3Var;
        }
        if (i == 1) {
            strH0 = h0();
        } else if (i == 2) {
            strH0 = J();
        } else {
            if (i != 3) {
                throw new IllegalArgumentException("Invalid date type enum: " + Integer.valueOf(i));
            }
            strH0 = K();
        }
        nt3 nt3VarU2 = U2(strH0, i, z, z2, false);
        nt3VarArr[iV2] = nt3VarU2;
        return nt3VarU2;
    }

    private void Q3(s6.a aVar, s6 s6Var, Map map, List<? extends f5> list) throws TemplateException {
        String strT0 = s6Var.t0();
        SimpleSequence simpleSequence = null;
        SimpleHash simpleHash = null;
        if (map != null) {
            if (strT0 != null) {
                SimpleHash simpleHash2 = new SimpleHash((freemarker.template.h) null);
                aVar.f(strT0, simpleHash2);
                simpleHash = simpleHash2;
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                boolean zV0 = s6Var.v0(str);
                if (!zV0 && strT0 == null) {
                    Object[] objArr = new Object[5];
                    objArr[0] = s6Var.w0() ? "Function " : "Macro ";
                    objArr[1] = new fj4(s6Var.u0());
                    objArr[2] = " has no parameter with name ";
                    objArr[3] = new fj4(str);
                    objArr[4] = ".";
                    throw new _MiscTemplateException(this, objArr);
                }
                freemarker.template.l lVarK = ((f5) entry.getValue()).K(this);
                if (zV0) {
                    aVar.f(str, lVarK);
                } else {
                    simpleHash.put(str, lVarK);
                }
            }
            return;
        }
        if (list != null) {
            if (strT0 != null) {
                SimpleSequence simpleSequence2 = new SimpleSequence((freemarker.template.h) null);
                aVar.f(strT0, simpleSequence2);
                simpleSequence = simpleSequence2;
            }
            String[] strArrS0 = s6Var.s0();
            int size = list.size();
            if (strArrS0.length >= size || strT0 != null) {
                for (int i = 0; i < size; i++) {
                    freemarker.template.l lVarK2 = list.get(i).K(this);
                    try {
                        if (i < strArrS0.length) {
                            aVar.f(strArrS0[i], lVarK2);
                        } else {
                            simpleSequence.add(lVarK2);
                        }
                    } catch (RuntimeException e2) {
                        throw new _MiscTemplateException(e2, this);
                    }
                }
                return;
            }
            Object[] objArr2 = new Object[7];
            objArr2[0] = s6Var.w0() ? "Function " : "Macro ";
            objArr2[1] = new fj4(s6Var.u0());
            objArr2[2] = " only accepts ";
            objArr2[3] = new ij4(strArrS0.length);
            objArr2[4] = " parameters, but got ";
            objArr2[5] = new ij4(size);
            objArr2[6] = ".";
            throw new _MiscTemplateException(this, objArr2);
        }
    }

    static void R1(w7 w7Var, StringBuilder sb) {
        sb.append(k8.y(w7Var.P(), 40));
        sb.append("  [");
        s6 s6VarP2 = p2(w7Var);
        if (s6VarP2 != null) {
            sb.append(k8.e(s6VarP2, w7Var.f21203c, w7Var.f21202b));
        } else {
            sb.append(k8.f(w7Var.y(), w7Var.f21203c, w7Var.f21202b));
        }
        sb.append("]");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private defpackage.nt3 U2(java.lang.String r9, int r10, boolean r11, boolean r12, boolean r13) throws freemarker.core.TemplateValueFormatException {
        /*
            r8 = this;
            java.util.HashMap<java.lang.String, nt3>[] r0 = r8.W
            r1 = 0
            if (r0 != 0) goto Ld
            if (r13 == 0) goto L2c
            r0 = 16
            java.util.HashMap[] r0 = new java.util.HashMap[r0]
            r8.W = r0
        Ld:
            int r2 = r8.V2(r10, r12, r11)
            r3 = r0[r2]
            if (r3 != 0) goto L22
            if (r13 == 0) goto L20
            java.util.HashMap r3 = new java.util.HashMap
            r4 = 4
            r3.<init>(r4)
            r0[r2] = r3
            goto L29
        L20:
            r1 = r3
            goto L2c
        L22:
            java.lang.Object r0 = r3.get(r9)
            r1 = r0
            nt3 r1 = (defpackage.nt3) r1
        L29:
            if (r1 == 0) goto L20
            return r1
        L2c:
            java.util.Locale r5 = r8.P()
            if (r11 == 0) goto L37
            java.util.TimeZone r11 = r8.c0()
            goto L3b
        L37:
            java.util.TimeZone r11 = r8.i0()
        L3b:
            r6 = r11
            r2 = r8
            r3 = r9
            r4 = r10
            r7 = r12
            nt3 r10 = r2.W2(r3, r4, r5, r6, r7)
            if (r13 == 0) goto L49
            r1.put(r9, r10)
        L49:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.Environment.U2(java.lang.String, int, boolean, boolean, boolean):nt3");
    }

    private boolean U3(boolean z) {
        return z && !z3();
    }

    private z5.a V1(String str) {
        q6 q6VarA2 = A2();
        if (q6VarA2 == null) {
            return null;
        }
        for (int iD = q6VarA2.d() - 1; iD >= 0; iD--) {
            aw1 aw1VarA = q6VarA2.a(iD);
            if ((aw1VarA instanceof z5.a) && (str == null || ((z5.a) aw1VarA).i(str))) {
                return (z5.a) aw1VarA;
            }
        }
        return null;
    }

    private int V2(int i, boolean z, boolean z2) {
        return i + (z ? 4 : 0) + (z2 ? 8 : 0);
    }

    private nt3 W2(String str, int i, Locale locale, TimeZone timeZone, boolean z) throws TemplateValueFormatException {
        ot3 ot3VarD;
        int length = str.length();
        char cCharAt = length != 0 ? str.charAt(0) : (char) 0;
        if (cCharAt == 'x' && length > 1 && str.charAt(1) == 's') {
            ot3VarD = h8.f21068c;
        } else if (cCharAt == 'i' && length > 2 && str.charAt(1) == 's' && str.charAt(2) == 'o') {
            ot3VarD = r5.f21156c;
        } else if (cCharAt == '@' && length > 1 && ((x3() || n0()) && Character.isLetter(str.charAt(1)))) {
            int i2 = 1;
            while (i2 < length) {
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == ' ' || cCharAt2 == '_') {
                    break;
                }
                i2++;
            }
            String strSubstring = str.substring(1, i2);
            str = i2 < length ? str.substring(i2 + 1) : "";
            ot3VarD = D(strSubstring);
            if (ot3VarD == null) {
                throw new UndefinedCustomFormatException("No custom date format was defined with name " + iq3.G(strSubstring));
            }
        } else {
            ot3VarD = b6.f21025a;
        }
        return ot3VarD.a(str, i, locale, timeZone, z, this);
    }

    private ju3 e3(String str, boolean z) throws TemplateValueFormatException {
        Map<String, ju3> map = this.U;
        if (map != null) {
            ju3 ju3Var = map.get(str);
            if (ju3Var != null) {
                return ju3Var;
            }
        } else if (z) {
            this.U = new HashMap();
        }
        ju3 ju3VarF3 = f3(str, P());
        if (z) {
            this.U.put(str, ju3VarF3);
        }
        return ju3VarF3;
    }

    public static Environment f2() {
        return (Environment) I0.get();
    }

    private ju3 f3(String str, Locale locale) throws TemplateValueFormatException {
        int length = str.length();
        if (length <= 1 || str.charAt(0) != '@' || ((!x3() && !n0()) || !Character.isLetter(str.charAt(1)))) {
            return d6.f21037a.a(str, locale, this);
        }
        int i = 1;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ' ' || cCharAt == '_') {
                break;
            }
            i++;
        }
        String strSubstring = str.substring(1, i);
        String strSubstring2 = i < length ? str.substring(i + 1) : "";
        ku3 ku3VarG = G(strSubstring);
        if (ku3VarG != null) {
            return ku3VarG.a(strSubstring2, locale, this);
        }
        throw new UndefinedCustomFormatException("No custom number format was defined with name " + iq3.G(strSubstring));
    }

    private void i3(TemplateException templateException) throws TemplateException {
        if ((templateException instanceof TemplateModelException) && ((TemplateModelException) templateException).getReplaceWithCause() && (templateException.getCause() instanceof TemplateException)) {
            templateException = (TemplateException) templateException.getCause();
        }
        if (this.w0 == templateException) {
            throw templateException;
        }
        this.w0 = templateException;
        if (Q()) {
            rz1 rz1Var = J0;
            if (rz1Var.q() && !y3()) {
                rz1Var.g("Error executing FreeMarker template", templateException);
            }
        }
        try {
            if (templateException instanceof StopException) {
                throw templateException;
            }
            g0().a(templateException, this, this.n0);
        } catch (TemplateException e2) {
            if (y3()) {
                t().a(templateException, this);
            }
            throw e2;
        }
    }

    private Namespace k3(String str, Template template, String str2) throws TemplateException, IOException {
        String strA;
        boolean z;
        if (template != null) {
            strA = template.W1();
            z = false;
        } else {
            strA = freemarker.cache.f.a(e2().w2(), str);
            z = true;
        }
        if (this.t0 == null) {
            this.t0 = new HashMap<>();
        }
        Namespace namespace = this.t0.get(strA);
        if (namespace != null) {
            if (str2 != null) {
                S3(str2, namespace);
                if (x3() && this.r0 == this.q0) {
                    this.s0.put(str2, namespace);
                }
            }
            if (!z && (namespace instanceof LazilyInitializedNamespace)) {
                ((LazilyInitializedNamespace) namespace).ensureInitializedTME();
            }
        } else {
            Namespace lazilyInitializedNamespace = z ? new LazilyInitializedNamespace(this, strA, null) : new Namespace(template);
            this.t0.put(strA, lazilyInitializedNamespace);
            if (str2 != null) {
                S3(str2, lazilyInitializedNamespace);
                if (this.r0 == this.q0) {
                    this.s0.put(str2, lazilyInitializedNamespace);
                }
            }
            if (!z) {
                p3(lazilyInitializedNamespace, template);
            }
        }
        return this.t0.get(strA);
    }

    private static s6 p2(w7 w7Var) {
        while (w7Var != null) {
            if (w7Var instanceof s6) {
                return (s6) w7Var;
            }
            w7Var = w7Var.Z();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3(Namespace namespace, Template template) throws TemplateException, IOException {
        Namespace namespace2 = this.r0;
        this.r0 = namespace;
        Writer writer = this.n0;
        this.n0 = vk2.f27142a;
        try {
            o3(template);
        } finally {
            this.n0 = writer;
            this.r0 = namespace2;
        }
    }

    static String q3(w7 w7Var) {
        StringBuilder sb = new StringBuilder();
        R1(w7Var, sb);
        return sb.toString();
    }

    private void t3(s6 s6Var, Map map, List<? extends f5> list, List<f5> list2, z7 z7Var) throws Throwable {
        boolean z;
        if (s6Var == s6.o) {
            return;
        }
        boolean z2 = true;
        if (this.O) {
            z = false;
        } else {
            F3(s6Var);
            z = true;
        }
        try {
            s6Var.getClass();
            s6.a aVar = s6Var.new a(this, z7Var, list2);
            Q3(aVar, s6Var, map, list);
            if (z) {
                z2 = z;
            } else {
                F3(s6Var);
            }
            try {
                s6.a aVar2 = this.o0;
                this.o0 = aVar;
                q6 q6Var = this.p0;
                this.p0 = null;
                Namespace namespace = this.r0;
                this.r0 = (Namespace) this.y0.get(s6Var);
                try {
                    try {
                        try {
                            aVar.e(this);
                            X3(s6Var.L());
                            this.o0 = aVar2;
                            this.p0 = q6Var;
                        } catch (TemplateException e2) {
                            i3(e2);
                            this.o0 = aVar2;
                            this.p0 = q6Var;
                        }
                    } catch (Throwable th) {
                        this.o0 = aVar2;
                        this.p0 = q6Var;
                        this.r0 = namespace;
                        throw th;
                    }
                } catch (ReturnInstruction.Return unused) {
                    this.o0 = aVar2;
                    this.p0 = q6Var;
                }
                this.r0 = namespace;
                if (z2) {
                    E3();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
                if (z) {
                    E3();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object v2() {
        return M2().S1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String w2() {
        String strU1 = M2().U1();
        return strU1 == null ? this.N.k2(P()) : strU1;
    }

    private boolean w3() {
        return this.N.n().intValue() < freemarker.template.n.e;
    }

    q6 A2() {
        return this.p0;
    }

    public freemarker.template.l B2(String str) throws TemplateModelException {
        freemarker.template.l lVarJ2 = J2(str);
        if (lVarJ2 != b7.f21031a) {
            return lVarJ2;
        }
        return null;
    }

    @Override // freemarker.core.Configurable
    public void C1(st3 st3Var) {
        super.C1(st3Var);
        this.w0 = null;
    }

    Namespace C2(s6 s6Var) {
        return (Namespace) this.y0.get(s6Var);
    }

    @Override // freemarker.core.Configurable
    public void D1(String str) {
        String strH0 = h0();
        super.D1(str);
        if (str.equals(strH0) || this.V == null) {
            return;
        }
        for (int i = 0; i < 16; i += 4) {
            this.V[i + 1] = null;
        }
    }

    public Namespace D2() {
        return this.q0;
    }

    @Override // freemarker.core.Configurable
    public void E1(TimeZone timeZone) {
        TimeZone timeZoneI0 = i0();
        super.E1(timeZone);
        if (timeZone.equals(timeZoneI0)) {
            return;
        }
        if (this.V != null) {
            for (int i = 0; i < 8; i++) {
                nt3 nt3Var = this.V[i];
                if (nt3Var != null && nt3Var.e()) {
                    this.V[i] = null;
                }
            }
        }
        if (this.W != null) {
            for (int i2 = 0; i2 < 8; i2++) {
                this.W[i2] = null;
            }
        }
        this.X = null;
    }

    public Template E2() {
        return this.q0.getTemplate();
    }

    public String F2(String str) {
        return this.r0.getTemplate().X1(str);
    }

    @Override // freemarker.core.Configurable
    public void G1(String str) {
        this.F0 = false;
        super.G1(str);
    }

    freemarker.template.l G2(hu3 hu3Var) throws TemplateException {
        String nodeName = hu3Var.getNodeName();
        if (nodeName == null) {
            throw new _MiscTemplateException(this, "Node name is null.");
        }
        freemarker.template.l lVarI2 = I2(nodeName, hu3Var.l(), 0);
        if (lVarI2 != null) {
            return lVarI2;
        }
        String nodeType = hu3Var.getNodeType();
        if (nodeType == null) {
            nodeType = "default";
        }
        return I2("@" + nodeType, null, 0);
    }

    void H3(hu3 hu3Var, ou3 ou3Var) throws TemplateException, IOException {
        if (hu3Var == null && (hu3Var = k2()) == null) {
            throw new _TemplateModelException("The target node of recursion is missing or null.");
        }
        ou3 childNodes = hu3Var.getChildNodes();
        if (childNodes == null) {
            return;
        }
        int size = childNodes.size();
        for (int i = 0; i < size; i++) {
            hu3 hu3Var2 = (hu3) childNodes.get(i);
            if (hu3Var2 != null) {
                v3(hu3Var2, ou3Var);
            }
        }
    }

    void I3(w7 w7Var) {
        this.Q[this.R - 1] = w7Var;
    }

    public String J3(String str) throws MalformedTemplateNameException {
        return freemarker.cache.f.b(this.N.w2(), str);
    }

    public Writer K2() {
        return this.n0;
    }

    public String L2(String str) {
        return this.r0.getTemplate().a2(str);
    }

    public Object L3(Object obj, Object obj2) {
        IdentityHashMap<Object, Object> identityHashMap = this.H0;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap<>();
            this.H0 = identityHashMap;
        }
        return identityHashMap.put(obj, obj2);
    }

    @Deprecated
    public Template M2() {
        return (Template) a0();
    }

    boolean M3(boolean z) {
        boolean z2 = this.G0;
        this.G0 = z;
        return z2;
    }

    Template N2() {
        Template template = (Template) this.u0;
        return template != null ? template : M2();
    }

    public void N3(String str, freemarker.template.l lVar) {
        this.s0.put(str, lVar);
    }

    public nt3 O2(int i, Class<? extends Date> cls) throws TemplateValueFormatException {
        boolean zA3 = A3(cls);
        return Q2(i, U3(zA3), zA3);
    }

    void O3(freemarker.template.l lVar) {
        this.x0 = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    defpackage.nt3 P2(int r9, java.lang.Class<? extends java.util.Date> r10, freemarker.core.f5 r11, boolean r12) throws freemarker.template.TemplateException {
        /*
            r8 = this;
            nt3 r9 = r8.O2(r9, r10)     // Catch: freemarker.core.TemplateValueFormatException -> L5 freemarker.core.UnknownDateTypeFormattingUnsupportedException -> L66
            return r9
        L5:
            r10 = move-exception
            r11 = 3
            r0 = 2
            r1 = 1
            if (r9 == r1) goto L21
            if (r9 == r0) goto L1a
            if (r9 == r11) goto L13
            java.lang.String r9 = "???"
            r2 = r9
            goto L2a
        L13:
            java.lang.String r9 = r8.K()
            java.lang.String r2 = "datetime_format"
            goto L27
        L1a:
            java.lang.String r9 = r8.J()
            java.lang.String r2 = "date_format"
            goto L27
        L21:
            java.lang.String r9 = r8.h0()
            java.lang.String r2 = "time_format"
        L27:
            r7 = r2
            r2 = r9
            r9 = r7
        L2a:
            freemarker.core.j8 r3 = new freemarker.core.j8
            r4 = 6
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "The value of the \""
            r6 = 0
            r4[r6] = r5
            r4[r1] = r9
            java.lang.String r9 = "\" FreeMarker configuration setting is a malformed date/time/datetime format string: "
            r4[r0] = r9
            fj4 r9 = new fj4
            r9.<init>(r2)
            r4[r11] = r9
            r9 = 4
            java.lang.String r11 = ". Reason given: "
            r4[r9] = r11
            r9 = 5
            java.lang.String r11 = r10.getMessage()
            r4[r9] = r11
            r3.<init>(r4)
            if (r12 == 0) goto L5c
            freemarker.core._TemplateModelException r9 = new freemarker.core._TemplateModelException
            java.lang.Object[] r11 = new java.lang.Object[r1]
            r11[r6] = r3
            r9.<init>(r10, r11)
            goto L65
        L5c:
            freemarker.core._MiscTemplateException r9 = new freemarker.core._MiscTemplateException
            java.lang.Object[] r11 = new java.lang.Object[r1]
            r11[r6] = r3
            r9.<init>(r10, r11)
        L65:
            throw r9
        L66:
            r9 = move-exception
            freemarker.core._TemplateModelException r9 = freemarker.core.k8.n(r11, r9)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.Environment.P2(int, java.lang.Class, freemarker.core.f5, boolean):nt3");
    }

    public void P3(String str, freemarker.template.l lVar) {
        s6.a aVar = this.o0;
        if (aVar == null) {
            throw new IllegalStateException("Not executing macro body");
        }
        aVar.f(str, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    nt3 R2(pt3 pt3Var, f5 f5Var, boolean z) throws TemplateException {
        return P2(pt3Var.i(), d5.o(pt3Var, f5Var).getClass(), f5Var, z);
    }

    public void R3(Writer writer) {
        this.n0 = writer;
    }

    freemarker.template.l S1(f5 f5Var, String str, freemarker.template.l lVar) throws TemplateException {
        G3(new f(str, lVar));
        try {
            return f5Var.K(this);
        } finally {
            this.p0.b();
        }
    }

    public nt3 S2(String str, int i, Class<? extends Date> cls) throws TemplateValueFormatException {
        boolean zA3 = A3(cls);
        return U2(str, i, U3(zA3), zA3, true);
    }

    public void S3(String str, freemarker.template.l lVar) {
        this.r0.put(str, lVar);
    }

    void T1() throws Throwable {
        freemarker.template.l lVarI2 = I2(this.C0, this.D0, this.B0);
        if (lVarI2 instanceof s6) {
            s3((s6) lVarI2, null, null, null, null);
        } else if (lVarI2 instanceof qu3) {
            a4(null, (qu3) lVarI2, null);
        }
    }

    nt3 T2(String str, int i, Class<? extends Date> cls, f5 f5Var, f5 f5Var2, boolean z) throws TemplateException {
        try {
            return S2(str, i, cls);
        } catch (UnknownDateTypeFormattingUnsupportedException e2) {
            throw k8.n(f5Var, e2);
        } catch (TemplateValueFormatException e3) {
            j8 j8VarB = new j8("Can't create date/time/datetime format based on format string ", new fj4(str), ". Reason given: ", e3.getMessage()).b(f5Var2);
            if (z) {
                throw new _TemplateModelException(e3, j8VarB);
            }
            throw new _MiscTemplateException(e3, j8VarB);
        }
    }

    boolean T3(Class cls) {
        return (cls == Date.class || z3() || !A3(cls)) ? false : true;
    }

    z5.a U1() {
        return V1(null);
    }

    public String V3(String str, String str2) throws MalformedTemplateNameException {
        return (z0() || str == null) ? str2 : freemarker.cache.f.c(this.N.w2(), str, str2);
    }

    z5.a W1(String str) {
        return V1(str);
    }

    void W3(w7 w7Var) throws TemplateException, IOException {
        F3(w7Var);
        try {
            try {
                w7[] w7VarArrF = w7Var.F(this);
                if (w7VarArrF != null) {
                    for (w7 w7Var2 : w7VarArrF) {
                        if (w7Var2 == null) {
                            break;
                        }
                        W3(w7Var2);
                    }
                }
            } catch (TemplateException e2) {
                i3(e2);
            }
        } finally {
            E3();
        }
    }

    String X1(pt3 pt3Var, f5 f5Var, boolean z) throws TemplateException {
        nt3 nt3VarR2 = R2(pt3Var, f5Var, z);
        try {
            return d5.b(nt3VarR2.c(pt3Var));
        } catch (TemplateValueFormatException e2) {
            throw k8.l(nt3VarR2, f5Var, e2, z);
        }
    }

    public Template X2(String str) throws IOException {
        return Y2(str, null, true);
    }

    final void X3(w7[] w7VarArr) throws TemplateException, IOException {
        if (w7VarArr == null) {
            return;
        }
        for (w7 w7Var : w7VarArr) {
            if (w7Var == null) {
                return;
            }
            F3(w7Var);
            try {
                try {
                    w7[] w7VarArrF = w7Var.F(this);
                    if (w7VarArrF != null) {
                        for (w7 w7Var2 : w7VarArrF) {
                            if (w7Var2 == null) {
                                break;
                            }
                            W3(w7Var2);
                        }
                    }
                } catch (TemplateException e2) {
                    i3(e2);
                }
            } finally {
                E3();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    String Y1(pt3 pt3Var, String str, f5 f5Var, f5 f5Var2, boolean z) throws TemplateException {
        nt3 nt3VarT2 = T2(str, pt3Var.i(), d5.o(pt3Var, f5Var).getClass(), f5Var, f5Var2, z);
        try {
            return d5.b(nt3VarT2.c(pt3Var));
        } catch (TemplateValueFormatException e2) {
            throw k8.l(nt3VarT2, f5Var, e2, z);
        }
    }

    public Template Y2(String str, String str2, boolean z) throws IOException {
        return Z2(str, str2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void Y3(w7[] w7VarArr, rt3 rt3Var, Map map, List list) throws TemplateException, IOException {
        g gVar = w7VarArr != null ? new g(this, w7VarArr, 0 == true ? 1 : 0) : null;
        freemarker.template.l[] lVarArr = (list == null || list.isEmpty()) ? M0 : new freemarker.template.l[list.size()];
        if (lVarArr.length > 0) {
            G3(new a(list, lVarArr));
        }
        try {
            try {
                try {
                    try {
                        try {
                            rt3Var.c(this, map, lVarArr, gVar);
                        } catch (TemplateException e2) {
                            throw e2;
                        }
                    } catch (FlowControlException e3) {
                        throw e3;
                    }
                } catch (IOException e4) {
                    throw e4;
                }
            } catch (Exception e5) {
                if (d5.s(e5, this)) {
                    throw new _MiscTemplateException(e5, this, "Directive has thrown an unchecked exception; see the cause exception.");
                }
                if (!(e5 instanceof RuntimeException)) {
                    throw new UndeclaredThrowableException(e5);
                }
                throw ((RuntimeException) e5);
            }
        } finally {
            if (lVarArr.length > 0) {
                this.p0.b();
            }
        }
    }

    String Z1(lu3 lu3Var, ju3 ju3Var, f5 f5Var, boolean z) throws TemplateException {
        try {
            return d5.b(ju3Var.c(lu3Var));
        } catch (TemplateValueFormatException e2) {
            throw k8.m(ju3Var, f5Var, e2, z);
        }
    }

    public Template Z2(String str, String str2, boolean z, boolean z2) throws IOException {
        freemarker.template.a aVar = this.N;
        Locale localeP = P();
        Object objV2 = v2();
        if (str2 == null) {
            str2 = w2();
        }
        return aVar.t2(str, localeP, objV2, str2, z, z2);
    }

    final void Z3(w7[] w7VarArr, Writer writer) throws TemplateException, IOException {
        Writer writer2 = this.n0;
        this.n0 = writer;
        try {
            X3(w7VarArr);
        } finally {
            this.n0 = writer2;
        }
    }

    String a2(lu3 lu3Var, f5 f5Var, boolean z) throws TemplateException {
        return Z1(lu3Var, b3(f5Var, z), f5Var, z);
    }

    public ju3 a3() throws TemplateValueFormatException {
        ju3 ju3Var = this.T;
        if (ju3Var != null) {
            return ju3Var;
        }
        ju3 ju3VarE3 = e3(X(), false);
        this.T = ju3VarE3;
        return ju3VarE3;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a4(freemarker.core.w7[] r4, defpackage.qu3 r5, java.util.Map r6) throws freemarker.template.TemplateException, java.io.IOException {
        /*
            r3 = this;
            java.io.Writer r0 = r3.n0     // Catch: freemarker.template.TemplateException -> L7d
            java.io.Writer r5 = r5.a(r0, r6)     // Catch: freemarker.template.TemplateException -> L7d
            if (r5 != 0) goto La
            java.io.Writer r5 = freemarker.core.Environment.N0     // Catch: freemarker.template.TemplateException -> L7d
        La:
            boolean r6 = r5 instanceof defpackage.a04     // Catch: freemarker.template.TemplateException -> L7d
            if (r6 == 0) goto L12
            r6 = r5
            a04 r6 = (defpackage.a04) r6     // Catch: freemarker.template.TemplateException -> L7d
            goto L13
        L12:
            r6 = 0
        L13:
            java.io.Writer r0 = r3.n0     // Catch: freemarker.template.TemplateException -> L7d
            r3.n0 = r5     // Catch: freemarker.template.TemplateException -> L7d
            if (r6 == 0) goto L1f
            int r1 = r6.onStart()     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L2a
        L1f:
            r3.X3(r4)     // Catch: java.lang.Throwable -> L32
            if (r6 == 0) goto L2a
            int r1 = r6.a()     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L1f
        L2a:
            r3.n0 = r0     // Catch: freemarker.template.TemplateException -> L7d
            if (r0 == r5) goto L81
        L2e:
            r5.close()     // Catch: freemarker.template.TemplateException -> L7d
            goto L81
        L32:
            r4 = move-exception
            if (r6 == 0) goto L51
            boolean r1 = r4 instanceof freemarker.core.FlowControlException     // Catch: java.lang.Throwable -> L52 java.lang.Error -> L6e java.io.IOException -> L70 freemarker.template.TemplateException -> L72
            if (r1 == 0) goto L49
            freemarker.template.a r1 = r3.e2()     // Catch: java.lang.Throwable -> L52 java.lang.Error -> L6e java.io.IOException -> L70 freemarker.template.TemplateException -> L72
            freemarker.template.Version r1 = r1.n()     // Catch: java.lang.Throwable -> L52 java.lang.Error -> L6e java.io.IOException -> L70 freemarker.template.TemplateException -> L72
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L52 java.lang.Error -> L6e java.io.IOException -> L70 freemarker.template.TemplateException -> L72
            int r2 = freemarker.template.n.j     // Catch: java.lang.Throwable -> L52 java.lang.Error -> L6e java.io.IOException -> L70 freemarker.template.TemplateException -> L72
            if (r1 >= r2) goto L51
        L49:
            r6.onError(r4)     // Catch: java.lang.Throwable -> L52 java.lang.Error -> L6e java.io.IOException -> L70 freemarker.template.TemplateException -> L72
            r3.n0 = r0     // Catch: freemarker.template.TemplateException -> L7d
            if (r0 == r5) goto L81
            goto L2e
        L51:
            throw r4     // Catch: java.lang.Throwable -> L52 java.lang.Error -> L6e java.io.IOException -> L70 freemarker.template.TemplateException -> L72
        L52:
            r4 = move-exception
            boolean r6 = freemarker.core.d5.s(r4, r3)     // Catch: java.lang.Throwable -> L74
            if (r6 != 0) goto L66
            boolean r6 = r4 instanceof java.lang.RuntimeException     // Catch: java.lang.Throwable -> L74
            if (r6 == 0) goto L60
            java.lang.RuntimeException r4 = (java.lang.RuntimeException) r4     // Catch: java.lang.Throwable -> L74
            throw r4     // Catch: java.lang.Throwable -> L74
        L60:
            freemarker.template.utility.UndeclaredThrowableException r6 = new freemarker.template.utility.UndeclaredThrowableException     // Catch: java.lang.Throwable -> L74
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L74
            throw r6     // Catch: java.lang.Throwable -> L74
        L66:
            freemarker.core._MiscTemplateException r6 = new freemarker.core._MiscTemplateException     // Catch: java.lang.Throwable -> L74
            java.lang.String r1 = "Transform has thrown an unchecked exception; see the cause exception."
            r6.<init>(r4, r3, r1)     // Catch: java.lang.Throwable -> L74
            throw r6     // Catch: java.lang.Throwable -> L74
        L6e:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L74
        L70:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L74
        L72:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L74
        L74:
            r4 = move-exception
            r3.n0 = r0     // Catch: freemarker.template.TemplateException -> L7d
            if (r0 == r5) goto L7c
            r5.close()     // Catch: freemarker.template.TemplateException -> L7d
        L7c:
            throw r4     // Catch: freemarker.template.TemplateException -> L7d
        L7d:
            r4 = move-exception
            r3.i3(r4)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.Environment.a4(freemarker.core.w7[], qu3, java.util.Map):void");
    }

    String b2(Number number, i iVar, f5 f5Var) throws _MiscTemplateException, TemplateModelException {
        try {
            return iVar.e(number);
        } catch (UnformattableValueException e2) {
            throw new _MiscTemplateException(f5Var, e2, this, "Failed to format number with ", new fj4(iVar.a()), ": ", e2.getMessage());
        }
    }

    ju3 b3(f5 f5Var, boolean z) throws TemplateException {
        try {
            return a3();
        } catch (TemplateValueFormatException e2) {
            j8 j8VarB = new j8("Failed to get number format object for the current number format string, ", new fj4(X()), ": ", e2.getMessage()).b(f5Var);
            if (z) {
                throw new _TemplateModelException(e2, this, j8VarB);
            }
            throw new _MiscTemplateException(e2, this, j8VarB);
        }
    }

    void b4(freemarker.core.g gVar, w7 w7Var, l7 l7Var) throws TemplateException, IOException {
        Writer writer = this.n0;
        StringWriter stringWriter = new StringWriter();
        this.n0 = stringWriter;
        boolean zM3 = M3(false);
        boolean z = this.v0;
        try {
            this.v0 = true;
            W3(w7Var);
            this.v0 = z;
            M3(zM3);
            this.n0 = writer;
            e = null;
        } catch (TemplateException e2) {
            e = e2;
            this.v0 = z;
            M3(zM3);
            this.n0 = writer;
        } catch (Throwable th) {
            this.v0 = z;
            M3(zM3);
            this.n0 = writer;
            throw th;
        }
        if (e == null) {
            this.n0.write(stringWriter.toString());
            return;
        }
        rz1 rz1Var = K0;
        if (rz1Var.p()) {
            rz1Var.d("Error in attempt block " + gVar.x(), e);
        }
        try {
            this.S.add(e);
            W3(l7Var);
        } finally {
            ArrayList arrayList = this.S;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public NumberFormat c2() {
        if (this.Y == null) {
            this.Y = (DecimalFormat) L0.clone();
        }
        return this.Y;
    }

    public ju3 c3(String str) throws TemplateValueFormatException {
        return e3(str, true);
    }

    boolean c4(z5.a aVar) throws TemplateException, IOException {
        G3(aVar);
        try {
            try {
                return aVar.c(this);
            } catch (TemplateException e2) {
                i3(e2);
                this.p0.b();
                return true;
            }
        } finally {
            this.p0.b();
        }
    }

    Collator d2() {
        if (this.k0 == null) {
            this.k0 = Collator.getInstance(P());
        }
        return this.k0;
    }

    ju3 d3(String str, f5 f5Var, boolean z) throws TemplateException {
        try {
            return c3(str);
        } catch (TemplateValueFormatException e2) {
            j8 j8VarB = new j8("Failed to get number format object for the ", new fj4(str), " number format string: ", e2.getMessage()).b(f5Var);
            if (z) {
                throw new _TemplateModelException(e2, this, j8VarB);
            }
            throw new _MiscTemplateException(e2, this, j8VarB);
        }
    }

    void d4(s6 s6Var) {
        this.y0.put(s6Var, this.r0);
        this.r0.put(s6Var.u0(), s6Var);
    }

    public freemarker.template.a e2() {
        return this.N;
    }

    s6.a g2() {
        return this.o0;
    }

    qu3 g3(f5 f5Var) throws TemplateException {
        freemarker.template.l lVarK = f5Var.K(this);
        if (lVarK instanceof qu3) {
            return (qu3) lVarK;
        }
        if (f5Var instanceof s5) {
            freemarker.template.l lVarR2 = this.N.r2(f5Var.toString());
            if (lVarR2 instanceof qu3) {
                return (qu3) lVarR2;
            }
        }
        return null;
    }

    public Namespace h2() {
        return this.r0;
    }

    public freemarker.template.l h3(String str) throws TemplateModelException {
        freemarker.template.l lVarJ2 = J2(str);
        if (lVarJ2 == null) {
            freemarker.template.l lVar = this.r0.get(str);
            return lVar != null ? lVar : s2(str);
        }
        if (lVarJ2 != b7.f21031a) {
            return lVarJ2;
        }
        return null;
    }

    String i2() throws TemplateException {
        if (this.S.isEmpty()) {
            throw new _MiscTemplateException(this, ".error is not available outside of a #recover block");
        }
        return ((Throwable) this.S.get(r0.size() - 1)).getMessage();
    }

    public Template j2() {
        int i = this.R;
        return i == 0 ? E2() : this.Q[i - 1].y();
    }

    public Namespace j3(Template template, String str) throws TemplateException, IOException {
        return k3(null, template, str);
    }

    public hu3 k2() {
        return this.z0;
    }

    public Object l2(Object obj) {
        IdentityHashMap<Object, Object> identityHashMap = this.H0;
        if (identityHashMap == null) {
            return null;
        }
        return identityHashMap.get(obj);
    }

    public Namespace l3(String str, String str2) throws TemplateException, IOException {
        return m3(str, str2, O());
    }

    public ut3 m2() {
        return this.P instanceof vt3 ? new b() : new c();
    }

    public Namespace m3(String str, String str2, boolean z) throws TemplateException, IOException {
        return z ? k3(str, null, str2) : k3(null, X2(str), str2);
    }

    @Override // freemarker.core.Configurable
    public void n1(String str) {
        String strJ = J();
        super.n1(str);
        if (str.equals(strJ) || this.V == null) {
            return;
        }
        for (int i = 0; i < 16; i += 4) {
            this.V[i + 2] = null;
        }
    }

    public String n2() {
        return this.r0.getTemplate().T1();
    }

    void n3(Template template) {
        Iterator it = template.V1().values().iterator();
        while (it.hasNext()) {
            d4((s6) it.next());
        }
    }

    @Override // freemarker.core.Configurable
    public void o1(String str) {
        String strK = K();
        super.o1(str);
        if (str.equals(strK) || this.V == null) {
            return;
        }
        for (int i = 0; i < 16; i += 4) {
            this.V[i + 3] = null;
        }
    }

    String o2() {
        if (!this.F0) {
            String strL0 = l0();
            this.E0 = strL0;
            if (strL0 == null) {
                this.E0 = Z();
            }
            this.F0 = true;
        }
        return this.E0;
    }

    public void o3(Template template) throws TemplateException, IOException {
        boolean zW3 = w3();
        Template templateM2 = M2();
        if (zW3) {
            x1(template);
        } else {
            this.u0 = template;
        }
        n3(template);
        try {
            W3(template.b2());
            if (zW3) {
                x1(templateM2);
            } else {
                this.u0 = templateM2;
            }
        } catch (Throwable th) {
            if (zW3) {
                x1(templateM2);
            } else {
                this.u0 = templateM2;
            }
            throw th;
        }
    }

    boolean q2() {
        return this.G0;
    }

    @Override // freemarker.core.Configurable
    public void r1(Locale locale) {
        Locale localeP = P();
        super.r1(locale);
        if (locale.equals(localeP)) {
            return;
        }
        this.U = null;
        ju3 ju3Var = this.T;
        if (ju3Var != null && ju3Var.d()) {
            this.T = null;
        }
        if (this.V != null) {
            for (int i = 0; i < 16; i++) {
                nt3 nt3Var = this.V[i];
                if (nt3Var != null && nt3Var.d()) {
                    this.V[i] = null;
                }
            }
        }
        this.W = null;
        this.k0 = null;
    }

    public Namespace r2() {
        return this.s0;
    }

    freemarker.template.l r3(Environment environment, s6 s6Var, List<? extends f5> list, z7 z7Var) throws TemplateException {
        environment.O3(null);
        if (!s6Var.w0()) {
            throw new _MiscTemplateException(environment, "A macro cannot be called in an expression. (Functions can be.)");
        }
        Writer writerK2 = environment.K2();
        try {
            try {
                environment.R3(vk2.f27142a);
                environment.s3(s6Var, null, list, null, z7Var);
                environment.R3(writerK2);
                return environment.z2();
            } catch (IOException e2) {
                throw new TemplateException("Unexpected exception during function execution", (Exception) e2, environment);
            }
        } catch (Throwable th) {
            environment.R3(writerK2);
            throw th;
        }
    }

    public freemarker.template.l s2(String str) throws TemplateModelException {
        freemarker.template.l lVar = this.s0.get(str);
        if (lVar == null) {
            lVar = this.P.get(str);
        }
        return lVar == null ? this.N.r2(str) : lVar;
    }

    void s3(s6 s6Var, Map map, List<? extends f5> list, List list2, z7 z7Var) throws Throwable {
        t3(s6Var, map, list, list2, z7Var);
    }

    public ut3 t2() {
        return new d();
    }

    @Override // freemarker.core.Configurable
    public void u1(String str) {
        super.u1(str);
        this.T = null;
    }

    DateUtil.b u2() {
        if (this.Z == null) {
            this.Z = new DateUtil.d();
        }
        return this.Z;
    }

    void u3(k.a aVar) throws TemplateException, IOException {
        s6.a aVarG2 = g2();
        q6 q6Var = this.p0;
        z7 z7Var = aVarG2.f21161b;
        w7[] w7VarArrL = z7Var instanceof w7 ? ((w7) z7Var).L() : null;
        if (w7VarArrL != null) {
            this.o0 = aVarG2.f;
            this.r0 = aVarG2.f21162c;
            boolean zW3 = w3();
            Configurable configurableA0 = a0();
            if (zW3) {
                x1(this.r0.getTemplate());
            } else {
                this.u0 = this.r0.getTemplate();
            }
            this.p0 = aVarG2.e;
            if (aVarG2.d != null) {
                G3(aVar);
            }
            try {
                X3(w7VarArrL);
            } finally {
                if (aVarG2.d != null) {
                    this.p0.b();
                }
                this.o0 = aVarG2;
                this.r0 = C2(aVarG2.d());
                if (zW3) {
                    x1(configurableA0);
                } else {
                    this.u0 = configurableA0;
                }
                this.p0 = q6Var;
            }
        }
    }

    void v3(hu3 hu3Var, ou3 ou3Var) throws TemplateException, IOException {
        if (this.A0 == null) {
            SimpleSequence simpleSequence = new SimpleSequence(1);
            simpleSequence.add(this.r0);
            this.A0 = simpleSequence;
        }
        int i = this.B0;
        String str = this.C0;
        String str2 = this.D0;
        ou3 ou3Var2 = this.A0;
        hu3 hu3Var2 = this.z0;
        this.z0 = hu3Var;
        if (ou3Var != null) {
            this.A0 = ou3Var;
        }
        try {
            freemarker.template.l lVarG2 = G2(hu3Var);
            if (lVarG2 instanceof s6) {
                s3((s6) lVarG2, null, null, null, null);
            } else if (lVarG2 instanceof qu3) {
                a4(null, (qu3) lVarG2, null);
            } else {
                String nodeType = hu3Var.getNodeType();
                if (nodeType == null) {
                    throw new _MiscTemplateException(this, B3(hu3Var, hu3Var.l(), "default"));
                }
                if (nodeType.equals("text") && (hu3Var instanceof nu3)) {
                    this.n0.write(((nu3) hu3Var).getAsString());
                } else if (nodeType.equals("document")) {
                    H3(hu3Var, ou3Var);
                } else if (!nodeType.equals("pi") && !nodeType.equals("comment") && !nodeType.equals("document_type")) {
                    throw new _MiscTemplateException(this, B3(hu3Var, hu3Var.l(), nodeType));
                }
            }
        } finally {
            this.z0 = hu3Var2;
            this.B0 = i;
            this.C0 = str;
            this.D0 = str2;
            this.A0 = ou3Var2;
        }
    }

    @Override // freemarker.core.Configurable
    public void w1(String str) {
        this.F0 = false;
        super.w1(str);
    }

    w7[] x2() {
        int i = this.R;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            w7 w7Var = this.Q[i3];
            if (i3 == i - 1 || w7Var.f0()) {
                i2++;
            }
        }
        if (i2 == 0) {
            return null;
        }
        w7[] w7VarArr = new w7[i2];
        int i4 = i2 - 1;
        for (int i5 = 0; i5 < i; i5++) {
            w7 w7Var2 = this.Q[i5];
            if (i5 == i - 1 || w7Var2.f0()) {
                w7VarArr[i4] = w7Var2;
                i4--;
            }
        }
        return w7VarArr;
    }

    boolean x3() {
        return this.N.n().intValue() >= freemarker.template.n.g;
    }

    @Override // freemarker.core.Configurable
    public void y1(TimeZone timeZone) {
        TimeZone timeZoneC0 = c0();
        super.y1(timeZone);
        if (C3(timeZone, timeZoneC0)) {
            return;
        }
        if (this.V != null) {
            for (int i = 8; i < 16; i++) {
                nt3 nt3Var = this.V[i];
                if (nt3Var != null && nt3Var.e()) {
                    this.V[i] = null;
                }
            }
        }
        if (this.W != null) {
            for (int i2 = 8; i2 < 16; i2++) {
                this.W[i2] = null;
            }
        }
        this.X = null;
    }

    public Set y2() throws TemplateModelException {
        Set setS2 = this.N.s2();
        ut3 ut3Var = this.P;
        if (ut3Var instanceof vt3) {
            du3 it = ((vt3) ut3Var).keys().iterator();
            while (it.hasNext()) {
                setS2.add(((nu3) it.next()).getAsString());
            }
        }
        du3 it2 = this.s0.keys().iterator();
        while (it2.hasNext()) {
            setS2.add(((nu3) it2.next()).getAsString());
        }
        du3 it3 = this.r0.keys().iterator();
        while (it3.hasNext()) {
            setS2.add(((nu3) it3.next()).getAsString());
        }
        s6.a aVar = this.o0;
        if (aVar != null) {
            setS2.addAll(aVar.a());
        }
        q6 q6Var = this.p0;
        if (q6Var != null) {
            for (int iD = q6Var.d() - 1; iD >= 0; iD--) {
                setS2.addAll(this.p0.a(iD).a());
            }
        }
        return setS2;
    }

    public boolean y3() {
        return this.v0;
    }

    freemarker.template.l z2() {
        return this.x0;
    }

    boolean z3() {
        if (this.X == null) {
            this.X = Boolean.valueOf(c0() == null || c0().equals(i0()));
        }
        return this.X.booleanValue();
    }

    public class Namespace extends SimpleHash {
        private Template template;

        Namespace() {
            this.template = Environment.this.M2();
        }

        public Template getTemplate() {
            Template template = this.template;
            return template == null ? Environment.this.M2() : template;
        }

        void setTemplate(Template template) {
            this.template = template;
        }

        Namespace(Template template) {
            this.template = template;
        }
    }
}
