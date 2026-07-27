package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final p3.a f5866x = p3.a.a(Object.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal f5867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.gson.internal.c f5869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l3.e f5870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List f5871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final com.google.gson.internal.d f5872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.gson.c f5873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map f5874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f5875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f5876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f5877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f5878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f5879m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f5880n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f5881o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final String f5882p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f5883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f5884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final m f5885s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final List f5886t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final List f5887u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final o f5888v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final o f5889w;

    class a extends p {
        a() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Double.valueOf(jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                d.d(number.doubleValue());
                jsonWriter.value(number);
            }
        }
    }

    class b extends p {
        b() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Float.valueOf((float) jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                d.d(number.floatValue());
                jsonWriter.value(number);
            }
        }
    }

    class c extends p {
        c() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Long.valueOf(jsonReader.nextLong());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(number.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.d$d, reason: collision with other inner class name */
    class C0058d extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f5892a;

        C0058d(p pVar) {
            this.f5892a = pVar;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(JsonReader jsonReader) {
            return new AtomicLong(((Number) this.f5892a.b(jsonReader)).longValue());
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, AtomicLong atomicLong) {
            this.f5892a.d(jsonWriter, Long.valueOf(atomicLong.get()));
        }
    }

    class e extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f5893a;

        e(p pVar) {
            this.f5893a = pVar;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(Long.valueOf(((Number) this.f5893a.b(jsonReader)).longValue()));
            }
            jsonReader.endArray();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, AtomicLongArray atomicLongArray) throws IOException {
            jsonWriter.beginArray();
            int length = atomicLongArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                this.f5893a.d(jsonWriter, Long.valueOf(atomicLongArray.get(i6)));
            }
            jsonWriter.endArray();
        }
    }

    static class f extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f5894a;

        f() {
        }

        @Override // com.google.gson.p
        public Object b(JsonReader jsonReader) {
            p pVar = this.f5894a;
            if (pVar != null) {
                return pVar.b(jsonReader);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.p
        public void d(JsonWriter jsonWriter, Object obj) {
            p pVar = this.f5894a;
            if (pVar == null) {
                throw new IllegalStateException();
            }
            pVar.d(jsonWriter, obj);
        }

        public void e(p pVar) {
            if (this.f5894a != null) {
                throw new AssertionError();
            }
            this.f5894a = pVar;
        }
    }

    public d() {
        this(com.google.gson.internal.d.f5918g, com.google.gson.b.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, m.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), n.DOUBLE, n.LAZILY_PARSED_NUMBER);
    }

    private static void a(Object obj, JsonReader jsonReader) {
        if (obj != null) {
            try {
                if (jsonReader.peek() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new g("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e6) {
                throw new l(e6);
            } catch (IOException e7) {
                throw new g(e7);
            }
        }
    }

    private static p b(p pVar) {
        return new C0058d(pVar).a();
    }

    private static p c(p pVar) {
        return new e(pVar).a();
    }

    static void d(double d6) {
        if (Double.isNaN(d6) || Double.isInfinite(d6)) {
            throw new IllegalArgumentException(d6 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private p e(boolean z5) {
        return z5 ? l3.l.f12118v : new a();
    }

    private p f(boolean z5) {
        return z5 ? l3.l.f12117u : new b();
    }

    private static p n(m mVar) {
        return mVar == m.DEFAULT ? l3.l.f12116t : new c();
    }

    public Object g(JsonReader jsonReader, Type type) {
        boolean zIsLenient = jsonReader.isLenient();
        boolean z5 = true;
        jsonReader.setLenient(true);
        try {
            try {
                try {
                    jsonReader.peek();
                    z5 = false;
                    return l(p3.a.b(type)).b(jsonReader);
                } catch (AssertionError e6) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e6.getMessage());
                    assertionError.initCause(e6);
                    throw assertionError;
                } catch (IllegalStateException e7) {
                    throw new l(e7);
                }
            } catch (EOFException e8) {
                if (!z5) {
                    throw new l(e8);
                }
                jsonReader.setLenient(zIsLenient);
                return null;
            } catch (IOException e9) {
                throw new l(e9);
            }
        } finally {
            jsonReader.setLenient(zIsLenient);
        }
    }

    public Object h(Reader reader, Type type) {
        JsonReader jsonReaderO = o(reader);
        Object objG = g(jsonReaderO, type);
        a(objG, jsonReaderO);
        return objG;
    }

    public Object i(String str, Class cls) {
        return com.google.gson.internal.k.b(cls).cast(j(str, cls));
    }

    public Object j(String str, Type type) {
        if (str == null) {
            return null;
        }
        return h(new StringReader(str), type);
    }

    public p k(Class cls) {
        return l(p3.a.a(cls));
    }

    public p l(p3.a aVar) {
        boolean z5;
        p pVar = (p) this.f5868b.get(aVar == null ? f5866x : aVar);
        if (pVar != null) {
            return pVar;
        }
        Map map = (Map) this.f5867a.get();
        if (map == null) {
            map = new HashMap();
            this.f5867a.set(map);
            z5 = true;
        } else {
            z5 = false;
        }
        f fVar = (f) map.get(aVar);
        if (fVar != null) {
            return fVar;
        }
        try {
            f fVar2 = new f();
            map.put(aVar, fVar2);
            Iterator it = this.f5871e.iterator();
            while (it.hasNext()) {
                p pVarA = ((q) it.next()).a(this, aVar);
                if (pVarA != null) {
                    fVar2.e(pVarA);
                    this.f5868b.put(aVar, pVarA);
                    return pVarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.9) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z5) {
                this.f5867a.remove();
            }
        }
    }

    public p m(q qVar, p3.a aVar) {
        if (!this.f5871e.contains(qVar)) {
            qVar = this.f5870d;
        }
        boolean z5 = false;
        for (q qVar2 : this.f5871e) {
            if (z5) {
                p pVarA = qVar2.a(this, aVar);
                if (pVarA != null) {
                    return pVarA;
                }
            } else if (qVar2 == qVar) {
                z5 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public JsonReader o(Reader reader) {
        JsonReader jsonReader = new JsonReader(reader);
        jsonReader.setLenient(this.f5880n);
        return jsonReader;
    }

    public JsonWriter p(Writer writer) throws IOException {
        if (this.f5877k) {
            writer.write(")]}'\n");
        }
        JsonWriter jsonWriter = new JsonWriter(writer);
        if (this.f5879m) {
            jsonWriter.setIndent("  ");
        }
        jsonWriter.setSerializeNulls(this.f5875i);
        return jsonWriter;
    }

    public String q(com.google.gson.f fVar) {
        StringWriter stringWriter = new StringWriter();
        u(fVar, stringWriter);
        return stringWriter.toString();
    }

    public String r(Object obj) {
        return obj == null ? q(h.f5896a) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void t(com.google.gson.f fVar, JsonWriter jsonWriter) {
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.f5878l);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.f5875i);
        try {
            try {
                com.google.gson.internal.l.a(fVar, jsonWriter);
            } catch (IOException e6) {
                throw new g(e6);
            } catch (AssertionError e7) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e7.getMessage());
                assertionError.initCause(e7);
                throw assertionError;
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f5875i + ",factories:" + this.f5871e + ",instanceCreators:" + this.f5869c + "}";
    }

    public void u(com.google.gson.f fVar, Appendable appendable) {
        try {
            t(fVar, p(com.google.gson.internal.l.b(appendable)));
        } catch (IOException e6) {
            throw new g(e6);
        }
    }

    public void v(Object obj, Type type, JsonWriter jsonWriter) {
        p pVarL = l(p3.a.b(type));
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.f5878l);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.f5875i);
        try {
            try {
                pVarL.d(jsonWriter, obj);
            } catch (IOException e6) {
                throw new g(e6);
            } catch (AssertionError e7) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e7.getMessage());
                assertionError.initCause(e7);
                throw assertionError;
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    public void w(Object obj, Type type, Appendable appendable) {
        try {
            v(obj, type, p(com.google.gson.internal.l.b(appendable)));
        } catch (IOException e6) {
            throw new g(e6);
        }
    }

    d(com.google.gson.internal.d dVar, com.google.gson.c cVar, Map map, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, m mVar, String str, int i6, int i7, List list, List list2, List list3, o oVar, o oVar2) {
        this.f5867a = new ThreadLocal();
        this.f5868b = new ConcurrentHashMap();
        this.f5872f = dVar;
        this.f5873g = cVar;
        this.f5874h = map;
        com.google.gson.internal.c cVar2 = new com.google.gson.internal.c(map);
        this.f5869c = cVar2;
        this.f5875i = z5;
        this.f5876j = z6;
        this.f5877k = z7;
        this.f5878l = z8;
        this.f5879m = z9;
        this.f5880n = z10;
        this.f5881o = z11;
        this.f5885s = mVar;
        this.f5882p = str;
        this.f5883q = i6;
        this.f5884r = i7;
        this.f5886t = list;
        this.f5887u = list2;
        this.f5888v = oVar;
        this.f5889w = oVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(l3.l.V);
        arrayList.add(l3.i.e(oVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(l3.l.B);
        arrayList.add(l3.l.f12109m);
        arrayList.add(l3.l.f12103g);
        arrayList.add(l3.l.f12105i);
        arrayList.add(l3.l.f12107k);
        p pVarN = n(mVar);
        arrayList.add(l3.l.b(Long.TYPE, Long.class, pVarN));
        arrayList.add(l3.l.b(Double.TYPE, Double.class, e(z11)));
        arrayList.add(l3.l.b(Float.TYPE, Float.class, f(z11)));
        arrayList.add(l3.h.e(oVar2));
        arrayList.add(l3.l.f12111o);
        arrayList.add(l3.l.f12113q);
        arrayList.add(l3.l.a(AtomicLong.class, b(pVarN)));
        arrayList.add(l3.l.a(AtomicLongArray.class, c(pVarN)));
        arrayList.add(l3.l.f12115s);
        arrayList.add(l3.l.f12120x);
        arrayList.add(l3.l.D);
        arrayList.add(l3.l.F);
        arrayList.add(l3.l.a(BigDecimal.class, l3.l.f12122z));
        arrayList.add(l3.l.a(BigInteger.class, l3.l.A));
        arrayList.add(l3.l.H);
        arrayList.add(l3.l.J);
        arrayList.add(l3.l.N);
        arrayList.add(l3.l.P);
        arrayList.add(l3.l.T);
        arrayList.add(l3.l.L);
        arrayList.add(l3.l.f12100d);
        arrayList.add(l3.c.f12052b);
        arrayList.add(l3.l.R);
        if (o3.d.f12699a) {
            arrayList.add(o3.d.f12703e);
            arrayList.add(o3.d.f12702d);
            arrayList.add(o3.d.f12704f);
        }
        arrayList.add(l3.a.f12046c);
        arrayList.add(l3.l.f12098b);
        arrayList.add(new l3.b(cVar2));
        arrayList.add(new l3.g(cVar2, z6));
        l3.e eVar = new l3.e(cVar2);
        this.f5870d = eVar;
        arrayList.add(eVar);
        arrayList.add(l3.l.W);
        arrayList.add(new l3.j(cVar2, cVar, dVar, eVar));
        this.f5871e = Collections.unmodifiableList(arrayList);
    }
}
