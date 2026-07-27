package defpackage;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes4.dex */
public final class q14 {
    public static final n14<String> A;
    public static final n14<BigDecimal> B;
    public static final n14<BigInteger> C;
    public static final o14 D;
    public static final n14<StringBuilder> E;
    public static final o14 F;
    public static final n14<StringBuffer> G;
    public static final o14 H;
    public static final n14<URL> I;
    public static final o14 J;
    public static final n14<URI> K;
    public static final o14 L;
    public static final n14<InetAddress> M;
    public static final o14 N;
    public static final n14<UUID> O;
    public static final o14 P;
    public static final n14<Currency> Q;
    public static final o14 R;
    public static final o14 S;
    public static final n14<Calendar> T;
    public static final o14 U;
    public static final n14<Locale> V;
    public static final o14 W;
    public static final n14<zq1> X;
    public static final o14 Y;
    public static final o14 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n14<Class> f25413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o14 f25414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n14<BitSet> f25415c;
    public static final o14 d;
    public static final n14<Boolean> e;
    public static final n14<Boolean> f;
    public static final o14 g;
    public static final n14<Number> h;
    public static final o14 i;
    public static final n14<Number> j;
    public static final o14 k;
    public static final n14<Number> l;
    public static final o14 m;
    public static final n14<AtomicInteger> n;
    public static final o14 o;
    public static final n14<AtomicBoolean> p;
    public static final o14 q;
    public static final n14<AtomicIntegerArray> r;
    public static final o14 s;
    public static final n14<Number> t;
    public static final n14<Number> u;
    public static final n14<Number> v;
    public static final n14<Number> w;
    public static final o14 x;
    public static final n14<Character> y;
    public static final o14 z;

    class a extends n14<AtomicIntegerArray> {
        a() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray read(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(jsonReader.nextInt()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            jsonReader.endArray();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
            jsonWriter.beginArray();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.value(atomicIntegerArray.get(i));
            }
            jsonWriter.endArray();
        }
    }

    class a0 implements o14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f25416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f25417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n14 f25418c;

        a0(Class cls, Class cls2, n14 n14Var) {
            this.f25416a = cls;
            this.f25417b = cls2;
            this.f25418c = n14Var;
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (rawType == this.f25416a || rawType == this.f25417b) {
                return this.f25418c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f25416a.getName() + "+" + this.f25417b.getName() + ",adapter=" + this.f25418c + "]";
        }
    }

    class b extends n14<Number> {
        b() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Long.valueOf(jsonReader.nextLong());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class b0 implements o14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f25419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n14 f25420b;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        class a<T1> extends n14<T1> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f25421a;

            a(Class cls) {
                this.f25421a = cls;
            }

            @Override // defpackage.n14
            public T1 read(JsonReader jsonReader) throws IOException {
                T1 t1 = (T1) b0.this.f25420b.read(jsonReader);
                if (t1 == null || this.f25421a.isInstance(t1)) {
                    return t1;
                }
                throw new JsonSyntaxException("Expected a " + this.f25421a.getName() + " but was " + t1.getClass().getName());
            }

            @Override // defpackage.n14
            public void write(JsonWriter jsonWriter, T1 t1) throws IOException {
                b0.this.f25420b.write(jsonWriter, t1);
            }
        }

        b0(Class cls, n14 n14Var) {
            this.f25419a = cls;
            this.f25420b = n14Var;
        }

        @Override // defpackage.o14
        public <T2> n14<T2> a(sb1 sb1Var, com.google.gson.reflect.a<T2> aVar) {
            Class<? super T2> rawType = aVar.getRawType();
            if (this.f25419a.isAssignableFrom(rawType)) {
                return new a(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f25419a.getName() + ",adapter=" + this.f25420b + "]";
        }
    }

    class c extends n14<Number> {
        c() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Float.valueOf((float) jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    static /* synthetic */ class c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25423a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f25423a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25423a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25423a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25423a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25423a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25423a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25423a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25423a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25423a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25423a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    class d extends n14<Number> {
        d() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Double.valueOf(jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class d0 extends n14<Boolean> {
        d0() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != JsonToken.NULL) {
                return jsonTokenPeek == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString())) : Boolean.valueOf(jsonReader.nextBoolean());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool);
        }
    }

    class e extends n14<Number> {
        e() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = c0.f25423a[jsonTokenPeek.ordinal()];
            if (i == 1 || i == 3) {
                return new LazilyParsedNumber(jsonReader.nextString());
            }
            if (i == 4) {
                jsonReader.nextNull();
                return null;
            }
            throw new JsonSyntaxException("Expecting number, got: " + jsonTokenPeek);
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class e0 extends n14<Boolean> {
        e0() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Boolean.valueOf(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool == null ? "null" : bool.toString());
        }
    }

    class f extends n14<Character> {
        f() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if (strNextString.length() == 1) {
                return Character.valueOf(strNextString.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strNextString);
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Character ch) throws IOException {
            jsonWriter.value(ch == null ? null : String.valueOf(ch));
        }
    }

    class f0 extends n14<Number> {
        f0() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Byte.valueOf((byte) jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class g extends n14<String> {
        g() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != JsonToken.NULL) {
                return jsonTokenPeek == JsonToken.BOOLEAN ? Boolean.toString(jsonReader.nextBoolean()) : jsonReader.nextString();
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, String str) throws IOException {
            jsonWriter.value(str);
        }
    }

    class g0 extends n14<Number> {
        g0() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Short.valueOf((short) jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class h extends n14<BigDecimal> {
        h() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BigDecimal read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return new BigDecimal(jsonReader.nextString());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
            jsonWriter.value(bigDecimal);
        }
    }

    class h0 extends n14<Number> {
        h0() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Integer.valueOf(jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class i extends n14<BigInteger> {
        i() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BigInteger read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return new BigInteger(jsonReader.nextString());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
            jsonWriter.value(bigInteger);
        }
    }

    class i0 extends n14<AtomicInteger> {
        i0() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicInteger read(JsonReader jsonReader) throws IOException {
            try {
                return new AtomicInteger(jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
            jsonWriter.value(atomicInteger.get());
        }
    }

    class j extends n14<StringBuilder> {
        j() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return new StringBuilder(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, StringBuilder sb) throws IOException {
            jsonWriter.value(sb == null ? null : sb.toString());
        }
    }

    class j0 extends n14<AtomicBoolean> {
        j0() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean read(JsonReader jsonReader) throws IOException {
            return new AtomicBoolean(jsonReader.nextBoolean());
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) throws IOException {
            jsonWriter.value(atomicBoolean.get());
        }
    }

    class k extends n14<Class> {
        k() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Class read(JsonReader jsonReader) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    private static final class k0<T extends Enum<T>> extends n14<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, T> f25424a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<T, String> f25425b = new HashMap();

        public k0(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    ph3 ph3Var = (ph3) cls.getField(strName).getAnnotation(ph3.class);
                    if (ph3Var != null) {
                        strName = ph3Var.value();
                        for (String str : ph3Var.alternate()) {
                            this.f25424a.put(str, t);
                        }
                    }
                    this.f25424a.put(strName, t);
                    this.f25425b.put(t, strName);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return this.f25424a.get(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, T t) throws IOException {
            jsonWriter.value(t == null ? null : this.f25425b.get(t));
        }
    }

    class l extends n14<StringBuffer> {
        l() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuffer read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return new StringBuffer(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
            jsonWriter.value(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    class m extends n14<URL> {
        m() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public URL read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if ("null".equals(strNextString)) {
                return null;
            }
            return new URL(strNextString);
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, URL url) throws IOException {
            jsonWriter.value(url == null ? null : url.toExternalForm());
        }
    }

    class n extends n14<URI> {
        n() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public URI read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                String strNextString = jsonReader.nextString();
                if ("null".equals(strNextString)) {
                    return null;
                }
                return new URI(strNextString);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, URI uri) throws IOException {
            jsonWriter.value(uri == null ? null : uri.toASCIIString());
        }
    }

    class o extends n14<InetAddress> {
        o() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InetAddress read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return InetAddress.getByName(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
            jsonWriter.value(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class p extends n14<UUID> {
        p() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UUID read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return UUID.fromString(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, UUID uuid) throws IOException {
            jsonWriter.value(uuid == null ? null : uuid.toString());
        }
    }

    class q extends n14<Currency> {
        q() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Currency read(JsonReader jsonReader) throws IOException {
            return Currency.getInstance(jsonReader.nextString());
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Currency currency) throws IOException {
            jsonWriter.value(currency.getCurrencyCode());
        }
    }

    class r implements o14 {

        class a extends n14<Timestamp> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n14 f25426a;

            a(n14 n14Var) {
                this.f25426a = n14Var;
            }

            @Override // defpackage.n14
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Timestamp read(JsonReader jsonReader) throws IOException {
                Date date = (Date) this.f25426a.read(jsonReader);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // defpackage.n14
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void write(JsonWriter jsonWriter, Timestamp timestamp) throws IOException {
                this.f25426a.write(jsonWriter, timestamp);
            }
        }

        r() {
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() != Timestamp.class) {
                return null;
            }
            return new a(sb1Var.l(Date.class));
        }
    }

    class s extends n14<Calendar> {
        s() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Calendar read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String strNextName = jsonReader.nextName();
                int iNextInt = jsonReader.nextInt();
                if ("year".equals(strNextName)) {
                    i = iNextInt;
                } else if ("month".equals(strNextName)) {
                    i2 = iNextInt;
                } else if ("dayOfMonth".equals(strNextName)) {
                    i3 = iNextInt;
                } else if ("hourOfDay".equals(strNextName)) {
                    i4 = iNextInt;
                } else if ("minute".equals(strNextName)) {
                    i5 = iNextInt;
                } else if ("second".equals(strNextName)) {
                    i6 = iNextInt;
                }
            }
            jsonReader.endObject();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Calendar calendar) throws IOException {
            if (calendar == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("year");
            jsonWriter.value(calendar.get(1));
            jsonWriter.name("month");
            jsonWriter.value(calendar.get(2));
            jsonWriter.name("dayOfMonth");
            jsonWriter.value(calendar.get(5));
            jsonWriter.name("hourOfDay");
            jsonWriter.value(calendar.get(11));
            jsonWriter.name("minute");
            jsonWriter.value(calendar.get(12));
            jsonWriter.name("second");
            jsonWriter.value(calendar.get(13));
            jsonWriter.endObject();
        }
    }

    class t extends n14<Locale> {
        t() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Locale read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.nextString(), HXBridgeUtil.UNDERLINE_STR);
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Locale locale) throws IOException {
            jsonWriter.value(locale == null ? null : locale.toString());
        }
    }

    class u extends n14<zq1> {
        u() {
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public zq1 read(JsonReader jsonReader) throws IOException {
            switch (c0.f25423a[jsonReader.peek().ordinal()]) {
                case 1:
                    return new lr1(new LazilyParsedNumber(jsonReader.nextString()));
                case 2:
                    return new lr1(Boolean.valueOf(jsonReader.nextBoolean()));
                case 3:
                    return new lr1(jsonReader.nextString());
                case 4:
                    jsonReader.nextNull();
                    return ar1.f1900a;
                case 5:
                    qq1 qq1Var = new qq1();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        qq1Var.o(read(jsonReader));
                    }
                    jsonReader.endArray();
                    return qq1Var;
                case 6:
                    br1 br1Var = new br1();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        br1Var.o(jsonReader.nextName(), read(jsonReader));
                    }
                    jsonReader.endObject();
                    return br1Var;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, zq1 zq1Var) throws IOException {
            if (zq1Var == null || zq1Var.l()) {
                jsonWriter.nullValue();
                return;
            }
            if (zq1Var.n()) {
                lr1 lr1VarF = zq1Var.f();
                if (lr1VarF.v()) {
                    jsonWriter.value(lr1VarF.s());
                    return;
                } else if (lr1VarF.t()) {
                    jsonWriter.value(lr1VarF.o());
                    return;
                } else {
                    jsonWriter.value(lr1VarF.j());
                    return;
                }
            }
            if (zq1Var.k()) {
                jsonWriter.beginArray();
                Iterator<zq1> it = zq1Var.c().iterator();
                while (it.hasNext()) {
                    write(jsonWriter, it.next());
                }
                jsonWriter.endArray();
                return;
            }
            if (!zq1Var.m()) {
                throw new IllegalArgumentException("Couldn't write " + zq1Var.getClass());
            }
            jsonWriter.beginObject();
            for (Map.Entry<String, zq1> entry : zq1Var.e().entrySet()) {
                jsonWriter.name(entry.getKey());
                write(jsonWriter, entry.getValue());
            }
            jsonWriter.endObject();
        }
    }

    class v extends n14<BitSet> {
        v() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.util.BitSet read(com.google.gson.stream.JsonReader r8) throws java.io.IOException {
            /*
                r7 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r8.beginArray()
                com.google.gson.stream.JsonToken r1 = r8.peek()
                r2 = 0
                r3 = 0
            Le:
                com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.END_ARRAY
                if (r1 == r4) goto L75
                int[] r4 = q14.c0.f25423a
                int r5 = r1.ordinal()
                r4 = r4[r5]
                r5 = 1
                if (r4 == r5) goto L63
                r6 = 2
                if (r4 == r6) goto L5e
                r6 = 3
                if (r4 != r6) goto L47
                java.lang.String r1 = r8.nextString()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L30
                if (r1 == 0) goto L2e
                goto L69
            L2e:
                r5 = 0
                goto L69
            L30:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L47:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Invalid bitset value type: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L5e:
                boolean r5 = r8.nextBoolean()
                goto L69
            L63:
                int r1 = r8.nextInt()
                if (r1 == 0) goto L2e
            L69:
                if (r5 == 0) goto L6e
                r0.set(r3)
            L6e:
                int r3 = r3 + 1
                com.google.gson.stream.JsonToken r1 = r8.peek()
                goto Le
            L75:
                r8.endArray()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: q14.v.read(com.google.gson.stream.JsonReader):java.util.BitSet");
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
            jsonWriter.beginArray();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.value(bitSet.get(i) ? 1L : 0L);
            }
            jsonWriter.endArray();
        }
    }

    class w implements o14 {
        w() {
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new k0(rawType);
        }
    }

    class x implements o14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.reflect.a f25428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n14 f25429b;

        x(com.google.gson.reflect.a aVar, n14 n14Var) {
            this.f25428a = aVar;
            this.f25429b = n14Var;
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            if (aVar.equals(this.f25428a)) {
                return this.f25429b;
            }
            return null;
        }
    }

    class y implements o14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f25430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n14 f25431b;

        y(Class cls, n14 n14Var) {
            this.f25430a = cls;
            this.f25431b = n14Var;
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == this.f25430a) {
                return this.f25431b;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f25430a.getName() + ",adapter=" + this.f25431b + "]";
        }
    }

    class z implements o14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f25432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f25433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n14 f25434c;

        z(Class cls, Class cls2, n14 n14Var) {
            this.f25432a = cls;
            this.f25433b = cls2;
            this.f25434c = n14Var;
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (rawType == this.f25432a || rawType == this.f25433b) {
                return this.f25434c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f25433b.getName() + "+" + this.f25432a.getName() + ",adapter=" + this.f25434c + "]";
        }
    }

    static {
        n14<Class> n14VarNullSafe = new k().nullSafe();
        f25413a = n14VarNullSafe;
        f25414b = b(Class.class, n14VarNullSafe);
        n14<BitSet> n14VarNullSafe2 = new v().nullSafe();
        f25415c = n14VarNullSafe2;
        d = b(BitSet.class, n14VarNullSafe2);
        d0 d0Var = new d0();
        e = d0Var;
        f = new e0();
        g = c(Boolean.TYPE, Boolean.class, d0Var);
        f0 f0Var = new f0();
        h = f0Var;
        i = c(Byte.TYPE, Byte.class, f0Var);
        g0 g0Var = new g0();
        j = g0Var;
        k = c(Short.TYPE, Short.class, g0Var);
        h0 h0Var = new h0();
        l = h0Var;
        m = c(Integer.TYPE, Integer.class, h0Var);
        n14<AtomicInteger> n14VarNullSafe3 = new i0().nullSafe();
        n = n14VarNullSafe3;
        o = b(AtomicInteger.class, n14VarNullSafe3);
        n14<AtomicBoolean> n14VarNullSafe4 = new j0().nullSafe();
        p = n14VarNullSafe4;
        q = b(AtomicBoolean.class, n14VarNullSafe4);
        n14<AtomicIntegerArray> n14VarNullSafe5 = new a().nullSafe();
        r = n14VarNullSafe5;
        s = b(AtomicIntegerArray.class, n14VarNullSafe5);
        t = new b();
        u = new c();
        v = new d();
        e eVar = new e();
        w = eVar;
        x = b(Number.class, eVar);
        f fVar = new f();
        y = fVar;
        z = c(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        B = new h();
        C = new i();
        D = b(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = b(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = b(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = b(URL.class, mVar);
        n nVar = new n();
        K = nVar;
        L = b(URI.class, nVar);
        o oVar = new o();
        M = oVar;
        N = e(InetAddress.class, oVar);
        p pVar = new p();
        O = pVar;
        P = b(UUID.class, pVar);
        n14<Currency> n14VarNullSafe6 = new q().nullSafe();
        Q = n14VarNullSafe6;
        R = b(Currency.class, n14VarNullSafe6);
        S = new r();
        s sVar = new s();
        T = sVar;
        U = d(Calendar.class, GregorianCalendar.class, sVar);
        t tVar = new t();
        V = tVar;
        W = b(Locale.class, tVar);
        u uVar = new u();
        X = uVar;
        Y = e(zq1.class, uVar);
        Z = new w();
    }

    public static <TT> o14 a(com.google.gson.reflect.a<TT> aVar, n14<TT> n14Var) {
        return new x(aVar, n14Var);
    }

    public static <TT> o14 b(Class<TT> cls, n14<TT> n14Var) {
        return new y(cls, n14Var);
    }

    public static <TT> o14 c(Class<TT> cls, Class<TT> cls2, n14<? super TT> n14Var) {
        return new z(cls, cls2, n14Var);
    }

    public static <TT> o14 d(Class<TT> cls, Class<? extends TT> cls2, n14<? super TT> n14Var) {
        return new a0(cls, cls2, n14Var);
    }

    public static <T1> o14 e(Class<T1> cls, n14<T1> n14Var) {
        return new b0(cls, n14Var);
    }
}
