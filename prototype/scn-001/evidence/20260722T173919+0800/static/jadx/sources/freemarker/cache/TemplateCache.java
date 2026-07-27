package freemarker.cache;

import androidx.webkit.ProxyConfig;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.fs;
import defpackage.iq3;
import defpackage.jp3;
import defpackage.mt3;
import defpackage.rz1;
import defpackage.wt3;
import defpackage.y10;
import defpackage.yt3;
import freemarker.core.v7;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.Template;
import freemarker.template.n;
import freemarker.template.utility.NullArgumentException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes5.dex */
public class TemplateCache {
    private static final rz1 j = rz1.j("freemarker.cache");
    private static final Method k = i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wt3 f20893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fs f20894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt3 f20895c;
    private final freemarker.cache.d d;
    private final mt3 e;
    private final boolean f;
    private long g = PushUIConfig.dismissTime;
    private boolean h = true;
    private freemarker.template.a i;

    private static final class CachedTemplate implements Cloneable, Serializable {
        private static final long serialVersionUID = 1;
        long lastChecked;
        long lastModified;
        Object source;
        Object templateOrException;

        private CachedTemplate() {
        }

        public CachedTemplate cloneCachedTemplate() {
            try {
                return (CachedTemplate) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new UndeclaredThrowableException(e);
            }
        }
    }

    private class c extends freemarker.cache.b {
        c(String str, Locale locale, Object obj) {
            super(str, TemplateCache.this.h ? locale : null, obj);
        }

        @Override // freemarker.cache.b
        public freemarker.cache.c d(String str, Locale locale) throws IOException {
            if (locale == null) {
                return e(str);
            }
            int iLastIndexOf = str.lastIndexOf(46);
            String strSubstring = iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
            String strSubstring2 = iLastIndexOf == -1 ? "" : str.substring(iLastIndexOf);
            String strSubstring3 = HXBridgeUtil.UNDERLINE_STR + locale.toString();
            StringBuilder sb = new StringBuilder(str.length() + strSubstring3.length());
            sb.append(strSubstring);
            while (true) {
                sb.setLength(strSubstring.length());
                sb.append(strSubstring3);
                sb.append(strSubstring2);
                freemarker.cache.c cVarE = e(sb.toString());
                if (cVarE.e()) {
                    return cVarE;
                }
                int iLastIndexOf2 = strSubstring3.lastIndexOf(95);
                if (iLastIndexOf2 == -1) {
                    return a();
                }
                strSubstring3 = strSubstring3.substring(0, iLastIndexOf2);
            }
        }

        public freemarker.cache.c e(String str) throws IOException {
            if (!str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                return TemplateCache.this.r(str);
            }
            throw new IllegalArgumentException("Non-normalized name, starts with \"/\": " + str);
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Locale f20900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f20901c;
        private final String d;
        private final boolean e;

        d(String str, Locale locale, Object obj, String str2, boolean z) {
            this.f20899a = str;
            this.f20900b = locale;
            this.f20901c = obj;
            this.d = str2;
            this.e = z;
        }

        private boolean a(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            if (obj2 != null) {
                return obj.equals(obj2);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.e == dVar.e && this.f20899a.equals(dVar.f20899a) && this.f20900b.equals(dVar.f20900b) && a(this.f20901c, dVar.f20901c) && this.d.equals(dVar.d);
        }

        public int hashCode() {
            int iHashCode = (this.f20899a.hashCode() ^ this.f20900b.hashCode()) ^ this.d.hashCode();
            Object obj = this.f20901c;
            return (iHashCode ^ (obj != null ? obj.hashCode() : 0)) ^ Boolean.valueOf(!this.e).hashCode();
        }
    }

    public TemplateCache(wt3 wt3Var, fs fsVar, yt3 yt3Var, freemarker.cache.d dVar, mt3 mt3Var, freemarker.template.a aVar) {
        this.f20893a = wt3Var;
        NullArgumentException.check("cacheStorage", fsVar);
        this.f20894b = fsVar;
        this.f = (fsVar instanceof y10) && ((y10) fsVar).a();
        NullArgumentException.check("templateLookupStrategy", yt3Var);
        this.f20895c = yt3Var;
        NullArgumentException.check("templateNameFormat", dVar);
        this.d = dVar;
        this.e = mt3Var;
        this.i = aVar;
    }

    private String c(String str, Locale locale, Object obj, String str2, boolean z) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(iq3.I(str));
        sb.append("(");
        sb.append(iq3.H(locale));
        if (obj != null) {
            str3 = ", cond=" + iq3.H(obj);
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append(str2);
        sb.append(z ? ", parsed)" : ", unparsed]");
        return sb.toString();
    }

    private String e(List list, int i, int i2) {
        StringBuilder sb = new StringBuilder((i2 - i) * 16);
        while (i < i2) {
            sb.append(list.get(i));
            sb.append('/');
            i++;
        }
        return sb.toString();
    }

    private Object f(String str) throws IOException {
        Object objA = this.f20893a.a(str);
        rz1 rz1Var = j;
        if (rz1Var.p()) {
            StringBuilder sb = new StringBuilder();
            sb.append("TemplateLoader.findTemplateSource(");
            sb.append(iq3.G(str));
            sb.append("): ");
            sb.append(objA == null ? "Not found" : "Found");
            rz1Var.c(sb.toString());
        }
        return s(objA);
    }

    private static final Method i() {
        try {
            return Throwable.class.getMethod("initCause", Throwable.class);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x021d A[Catch: all -> 0x0224, IOException -> 0x0228, RuntimeException -> 0x022d, TRY_LEAVE, TryCatch #17 {IOException -> 0x0228, RuntimeException -> 0x022d, all -> 0x0224, blocks: (B:98:0x01f7, B:101:0x021d), top: B:167:0x01f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028a A[Catch: all -> 0x019e, TRY_ENTER, TryCatch #22 {all -> 0x019e, blocks: (B:16:0x0041, B:19:0x004e, B:20:0x0062, B:24:0x006b, B:26:0x006f, B:28:0x0073, B:34:0x0086, B:35:0x00a4, B:143:0x028a, B:144:0x028d, B:32:0x007f, B:38:0x00a8, B:40:0x00ab, B:146:0x0290, B:147:0x0293, B:83:0x01aa, B:84:0x01c3, B:85:0x01c8), top: B:158:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0290 A[Catch: all -> 0x019e, TryCatch #22 {all -> 0x019e, blocks: (B:16:0x0041, B:19:0x004e, B:20:0x0062, B:24:0x006b, B:26:0x006f, B:28:0x0073, B:34:0x0086, B:35:0x00a4, B:143:0x028a, B:144:0x028d, B:32:0x007f, B:38:0x00a8, B:40:0x00ab, B:146:0x0290, B:147:0x0293, B:83:0x01aa, B:84:0x01c3, B:85:0x01c8), top: B:158:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private freemarker.template.Template l(java.lang.String r18, java.util.Locale r19, java.lang.Object r20, java.lang.String r21, boolean r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.cache.TemplateCache.l(java.lang.String, java.util.Locale, java.lang.Object, java.lang.String, boolean):freemarker.template.Template");
    }

    private Template p(wt3 wt3Var, Object obj, String str, String str2, Locale locale, Object obj2, String str3, boolean z) throws IOException {
        Locale localeP;
        String str4;
        Template template;
        Reader readerB;
        try {
            mt3 mt3Var = this.e;
            v7 v7VarA = mt3Var != null ? mt3Var.a(str2, obj) : null;
            if (v7VarA != null) {
                String strN1 = v7VarA.R1() ? v7VarA.N1() : str3;
                if (v7VarA.I0()) {
                    str4 = strN1;
                    localeP = v7VarA.P();
                } else {
                    localeP = locale;
                    str4 = strN1;
                }
            } else {
                localeP = locale;
                str4 = str3;
            }
            if (z) {
                try {
                    readerB = wt3Var.b(obj, str4);
                    try {
                        template = new Template(str, str2, readerB, this.i, v7VarA, str4);
                        readerB.close();
                    } finally {
                    }
                } catch (Template.WrongEncodingException e) {
                    String templateSpecifiedEncoding = e.getTemplateSpecifiedEncoding();
                    rz1 rz1Var = j;
                    if (rz1Var.p()) {
                        rz1Var.c("Initial encoding \"" + str4 + "\" was incorrect, re-reading with \"" + templateSpecifiedEncoding + "\". Template: " + str2);
                    }
                    try {
                        template = new Template(str, str2, wt3Var.b(obj, templateSpecifiedEncoding), this.i, v7VarA, templateSpecifiedEncoding);
                    } finally {
                    }
                }
            } else {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[4096];
                readerB = wt3Var.b(obj, str4);
                while (true) {
                    try {
                        int i = readerB.read(cArr);
                        if (i > 0) {
                            stringWriter.write(cArr, 0, i);
                        } else if (i < 0) {
                            break;
                        }
                    } finally {
                    }
                }
                readerB.close();
                template = Template.Z1(str, str2, stringWriter.toString(), this.i);
                template.i2(str4);
            }
            if (v7VarA != null) {
                v7VarA.L1(template);
            }
            template.r1(localeP);
            template.h2(obj2);
            return template;
        } catch (TemplateConfigurationFactoryException e2) {
            throw t("Error while getting TemplateConfiguration; see cause exception.", e2);
        }
    }

    private freemarker.cache.c q(String str, Locale locale, Object obj) throws IOException {
        freemarker.cache.c cVarA = this.f20895c.a(new c(str, locale, obj));
        if (cVarA != null) {
            return cVarA;
        }
        throw new NullPointerException("Lookup result shouldn't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public freemarker.cache.c r(String str) throws IOException {
        if (str.indexOf(42) == -1) {
            return freemarker.cache.c.b(str, f(str));
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, HXBridgeUtil.SPLIT_MARK);
        ArrayList arrayList = new ArrayList();
        int size = -1;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                if (size != -1) {
                    arrayList.remove(size);
                }
                size = arrayList.size();
            }
            arrayList.add(strNextToken);
        }
        if (size == -1) {
            return freemarker.cache.c.b(str, f(str));
        }
        String strE = e(arrayList, 0, size);
        String strE2 = e(arrayList, size + 1, arrayList.size());
        if (strE2.endsWith(HXBridgeUtil.SPLIT_MARK)) {
            strE2 = strE2.substring(0, strE2.length() - 1);
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(strE);
        int length = strE.length();
        while (true) {
            sb.append(strE2);
            String string = sb.toString();
            Object objF = f(string);
            if (objF != null) {
                return freemarker.cache.c.b(string, objF);
            }
            if (length == 0) {
                return freemarker.cache.c.a();
            }
            length = strE.lastIndexOf(47, length - 2) + 1;
            sb.setLength(length);
        }
    }

    private Object s(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.i.n().intValue() < n.d) {
            return obj;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (eVar.a() == null) {
                eVar.b(false);
            }
        } else if (obj instanceof freemarker.cache.a) {
            s(((freemarker.cache.a) obj).a());
        }
        return obj;
    }

    private IOException t(String str, Throwable th) {
        if (th == null) {
            return new IOException(str);
        }
        Method method = k;
        if (method != null) {
            IOException iOException = new IOException(str);
            try {
                method.invoke(iOException, th);
                return iOException;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new UndeclaredThrowableException(e2);
            }
        }
        return new IOException(str + "\nCaused by: " + th.getClass().getName() + ": " + th.getMessage());
    }

    private void w(d dVar, CachedTemplate cachedTemplate) {
        if (this.f) {
            this.f20894b.put(dVar, cachedTemplate);
            return;
        }
        synchronized (this.f20894b) {
            this.f20894b.put(dVar, cachedTemplate);
        }
    }

    private void x(d dVar, CachedTemplate cachedTemplate, Exception exc) {
        cachedTemplate.templateOrException = exc;
        cachedTemplate.source = null;
        cachedTemplate.lastModified = 0L;
        w(dVar, cachedTemplate);
    }

    private void y(Throwable th) throws IOException {
        throw t("There was an error loading the template on an earlier attempt; see cause exception.", th);
    }

    public void d() {
        synchronized (this.f20894b) {
            this.f20894b.clear();
            wt3 wt3Var = this.f20893a;
            if (wt3Var instanceof jp3) {
                ((jp3) wt3Var).e();
            }
        }
    }

    public fs g() {
        return this.f20894b;
    }

    public long h() {
        long j2;
        synchronized (this) {
            j2 = this.g;
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b j(String str, Locale locale, Object obj, String str2, boolean z) throws IOException {
        NullArgumentException.check("name", str);
        NullArgumentException.check("locale", locale);
        NullArgumentException.check("encoding", str2);
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        try {
            String strE = this.d.e(str);
            if (this.f20893a == null) {
                return new b(strE, "The TemplateLoader was null.");
            }
            Template templateL = l(strE, locale, obj, str2, z);
            return templateL != null ? new b(templateL) : new b(strE, (String) (objArr4 == true ? 1 : 0));
        } catch (MalformedTemplateNameException e) {
            if (this.d != freemarker.cache.d.f20910a || this.i.n().intValue() >= n.m) {
                throw e;
            }
            return new b((String) (objArr2 == true ? 1 : 0), e);
        }
    }

    public mt3 k() {
        return this.e;
    }

    public wt3 m() {
        return this.f20893a;
    }

    public yt3 n() {
        return this.f20895c;
    }

    public freemarker.cache.d o() {
        return this.d;
    }

    public void u(long j2) {
        synchronized (this) {
            this.g = j2;
        }
    }

    public void v(boolean z) {
        synchronized (this) {
            if (this.h != z) {
                this.h = z;
                d();
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Template f20896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f20897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f20898c;
        private final MalformedTemplateNameException d;

        public String a() {
            return this.f20897b;
        }

        public String b() {
            String str = this.f20898c;
            if (str != null) {
                return str;
            }
            MalformedTemplateNameException malformedTemplateNameException = this.d;
            if (malformedTemplateNameException != null) {
                return malformedTemplateNameException.getMalformednessDescription();
            }
            return null;
        }

        public Template c() {
            return this.f20896a;
        }

        private b(Template template) {
            this.f20896a = template;
            this.f20897b = null;
            this.f20898c = null;
            this.d = null;
        }

        private b(String str, MalformedTemplateNameException malformedTemplateNameException) {
            this.f20896a = null;
            this.f20897b = str;
            this.f20898c = null;
            this.d = malformedTemplateNameException;
        }

        private b(String str, String str2) {
            this.f20896a = null;
            this.f20897b = str;
            this.f20898c = str2;
            this.d = null;
        }
    }
}
