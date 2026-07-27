package com.haoge.easyandroid.easy;

import android.util.Log;
import com.haoge.easyandroid.easy.EasyFormatter;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.c31;
import defpackage.ce0;
import defpackage.fq3;
import defpackage.pn1;
import defpackage.t43;
import defpackage.uk1;
import defpackage.ut1;
import defpackage.ws1;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.Regex;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class EasyFormatter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Object> f11914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f11915c;
    public static final b e = new b(null);
    private static final ut1 d = kotlin.b.a(new c31<EasyFormatter>() { // from class: com.haoge.easyandroid.easy.EasyFormatter$Companion$DEFAULT$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.c31
        public final EasyFormatter invoke() {
            return new EasyFormatter.a().a();
        }
    });

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11916a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f11917b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11918c = -1;

        public final EasyFormatter a() {
            return new EasyFormatter(this, null);
        }

        public final int b() {
            return this.f11917b;
        }

        public final int c() {
            return this.f11916a;
        }

        public final int d() {
            return this.f11918c;
        }

        public final void e(int i) {
            this.f11917b = i;
        }

        public final void f(int i) {
            this.f11916a = i;
        }

        public final void g(int i) {
            this.f11918c = i;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ ws1[] f11919a = {t43.h(new PropertyReference1Impl(t43.b(b.class), "DEFAULT", "getDEFAULT()Lcom/haoge/easyandroid/easy/EasyFormatter;"))};

        private b() {
        }

        public /* synthetic */ b(ce0 ce0Var) {
            this();
        }

        public final a a() {
            return new a();
        }
    }

    private EasyFormatter(a aVar) {
        this.f11915c = aVar;
        this.f11913a = "    ";
        this.f11914b = new ArrayList();
    }

    private final void d(StringBuilder sb, Iterator<?> it, boolean z) {
        boolean zHasNext = it.hasNext();
        while (zHasNext) {
            if (!z) {
                sb.append("\n");
            }
            StringBuilder sb2 = new StringBuilder();
            Object next = it.next();
            if (next instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) next;
                sb2.append((CharSequence) h(entry.getKey()));
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append((CharSequence) h(entry.getValue()));
            } else {
                sb2.append((CharSequence) h(next));
            }
            boolean zHasNext2 = it.hasNext();
            if (zHasNext2) {
                sb2.append(", ");
            }
            e(sb, sb2, z);
            zHasNext = zHasNext2;
        }
        if (z) {
            return;
        }
        sb.append("\n");
    }

    private final void e(StringBuilder sb, StringBuilder sb2, boolean z) {
        List listU = StringsKt__StringsKt.U(sb2);
        for (uk1 uk1Var : CollectionsKt___CollectionsKt.n0(listU)) {
            int iA = uk1Var.a();
            String str = (String) uk1Var.b();
            if (iA == 0) {
                if (!z) {
                    sb.append(this.f11913a);
                }
                sb.append(str);
                if (listU.size() > 1) {
                    sb.append("\n");
                }
            } else if (str.length() > 0) {
                sb.append(this.f11913a);
                sb.append(str);
                sb.append(iA == listU.size() - 1 ? "" : "\n");
            }
        }
    }

    private final StringBuilder f(Object obj, c31<StringBuilder> c31Var) {
        if (!this.f11914b.contains(obj)) {
            this.f11914b.add(obj);
            return c31Var.invoke();
        }
        return new StringBuilder("{(circle ref):" + obj.getClass().getSimpleName() + '}');
    }

    private final StringBuilder h(final Object obj) {
        return obj == null ? new StringBuilder() : obj instanceof Collection ? f(obj, new c31<StringBuilder>() { // from class: com.haoge.easyandroid.easy.EasyFormatter$formatAny$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public final StringBuilder invoke() {
                return this.this$0.i((Collection) obj);
            }
        }) : obj instanceof Map ? f(obj, new c31<StringBuilder>() { // from class: com.haoge.easyandroid.easy.EasyFormatter$formatAny$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public final StringBuilder invoke() {
                return this.this$0.m((Map) obj);
            }
        }) : obj instanceof Object[] ? f(obj, new c31<StringBuilder>() { // from class: com.haoge.easyandroid.easy.EasyFormatter$formatAny$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public final StringBuilder invoke() {
                EasyFormatter easyFormatter = this.this$0;
                Object[] objArr = (Object[]) obj;
                List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
                pn1.b(listAsList, "Arrays.asList(*any)");
                return easyFormatter.i(listAsList);
            }
        }) : obj instanceof String ? o((String) obj) : obj instanceof Throwable ? j((Throwable) obj) : ((obj instanceof Integer) || (obj instanceof Boolean) || (obj instanceof Short) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double)) ? new StringBuilder(obj.toString()) : f(obj, new c31<StringBuilder>() { // from class: com.haoge.easyandroid.easy.EasyFormatter$formatAny$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public final StringBuilder invoke() {
                return this.this$0.n(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StringBuilder i(Collection<?> collection) {
        StringBuilder sb = new StringBuilder("[");
        d(sb, collection.iterator(), r(this.f11915c.b(), collection.size()));
        sb.append("]");
        return sb;
    }

    private final StringBuilder j(Throwable th) {
        return new StringBuilder(Log.getStackTraceString(th));
    }

    private final StringBuilder k(String str) {
        StringBuilder sb = new StringBuilder("[");
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            boolean zR = r(this.f11915c.b(), length);
            int i = length - 1;
            if (i >= 0) {
                int i2 = 0;
                while (true) {
                    StringBuilder sb2 = new StringBuilder();
                    if (!zR) {
                        sb.append("\n");
                    }
                    String strOptString = jSONArray.optString(i2);
                    pn1.b(strOptString, "array.optString(index)");
                    sb2.append((CharSequence) o(strOptString));
                    if (i2 != i) {
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    e(sb, sb2, zR);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            if (!zR) {
                sb.append("\n");
            }
            sb.append("]");
            return sb;
        } catch (Exception unused) {
            return new StringBuilder(str);
        }
    }

    private final StringBuilder l(String str) {
        StringBuilder sb = new StringBuilder("{");
        try {
            JSONObject jSONObject = new JSONObject(str);
            int length = jSONObject.length();
            Iterator<String> itKeys = jSONObject.keys();
            boolean zR = r(this.f11915c.d(), length);
            boolean zHasNext = itKeys.hasNext();
            while (zHasNext) {
                if (!zR) {
                    sb.append("\n");
                }
                StringBuilder sb2 = new StringBuilder();
                String next = itKeys.next();
                pn1.b(next, "next");
                sb2.append((CharSequence) o(next));
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(jSONObject.optString(next));
                boolean zHasNext2 = itKeys.hasNext();
                if (zHasNext2) {
                    sb2.append(", ");
                }
                e(sb, sb2, zR);
                zHasNext = zHasNext2;
            }
            if (!zR) {
                sb.append("\n");
            }
            sb.append("}");
            return sb;
        } catch (Exception unused) {
            return new StringBuilder(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StringBuilder m(Map<?, ?> map) {
        StringBuilder sb = new StringBuilder("{");
        d(sb, map.entrySet().iterator(), r(this.f11915c.d(), map.size()));
        sb.append("}");
        return sb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StringBuilder n(Object obj) throws IllegalAccessException {
        String canonicalName = obj.getClass().getCanonicalName();
        pn1.b(canonicalName, "name");
        if (p.z(canonicalName, "android", false, 2, null) || p.z(canonicalName, "java", false, 2, null) || p.z(canonicalName, "javax", false, 2, null) || p.z(canonicalName, "kotlin", false, 2, null)) {
            return new StringBuilder(obj.toString());
        }
        StringBuilder sb = new StringBuilder('[' + obj.getClass().getSimpleName() + "]{");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        s(obj, obj.getClass(), linkedHashMap);
        d(sb, linkedHashMap.entrySet().iterator(), r(this.f11915c.d(), linkedHashMap.size()));
        sb.append("}");
        return sb;
    }

    private final StringBuilder o(String str) {
        return (p.z(str, "{", false, 2, null) && p.n(str, "}", false, 2, null)) ? l(str) : (p.z(str, "[", false, 2, null) && p.n(str, "]", false, 2, null)) ? k(str) : (p.z(str, "<", false, 2, null) && p.n(str, ">", false, 2, null)) ? q(str) : new StringBuilder(str);
    }

    private final StringBuilder q(String str) {
        try {
            StreamSource streamSource = new StreamSource(new StringReader(str));
            StreamResult streamResult = new StreamResult(new StringWriter());
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty("indent", "yes");
            transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            transformerNewTransformer.transform(streamSource, streamResult);
            String strReplaceFirst = new Regex(">").replaceFirst(streamResult.getWriter().toString(), ">\n");
            List listU = StringsKt__StringsKt.U(strReplaceFirst);
            boolean zR = r(this.f11915c.d(), listU.size());
            StringBuilder sb = new StringBuilder();
            if (!zR) {
                sb.append(strReplaceFirst);
                return sb;
            }
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                sb.append(StringsKt__IndentKt.f((String) it.next()));
            }
            return sb;
        } catch (TransformerException unused) {
            return new StringBuilder(str);
        }
    }

    private final boolean r(int i, int i2) {
        return i >= 0 && i2 > i;
    }

    private final void s(Object obj, Class<?> cls, Map<String, Object> map) throws IllegalAccessException {
        String canonicalName = cls.getCanonicalName();
        pn1.b(canonicalName, "name");
        if (p.z(canonicalName, "android", false, 2, null) || p.z(canonicalName, "java", false, 2, null) || p.z(canonicalName, "javax", false, 2, null) || p.z(canonicalName, "kotlin", false, 2, null)) {
            return;
        }
        for (Field field : cls.getDeclaredFields()) {
            pn1.b(field, "field");
            if (!Modifier.isNative(field.getModifiers())) {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                Object obj2 = field.get(obj);
                if (obj2 != null) {
                    String name = field.getName();
                    pn1.b(name, "field.name");
                    map.put(name, obj2);
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        pn1.b(superclass, "clazz.superclass");
        s(obj, superclass, map);
    }

    public final String g(Object obj) {
        StringBuilder sbH = h(obj);
        this.f11914b.clear();
        List listU = StringsKt__StringsKt.U(sbH);
        if (!r(this.f11915c.c(), listU.size())) {
            String string = sbH.toString();
            pn1.b(string, "format.toString()");
            return string;
        }
        StringBuilder sb = new StringBuilder();
        for (uk1 uk1Var : CollectionsKt___CollectionsKt.n0(listU)) {
            int iA = uk1Var.a();
            String str = (String) uk1Var.b();
            if (iA < this.f11915c.c() - 1) {
                sb.append(str);
                sb.append("\n");
            } else {
                sb.append(StringsKt__IndentKt.f(str));
            }
        }
        String string2 = sb.toString();
        pn1.b(string2, "result.toString()");
        return string2;
    }

    public final String p(String str, Object... objArr) {
        pn1.g(str, "message");
        pn1.g(objArr, "args");
        int length = objArr.length;
        String[] strArr = new String[length];
        int length2 = objArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            strArr[i2] = g(objArr[i]);
            i++;
            i2++;
        }
        fq3 fq3Var = fq3.f20885a;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, length);
        String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        pn1.b(str2, "java.lang.String.format(format, *args)");
        return str2;
    }

    public /* synthetic */ EasyFormatter(a aVar, ce0 ce0Var) {
        this(aVar);
    }
}
