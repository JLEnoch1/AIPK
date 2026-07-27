package defpackage;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes4.dex */
public final class sb1 {
    private static final com.google.gson.reflect.a<?> v = com.google.gson.reflect.a.get(Object.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Map<com.google.gson.reflect.a<?>, f<?>>> f26130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.google.gson.reflect.a<?>, n14<?>> f26131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u20 f26132c;
    private final pq1 d;
    final List<o14> e;
    final rq0 f;
    final fv0 g;
    final Map<Type, tl1<?>> h;
    final boolean i;
    final boolean j;
    final boolean k;
    final boolean l;
    final boolean m;
    final boolean n;
    final boolean o;
    final String p;
    final int q;
    final int r;
    final LongSerializationPolicy s;
    final List<o14> t;
    final List<o14> u;

    class a extends n14<Number> {
        a() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Double.valueOf(jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                sb1.d(number.doubleValue());
                jsonWriter.value(number);
            }
        }
    }

    class b extends n14<Number> {
        b() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Float.valueOf((float) jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                sb1.d(number.floatValue());
                jsonWriter.value(number);
            }
        }
    }

    class c extends n14<Number> {
        c() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Long.valueOf(jsonReader.nextLong());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(number.toString());
            }
        }
    }

    class d extends n14<AtomicLong> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n14 f26135a;

        d(n14 n14Var) {
            this.f26135a = n14Var;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicLong read(JsonReader jsonReader) throws IOException {
            return new AtomicLong(((Number) this.f26135a.read(jsonReader)).longValue());
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, AtomicLong atomicLong) throws IOException {
            this.f26135a.write(jsonWriter, Long.valueOf(atomicLong.get()));
        }
    }

    class e extends n14<AtomicLongArray> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n14 f26136a;

        e(n14 n14Var) {
            this.f26136a = n14Var;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray read(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(Long.valueOf(((Number) this.f26136a.read(jsonReader)).longValue()));
            }
            jsonReader.endArray();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, AtomicLongArray atomicLongArray) throws IOException {
            jsonWriter.beginArray();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.f26136a.write(jsonWriter, Long.valueOf(atomicLongArray.get(i)));
            }
            jsonWriter.endArray();
        }
    }

    static class f<T> extends n14<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private n14<T> f26137a;

        f() {
        }

        public void a(n14<T> n14Var) {
            if (this.f26137a != null) {
                throw new AssertionError();
            }
            this.f26137a = n14Var;
        }

        @Override // defpackage.n14
        public T read(JsonReader jsonReader) throws IOException {
            n14<T> n14Var = this.f26137a;
            if (n14Var != null) {
                return n14Var.read(jsonReader);
            }
            throw new IllegalStateException();
        }

        @Override // defpackage.n14
        public void write(JsonWriter jsonWriter, T t) throws IOException {
            n14<T> n14Var = this.f26137a;
            if (n14Var == null) {
                throw new IllegalStateException();
            }
            n14Var.write(jsonWriter, t);
        }
    }

    public sb1() {
        this(rq0.g, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    private static void a(Object obj, JsonReader jsonReader) {
        if (obj != null) {
            try {
                if (jsonReader.peek() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new JsonIOException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e2) {
                throw new JsonSyntaxException(e2);
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            }
        }
    }

    private static n14<AtomicLong> b(n14<Number> n14Var) {
        return new d(n14Var).nullSafe();
    }

    private static n14<AtomicLongArray> c(n14<Number> n14Var) {
        return new e(n14Var).nullSafe();
    }

    static void d(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private n14<Number> e(boolean z) {
        return z ? q14.v : new a();
    }

    private n14<Number> f(boolean z) {
        return z ? q14.u : new b();
    }

    private static n14<Number> n(LongSerializationPolicy longSerializationPolicy) {
        return longSerializationPolicy == LongSerializationPolicy.DEFAULT ? q14.t : new c();
    }

    public <T> T g(JsonReader jsonReader, Type type) throws JsonSyntaxException, JsonIOException {
        boolean zIsLenient = jsonReader.isLenient();
        boolean z = true;
        jsonReader.setLenient(true);
        try {
            try {
                try {
                    jsonReader.peek();
                    z = false;
                    return k(com.google.gson.reflect.a.get(type)).read(jsonReader);
                } catch (AssertionError e2) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.7): " + e2.getMessage());
                    assertionError.initCause(e2);
                    throw assertionError;
                } catch (IllegalStateException e3) {
                    throw new JsonSyntaxException(e3);
                }
            } catch (EOFException e4) {
                if (!z) {
                    throw new JsonSyntaxException(e4);
                }
                jsonReader.setLenient(zIsLenient);
                return null;
            } catch (IOException e5) {
                throw new JsonSyntaxException(e5);
            }
        } finally {
            jsonReader.setLenient(zIsLenient);
        }
    }

    public <T> T h(Reader reader, Type type) throws JsonSyntaxException, JsonIOException {
        JsonReader jsonReaderO = o(reader);
        T t = (T) g(jsonReaderO, type);
        a(t, jsonReaderO);
        return t;
    }

    public <T> T i(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) l03.b(cls).cast(j(str, cls));
    }

    public <T> T j(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) h(new StringReader(str), type);
    }

    public <T> n14<T> k(com.google.gson.reflect.a<T> aVar) {
        boolean z;
        n14<T> n14Var = (n14) this.f26131b.get(aVar == null ? v : aVar);
        if (n14Var != null) {
            return n14Var;
        }
        Map<com.google.gson.reflect.a<?>, f<?>> map = this.f26130a.get();
        if (map == null) {
            map = new HashMap<>();
            this.f26130a.set(map);
            z = true;
        } else {
            z = false;
        }
        f<?> fVar = map.get(aVar);
        if (fVar != null) {
            return fVar;
        }
        try {
            f<?> fVar2 = new f<>();
            map.put(aVar, fVar2);
            Iterator<o14> it = this.e.iterator();
            while (it.hasNext()) {
                n14<T> n14VarA = it.next().a(this, aVar);
                if (n14VarA != null) {
                    fVar2.a(n14VarA);
                    this.f26131b.put(aVar, n14VarA);
                    return n14VarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.7) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z) {
                this.f26130a.remove();
            }
        }
    }

    public <T> n14<T> l(Class<T> cls) {
        return k(com.google.gson.reflect.a.get((Class) cls));
    }

    public <T> n14<T> m(o14 o14Var, com.google.gson.reflect.a<T> aVar) {
        if (!this.e.contains(o14Var)) {
            o14Var = this.d;
        }
        boolean z = false;
        for (o14 o14Var2 : this.e) {
            if (z) {
                n14<T> n14VarA = o14Var2.a(this, aVar);
                if (n14VarA != null) {
                    return n14VarA;
                }
            } else if (o14Var2 == o14Var) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public JsonReader o(Reader reader) {
        JsonReader jsonReader = new JsonReader(reader);
        jsonReader.setLenient(this.n);
        return jsonReader;
    }

    public JsonWriter p(Writer writer) throws IOException {
        if (this.k) {
            writer.write(")]}'\n");
        }
        JsonWriter jsonWriter = new JsonWriter(writer);
        if (this.m) {
            jsonWriter.setIndent("  ");
        }
        jsonWriter.setSerializeNulls(this.i);
        return jsonWriter;
    }

    public String q(zq1 zq1Var) {
        StringWriter stringWriter = new StringWriter();
        u(zq1Var, stringWriter);
        return stringWriter.toString();
    }

    public String r(Object obj) {
        return obj == null ? q(ar1.f1900a) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void t(zq1 zq1Var, JsonWriter jsonWriter) throws JsonIOException {
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.l);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.i);
        try {
            try {
                dq3.b(zq1Var, jsonWriter);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            } catch (AssertionError e3) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.7): " + e3.getMessage());
                assertionError.initCause(e3);
                throw assertionError;
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.i + ",factories:" + this.e + ",instanceCreators:" + this.f26132c + "}";
    }

    public void u(zq1 zq1Var, Appendable appendable) throws JsonIOException {
        try {
            t(zq1Var, p(dq3.c(appendable)));
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    public void v(Object obj, Type type, JsonWriter jsonWriter) throws JsonIOException {
        n14 n14VarK = k(com.google.gson.reflect.a.get(type));
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.l);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.i);
        try {
            try {
                n14VarK.write(jsonWriter, obj);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            } catch (AssertionError e3) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.7): " + e3.getMessage());
                assertionError.initCause(e3);
                throw assertionError;
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    public void w(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            v(obj, type, p(dq3.c(appendable)));
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    sb1(rq0 rq0Var, fv0 fv0Var, Map<Type, tl1<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List<o14> list, List<o14> list2, List<o14> list3) {
        this.f26130a = new ThreadLocal<>();
        this.f26131b = new ConcurrentHashMap();
        this.f = rq0Var;
        this.g = fv0Var;
        this.h = map;
        u20 u20Var = new u20(map);
        this.f26132c = u20Var;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = z6;
        this.o = z7;
        this.s = longSerializationPolicy;
        this.p = str;
        this.q = i;
        this.r = i2;
        this.t = list;
        this.u = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(q14.Y);
        arrayList.add(ll2.f23941b);
        arrayList.add(rq0Var);
        arrayList.addAll(list3);
        arrayList.add(q14.D);
        arrayList.add(q14.m);
        arrayList.add(q14.g);
        arrayList.add(q14.i);
        arrayList.add(q14.k);
        n14<Number> n14VarN = n(longSerializationPolicy);
        arrayList.add(q14.c(Long.TYPE, Long.class, n14VarN));
        arrayList.add(q14.c(Double.TYPE, Double.class, e(z7)));
        arrayList.add(q14.c(Float.TYPE, Float.class, f(z7)));
        arrayList.add(q14.x);
        arrayList.add(q14.o);
        arrayList.add(q14.q);
        arrayList.add(q14.b(AtomicLong.class, b(n14VarN)));
        arrayList.add(q14.b(AtomicLongArray.class, c(n14VarN)));
        arrayList.add(q14.s);
        arrayList.add(q14.z);
        arrayList.add(q14.F);
        arrayList.add(q14.H);
        arrayList.add(q14.b(BigDecimal.class, q14.B));
        arrayList.add(q14.b(BigInteger.class, q14.C));
        arrayList.add(q14.J);
        arrayList.add(q14.L);
        arrayList.add(q14.P);
        arrayList.add(q14.R);
        arrayList.add(q14.W);
        arrayList.add(q14.N);
        arrayList.add(q14.d);
        arrayList.add(a90.f1208b);
        arrayList.add(q14.U);
        arrayList.add(rx3.f26024b);
        arrayList.add(ko3.f23425b);
        arrayList.add(q14.S);
        arrayList.add(hf.f21848c);
        arrayList.add(q14.f25414b);
        arrayList.add(new my(u20Var));
        arrayList.add(new f12(u20Var, z2));
        pq1 pq1Var = new pq1(u20Var);
        this.d = pq1Var;
        arrayList.add(pq1Var);
        arrayList.add(q14.Z);
        arrayList.add(new y43(u20Var, fv0Var, rq0Var, pq1Var));
        this.e = Collections.unmodifiableList(arrayList);
    }
}
