package l3;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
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

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final com.google.gson.p A;
    public static final com.google.gson.q B;
    public static final com.google.gson.p C;
    public static final com.google.gson.q D;
    public static final com.google.gson.p E;
    public static final com.google.gson.q F;
    public static final com.google.gson.p G;
    public static final com.google.gson.q H;
    public static final com.google.gson.p I;
    public static final com.google.gson.q J;
    public static final com.google.gson.p K;
    public static final com.google.gson.q L;
    public static final com.google.gson.p M;
    public static final com.google.gson.q N;
    public static final com.google.gson.p O;
    public static final com.google.gson.q P;
    public static final com.google.gson.p Q;
    public static final com.google.gson.q R;
    public static final com.google.gson.p S;
    public static final com.google.gson.q T;
    public static final com.google.gson.p U;
    public static final com.google.gson.q V;
    public static final com.google.gson.q W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.p f12097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.q f12098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.p f12099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.q f12100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.p f12101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.p f12102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.q f12103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.p f12104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.gson.q f12105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.gson.p f12106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.gson.q f12107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.gson.p f12108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.gson.q f12109m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.gson.p f12110n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.gson.q f12111o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.p f12112p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.gson.q f12113q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.gson.p f12114r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.q f12115s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.gson.p f12116t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.gson.p f12117u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.gson.p f12118v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.gson.p f12119w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.gson.q f12120x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.gson.p f12121y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.gson.p f12122z;

    class a extends com.google.gson.p {
        a() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(jsonReader.nextInt()));
                } catch (NumberFormatException e6) {
                    throw new com.google.gson.l(e6);
                }
            }
            jsonReader.endArray();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
            jsonWriter.beginArray();
            int length = atomicIntegerArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                jsonWriter.value(atomicIntegerArray.get(i6));
            }
            jsonWriter.endArray();
        }
    }

    class a0 extends com.google.gson.p {
        a0() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != JsonToken.NULL) {
                return jsonTokenPeek == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString())) : Boolean.valueOf(jsonReader.nextBoolean());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool);
        }
    }

    class b extends com.google.gson.p {
        b() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Long.valueOf(jsonReader.nextLong());
            } catch (NumberFormatException e6) {
                throw new com.google.gson.l(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class b0 extends com.google.gson.p {
        b0() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Boolean.valueOf(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool == null ? "null" : bool.toString());
        }
    }

    class c extends com.google.gson.p {
        c() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Float.valueOf((float) jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class c0 extends com.google.gson.p {
        c0() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Byte.valueOf((byte) jsonReader.nextInt());
            } catch (NumberFormatException e6) {
                throw new com.google.gson.l(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class d extends com.google.gson.p {
        d() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Double.valueOf(jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class d0 extends com.google.gson.p {
        d0() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Short.valueOf((short) jsonReader.nextInt());
            } catch (NumberFormatException e6) {
                throw new com.google.gson.l(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class e extends com.google.gson.p {
        e() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if (strNextString.length() == 1) {
                return Character.valueOf(strNextString.charAt(0));
            }
            throw new com.google.gson.l("Expecting character, got: " + strNextString);
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Character ch) throws IOException {
            jsonWriter.value(ch == null ? null : String.valueOf(ch));
        }
    }

    class e0 extends com.google.gson.p {
        e0() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Integer.valueOf(jsonReader.nextInt());
            } catch (NumberFormatException e6) {
                throw new com.google.gson.l(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.value(number);
        }
    }

    class f extends com.google.gson.p {
        f() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != JsonToken.NULL) {
                return jsonTokenPeek == JsonToken.BOOLEAN ? Boolean.toString(jsonReader.nextBoolean()) : jsonReader.nextString();
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, String str) throws IOException {
            jsonWriter.value(str);
        }
    }

    class f0 extends com.google.gson.p {
        f0() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(JsonReader jsonReader) {
            try {
                return new AtomicInteger(jsonReader.nextInt());
            } catch (NumberFormatException e6) {
                throw new com.google.gson.l(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
            jsonWriter.value(atomicInteger.get());
        }
    }

    class g extends com.google.gson.p {
        g() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return new BigDecimal(jsonReader.nextString());
            } catch (NumberFormatException e6) {
                throw new com.google.gson.l(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
            jsonWriter.value(bigDecimal);
        }
    }

    class g0 extends com.google.gson.p {
        g0() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(JsonReader jsonReader) {
            return new AtomicBoolean(jsonReader.nextBoolean());
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) throws IOException {
            jsonWriter.value(atomicBoolean.get());
        }
    }

    class h extends com.google.gson.p {
        h() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return new BigInteger(jsonReader.nextString());
            } catch (NumberFormatException e6) {
                throw new com.google.gson.l(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
            jsonWriter.value(bigInteger);
        }
    }

    private static final class h0 extends com.google.gson.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f12123a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f12124b = new HashMap();

        class a implements PrivilegedAction {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Field f12125a;

            a(Field field) {
                this.f12125a = field;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void run() {
                this.f12125a.setAccessible(true);
                return null;
            }
        }

        public h0(Class cls) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.isEnumConstant()) {
                        AccessController.doPrivileged(new a(field));
                        Enum r42 = (Enum) field.get(null);
                        String strName = r42.name();
                        k3.c cVar = (k3.c) field.getAnnotation(k3.c.class);
                        if (cVar != null) {
                            strName = cVar.value();
                            for (String str : cVar.alternate()) {
                                this.f12123a.put(str, r42);
                            }
                        }
                        this.f12123a.put(strName, r42);
                        this.f12124b.put(r42, strName);
                    }
                }
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Enum b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return (Enum) this.f12123a.get(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Enum r32) throws IOException {
            jsonWriter.value(r32 == null ? null : (String) this.f12124b.get(r32));
        }
    }

    class i extends com.google.gson.p {
        i() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return new StringBuilder(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, StringBuilder sb) throws IOException {
            jsonWriter.value(sb == null ? null : sb.toString());
        }
    }

    class j extends com.google.gson.p {
        j() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return new StringBuffer(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
            jsonWriter.value(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    class k extends com.google.gson.p {
        k() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(JsonReader jsonReader) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* JADX INFO: renamed from: l3.l$l, reason: collision with other inner class name */
    class C0192l extends com.google.gson.p {
        C0192l() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(JsonReader jsonReader) throws IOException {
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

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, URL url) throws IOException {
            jsonWriter.value(url == null ? null : url.toExternalForm());
        }
    }

    class m extends com.google.gson.p {
        m() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(JsonReader jsonReader) throws IOException {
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
            } catch (URISyntaxException e6) {
                throw new com.google.gson.g(e6);
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, URI uri) throws IOException {
            jsonWriter.value(uri == null ? null : uri.toASCIIString());
        }
    }

    class n extends com.google.gson.p {
        n() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return InetAddress.getByName(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
            jsonWriter.value(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class o extends com.google.gson.p {
        o() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return UUID.fromString(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, UUID uuid) throws IOException {
            jsonWriter.value(uuid == null ? null : uuid.toString());
        }
    }

    class p extends com.google.gson.p {
        p() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(JsonReader jsonReader) {
            return Currency.getInstance(jsonReader.nextString());
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Currency currency) throws IOException {
            jsonWriter.value(currency.getCurrencyCode());
        }
    }

    class q extends com.google.gson.p {
        q() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String strNextName = jsonReader.nextName();
                int iNextInt = jsonReader.nextInt();
                if ("year".equals(strNextName)) {
                    i6 = iNextInt;
                } else if ("month".equals(strNextName)) {
                    i7 = iNextInt;
                } else if ("dayOfMonth".equals(strNextName)) {
                    i8 = iNextInt;
                } else if ("hourOfDay".equals(strNextName)) {
                    i9 = iNextInt;
                } else if ("minute".equals(strNextName)) {
                    i10 = iNextInt;
                } else if ("second".equals(strNextName)) {
                    i11 = iNextInt;
                }
            }
            jsonReader.endObject();
            return new GregorianCalendar(i6, i7, i8, i9, i10, i11);
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Calendar calendar) throws IOException {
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

    class r extends com.google.gson.p {
        r() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.nextString(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Locale locale) throws IOException {
            jsonWriter.value(locale == null ? null : locale.toString());
        }
    }

    class s extends com.google.gson.p {
        s() {
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.gson.f b(JsonReader jsonReader) throws IOException {
            switch (z.f12139a[jsonReader.peek().ordinal()]) {
                case 1:
                    return new com.google.gson.k(new com.google.gson.internal.g(jsonReader.nextString()));
                case 2:
                    return new com.google.gson.k(Boolean.valueOf(jsonReader.nextBoolean()));
                case 3:
                    return new com.google.gson.k(jsonReader.nextString());
                case 4:
                    jsonReader.nextNull();
                    return com.google.gson.h.f5896a;
                case 5:
                    com.google.gson.e eVar = new com.google.gson.e();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        eVar.h(b(jsonReader));
                    }
                    jsonReader.endArray();
                    return eVar;
                case 6:
                    com.google.gson.i iVar = new com.google.gson.i();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        iVar.h(jsonReader.nextName(), b(jsonReader));
                    }
                    jsonReader.endObject();
                    return iVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, com.google.gson.f fVar) throws IOException {
            if (fVar == null || fVar.e()) {
                jsonWriter.nullValue();
                return;
            }
            if (fVar.g()) {
                com.google.gson.k kVarC = fVar.c();
                if (kVarC.m()) {
                    jsonWriter.value(kVarC.i());
                    return;
                } else if (kVarC.k()) {
                    jsonWriter.value(kVarC.h());
                    return;
                } else {
                    jsonWriter.value(kVarC.j());
                    return;
                }
            }
            if (fVar.d()) {
                jsonWriter.beginArray();
                Iterator it = fVar.a().iterator();
                while (it.hasNext()) {
                    d(jsonWriter, (com.google.gson.f) it.next());
                }
                jsonWriter.endArray();
                return;
            }
            if (!fVar.f()) {
                throw new IllegalArgumentException("Couldn't write " + fVar.getClass());
            }
            jsonWriter.beginObject();
            for (Map.Entry entry : fVar.b().entrySet()) {
                jsonWriter.name((String) entry.getKey());
                d(jsonWriter, (com.google.gson.f) entry.getValue());
            }
            jsonWriter.endObject();
        }
    }

    class t implements com.google.gson.q {
        t() {
        }

        @Override // com.google.gson.q
        public com.google.gson.p a(com.google.gson.d dVar, p3.a aVar) {
            Class clsC = aVar.c();
            if (!Enum.class.isAssignableFrom(clsC) || clsC == Enum.class) {
                return null;
            }
            if (!clsC.isEnum()) {
                clsC = clsC.getSuperclass();
            }
            return new h0(clsC);
        }
    }

    class u extends com.google.gson.p {
        u() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
        @Override // com.google.gson.p
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public BitSet b(JsonReader jsonReader) throws IOException {
            BitSet bitSet = new BitSet();
            jsonReader.beginArray();
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i6 = 0;
            while (jsonTokenPeek != JsonToken.END_ARRAY) {
                int i7 = z.f12139a[jsonTokenPeek.ordinal()];
                boolean zNextBoolean = true;
                if (i7 != 1) {
                    if (i7 == 2) {
                        zNextBoolean = jsonReader.nextBoolean();
                    } else {
                        if (i7 != 3) {
                            throw new com.google.gson.l("Invalid bitset value type: " + jsonTokenPeek);
                        }
                        String strNextString = jsonReader.nextString();
                        try {
                            if (Integer.parseInt(strNextString) == 0) {
                                zNextBoolean = false;
                            }
                        } catch (NumberFormatException unused) {
                            throw new com.google.gson.l("Error: Expecting: bitset number value (1, 0), Found: " + strNextString);
                        }
                    }
                } else if (jsonReader.nextInt() == 0) {
                }
                if (zNextBoolean) {
                    bitSet.set(i6);
                }
                i6++;
                jsonTokenPeek = jsonReader.peek();
            }
            jsonReader.endArray();
            return bitSet;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
            jsonWriter.beginArray();
            int length = bitSet.length();
            for (int i6 = 0; i6 < length; i6++) {
                jsonWriter.value(bitSet.get(i6) ? 1L : 0L);
            }
            jsonWriter.endArray();
        }
    }

    class v implements com.google.gson.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.gson.p f12128b;

        v(Class cls, com.google.gson.p pVar) {
            this.f12127a = cls;
            this.f12128b = pVar;
        }

        @Override // com.google.gson.q
        public com.google.gson.p a(com.google.gson.d dVar, p3.a aVar) {
            if (aVar.c() == this.f12127a) {
                return this.f12128b;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12127a.getName() + ",adapter=" + this.f12128b + "]";
        }
    }

    class w implements com.google.gson.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f12130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.gson.p f12131c;

        w(Class cls, Class cls2, com.google.gson.p pVar) {
            this.f12129a = cls;
            this.f12130b = cls2;
            this.f12131c = pVar;
        }

        @Override // com.google.gson.q
        public com.google.gson.p a(com.google.gson.d dVar, p3.a aVar) {
            Class clsC = aVar.c();
            if (clsC == this.f12129a || clsC == this.f12130b) {
                return this.f12131c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12130b.getName() + k5.d.ANY_NON_NULL_MARKER + this.f12129a.getName() + ",adapter=" + this.f12131c + "]";
        }
    }

    class x implements com.google.gson.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f12133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.gson.p f12134c;

        x(Class cls, Class cls2, com.google.gson.p pVar) {
            this.f12132a = cls;
            this.f12133b = cls2;
            this.f12134c = pVar;
        }

        @Override // com.google.gson.q
        public com.google.gson.p a(com.google.gson.d dVar, p3.a aVar) {
            Class clsC = aVar.c();
            if (clsC == this.f12132a || clsC == this.f12133b) {
                return this.f12134c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12132a.getName() + k5.d.ANY_NON_NULL_MARKER + this.f12133b.getName() + ",adapter=" + this.f12134c + "]";
        }
    }

    class y implements com.google.gson.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.gson.p f12136b;

        class a extends com.google.gson.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f12137a;

            a(Class cls) {
                this.f12137a = cls;
            }

            @Override // com.google.gson.p
            public Object b(JsonReader jsonReader) {
                Object objB = y.this.f12136b.b(jsonReader);
                if (objB == null || this.f12137a.isInstance(objB)) {
                    return objB;
                }
                throw new com.google.gson.l("Expected a " + this.f12137a.getName() + " but was " + objB.getClass().getName());
            }

            @Override // com.google.gson.p
            public void d(JsonWriter jsonWriter, Object obj) {
                y.this.f12136b.d(jsonWriter, obj);
            }
        }

        y(Class cls, com.google.gson.p pVar) {
            this.f12135a = cls;
            this.f12136b = pVar;
        }

        @Override // com.google.gson.q
        public com.google.gson.p a(com.google.gson.d dVar, p3.a aVar) {
            Class<?> clsC = aVar.c();
            if (this.f12135a.isAssignableFrom(clsC)) {
                return new a(clsC);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f12135a.getName() + ",adapter=" + this.f12136b + "]";
        }
    }

    static /* synthetic */ class z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12139a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12139a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12139a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12139a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12139a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12139a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12139a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12139a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12139a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12139a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12139a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        com.google.gson.p pVarA = new k().a();
        f12097a = pVarA;
        f12098b = a(Class.class, pVarA);
        com.google.gson.p pVarA2 = new u().a();
        f12099c = pVarA2;
        f12100d = a(BitSet.class, pVarA2);
        a0 a0Var = new a0();
        f12101e = a0Var;
        f12102f = new b0();
        f12103g = b(Boolean.TYPE, Boolean.class, a0Var);
        c0 c0Var = new c0();
        f12104h = c0Var;
        f12105i = b(Byte.TYPE, Byte.class, c0Var);
        d0 d0Var = new d0();
        f12106j = d0Var;
        f12107k = b(Short.TYPE, Short.class, d0Var);
        e0 e0Var = new e0();
        f12108l = e0Var;
        f12109m = b(Integer.TYPE, Integer.class, e0Var);
        com.google.gson.p pVarA3 = new f0().a();
        f12110n = pVarA3;
        f12111o = a(AtomicInteger.class, pVarA3);
        com.google.gson.p pVarA4 = new g0().a();
        f12112p = pVarA4;
        f12113q = a(AtomicBoolean.class, pVarA4);
        com.google.gson.p pVarA5 = new a().a();
        f12114r = pVarA5;
        f12115s = a(AtomicIntegerArray.class, pVarA5);
        f12116t = new b();
        f12117u = new c();
        f12118v = new d();
        e eVar = new e();
        f12119w = eVar;
        f12120x = b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        f12121y = fVar;
        f12122z = new g();
        A = new h();
        B = a(String.class, fVar);
        i iVar = new i();
        C = iVar;
        D = a(StringBuilder.class, iVar);
        j jVar = new j();
        E = jVar;
        F = a(StringBuffer.class, jVar);
        C0192l c0192l = new C0192l();
        G = c0192l;
        H = a(URL.class, c0192l);
        m mVar = new m();
        I = mVar;
        J = a(URI.class, mVar);
        n nVar = new n();
        K = nVar;
        L = d(InetAddress.class, nVar);
        o oVar = new o();
        M = oVar;
        N = a(UUID.class, oVar);
        com.google.gson.p pVarA6 = new p().a();
        O = pVarA6;
        P = a(Currency.class, pVarA6);
        q qVar = new q();
        Q = qVar;
        R = c(Calendar.class, GregorianCalendar.class, qVar);
        r rVar = new r();
        S = rVar;
        T = a(Locale.class, rVar);
        s sVar = new s();
        U = sVar;
        V = d(com.google.gson.f.class, sVar);
        W = new t();
    }

    public static com.google.gson.q a(Class cls, com.google.gson.p pVar) {
        return new v(cls, pVar);
    }

    public static com.google.gson.q b(Class cls, Class cls2, com.google.gson.p pVar) {
        return new w(cls, cls2, pVar);
    }

    public static com.google.gson.q c(Class cls, Class cls2, com.google.gson.p pVar) {
        return new x(cls, cls2, pVar);
    }

    public static com.google.gson.q d(Class cls, com.google.gson.p pVar) {
        return new y(cls, pVar);
    }
}
