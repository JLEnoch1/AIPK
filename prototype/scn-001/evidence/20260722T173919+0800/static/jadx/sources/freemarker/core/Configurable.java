package freemarker.core;

import anetwork.channel.util.RequestConstant;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.fj4;
import defpackage.hs1;
import defpackage.iq3;
import defpackage.it3;
import defpackage.ku3;
import defpackage.ot3;
import defpackage.pn2;
import defpackage.st3;
import defpackage.tj4;
import defpackage.uj4;
import defpackage.x04;
import defpackage.xg;
import freemarker.core.c;
import freemarker.template.TemplateException;
import freemarker.template.Version;
import freemarker.template.utility.NullArgumentException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class Configurable {
    private static final String[] L = {"api_builtin_enabled", "arithmetic_engine", "attempt_exception_reporter", "auto_flush", "auto_import", "auto_include", "boolean_format", "classic_compatible", "custom_date_formats", "custom_number_formats", "date_format", "datetime_format", "lazy_auto_imports", "lazy_imports", "locale", "log_template_exceptions", "new_builtin_class_resolver", "number_format", "object_wrapper", "output_encoding", "show_error_tips", "sql_date_and_time_time_zone", "strict_bean_models", "template_exception_handler", "time_format", "time_zone", "truncate_builtin_algorithm", "url_escaping_charset", "wrap_unchecked_exceptions"};
    private static final String[] M = {"apiBuiltinEnabled", "arithmeticEngine", "attemptExceptionReporter", "autoFlush", "autoImport", "autoInclude", "booleanFormat", "classicCompatible", "customDateFormats", "customNumberFormats", "dateFormat", "datetimeFormat", "lazyAutoImports", "lazyImports", "locale", "logTemplateExceptions", "newBuiltinClassResolver", "numberFormat", "objectWrapper", "outputEncoding", "showErrorTips", "sqlDateAndTimeTimeZone", "strictBeanModels", "templateExceptionHandler", "timeFormat", "timeZone", "truncateBuiltinAlgorithm", "urlEscapingCharset", "wrapUncheckedExceptions"};
    private Boolean A;
    private x04 B;
    private Boolean C;
    private Boolean D;
    private Map<String, ? extends ot3> E;
    private Map<String, ? extends ku3> F;
    private LinkedHashMap<String, String> G;
    private ArrayList<String> H;
    private Boolean I;
    private Boolean J;
    private boolean K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Configurable f20954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Properties f20955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<Object, Object> f20956c;
    private Locale d;
    private String e;
    private String f;
    private String g;
    private String h;
    private TimeZone i;
    private TimeZone j;
    private boolean k;
    private String l;
    private String m;
    private String n;
    private Integer o;
    private st3 p;
    private xg q;
    private freemarker.core.c r;
    private freemarker.template.h s;
    private String t;
    private boolean u;
    private String v;
    private boolean w;
    private Boolean x;
    private Boolean y;
    private it3 z;

    public static class SettingValueAssignmentException extends _MiscTemplateException {
        private SettingValueAssignmentException(Environment environment, String str, String str2, Throwable th) {
            super(th, environment, "Failed to set FreeMarker configuration setting ", new fj4(str), " to value ", new fj4(str2), "; see cause exception.");
        }
    }

    public static class UnknownSettingException extends _MiscTemplateException {
        /* JADX WARN: Illegal instructions before constructor call */
        private UnknownSettingException(Environment environment, String str, String str2) {
            Object[] objArr = new Object[3];
            objArr[0] = "Unknown FreeMarker configuration setting: ";
            objArr[1] = new fj4(str);
            objArr[2] = str2 == null ? "" : new Object[]{". You may meant: ", new fj4(str2)};
            super(environment, objArr);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f20957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f20958b;

        b(Object obj, Object obj2) {
            this.f20957a = obj;
            this.f20958b = obj2;
        }

        Object a() {
            return this.f20957a;
        }

        Object b() {
            return this.f20958b;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f20961c;

        private String c() throws ParseException {
            char cCharAt;
            int i;
            int i2 = this.f20960b;
            if (i2 == this.f20961c) {
                throw new ParseException("Unexpeced end of text", 0, 0);
            }
            char cCharAt2 = this.f20959a.charAt(i2);
            int i3 = this.f20960b;
            if (cCharAt2 != '\'' && cCharAt2 != '\"') {
                do {
                    cCharAt = this.f20959a.charAt(this.f20960b);
                    if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '/' && cCharAt != '\\' && cCharAt != '_' && cCharAt != '.' && cCharAt != '-' && cCharAt != '!' && cCharAt != '*' && cCharAt != '?') {
                        break;
                    }
                    i = this.f20960b + 1;
                    this.f20960b = i;
                } while (i < this.f20961c);
                int i4 = this.f20960b;
                if (i3 != i4) {
                    return this.f20959a.substring(i3, i4);
                }
                throw new ParseException("Unexpected character: " + cCharAt, 0, 0);
            }
            this.f20960b = i3 + 1;
            boolean z = false;
            while (true) {
                int i5 = this.f20960b;
                if (i5 >= this.f20961c) {
                    break;
                }
                char cCharAt3 = this.f20959a.charAt(i5);
                if (z) {
                    z = false;
                } else if (cCharAt3 == '\\') {
                    z = true;
                } else if (cCharAt3 == cCharAt2) {
                    break;
                }
                this.f20960b++;
            }
            int i6 = this.f20960b;
            if (i6 != this.f20961c) {
                int i7 = i6 + 1;
                this.f20960b = i7;
                return this.f20959a.substring(i3, i7);
            }
            throw new ParseException("Missing " + cCharAt2, 0, 0);
        }

        String a() throws ParseException {
            String strC = c();
            if (!strC.startsWith("'") && !strC.startsWith("\"")) {
                return strC;
            }
            throw new ParseException("Keyword expected, but a string value found: " + strC, 0, 0);
        }

        String b() throws ParseException {
            String strC = c();
            if (strC.startsWith("'") || strC.startsWith("\"")) {
                strC = strC.substring(1, strC.length() - 1);
            }
            return iq3.a(strC);
        }

        HashMap d() throws ParseException {
            HashMap map = new HashMap();
            while (g() != ' ') {
                String strB = b();
                if (g() == ' ') {
                    throw new ParseException("Unexpected end of text: expected \"as\"", 0, 0);
                }
                String strA = a();
                if (!strA.equalsIgnoreCase("as")) {
                    throw new ParseException("Expected \"as\", but found " + iq3.G(strA), 0, 0);
                }
                if (g() == ' ') {
                    throw new ParseException("Unexpected end of text: expected gate hash name", 0, 0);
                }
                map.put(b(), strB);
                char cG = g();
                if (cG == ' ') {
                    break;
                }
                if (cG != ',') {
                    throw new ParseException("Expected \",\" or the end of text but found \"" + cG + "\"", 0, 0);
                }
                this.f20960b++;
            }
            return map;
        }

        ArrayList e() throws ParseException {
            ArrayList arrayList = new ArrayList();
            while (g() != ' ') {
                arrayList.add(b());
                char cG = g();
                if (cG == ' ') {
                    break;
                }
                if (cG != ',') {
                    throw new ParseException("Expected \",\" or the end of text but found \"" + cG + "\"", 0, 0);
                }
                this.f20960b++;
            }
            return arrayList;
        }

        ArrayList f() throws ParseException {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = null;
            while (g() != ' ') {
                String strB = b();
                char cG = g();
                if (cG == ':') {
                    arrayList2 = new ArrayList();
                    arrayList.add(new b(strB, arrayList2));
                } else {
                    if (arrayList2 == null) {
                        throw new ParseException("The very first list item must be followed by \":\" so it will be the key for the following sub-list.", 0, 0);
                    }
                    arrayList2.add(strB);
                }
                if (cG == ' ') {
                    break;
                }
                if (cG != ',' && cG != ':') {
                    throw new ParseException("Expected \",\" or \":\" or the end of text but found \"" + cG + "\"", 0, 0);
                }
                this.f20960b++;
            }
            return arrayList;
        }

        char g() {
            while (true) {
                int i = this.f20960b;
                if (i >= this.f20961c) {
                    return ' ';
                }
                char cCharAt = this.f20959a.charAt(i);
                if (!Character.isWhitespace(cCharAt)) {
                    return cCharAt;
                }
                this.f20960b++;
            }
        }

        private c(String str) {
            this.f20959a = str;
            this.f20960b = 0;
            this.f20961c = str.length();
        }
    }

    @Deprecated
    public Configurable() {
        this(freemarker.template.a.Q0);
    }

    private void K1(Set<String> set) {
        for (String str : set) {
            if (str.length() == 0) {
                throw new IllegalArgumentException("Format names can't be 0 length");
            }
            char cCharAt = str.charAt(0);
            if (cCharAt == '@') {
                throw new IllegalArgumentException("Format names can't start with '@'. '@' is only used when referring to them from format strings. In: " + str);
            }
            if (!Character.isLetter(cCharAt)) {
                throw new IllegalArgumentException("Format name must start with letter: " + str);
            }
            for (int i = 1; i < str.length(); i++) {
                if (!Character.isLetterOrDigit(str.charAt(i))) {
                    throw new IllegalArgumentException("Format name can only contain letters and digits: " + str);
                }
            }
        }
    }

    private j8 W() {
        Object[] objArr = new Object[5];
        objArr[0] = "Can't convert boolean to string automatically, because the \"";
        objArr[1] = "boolean_format";
        objArr[2] = "\" setting was ";
        objArr[3] = new fj4(z());
        objArr[4] = z().equals("true,false") ? ", which is the legacy deprecated default, and we treat it as if no format was set. This is the default configuration; you should provide the format explicitly for each place where you print a boolean." : ".";
        return new j8(objArr).j("Write something like myBool?string('yes', 'no') to specify boolean formatting in place.", new Object[]{"If you want \"true\"/\"false\" result as you are generating computer-language output (not for direct human consumption), then use \"?c\", like ${myBool?c}. (If you always generate computer-language output, then it's might be reasonable to set the \"", "boolean_format", "\" setting to \"c\" instead.)"}, new Object[]{"If you need the same two values on most places, the programmers can set the \"", "boolean_format", "\" setting to something like \"yes,no\". However, then it will be easy to unwillingly format booleans like that."});
    }

    private TimeZone Z0(String str) {
        return "JVM default".equalsIgnoreCase(str) ? TimeZone.getDefault() : TimeZone.getTimeZone(str);
    }

    private void b(String str, boolean z) {
        synchronized (this) {
            ArrayList<String> arrayList = this.H;
            if (arrayList == null) {
                p0();
            } else if (!z) {
                arrayList.remove(str);
            }
            this.H.add(str);
        }
    }

    private String c(Integer num) {
        if (num == null) {
            return null;
        }
        return num.intValue() == 0 ? RequestConstant.FALSE : num.intValue() == 1 ? RequestConstant.TRUE : num.toString();
    }

    private void o0() {
        this.G = new LinkedHashMap<>(4);
    }

    private void p0() {
        this.H = new ArrayList<>(4);
    }

    public int A() {
        Integer num = this.o;
        return num != null ? num.intValue() : this.f20954a.A();
    }

    public boolean A0() {
        return this.o != null;
    }

    public void A1(boolean z) {
        this.y = Boolean.valueOf(z);
        this.f20955b.setProperty("show_error_tips", String.valueOf(z));
    }

    protected String B(String str) {
        return null;
    }

    boolean B0(Object obj) {
        return this.f20956c.containsKey(obj);
    }

    @Deprecated
    public void B1(boolean z) {
        freemarker.template.h hVar = this.s;
        if (hVar instanceof freemarker.ext.beans.f) {
            ((freemarker.ext.beans.f) hVar).I(z);
            return;
        }
        throw new IllegalStateException("The value of the object_wrapper setting isn't a " + freemarker.ext.beans.f.class.getName() + ".");
    }

    Object C(Object obj, v4 v4Var) {
        Object objA;
        synchronized (this.f20956c) {
            objA = this.f20956c.get(obj);
            if (objA == null && !this.f20956c.containsKey(obj)) {
                objA = v4Var.a();
                this.f20956c.put(obj, objA);
            }
        }
        return objA;
    }

    public boolean C0() {
        return this.E != null;
    }

    public void C1(st3 st3Var) {
        NullArgumentException.check("templateExceptionHandler", st3Var);
        this.p = st3Var;
        this.f20955b.setProperty("template_exception_handler", st3Var.getClass().getName());
    }

    public ot3 D(String str) {
        ot3 ot3Var;
        Map<String, ? extends ot3> map = this.E;
        if (map != null && (ot3Var = map.get(str)) != null) {
            return ot3Var;
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.D(str);
        }
        return null;
    }

    public boolean D0() {
        return this.F != null;
    }

    public void D1(String str) {
        NullArgumentException.check("timeFormat", str);
        this.f = str;
        this.f20955b.setProperty("time_format", str);
    }

    public Map<String, ? extends ot3> E() {
        Map<String, ? extends ot3> map = this.E;
        return map == null ? this.f20954a.E() : map;
    }

    public boolean E0() {
        return this.g != null;
    }

    public void E1(TimeZone timeZone) {
        NullArgumentException.check("timeZone", timeZone);
        this.i = timeZone;
        this.f20955b.setProperty("time_zone", timeZone.getID());
    }

    public Map<String, ? extends ot3> F() {
        return this.E;
    }

    public boolean F0() {
        return this.h != null;
    }

    public void F1(x04 x04Var) {
        NullArgumentException.check("truncateBuiltinAlgorithm", x04Var);
        this.B = x04Var;
    }

    public ku3 G(String str) {
        ku3 ku3Var;
        Map<String, ? extends ku3> map = this.F;
        if (map != null && (ku3Var = map.get(str)) != null) {
            return ku3Var;
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.G(str);
        }
        return null;
    }

    public boolean G0() {
        return this.K;
    }

    public void G1(String str) {
        this.v = str;
        if (str != null) {
            this.f20955b.setProperty("url_escaping_charset", str);
        } else {
            this.f20955b.remove("url_escaping_charset");
        }
        this.w = true;
    }

    public Map<String, ? extends ku3> H() {
        Map<String, ? extends ku3> map = this.F;
        return map == null ? this.f20954a.H() : map;
    }

    public boolean H0() {
        return this.I != null;
    }

    public void H1(boolean z) {
        this.D = Boolean.valueOf(z);
    }

    public Map<String, ? extends ku3> I() {
        return this.F;
    }

    public boolean I0() {
        return this.d != null;
    }

    protected TemplateException I1(String str, String str2, Throwable th) {
        return new SettingValueAssignmentException(L(), str, str2, th);
    }

    public String J() {
        String str = this.g;
        return str != null ? str : this.f20954a.J();
    }

    public boolean J0() {
        return this.C != null;
    }

    protected TemplateException J1(String str) {
        return new UnknownSettingException(L(), str, B(str));
    }

    public String K() {
        String str = this.h;
        return str != null ? str : this.f20954a.K();
    }

    public boolean K0() {
        return this.z != null;
    }

    protected Environment L() {
        return this instanceof Environment ? (Environment) this : Environment.f2();
    }

    public boolean L0() {
        return this.e != null;
    }

    String M() {
        if (this.l != null) {
            return this.n;
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.M();
        }
        return null;
    }

    public boolean M0() {
        return this.s != null;
    }

    public Boolean N() {
        return this.K ? this.J : this.f20954a.N();
    }

    public boolean N0() {
        return this.u;
    }

    public boolean O() {
        Boolean bool = this.I;
        return bool != null ? bool.booleanValue() : this.f20954a.O();
    }

    public boolean O0() {
        return this.k;
    }

    public Locale P() {
        Locale locale = this.d;
        return locale != null ? locale : this.f20954a.P();
    }

    public boolean P0() {
        return this.y != null;
    }

    public boolean Q() {
        Boolean bool = this.C;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.Q();
        }
        return true;
    }

    public boolean Q0() {
        return this.p != null;
    }

    public it3 R() {
        it3 it3Var = this.z;
        return it3Var != null ? it3Var : this.f20954a.R();
    }

    public boolean R0() {
        return this.f != null;
    }

    public boolean S0() {
        return this.i != null;
    }

    public boolean T0() {
        return this.B != null;
    }

    public boolean U0() {
        return this.w;
    }

    public boolean V0() {
        return this.D != null;
    }

    protected HashMap W0(String str) throws ParseException {
        return new c(str).d();
    }

    public String X() {
        String str = this.e;
        return str != null ? str : this.f20954a.X();
    }

    protected ArrayList X0(String str) throws ParseException {
        return new c(str).e();
    }

    public freemarker.template.h Y() {
        freemarker.template.h hVar = this.s;
        return hVar != null ? hVar : this.f20954a.Y();
    }

    protected ArrayList Y0(String str) throws ParseException {
        return new c(str).f();
    }

    public String Z() {
        if (this.u) {
            return this.t;
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.Z();
        }
        return null;
    }

    public void a(String str, String str2) {
        synchronized (this) {
            LinkedHashMap<String, String> linkedHashMap = this.G;
            if (linkedHashMap == null) {
                o0();
            } else {
                linkedHashMap.remove(str);
            }
            this.G.put(str, str2);
        }
    }

    public final Configurable a0() {
        return this.f20954a;
    }

    public void a1(boolean z) {
        this.A = Boolean.valueOf(z);
        this.f20955b.setProperty("api_builtin_enabled", String.valueOf(z));
    }

    public void b1(freemarker.core.c cVar) {
        NullArgumentException.check("arithmeticEngine", cVar);
        this.r = cVar;
        this.f20955b.setProperty("arithmetic_engine", cVar.getClass().getName());
    }

    public TimeZone c0() {
        if (this.k) {
            return this.j;
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.c0();
        }
        return null;
    }

    public void c1(xg xgVar) {
        NullArgumentException.check("attemptExceptionReporter", xgVar);
        this.q = xgVar;
    }

    protected Object clone() throws CloneNotSupportedException {
        Configurable configurable = (Configurable) super.clone();
        if (this.f20955b != null) {
            configurable.f20955b = new Properties(this.f20955b);
        }
        HashMap<Object, Object> map = this.f20956c;
        if (map != null) {
            configurable.f20956c = (HashMap) map.clone();
        }
        LinkedHashMap<String, String> linkedHashMap = this.G;
        if (linkedHashMap != null) {
            configurable.G = (LinkedHashMap) linkedHashMap.clone();
        }
        ArrayList<String> arrayList = this.H;
        if (arrayList != null) {
            configurable.H = (ArrayList) arrayList.clone();
        }
        return configurable;
    }

    void d(Configurable configurable, boolean z) {
        synchronized (this.f20956c) {
            for (Map.Entry<Object, Object> entry : this.f20956c.entrySet()) {
                Object key = entry.getKey();
                if (z || !configurable.B0(key)) {
                    if (key instanceof String) {
                        configurable.k1((String) key, entry.getValue());
                    } else {
                        configurable.j1(key, entry.getValue());
                    }
                }
            }
        }
    }

    @Deprecated
    public String d0(String str) {
        return this.f20955b.getProperty(str);
    }

    public void d1(boolean z) {
        this.x = Boolean.valueOf(z);
        this.f20955b.setProperty("auto_flush", String.valueOf(z));
    }

    String e(boolean z, boolean z2) throws TemplateException {
        if (z) {
            String strJ0 = j0();
            if (strJ0 != null) {
                return strJ0;
            }
            if (z2) {
                return RequestConstant.TRUE;
            }
            throw new _MiscTemplateException(W());
        }
        String strM = M();
        if (strM != null) {
            return strM;
        }
        if (z2) {
            return RequestConstant.FALSE;
        }
        throw new _MiscTemplateException(W());
    }

    public Set<String> e0(boolean z) {
        return new uj4(z ? M : L);
    }

    public void e1(Map map) {
        NullArgumentException.check("map", map);
        synchronized (this) {
            LinkedHashMap<String, String> linkedHashMap = this.G;
            if (linkedHashMap != null) {
                linkedHashMap.clear();
            }
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw new IllegalArgumentException("Key in Map wasn't a String, but a(n) " + key.getClass().getName() + ".");
                }
                Object value = entry.getValue();
                if (!(value instanceof String)) {
                    throw new IllegalArgumentException("Value in Map wasn't a String, but a(n) " + value.getClass().getName() + ".");
                }
                a((String) key, (String) value);
            }
        }
    }

    public boolean f0() {
        Boolean bool = this.y;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.f0();
        }
        return true;
    }

    public void f1(List list) {
        NullArgumentException.check("templateNames", list);
        synchronized (this) {
            ArrayList<String> arrayList = this.H;
            if (arrayList != null) {
                arrayList.clear();
            }
            for (Object obj : list) {
                if (!(obj instanceof String)) {
                    throw new IllegalArgumentException("List items must be String-s.");
                }
                b((String) obj, (this instanceof freemarker.template.a) && ((freemarker.template.a) this).n().intValue() < freemarker.template.n.h);
            }
        }
    }

    public st3 g0() {
        st3 st3Var = this.p;
        return st3Var != null ? st3Var : this.f20954a.g0();
    }

    public void g1(String str) {
        NullArgumentException.check("booleanFormat", str);
        if (str.equals("true,false")) {
            this.m = null;
            this.n = null;
        } else if (str.equals(bt.aD)) {
            this.m = RequestConstant.TRUE;
            this.n = RequestConstant.FALSE;
        } else {
            int iIndexOf = str.indexOf(44);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Setting value must be a string that contains two comma-separated values for true and false, or it must be \"c\", but it was " + iq3.G(str) + ".");
            }
            this.m = str.substring(0, iIndexOf);
            this.n = str.substring(iIndexOf + 1);
        }
        this.l = str;
        this.f20955b.setProperty("boolean_format", str);
    }

    public String h0() {
        String str = this.f;
        return str != null ? str : this.f20954a.h0();
    }

    public void h1(boolean z) {
        Integer numValueOf = Integer.valueOf(z ? 1 : 0);
        this.o = numValueOf;
        this.f20955b.setProperty("classic_compatible", c(numValueOf));
    }

    public TimeZone i0() {
        TimeZone timeZone = this.i;
        return timeZone != null ? timeZone : this.f20954a.i0();
    }

    public void i1(int i) {
        if (i >= 0 && i <= 2) {
            this.o = Integer.valueOf(i);
            return;
        }
        throw new IllegalArgumentException("Unsupported \"classicCompatibility\": " + i);
    }

    String j0() {
        if (this.l != null) {
            return this.m;
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.j0();
        }
        return null;
    }

    void j1(Object obj, Object obj2) {
        synchronized (this.f20956c) {
            this.f20956c.put(obj, obj2);
        }
    }

    public x04 k0() {
        x04 x04Var = this.B;
        return x04Var != null ? x04Var : this.f20954a.k0();
    }

    public void k1(String str, Object obj) {
        synchronized (this.f20956c) {
            this.f20956c.put(str, obj);
        }
    }

    public String l0() {
        if (this.w) {
            return this.v;
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.l0();
        }
        return null;
    }

    public void l1(Map<String, ? extends ot3> map) {
        NullArgumentException.check("customDateFormats", map);
        K1(map.keySet());
        this.E = map;
    }

    public boolean m0() {
        Boolean bool = this.D;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.m0();
        }
        return false;
    }

    public void m1(Map<String, ? extends ku3> map) {
        NullArgumentException.check("customNumberFormats", map);
        K1(map.keySet());
        this.F = map;
    }

    public boolean n0() {
        Map<String, ? extends ot3> map;
        Map<String, ? extends ku3> map2 = this.F;
        return !(map2 == null || map2.isEmpty()) || !((map = this.E) == null || map.isEmpty()) || (a0() != null && a0().n0());
    }

    public void n1(String str) {
        NullArgumentException.check("dateFormat", str);
        this.g = str;
        this.f20955b.setProperty("date_format", str);
    }

    public void o1(String str) {
        NullArgumentException.check("dateTimeFormat", str);
        this.h = str;
        this.f20955b.setProperty("datetime_format", str);
    }

    public void p1(Boolean bool) {
        this.J = bool;
        this.K = true;
    }

    public freemarker.core.c q() {
        freemarker.core.c cVar = this.r;
        return cVar != null ? cVar : this.f20954a.q();
    }

    protected TemplateException q0(String str, String str2) {
        return new _MiscTemplateException(L(), "Invalid value for setting ", new fj4(str), ": ", new fj4(str2));
    }

    public void q1(boolean z) {
        this.I = Boolean.valueOf(z);
    }

    public boolean r0() {
        Boolean bool = this.A;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.r0();
        }
        return false;
    }

    public void r1(Locale locale) {
        NullArgumentException.check("locale", locale);
        this.d = locale;
        this.f20955b.setProperty("locale", locale.toString());
    }

    public boolean s0() {
        return this.A != null;
    }

    public void s1(boolean z) {
        this.C = Boolean.valueOf(z);
        this.f20955b.setProperty("log_template_exceptions", String.valueOf(z));
    }

    public xg t() {
        xg xgVar = this.q;
        return xgVar != null ? xgVar : this.f20954a.t();
    }

    public boolean t0() {
        return this.r != null;
    }

    public void t1(it3 it3Var) {
        NullArgumentException.check("newBuiltinClassResolver", it3Var);
        this.z = it3Var;
        this.f20955b.setProperty("new_builtin_class_resolver", it3Var.getClass().getName());
    }

    public boolean u() {
        Boolean bool = this.x;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f20954a;
        if (configurable != null) {
            return configurable.u();
        }
        return true;
    }

    public boolean u0() {
        return this.q != null;
    }

    public void u1(String str) {
        NullArgumentException.check("numberFormat", str);
        this.e = str;
        this.f20955b.setProperty("number_format", str);
    }

    public Map<String, String> v() {
        LinkedHashMap<String, String> linkedHashMap = this.G;
        return linkedHashMap != null ? linkedHashMap : this.f20954a.v();
    }

    public boolean v0() {
        return this.x != null;
    }

    public void v1(freemarker.template.h hVar) {
        NullArgumentException.check("objectWrapper", hVar);
        this.s = hVar;
        this.f20955b.setProperty("object_wrapper", hVar.getClass().getName());
    }

    public Map<String, String> w() {
        return this.G;
    }

    public boolean w0() {
        return this.G != null;
    }

    public void w1(String str) {
        this.t = str;
        if (str != null) {
            this.f20955b.setProperty("output_encoding", str);
        } else {
            this.f20955b.remove("output_encoding");
        }
        this.u = true;
    }

    public List<String> x() {
        ArrayList<String> arrayList = this.H;
        return arrayList != null ? arrayList : this.f20954a.x();
    }

    public boolean x0() {
        return this.H != null;
    }

    void x1(Configurable configurable) {
        this.f20954a = configurable;
    }

    public List<String> y() {
        return this.H;
    }

    public boolean y0() {
        return this.l != null;
    }

    public void y1(TimeZone timeZone) {
        this.j = timeZone;
        this.k = true;
        this.f20955b.setProperty("sql_date_and_time_time_zone", timeZone != null ? timeZone.getID() : "null");
    }

    public String z() {
        String str = this.l;
        return str != null ? str : this.f20954a.z();
    }

    public boolean z0() {
        Integer num = this.o;
        return num != null ? num.intValue() != 0 : this.f20954a.z0();
    }

    public void z1(String str, String str2) throws TemplateException {
        try {
            boolean z = false;
            if ("locale".equals(str)) {
                if ("JVM default".equalsIgnoreCase(str2)) {
                    r1(Locale.getDefault());
                } else {
                    r1(iq3.v(str2));
                }
            } else if ("number_format".equals(str) || "numberFormat".equals(str)) {
                u1(str2);
            } else if ("custom_number_formats".equals(str) || "customNumberFormats".equals(str)) {
                Map<String, ? extends ku3> map = (Map) _ObjectBuilderSettingEvaluator.i(str2, Map.class, false, tj4.a());
                i8.c("Map keys", String.class, map.keySet());
                i8.c("Map values", ku3.class, map.values());
                m1(map);
            } else if ("time_format".equals(str) || "timeFormat".equals(str)) {
                D1(str2);
            } else if ("date_format".equals(str) || "dateFormat".equals(str)) {
                n1(str2);
            } else if ("datetime_format".equals(str) || "datetimeFormat".equals(str)) {
                o1(str2);
            } else if ("custom_date_formats".equals(str) || "customDateFormats".equals(str)) {
                Map<String, ? extends ot3> map2 = (Map) _ObjectBuilderSettingEvaluator.i(str2, Map.class, false, tj4.a());
                i8.c("Map keys", String.class, map2.keySet());
                i8.c("Map values", ot3.class, map2.values());
                l1(map2);
            } else if ("time_zone".equals(str) || "timeZone".equals(str)) {
                E1(Z0(str2));
            } else {
                TimeZone timeZoneZ0 = null;
                Boolean boolValueOf = null;
                HashSet hashSet = null;
                if ("sql_date_and_time_time_zone".equals(str) || "sqlDateAndTimeTimeZone".equals(str)) {
                    if (!str2.equals("null")) {
                        timeZoneZ0 = Z0(str2);
                    }
                    y1(timeZoneZ0);
                } else if ("classic_compatible".equals(str) || "classicCompatible".equals(str)) {
                    char cCharAt = (str2 == null || str2.length() <= 0) ? (char) 0 : str2.charAt(0);
                    if (Character.isDigit(cCharAt) || cCharAt == '+' || cCharAt == '-') {
                        i1(Integer.parseInt(str2));
                    } else {
                        h1(str2 != null ? iq3.y(str2) : false);
                    }
                } else if ("template_exception_handler".equals(str) || "templateExceptionHandler".equals(str)) {
                    if (str2.indexOf(46) != -1) {
                        C1((st3) _ObjectBuilderSettingEvaluator.i(str2, st3.class, false, tj4.a()));
                    } else if ("debug".equalsIgnoreCase(str2)) {
                        C1(st3.f26311c);
                    } else if ("html_debug".equalsIgnoreCase(str2) || "htmlDebug".equals(str2)) {
                        C1(st3.d);
                    } else if ("ignore".equalsIgnoreCase(str2)) {
                        C1(st3.f26309a);
                    } else if ("rethrow".equalsIgnoreCase(str2)) {
                        C1(st3.f26310b);
                    } else {
                        if (!"default".equalsIgnoreCase(str2) || !(this instanceof freemarker.template.a)) {
                            throw q0(str, str2);
                        }
                        ((freemarker.template.a) this).G2();
                    }
                } else if ("attempt_exception_reporter".equals(str) || "attemptExceptionReporter".equals(str)) {
                    if (str2.indexOf(46) != -1) {
                        c1((xg) _ObjectBuilderSettingEvaluator.i(str2, xg.class, false, tj4.a()));
                    } else if ("log_error".equalsIgnoreCase(str2) || "logError".equals(str2)) {
                        c1(xg.f27753a);
                    } else if ("log_warn".equalsIgnoreCase(str2) || "logWarn".equals(str2)) {
                        c1(xg.f27754b);
                    } else {
                        if (!"default".equalsIgnoreCase(str2) || !(this instanceof freemarker.template.a)) {
                            throw q0(str, str2);
                        }
                        ((freemarker.template.a) this).E2();
                    }
                } else if ("arithmetic_engine".equals(str) || "arithmeticEngine".equals(str)) {
                    if (str2.indexOf(46) != -1) {
                        b1((freemarker.core.c) _ObjectBuilderSettingEvaluator.i(str2, freemarker.core.c.class, false, tj4.a()));
                    } else if ("bigdecimal".equalsIgnoreCase(str2)) {
                        b1(freemarker.core.c.d);
                    } else {
                        if (!"conservative".equalsIgnoreCase(str2)) {
                            throw q0(str, str2);
                        }
                        b1(freemarker.core.c.e);
                    }
                } else if ("object_wrapper".equals(str) || "objectWrapper".equals(str)) {
                    if ("default".equalsIgnoreCase(str2)) {
                        if (this instanceof freemarker.template.a) {
                            ((freemarker.template.a) this).F2();
                        } else {
                            v1(freemarker.template.a.a2(freemarker.template.a.E0));
                        }
                    } else if ("default_2_3_0".equalsIgnoreCase(str2)) {
                        v1(freemarker.template.a.a2(freemarker.template.a.E0));
                    } else if ("simple".equalsIgnoreCase(str2)) {
                        v1(freemarker.template.h.d);
                    } else if ("beans".equalsIgnoreCase(str2)) {
                        v1(freemarker.template.h.f21328b);
                    } else if ("jython".equalsIgnoreCase(str2)) {
                        hs1 hs1Var = hs1.h;
                        v1((freemarker.template.h) hs1.class.getField("INSTANCE").get(null));
                    } else {
                        v1((freemarker.template.h) _ObjectBuilderSettingEvaluator.i(str2, freemarker.template.h.class, false, tj4.a()));
                    }
                } else if ("boolean_format".equals(str) || "booleanFormat".equals(str)) {
                    g1(str2);
                } else if ("output_encoding".equals(str) || "outputEncoding".equals(str)) {
                    w1(str2);
                } else if ("url_escaping_charset".equals(str) || "urlEscapingCharset".equals(str)) {
                    G1(str2);
                } else if ("strict_bean_models".equals(str) || "strictBeanModels".equals(str)) {
                    B1(iq3.y(str2));
                } else if ("auto_flush".equals(str) || "autoFlush".equals(str)) {
                    d1(iq3.y(str2));
                } else if ("show_error_tips".equals(str) || "showErrorTips".equals(str)) {
                    A1(iq3.y(str2));
                } else if ("api_builtin_enabled".equals(str) || "apiBuiltinEnabled".equals(str)) {
                    a1(iq3.y(str2));
                } else if ("truncate_builtin_algorithm".equals(str) || "truncateBuiltinAlgorithm".equals(str)) {
                    if ("ascii".equalsIgnoreCase(str2)) {
                        F1(DefaultTruncateBuiltinAlgorithm.j);
                    } else if ("unicode".equalsIgnoreCase(str2)) {
                        F1(DefaultTruncateBuiltinAlgorithm.k);
                    } else {
                        F1((x04) _ObjectBuilderSettingEvaluator.i(str2, x04.class, false, tj4.a()));
                    }
                } else if ("new_builtin_class_resolver".equals(str) || "newBuiltinClassResolver".equals(str)) {
                    if ("unrestricted".equals(str2)) {
                        t1(it3.f22857a);
                    } else if ("safer".equals(str2)) {
                        t1(it3.f22858b);
                    } else if ("allows_nothing".equals(str2) || "allowsNothing".equals(str2)) {
                        t1(it3.f22859c);
                    } else if (str2.indexOf(Constants.COLON_SEPARATOR) != -1) {
                        ArrayList arrayListY0 = Y0(str2);
                        List list = null;
                        for (int i = 0; i < arrayListY0.size(); i++) {
                            b bVar = (b) arrayListY0.get(i);
                            String str3 = (String) bVar.a();
                            List list2 = (List) bVar.b();
                            if (str3.equals("allowed_classes") || str3.equals("allowedClasses")) {
                                hashSet = new HashSet(list2);
                            } else {
                                if (!str3.equals("trusted_templates") && !str3.equals("trustedTemplates")) {
                                    throw new ParseException("Unrecognized list segment key: " + iq3.G(str3) + ". Supported keys are: \"allowed_classes\", \"allowedClasses\", \"trusted_templates\", \"trustedTemplates\". ", 0, 0);
                                }
                                list = list2;
                            }
                        }
                        t1(new pn2(hashSet, list));
                    } else {
                        if ("allow_nothing".equals(str2)) {
                            throw new IllegalArgumentException("The correct value would be: allows_nothing");
                        }
                        if ("allowNothing".equals(str2)) {
                            throw new IllegalArgumentException("The correct value would be: allowsNothing");
                        }
                        if (str2.indexOf(46) == -1) {
                            throw q0(str, str2);
                        }
                        t1((it3) _ObjectBuilderSettingEvaluator.i(str2, it3.class, false, tj4.a()));
                    }
                } else if ("log_template_exceptions".equals(str) || "logTemplateExceptions".equals(str)) {
                    s1(iq3.y(str2));
                } else if ("wrap_unchecked_exceptions".equals(str) || "wrapUncheckedExceptions".equals(str)) {
                    H1(iq3.y(str2));
                } else if ("lazy_auto_imports".equals(str) || "lazyAutoImports".equals(str)) {
                    if (!str2.equals("null")) {
                        boolValueOf = Boolean.valueOf(iq3.y(str2));
                    }
                    p1(boolValueOf);
                } else if ("lazy_imports".equals(str) || "lazyImports".equals(str)) {
                    q1(iq3.y(str2));
                } else if ("auto_include".equals(str) || "autoInclude".equals(str)) {
                    f1(X0(str2));
                } else if ("auto_import".equals(str) || "autoImport".equals(str)) {
                    e1(W0(str2));
                } else {
                    z = true;
                }
            }
            if (z) {
                throw J1(str);
            }
        } catch (Exception e) {
            throw I1(str, str2, e);
        }
    }

    protected Configurable(Version version) {
        freemarker.template.n.a(version);
        this.f20954a = null;
        this.f20955b = new Properties();
        Locale localeE = freemarker.template.n.e();
        this.d = localeE;
        this.f20955b.setProperty("locale", localeE.toString());
        TimeZone timeZoneH = freemarker.template.n.h();
        this.i = timeZoneH;
        this.f20955b.setProperty("time_zone", timeZoneH.getID());
        this.j = null;
        this.f20955b.setProperty("sql_date_and_time_time_zone", String.valueOf((Object) null));
        this.e = "number";
        this.f20955b.setProperty("number_format", "number");
        this.f = "";
        this.f20955b.setProperty("time_format", "");
        this.g = "";
        this.f20955b.setProperty("date_format", "");
        this.h = "";
        this.f20955b.setProperty("datetime_format", "");
        Integer num = 0;
        this.o = num;
        this.f20955b.setProperty("classic_compatible", num.toString());
        st3 st3VarG = freemarker.template.n.g(version);
        this.p = st3VarG;
        this.f20955b.setProperty("template_exception_handler", st3VarG.getClass().getName());
        this.D = Boolean.valueOf(freemarker.template.n.i(version));
        this.q = freemarker.template.n.d(version);
        c.a aVar = freemarker.core.c.d;
        this.r = aVar;
        this.f20955b.setProperty("arithmetic_engine", aVar.getClass().getName());
        this.s = freemarker.template.a.a2(version);
        Boolean bool = Boolean.TRUE;
        this.x = bool;
        this.f20955b.setProperty("auto_flush", bool.toString());
        it3 it3Var = it3.f22857a;
        this.z = it3Var;
        this.f20955b.setProperty("new_builtin_class_resolver", it3Var.getClass().getName());
        this.B = DefaultTruncateBuiltinAlgorithm.j;
        this.y = bool;
        this.f20955b.setProperty("show_error_tips", bool.toString());
        Boolean bool2 = Boolean.FALSE;
        this.A = bool2;
        this.f20955b.setProperty("api_builtin_enabled", bool2.toString());
        Boolean boolValueOf = Boolean.valueOf(freemarker.template.n.f(version));
        this.C = boolValueOf;
        this.f20955b.setProperty("log_template_exceptions", boolValueOf.toString());
        g1("true,false");
        this.f20956c = new HashMap<>();
        this.E = Collections.emptyMap();
        this.F = Collections.emptyMap();
        this.I = bool2;
        this.K = true;
        o0();
        p0();
    }

    public Configurable(Configurable configurable) {
        this.f20954a = configurable;
        this.f20955b = new Properties(configurable.f20955b);
        this.f20956c = new HashMap<>(0);
    }
}
