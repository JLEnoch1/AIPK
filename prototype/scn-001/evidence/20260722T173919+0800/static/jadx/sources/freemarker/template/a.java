package freemarker.template;

import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.an3;
import defpackage.ao1;
import defpackage.ap2;
import defpackage.bc1;
import defpackage.de1;
import defpackage.eo1;
import defpackage.fq2;
import defpackage.fs;
import defpackage.g34;
import defpackage.iq3;
import defpackage.j12;
import defpackage.jv;
import defpackage.lw2;
import defpackage.mt3;
import defpackage.pr;
import defpackage.qz;
import defpackage.rd3;
import defpackage.rz1;
import defpackage.s33;
import defpackage.st3;
import defpackage.uj4;
import defpackage.vf2;
import defpackage.vg4;
import defpackage.wg4;
import defpackage.wj4;
import defpackage.wt3;
import defpackage.xg;
import defpackage.yo3;
import defpackage.yt3;
import defpackage.yv0;
import defpackage.zg4;
import freemarker.cache.TemplateCache;
import freemarker.core.BugException;
import freemarker.core.Configurable;
import freemarker.core.UnregisteredOutputFormatException;
import freemarker.template.utility.ClassUtil;
import freemarker.template.utility.NullArgumentException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Configurable implements Cloneable, fq2 {
    private static final rz1 A0 = rz1.j("freemarker.cache");
    private static final String[] B0 = {"auto_escaping_policy", "cache_storage", "default_encoding", "fallback_on_null_loop_variable", "incompatible_improvements", "interpolation_syntax", "localized_lookup", "naming_convention", "output_format", "recognize_standard_file_extensions", "registered_custom_output_formats", "strict_syntax", "tab_size", "tag_syntax", "template_configurations", "template_loader", "template_lookup_strategy", "template_name_format", "template_update_delay", "whitespace_stripping"};
    private static final String[] C0 = {"autoEscapingPolicy", "cacheStorage", "defaultEncoding", "fallbackOnNullLoopVariable", "incompatibleImprovements", "interpolationSyntax", "localizedLookup", "namingConvention", "outputFormat", "recognizeStandardFileExtensions", "registeredCustomOutputFormats", "strictSyntax", "tabSize", "tagSyntax", "templateConfigurations", "templateLoader", "templateLookupStrategy", "templateNameFormat", "templateUpdateDelay", "whitespaceStripping"};
    private static final Map<String, ap2> D0;
    public static final Version E0;
    public static final Version F0;
    public static final Version G0;
    public static final Version H0;
    public static final Version I0;
    public static final Version J0;
    public static final Version K0;
    public static final Version L0;
    public static final Version M0;
    public static final Version N0;
    public static final Version O0;
    public static final Version P0;
    public static final Version Q0;

    @Deprecated
    public static final String R0;

    @Deprecated
    public static final int S0;
    private static final Version T0;
    private static final boolean U0;
    private static final Object V0;
    private static volatile a W0;
    private boolean N;
    private volatile boolean O;
    private boolean P;
    private int Q;
    private ap2 R;
    private Boolean S;
    private Map<String, ? extends ap2> T;
    private Version U;
    private int V;
    private int W;
    private int X;
    private int Y;
    private boolean Z;
    private boolean k0;
    private TemplateCache n0;
    private boolean o0;
    private boolean p0;
    private boolean q0;
    private boolean r0;
    private boolean s0;
    private boolean t0;
    private boolean u0;
    private boolean v0;
    private HashMap w0;
    private HashMap x0;
    private String y0;
    private ConcurrentMap z0;

    private static class b extends an3 {
        private b() {
        }
    }

    private static class c extends yv0 {
    }

    static {
        Date date;
        HashMap map = new HashMap();
        D0 = map;
        g34 g34Var = g34.f21436a;
        map.put(g34Var.b(), g34Var);
        bc1 bc1Var = bc1.f2065a;
        map.put(bc1Var.b(), bc1Var);
        vg4 vg4Var = vg4.f27099b;
        map.put(vg4Var.b(), vg4Var);
        wg4 wg4Var = wg4.f27412a;
        map.put(wg4Var.b(), wg4Var);
        s33 s33Var = s33.f26078a;
        map.put(s33Var.b(), s33Var);
        lw2 lw2Var = lw2.f24039a;
        map.put(lw2Var.b(), lw2Var);
        pr prVar = pr.f25308a;
        map.put(prVar.b(), prVar);
        eo1 eo1Var = eo1.f20529a;
        map.put(eo1Var.b(), eo1Var);
        ao1 ao1Var = ao1.f1881a;
        map.put(ao1Var.b(), ao1Var);
        boolean z = false;
        Version version = new Version(2, 3, 0);
        E0 = version;
        F0 = new Version(2, 3, 19);
        G0 = new Version(2, 3, 20);
        H0 = new Version(2, 3, 21);
        I0 = new Version(2, 3, 22);
        J0 = new Version(2, 3, 23);
        K0 = new Version(2, 3, 24);
        L0 = new Version(2, 3, 25);
        M0 = new Version(2, 3, 26);
        N0 = new Version(2, 3, 27);
        O0 = new Version(2, 3, 28);
        P0 = new Version(2, 3, 29);
        Q0 = version;
        R0 = version.toString();
        S0 = version.intValue();
        try {
            Properties propertiesM = ClassUtil.m(a.class, "/freemarker/version.properties");
            String strQ2 = q2(propertiesM, "version");
            String strQ22 = q2(propertiesM, "buildTimestamp");
            if (strQ22.endsWith("Z")) {
                strQ22 = strQ22.substring(0, strQ22.length() - 1) + "+0000";
            }
            try {
                date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(strQ22);
            } catch (ParseException unused) {
                date = null;
            }
            T0 = new Version(strQ2, Boolean.valueOf(q2(propertiesM, "isGAECompliant")), date);
            try {
                Class.forName("freemarker.core._2_4_OrLaterMarker");
            } catch (LinkageError unused2) {
            } catch (Throwable unused3) {
            }
            z = true;
            U0 = z;
            V0 = new Object();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load and parse /freemarker/version.properties", e);
        }
    }

    @Deprecated
    public a() {
        this(Q0);
    }

    private void A2() {
        this.w0.put("capture_output", new jv());
        this.w0.put("compress", yo3.f28471b);
        this.w0.put("html_escape", new de1());
        this.w0.put("normalize_newlines", new vf2());
        this.w0.put("xml_escape", new zg4());
    }

    private void B2(wt3 wt3Var, fs fsVar, yt3 yt3Var, freemarker.cache.d dVar, mt3 mt3Var) {
        TemplateCache templateCache = this.n0;
        TemplateCache templateCache2 = new TemplateCache(wt3Var, fsVar, yt3Var, dVar, mt3Var, this);
        this.n0 = templateCache2;
        templateCache2.d();
        this.n0.u(templateCache.h());
        this.n0.v(this.O);
    }

    private String C2(String str) {
        return str.startsWith(HXBridgeUtil.SPLIT_MARK) ? str.substring(1) : str;
    }

    private void D2() throws TemplateModelException {
        HashMap map = this.x0;
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            this.w0.put(str, value instanceof l ? (l) value : Y().b(value));
        }
    }

    private static void L1() {
        if (U0) {
            throw new RuntimeException("Clashing FreeMarker versions (" + T0 + " and some post-2.3.x) detected: found post-2.3.x class freemarker.core._2_4_OrLaterMarker. You probably have two different freemarker.jar-s in the classpath.");
        }
    }

    static fs M1(Version version, fs fsVar) {
        return fsVar instanceof b ? fsVar : new b();
    }

    private static wt3 N1(Version version, wt3 wt3Var) {
        if (version.intValue() < n.d) {
            if (wt3Var instanceof c) {
                return wt3Var;
            }
            try {
                return new c();
            } catch (Exception e) {
                A0.z("Couldn't create legacy default TemplateLoader which accesses the current directory. (Use new Configuration(Configuration.VERSION_2_3_21) or higher to avoid this.)", e);
            }
        }
        return null;
    }

    private void O1() {
        TemplateCache templateCache = new TemplateCache(d2(), T1(), e2(), g2(), null, this);
        this.n0 = templateCache;
        templateCache.d();
        this.n0.u(PushUIConfig.dismissTime);
    }

    private String P1(String str) {
        char cCharAt;
        if (str == null || str.length() == 0 || (cCharAt = str.charAt(str.length() - 1)) == '.' || cCharAt == '!' || cCharAt == '?') {
            return str;
        }
        return str + ".";
    }

    private xg R1() {
        return S1(n());
    }

    static xg S1(Version version) {
        return xg.f27753a;
    }

    private fs T1() {
        return M1(n(), Q1());
    }

    @Deprecated
    public static a U1() {
        a aVar = W0;
        if (aVar == null) {
            synchronized (V0) {
                aVar = W0;
                if (aVar == null) {
                    aVar = new a();
                    W0 = aVar;
                }
            }
        }
        return aVar;
    }

    private static String V1() {
        return m2();
    }

    static Locale X1() {
        return Locale.getDefault();
    }

    static boolean Y1(Version version) {
        return true;
    }

    private h Z1() {
        return a2(n());
    }

    public static h a2(Version version) {
        return version.intValue() < n.d ? h.f21329c : new freemarker.template.c(version).q();
    }

    private st3 b2() {
        return c2(n());
    }

    static st3 c2(Version version) {
        return st3.f26311c;
    }

    private wt3 d2() {
        return N1(n(), u2());
    }

    private yt3 e2() {
        return f2(n());
    }

    static yt3 f2(Version version) {
        return yt3.f28507a;
    }

    private freemarker.cache.d g2() {
        return h2(n());
    }

    static freemarker.cache.d h2(Version version) {
        return freemarker.cache.d.f20910a;
    }

    static TimeZone i2() {
        return TimeZone.getDefault();
    }

    static boolean j2(Version version) {
        return false;
    }

    private static String m2() {
        return rd3.c("file.encoding", "utf-8");
    }

    private j12 n2(String str) throws UnregisteredOutputFormatException {
        ap2 ap2VarO2 = o2(str);
        if (ap2VarO2 instanceof j12) {
            return (j12) ap2VarO2;
        }
        throw new IllegalArgumentException("The \"" + str + "\" output format can't be used in ...{...} expression, because it's not a markup format.");
    }

    private static String q2(Properties properties, String str) {
        String property = properties.getProperty(str);
        if (property != null) {
            return property;
        }
        throw new RuntimeException("Version file is corrupt: \"" + str + "\" property is missing.");
    }

    public static Version x2() {
        return T0;
    }

    @Deprecated
    public static String y2() {
        return T0.toString();
    }

    private boolean z2(yt3 yt3Var) {
        return yt3Var == yt3.f28507a;
    }

    @Override // freemarker.core.Configurable
    protected String B(String str) {
        return ("encoding".equals(str) || "charset".equals(str) || "default_charset".equals(str)) ? "default_encoding" : "defaultCharset".equals(str) ? "defaultEncoding" : super.B(str);
    }

    @Override // freemarker.core.Configurable
    public void C1(st3 st3Var) {
        super.C1(st3Var);
        this.q0 = true;
    }

    @Override // freemarker.core.Configurable
    public void E1(TimeZone timeZone) {
        super.E1(timeZone);
        this.v0 = true;
    }

    public void E2() {
        if (this.r0) {
            c1(R1());
            this.r0 = false;
        }
    }

    public void F2() {
        if (this.p0) {
            v1(Z1());
            this.p0 = false;
        }
    }

    public void G2() {
        if (this.q0) {
            C1(b2());
            this.q0 = false;
        }
    }

    @Override // freemarker.core.Configurable
    public void H1(boolean z) {
        super.H1(z);
        this.t0 = true;
    }

    public fs Q1() {
        synchronized (this) {
            TemplateCache templateCache = this.n0;
            if (templateCache == null) {
                return null;
            }
            return templateCache.g();
        }
    }

    public String W1() {
        return this.y0;
    }

    @Override // freemarker.core.Configurable
    public void c1(xg xgVar) {
        super.c1(xgVar);
        this.r0 = true;
    }

    @Override // freemarker.core.Configurable
    public Object clone() {
        try {
            a aVar = (a) super.clone();
            aVar.w0 = new HashMap(this.w0);
            aVar.z0 = new ConcurrentHashMap(this.z0);
            aVar.B2(this.n0.m(), this.n0.g(), this.n0.n(), this.n0.o(), this.n0.k());
            return aVar;
        } catch (CloneNotSupportedException e) {
            throw new BugException("Cloning failed", e);
        }
    }

    @Override // freemarker.core.Configurable
    public Set<String> e0(boolean z) {
        return new wj4(super.e0(z), new uj4(z ? C0 : B0));
    }

    @Override // defpackage.fq2
    public ap2 f() {
        return this.R;
    }

    @Override // defpackage.fq2
    public boolean g() {
        Boolean bool = this.S;
        return bool == null ? this.U.intValue() >= n.g : bool.booleanValue();
    }

    @Override // defpackage.fq2
    public boolean h() {
        return this.P;
    }

    @Override // defpackage.fq2
    public int i() {
        return this.Y;
    }

    @Override // defpackage.fq2
    public boolean k() {
        return this.N;
    }

    public String k2(Locale locale) {
        if (this.z0.isEmpty()) {
            return this.y0;
        }
        NullArgumentException.check("locale", locale);
        String str = (String) this.z0.get(locale.toString());
        if (str == null) {
            if (locale.getVariant().length() > 0) {
                String str2 = (String) this.z0.get(new Locale(locale.getLanguage(), locale.getCountry()).toString());
                if (str2 != null) {
                    this.z0.put(locale.toString(), str2);
                }
            }
            str = (String) this.z0.get(locale.getLanguage());
            if (str != null) {
                this.z0.put(locale.toString(), str);
            }
        }
        return str != null ? str : this.y0;
    }

    @Override // defpackage.fq2
    public int l() {
        return this.Q;
    }

    public boolean l2() {
        return this.Z;
    }

    @Override // defpackage.fq2
    public Version n() {
        return this.U;
    }

    @Override // defpackage.fq2
    public int o() {
        return this.W;
    }

    public ap2 o2(String str) throws UnregisteredOutputFormatException {
        if (str.length() == 0) {
            throw new IllegalArgumentException("0-length format name");
        }
        boolean z = true;
        if (str.charAt(str.length() - 1) == '}') {
            int iIndexOf = str.indexOf(123);
            if (iIndexOf != -1) {
                return new qz(str, n2(str.substring(0, iIndexOf)), n2(str.substring(iIndexOf + 1, str.length() - 1)));
            }
            throw new IllegalArgumentException("Missing opening '{' in: " + str);
        }
        ap2 ap2Var = this.T.get(str);
        if (ap2Var != null) {
            return ap2Var;
        }
        Map<String, ap2> map = D0;
        ap2 ap2Var2 = map.get(str);
        if (ap2Var2 != null) {
            return ap2Var2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unregistered output format name, ");
        sb.append(iq3.G(str));
        sb.append(". The output formats registered in the Configuration are: ");
        TreeSet<String> treeSet = new TreeSet();
        treeSet.addAll(map.keySet());
        treeSet.addAll(this.T.keySet());
        for (String str2 : treeSet) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(iq3.G(str2));
        }
        throw new UnregisteredOutputFormatException(sb.toString());
    }

    @Override // defpackage.fq2
    public int p() {
        return this.X;
    }

    boolean p2() {
        return this.k0;
    }

    @Override // freemarker.core.Configurable
    public void r1(Locale locale) {
        super.r1(locale);
        this.u0 = true;
    }

    public l r2(String str) {
        return (l) this.w0.get(str);
    }

    @Override // defpackage.fq2
    public int s() {
        return this.V;
    }

    @Override // freemarker.core.Configurable
    public void s1(boolean z) {
        super.s1(z);
        this.s0 = true;
    }

    public Set s2() {
        return new HashSet(this.w0.keySet());
    }

    public Template t2(String str, Locale locale, Object obj, String str2, boolean z, boolean z2) throws IOException {
        String str3;
        String str4;
        String str5;
        String str6;
        String string;
        if (locale == null) {
            locale = P();
        }
        Locale locale2 = locale;
        if (str2 == null) {
            str2 = k2(locale2);
        }
        TemplateCache.b bVarJ = this.n0.j(str, locale2, obj, str2, z);
        Template templateC = bVarJ.c();
        if (templateC != null) {
            return templateC;
        }
        if (z2) {
            return null;
        }
        wt3 wt3VarU2 = u2();
        if (wt3VarU2 == null) {
            string = "Don't know where to load template " + iq3.G(str) + " from because the \"template_loader\" FreeMarker setting wasn't set (Configuration.setTemplateLoader), so it's null.";
        } else {
            String strA = bVarJ.a();
            String strB = bVarJ.b();
            yt3 yt3VarV2 = v2();
            StringBuilder sb = new StringBuilder();
            sb.append("Template not found for name ");
            sb.append(iq3.G(str));
            String str7 = "";
            if (strA == null || str == null || C2(str).equals(strA)) {
                str3 = "";
            } else {
                str3 = " (normalized: " + iq3.G(strA) + ")";
            }
            sb.append(str3);
            if (obj != null) {
                str4 = " and custom lookup condition " + iq3.F(obj);
            } else {
                str4 = "";
            }
            sb.append(str4);
            sb.append(".");
            if (strB != null) {
                str5 = "\nReason given: " + P1(strB);
            } else {
                str5 = "";
            }
            sb.append(str5);
            sb.append("\nThe name was interpreted by this TemplateLoader: ");
            sb.append(iq3.e0(wt3VarU2));
            sb.append(".");
            if (z2(yt3VarV2)) {
                str6 = "";
            } else {
                str6 = "\n(Before that, the name was possibly changed by this lookup strategy: " + iq3.e0(yt3VarV2) + ".)";
            }
            sb.append(str6);
            sb.append(!this.o0 ? "\nWarning: The \"template_loader\" FreeMarker setting wasn't set (Configuration.setTemplateLoader), and using the default value is most certainly not intended and dangerous, and can be the cause of this error." : "");
            if (strB == null && str.indexOf(92) != -1) {
                str7 = "\nWarning: The name contains backslash (\"\\\") instead of slash (\"/\"); template names should use slash only.";
            }
            sb.append(str7);
            string = sb.toString();
        }
        String strA2 = bVarJ.a();
        if (strA2 != null) {
            str = strA2;
        }
        throw new TemplateNotFoundException(str, obj, string);
    }

    public wt3 u2() {
        TemplateCache templateCache = this.n0;
        if (templateCache == null) {
            return null;
        }
        return templateCache.m();
    }

    @Override // freemarker.core.Configurable
    public void v1(h hVar) {
        h hVarY = Y();
        super.v1(hVar);
        this.p0 = true;
        if (hVar != hVarY) {
            try {
                D2();
            } catch (TemplateModelException e) {
                throw new RuntimeException("Failed to re-wrap earliearly set shared variables with the newly set object wrapper", e);
            }
        }
    }

    public yt3 v2() {
        TemplateCache templateCache = this.n0;
        if (templateCache == null) {
            return null;
        }
        return templateCache.n();
    }

    public freemarker.cache.d w2() {
        TemplateCache templateCache = this.n0;
        if (templateCache == null) {
            return null;
        }
        return templateCache.o();
    }

    public a(Version version) {
        super(version);
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = 21;
        this.R = g34.f21436a;
        this.T = Collections.emptyMap();
        this.V = 1;
        this.W = 20;
        this.X = 10;
        this.Y = 8;
        this.Z = true;
        this.w0 = new HashMap();
        this.x0 = null;
        this.y0 = V1();
        this.z0 = new ConcurrentHashMap();
        L1();
        NullArgumentException.check("incompatibleImprovements", version);
        this.U = version;
        O1();
        A2();
    }
}
