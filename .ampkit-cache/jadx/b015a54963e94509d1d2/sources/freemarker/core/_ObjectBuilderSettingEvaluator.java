package freemarker.core;

import anetwork.channel.util.RequestConstant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.bc1;
import defpackage.bu3;
import defpackage.e20;
import defpackage.g34;
import defpackage.iq2;
import defpackage.iq3;
import defpackage.lq2;
import defpackage.lw2;
import defpackage.ov0;
import defpackage.px0;
import defpackage.s33;
import defpackage.sv0;
import defpackage.tg4;
import defpackage.tj4;
import defpackage.uo2;
import defpackage.ut3;
import defpackage.vg4;
import defpackage.wg4;
import defpackage.x72;
import defpackage.xf2;
import freemarker.template.TemplateModelException;
import freemarker.template.Version;
import freemarker.template.utility.ClassUtil;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class _ObjectBuilderSettingEvaluator {
    private static Map<String, String> g;
    private static final Object h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f20991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20992c;
    private final tj4 d;
    private int e;
    private boolean f = false;

    private static class LegacyExceptionWrapperSettingEvaluationExpression extends _ObjectBuilderSettingEvaluationException {
        public LegacyExceptionWrapperSettingEvaluationExpression(Throwable th) {
            super("Legacy operation failed", th);
            if (!(th instanceof ClassNotFoundException) && !(th instanceof InstantiationException) && !(th instanceof IllegalAccessException)) {
                throw new IllegalArgumentException();
            }
        }

        public void rethrowLegacy() throws IllegalAccessException, InstantiationException, ClassNotFoundException {
            Throwable cause = getCause();
            if (cause instanceof ClassNotFoundException) {
                throw ((ClassNotFoundException) cause);
            }
            if (cause instanceof InstantiationException) {
                throw ((InstantiationException) cause);
            }
            if (!(cause instanceof IllegalAccessException)) {
                throw new BugException();
            }
            throw ((IllegalAccessException) cause);
        }
    }

    private class b extends c {
        private String e;
        private boolean f;
        private boolean g;

        private b() {
            super();
        }

        private Object g(Object obj) throws _ObjectBuilderSettingEvaluationException {
            Class<?> cls = obj.getClass();
            try {
                try {
                    return obj.getClass().getMethod("build", null).invoke(obj, null);
                } catch (Exception e) {
                    e = e;
                    if (e instanceof InvocationTargetException) {
                        e = ((InvocationTargetException) e).getTargetException();
                    }
                    throw new _ObjectBuilderSettingEvaluationException("Failed to call build() method on " + cls.getName() + " instance", e);
                }
            } catch (NoSuchMethodException e2) {
                throw new _ObjectBuilderSettingEvaluationException("The " + cls.getName() + " builder class must have a public build() method", e2);
            } catch (Exception e3) {
                throw new _ObjectBuilderSettingEvaluationException("Failed to get the build() method of the " + cls.getName() + " builder class", e3);
            }
        }

        private Object h(Class cls) throws _ObjectBuilderSettingEvaluationException {
            if (j()) {
                try {
                    return cls.newInstance();
                } catch (Exception e) {
                    throw new _ObjectBuilderSettingEvaluationException("Failed to call " + cls.getName() + " 0-argument constructor", e);
                }
            }
            freemarker.ext.beans.f fVarB = _ObjectBuilderSettingEvaluator.this.d.b();
            ArrayList arrayList = new ArrayList(this.f20993a.size());
            for (int i = 0; i < this.f20993a.size(); i++) {
                try {
                    arrayList.add(fVarB.b(this.f20993a.get(i)));
                } catch (TemplateModelException e2) {
                    throw new _ObjectBuilderSettingEvaluationException("Failed to wrap arg #" + (i + 1), e2);
                }
            }
            try {
                return fVarB.F(cls, arrayList);
            } catch (Exception e3) {
                throw new _ObjectBuilderSettingEvaluationException("Failed to call " + cls.getName() + " constructor", e3);
            }
        }

        private Object i(String str) throws _ObjectBuilderSettingEvaluationException {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                throw new IllegalArgumentException();
            }
            String strB = _ObjectBuilderSettingEvaluator.B(str.substring(0, iLastIndexOf));
            String strSubstring = str.substring(iLastIndexOf + 1);
            try {
                try {
                    Field field = ClassUtil.d(strB).getField(strSubstring);
                    if ((field.getModifiers() & 8) == 0) {
                        throw new _ObjectBuilderSettingEvaluationException("Referred field isn't static: " + field);
                    }
                    if ((field.getModifiers() & 1) == 0) {
                        throw new _ObjectBuilderSettingEvaluationException("Referred field isn't public: " + field);
                    }
                    if (field.getName().equals("INSTANCE")) {
                        throw new _ObjectBuilderSettingEvaluationException("The INSTANCE field is only accessible through pseudo-constructor call: " + strB + "()");
                    }
                    try {
                        return field.get(null);
                    } catch (Exception e) {
                        throw new _ObjectBuilderSettingEvaluationException("Failed to get field value: " + field, e);
                    }
                } catch (Exception e2) {
                    throw new _ObjectBuilderSettingEvaluationException("Failed to get field " + iq3.G(strSubstring) + " from class " + iq3.G(strB) + ".", e2);
                }
            } catch (Exception e3) {
                throw new _ObjectBuilderSettingEvaluationException("Failed to get field's parent class, " + iq3.G(strB) + ".", e3);
            }
        }

        private boolean j() {
            return this.f20993a.isEmpty() && this.f20995c.isEmpty();
        }

        /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0105  */
        @Override // freemarker.core._ObjectBuilderSettingEvaluator.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        Object a() throws ClassNotFoundException, _ObjectBuilderSettingEvaluationException {
            Class clsD;
            if (this.g) {
                if (this.f) {
                    return i(this.e);
                }
                throw new BugException();
            }
            try {
                if (!_ObjectBuilderSettingEvaluator.this.f) {
                    try {
                        try {
                            return ClassUtil.d(this.e).newInstance();
                        } catch (ClassNotFoundException e) {
                            throw new LegacyExceptionWrapperSettingEvaluationExpression(e);
                        }
                    } catch (IllegalAccessException e2) {
                        throw new LegacyExceptionWrapperSettingEvaluationExpression(e2);
                    } catch (InstantiationException e3) {
                        throw new LegacyExceptionWrapperSettingEvaluationExpression(e3);
                    }
                }
                boolean z = true;
                try {
                    clsD = ClassUtil.d(this.e + "Builder");
                } catch (ClassNotFoundException unused) {
                    try {
                        clsD = ClassUtil.d(this.e);
                        z = false;
                    } catch (Exception e4) {
                        if (this.f) {
                            try {
                                return i(this.e);
                            } catch (_ObjectBuilderSettingEvaluationException unused2) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Failed to get class ");
                                sb.append(iq3.G(this.e));
                                sb.append(!z ? " (also failed to resolve name as static field)" : "");
                                sb.append(".");
                                throw new _ObjectBuilderSettingEvaluationException(sb.toString(), e4);
                            }
                        }
                        z = false;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Failed to get class ");
                        sb2.append(iq3.G(this.e));
                        sb2.append(!z ? " (also failed to resolve name as static field)" : "");
                        sb2.append(".");
                        throw new _ObjectBuilderSettingEvaluationException(sb2.toString(), e4);
                    }
                }
                if (!z && j()) {
                    try {
                        Field field = clsD.getField("INSTANCE");
                        if ((field.getModifiers() & 9) == 9) {
                            return field.get(null);
                        }
                    } catch (NoSuchFieldException unused3) {
                    } catch (Exception e5) {
                        throw new _ObjectBuilderSettingEvaluationException("Error when trying to access " + iq3.G(this.e) + ".INSTANCE", e5);
                    }
                }
                Object objH = h(clsD);
                _ObjectBuilderSettingEvaluator.this.A(objH, this.f20994b, this.f20995c);
                if (z) {
                    return g(objH);
                }
                if (!(objH instanceof tg4)) {
                    return objH;
                }
                ((tg4) objH).d();
                return objH;
            } catch (LegacyExceptionWrapperSettingEvaluationExpression e6) {
                if (!this.f || this.e.indexOf(46) == -1) {
                    throw e6;
                }
                try {
                    return i(this.e);
                } catch (_ObjectBuilderSettingEvaluationException unused4) {
                    throw e6;
                }
            }
        }

        @Override // freemarker.core._ObjectBuilderSettingEvaluator.c
        protected boolean b() {
            return true;
        }
    }

    private abstract class c extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected List f20993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected List f20994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected List f20995c;

        private c() {
            super();
            this.f20993a = new ArrayList();
            this.f20994b = new ArrayList();
            this.f20995c = new ArrayList();
        }

        protected abstract boolean b();
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f20996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f20997b;

        public d(Object obj, Object obj2) {
            this.f20996a = obj;
            this.f20997b = obj2;
        }
    }

    private class e extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<Object> f20998a;

        private e() {
            super();
            this.f20998a = new ArrayList();
        }

        @Override // freemarker.core._ObjectBuilderSettingEvaluator.h
        Object a() throws _ObjectBuilderSettingEvaluationException {
            ArrayList arrayList = new ArrayList(this.f20998a.size());
            Iterator<Object> it = this.f20998a.iterator();
            while (it.hasNext()) {
                arrayList.add(_ObjectBuilderSettingEvaluator.this.g(it.next()));
            }
            return arrayList;
        }

        void b(Object obj) {
            this.f20998a.add(obj);
        }

        public int c() {
            return this.f20998a.size();
        }
    }

    private class f extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<d> f21000a;

        private f() {
            super();
            this.f21000a = new ArrayList();
        }

        @Override // freemarker.core._ObjectBuilderSettingEvaluator.h
        Object a() throws _ObjectBuilderSettingEvaluationException {
            LinkedHashMap linkedHashMap = new LinkedHashMap((this.f21000a.size() * 4) / 3, 1.0f);
            for (d dVar : this.f21000a) {
                Object objG = _ObjectBuilderSettingEvaluator.this.g(dVar.f20996a);
                if (objG == null) {
                    throw new _ObjectBuilderSettingEvaluationException("Map can't use null as key.");
                }
                linkedHashMap.put(objG, _ObjectBuilderSettingEvaluator.this.g(dVar.f20997b));
            }
            return linkedHashMap;
        }

        void b(d dVar) {
            this.f21000a.add(dVar);
        }

        public int c() {
            return this.f21000a.size();
        }
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21002a;

        public g(String str) {
            this.f21002a = str;
        }
    }

    private static abstract class h {
        private h() {
        }

        abstract Object a() throws _ObjectBuilderSettingEvaluationException;
    }

    private _ObjectBuilderSettingEvaluator(String str, int i, Class cls, boolean z, tj4 tj4Var) {
        this.f20990a = str;
        this.e = i;
        this.f20991b = cls;
        this.f20992c = z;
        this.d = tj4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Object obj, List list, List list2) throws _ObjectBuilderSettingEvaluationException {
        if (list.isEmpty()) {
            return;
        }
        Class<?> cls = obj.getClass();
        try {
            PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(cls).getPropertyDescriptors();
            HashMap map = new HashMap((propertyDescriptors.length * 4) / 3, 1.0f);
            for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
                Method writeMethod = propertyDescriptor.getWriteMethod();
                if (writeMethod != null) {
                    map.put(propertyDescriptor.getName(), writeMethod);
                }
            }
            ut3 ut3Var = null;
            for (int i = 0; i < list.size(); i++) {
                String str = (String) list.get(i);
                if (!map.containsKey(str)) {
                    throw new _ObjectBuilderSettingEvaluationException("The " + cls.getName() + " class has no writeable JavaBeans property called " + iq3.G(str) + ".");
                }
                Method method = (Method) map.put(str, null);
                if (method == null) {
                    throw new _ObjectBuilderSettingEvaluationException("JavaBeans property " + iq3.G(str) + " is set twice.");
                }
                if (ut3Var == null) {
                    try {
                        freemarker.template.l lVarB = this.d.b().b(obj);
                        if (!(lVarB instanceof ut3)) {
                            throw new _ObjectBuilderSettingEvaluationException("The " + cls.getName() + " class is not a wrapped as TemplateHashModel.");
                        }
                        ut3Var = (ut3) lVarB;
                    } catch (Exception e2) {
                        throw new _ObjectBuilderSettingEvaluationException("Failed to set " + iq3.G(str), e2);
                    }
                }
                freemarker.template.l lVar = ut3Var.get(method.getName());
                if (lVar == null) {
                    throw new _ObjectBuilderSettingEvaluationException("Can't find " + method + " as FreeMarker method.");
                }
                if (!(lVar instanceof bu3)) {
                    throw new _ObjectBuilderSettingEvaluationException(iq3.G(method.getName()) + " wasn't a TemplateMethodModelEx.");
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.d.b().b(list2.get(i)));
                ((bu3) lVar).exec(arrayList);
            }
        } catch (Exception e3) {
            throw new _ObjectBuilderSettingEvaluationException("Failed to inspect " + cls.getName() + " class", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized String B(String str) {
        if (g == null) {
            HashMap map = new HashMap();
            g = map;
            f(map, freemarker.template.b.class);
            f(g, freemarker.ext.beans.f.class);
            f(g, freemarker.template.i.class);
            f(g, v7.class);
            f(g, iq2.class);
            f(g, sv0.class);
            f(g, ov0.class);
            f(g, lq2.class);
            f(g, defpackage.c6.class);
            f(g, uo2.class);
            f(g, xf2.class);
            f(g, e20.class);
            f(g, x72.class);
            f(g, px0.class);
            f(g, bc1.class);
            f(g, vg4.class);
            f(g, wg4.class);
            f(g, s33.class);
            f(g, lw2.class);
            f(g, g34.class);
            f(g, DefaultTruncateBuiltinAlgorithm.class);
            f(g, Locale.class);
            g.put("TimeZone", "freemarker.core._TimeZone");
            g.put("markup", "freemarker.core._Markup");
            f(g, freemarker.template.a.class);
        }
        String str2 = g.get(str);
        if (str2 != null) {
            str = str2;
        }
        return str;
    }

    private void C() {
        while (this.e != this.f20990a.length() && Character.isWhitespace(this.f20990a.charAt(this.e))) {
            this.e++;
        }
    }

    private static void f(Map map, Class<?> cls) {
        map.put(cls.getSimpleName(), cls.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object g(Object obj) throws _ObjectBuilderSettingEvaluationException {
        return obj instanceof h ? ((h) obj).a() : obj;
    }

    private Object h() throws IllegalAccessException, InstantiationException, ClassNotFoundException, _ObjectBuilderSettingEvaluationException {
        Object objG;
        C();
        try {
            objG = g(u(false, true, false, true));
        } catch (LegacyExceptionWrapperSettingEvaluationExpression e2) {
            e2.rethrowLegacy();
            objG = null;
        }
        C();
        if (this.e != this.f20990a.length()) {
            throw new _ObjectBuilderSettingEvaluationException("end-of-expression", this.f20990a, this.e);
        }
        if (objG == null && !this.f20992c) {
            throw new _ObjectBuilderSettingEvaluationException("Value can't be null.");
        }
        if (objG == null || this.f20991b.isInstance(objG)) {
            return objG;
        }
        throw new _ObjectBuilderSettingEvaluationException("The resulting object (of class " + objG.getClass() + ") is not a(n) " + this.f20991b.getName() + ".");
    }

    public static Object i(String str, Class cls, boolean z, tj4 tj4Var) throws IllegalAccessException, InstantiationException, ClassNotFoundException, _ObjectBuilderSettingEvaluationException {
        return new _ObjectBuilderSettingEvaluator(str, 0, cls, z, tj4Var).h();
    }

    private Object j(boolean z, boolean z2) throws _ObjectBuilderSettingEvaluationException {
        int i = this.e;
        b bVar = new b();
        bVar.f = true;
        String strL = l(z);
        if (strL == null) {
            if (z) {
                return h;
            }
            throw new _ObjectBuilderSettingEvaluationException("class name", this.f20990a, this.e);
        }
        bVar.e = B(strL);
        if (!strL.equals(bVar.e)) {
            this.f = true;
            bVar.f = false;
        }
        C();
        char cP = p("(");
        if (cP == 0 && !z2) {
            if (strL.indexOf(46) == -1) {
                this.e = i;
                return h;
            }
            bVar.g = true;
        }
        if (cP != 0) {
            q(bVar);
            bVar.f = false;
        }
        return bVar;
    }

    private char k(String str, boolean z) throws _ObjectBuilderSettingEvaluationException {
        int i = 0;
        char cCharAt = this.e < this.f20990a.length() ? this.f20990a.charAt(this.e) : (char) 0;
        if (str.indexOf(cCharAt) != -1) {
            this.e++;
            return cCharAt;
        }
        if (z) {
            return (char) 0;
        }
        StringBuilder sb = new StringBuilder();
        while (i < str.length()) {
            if (i != 0) {
                sb.append(" or ");
            }
            int i2 = i + 1;
            sb.append(iq3.G(str.substring(i, i2)));
            i = i2;
        }
        throw new _ObjectBuilderSettingEvaluationException(sb.toString(), this.f20990a, this.e);
    }

    private String l(boolean z) throws _ObjectBuilderSettingEvaluationException {
        int i = this.e;
        StringBuilder sb = new StringBuilder();
        while (true) {
            String strS = s(true);
            if (strS == null) {
                if (!z) {
                    throw new _ObjectBuilderSettingEvaluationException("name", this.f20990a, this.e);
                }
                this.e = i;
                return null;
            }
            sb.append(strS);
            C();
            if (this.e >= this.f20990a.length() || this.f20990a.charAt(this.e) != '.') {
                break;
            }
            sb.append('.');
            this.e++;
            C();
        }
        String string = sb.toString();
        if (!y(string)) {
            return string;
        }
        this.e = i;
        return null;
    }

    private Object m(boolean z) throws _ObjectBuilderSettingEvaluationException {
        if (this.e == this.f20990a.length() || this.f20990a.charAt(this.e) != '[') {
            if (z) {
                return h;
            }
            throw new _ObjectBuilderSettingEvaluationException("[", this.f20990a, this.e);
        }
        this.e++;
        e eVar = new e();
        while (true) {
            C();
            if (p("]") != 0) {
                return eVar;
            }
            if (eVar.c() != 0) {
                r(Constants.ACCEPT_TIME_SEPARATOR_SP);
                C();
            }
            eVar.b(u(false, false, false, true));
            C();
        }
    }

    private Object n(boolean z) throws _ObjectBuilderSettingEvaluationException {
        if (this.e == this.f20990a.length() || this.f20990a.charAt(this.e) != '{') {
            if (z) {
                return h;
            }
            throw new _ObjectBuilderSettingEvaluationException("{", this.f20990a, this.e);
        }
        this.e++;
        f fVar = new f();
        while (true) {
            C();
            if (p("}") != 0) {
                return fVar;
            }
            if (fVar.c() != 0) {
                r(Constants.ACCEPT_TIME_SEPARATOR_SP);
                C();
            }
            Object objU = u(false, false, false, true);
            C();
            r(Constants.COLON_SEPARATOR);
            C();
            fVar.b(new d(objU, u(false, false, false, true)));
            C();
        }
    }

    private Object o(boolean z, boolean z2) throws _ObjectBuilderSettingEvaluationException {
        int i = this.e;
        boolean z3 = false;
        boolean z4 = false;
        while (this.e != this.f20990a.length()) {
            char cCharAt = this.f20990a.charAt(this.e);
            if (cCharAt != '.') {
                if (!v(cCharAt) && cCharAt != '-') {
                    break;
                }
            } else if (z3) {
                z4 = true;
            } else {
                z3 = true;
            }
            this.e++;
        }
        int i2 = this.e;
        if (i == i2) {
            if (z) {
                return h;
            }
            throw new _ObjectBuilderSettingEvaluationException("number-like", this.f20990a, this.e);
        }
        String strSubstring = this.f20990a.substring(i, i2);
        if (z4) {
            try {
                return new Version(strSubstring);
            } catch (IllegalArgumentException e2) {
                throw new _ObjectBuilderSettingEvaluationException("Malformed version number: " + strSubstring, e2);
            }
        }
        String strValueOf = null;
        while (this.e != this.f20990a.length()) {
            char cCharAt2 = this.f20990a.charAt(this.e);
            if (Character.isLetter(cCharAt2)) {
                if (strValueOf == null) {
                    strValueOf = String.valueOf(cCharAt2);
                } else {
                    strValueOf = strValueOf + cCharAt2;
                }
                this.e++;
            }
        }
        try {
            if (strSubstring.endsWith(".")) {
                throw new NumberFormatException("A number can't end with a dot");
            }
            if (strSubstring.startsWith(".") || strSubstring.startsWith("-.") || strSubstring.startsWith("+.")) {
                throw new NumberFormatException("A number can't start with a dot");
            }
            if (strValueOf == null) {
                if (strSubstring.indexOf(46) != -1) {
                    return z2 ? new BigDecimal(strSubstring) : Double.valueOf(strSubstring);
                }
                BigInteger bigInteger = new BigInteger(strSubstring);
                int iBitLength = bigInteger.bitLength();
                return iBitLength <= 31 ? Integer.valueOf(bigInteger.intValue()) : iBitLength <= 63 ? Long.valueOf(bigInteger.longValue()) : bigInteger;
            }
            if (strValueOf.equalsIgnoreCase("l")) {
                return Long.valueOf(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase("bi")) {
                return new BigInteger(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase("bd")) {
                return new BigDecimal(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase("d")) {
                return Double.valueOf(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase("f")) {
                return Float.valueOf(strSubstring);
            }
            throw new _ObjectBuilderSettingEvaluationException("Unrecognized number type postfix: " + strValueOf);
        } catch (NumberFormatException e3) {
            throw new _ObjectBuilderSettingEvaluationException("Malformed number: " + strSubstring, e3);
        }
    }

    private char p(String str) throws _ObjectBuilderSettingEvaluationException {
        return k(str, true);
    }

    private void q(c cVar) throws _ObjectBuilderSettingEvaluationException {
        this.f = true;
        C();
        if (p(")") != ')') {
            do {
                C();
                Object objU = u(false, false, true, false);
                if (objU != h) {
                    C();
                    if (objU instanceof g) {
                        cVar.f20994b.add(((g) objU).f21002a);
                        C();
                        r(ContainerUtils.KEY_VALUE_DELIMITER);
                        C();
                        cVar.f20995c.add(g(u(false, false, true, true)));
                    } else {
                        if (!cVar.f20994b.isEmpty()) {
                            throw new _ObjectBuilderSettingEvaluationException("Positional parameters must precede named parameters");
                        }
                        if (!cVar.b()) {
                            throw new _ObjectBuilderSettingEvaluationException("Positional parameters not supported here");
                        }
                        cVar.f20993a.add(g(objU));
                    }
                    C();
                }
            } while (r(",)") == ',');
        }
    }

    private char r(String str) throws _ObjectBuilderSettingEvaluationException {
        return k(str, false);
    }

    private String s(boolean z) throws _ObjectBuilderSettingEvaluationException {
        if (!x(this.e < this.f20990a.length() ? this.f20990a.charAt(this.e) : (char) 0)) {
            if (z) {
                return null;
            }
            throw new _ObjectBuilderSettingEvaluationException("class name", this.f20990a, this.e);
        }
        int i = this.e;
        this.e = i + 1;
        while (this.e != this.f20990a.length() && w(this.f20990a.charAt(this.e))) {
            this.e++;
        }
        return this.f20990a.substring(i, this.e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        r1 = r8.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        if (r0 != r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
    
        if (r9 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        return freemarker.core._ObjectBuilderSettingEvaluator.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        throw new freemarker.core._ObjectBuilderSettingEvaluationException("string literal", r8.f20990a, r8.e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        r9 = r8.f20990a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        if (r4 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007f, code lost:
    
        r9 = r9.substring(r0 + r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        r8.e++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
    
        if (r4 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0090, code lost:
    
        return defpackage.iq3.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0091, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
    
        throw new freemarker.core._ObjectBuilderSettingEvaluationException("Malformed string literal: " + r9, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:?, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object t(boolean z) throws _ObjectBuilderSettingEvaluationException {
        char cCharAt;
        int i = this.e;
        char c2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (this.e != this.f20990a.length()) {
                char cCharAt2 = this.f20990a.charAt(this.e);
                if (c2 == 0) {
                    if (cCharAt2 == 'r' && this.e + 1 < this.f20990a.length()) {
                        cCharAt2 = this.f20990a.charAt(this.e + 1);
                        z3 = true;
                    }
                    c2 = '\'';
                    if (cCharAt2 != '\'') {
                        c2 = '\"';
                        if (cCharAt2 != '\"') {
                            break;
                        }
                    }
                    if (z3) {
                        this.e++;
                    }
                    this.e++;
                } else {
                    if (z2) {
                        z2 = false;
                    } else if (cCharAt2 == '\\' && !z3) {
                        z2 = true;
                    } else if (cCharAt2 != c2) {
                        if (cCharAt2 == '{' && ((cCharAt = this.f20990a.charAt(this.e - 1)) == '$' || cCharAt == '#')) {
                            break;
                        }
                    } else {
                        break;
                    }
                    this.e++;
                }
            } else if (c2 != 0) {
                throw new _ObjectBuilderSettingEvaluationException(String.valueOf(c2), this.f20990a, this.e);
            }
        }
        throw new _ObjectBuilderSettingEvaluationException("${...} and #{...} aren't allowed here.");
    }

    private Object u(boolean z, boolean z2, boolean z3, boolean z4) throws _ObjectBuilderSettingEvaluationException {
        if (this.e < this.f20990a.length()) {
            Object objO = o(true, z3);
            Object obj = h;
            if (objO != obj) {
                return objO;
            }
            Object objT = t(true);
            if (objT != obj) {
                return objT;
            }
            Object objM = m(true);
            if (objM != obj) {
                return objM;
            }
            Object objN = n(true);
            if (objN != obj) {
                return objN;
            }
            Object objJ = j(true, z2);
            if (objJ != obj) {
                return objJ;
            }
            String strS = s(true);
            if (strS != null) {
                Object objZ = z(strS);
                if (objZ != obj) {
                    return objZ;
                }
                if (!z4) {
                    return new g(strS);
                }
                throw new _ObjectBuilderSettingEvaluationException("Can't resolve variable reference: " + strS);
            }
        }
        if (z) {
            return h;
        }
        throw new _ObjectBuilderSettingEvaluationException("value or name", this.f20990a, this.e);
    }

    private boolean v(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    private boolean w(char c2) {
        return x(c2) || v(c2);
    }

    private boolean x(char c2) {
        return Character.isLetter(c2) || c2 == '_' || c2 == '$';
    }

    private boolean y(String str) {
        return z(str) != h;
    }

    private Object z(String str) {
        if (str.equals(RequestConstant.TRUE)) {
            return Boolean.TRUE;
        }
        if (str.equals(RequestConstant.FALSE)) {
            return Boolean.FALSE;
        }
        if (str.equals("null")) {
            return null;
        }
        return h;
    }
}
