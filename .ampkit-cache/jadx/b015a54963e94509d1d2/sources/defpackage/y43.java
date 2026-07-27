package defpackage;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class y43 implements o14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u20 f28284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fv0 f28285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rq0 f28286c;
    private final pq1 d;
    private final v43 e = v43.a();

    class a extends c {
        final /* synthetic */ Field d;
        final /* synthetic */ boolean e;
        final /* synthetic */ n14 f;
        final /* synthetic */ sb1 g;
        final /* synthetic */ com.google.gson.reflect.a h;
        final /* synthetic */ boolean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z, boolean z2, Field field, boolean z3, n14 n14Var, sb1 sb1Var, com.google.gson.reflect.a aVar, boolean z4) {
            super(str, z, z2);
            this.d = field;
            this.e = z3;
            this.f = n14Var;
            this.g = sb1Var;
            this.h = aVar;
            this.i = z4;
        }

        @Override // y43.c
        void a(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException {
            Object obj2 = this.f.read(jsonReader);
            if (obj2 == null && this.i) {
                return;
            }
            this.d.set(obj, obj2);
        }

        @Override // y43.c
        void b(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException {
            (this.e ? this.f : new p14(this.g, this.f, this.h.getType())).write(jsonWriter, this.d.get(obj));
        }

        @Override // y43.c
        public boolean c(Object obj) throws IllegalAccessException, IOException {
            return this.f28290b && this.d.get(obj) != obj;
        }
    }

    public static final class b<T> extends n14<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final el2<T> f28287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, c> f28288b;

        b(el2<T> el2Var, Map<String, c> map) {
            this.f28287a = el2Var;
            this.f28288b = map;
        }

        @Override // defpackage.n14
        public T read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            T tA = this.f28287a.a();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    c cVar = this.f28288b.get(jsonReader.nextName());
                    if (cVar == null || !cVar.f28291c) {
                        jsonReader.skipValue();
                    } else {
                        cVar.a(jsonReader, tA);
                    }
                }
                jsonReader.endObject();
                return tA;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // defpackage.n14
        public void write(JsonWriter jsonWriter, T t) throws IOException {
            if (t == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                for (c cVar : this.f28288b.values()) {
                    if (cVar.c(t)) {
                        jsonWriter.name(cVar.f28289a);
                        cVar.b(jsonWriter, t);
                    }
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f28289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f28290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f28291c;

        protected c(String str, boolean z, boolean z2) {
            this.f28289a = str;
            this.f28290b = z;
            this.f28291c = z2;
        }

        abstract void a(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException;

        abstract void b(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException;

        abstract boolean c(Object obj) throws IllegalAccessException, IOException;
    }

    public y43(u20 u20Var, fv0 fv0Var, rq0 rq0Var, pq1 pq1Var) {
        this.f28284a = u20Var;
        this.f28285b = fv0Var;
        this.f28286c = rq0Var;
        this.d = pq1Var;
    }

    private c b(sb1 sb1Var, Field field, String str, com.google.gson.reflect.a<?> aVar, boolean z, boolean z2) {
        boolean zA = l03.a(aVar.getRawType());
        oq1 oq1Var = (oq1) field.getAnnotation(oq1.class);
        n14<?> n14VarB = oq1Var != null ? this.d.b(this.f28284a, sb1Var, aVar, oq1Var) : null;
        boolean z3 = n14VarB != null;
        if (n14VarB == null) {
            n14VarB = sb1Var.k(aVar);
        }
        return new a(str, z, z2, field, z3, n14VarB, sb1Var, aVar, zA);
    }

    static boolean d(Field field, boolean z, rq0 rq0Var) {
        return (rq0Var.c(field.getType(), z) || rq0Var.f(field, z)) ? false : true;
    }

    private Map<String, c> e(sb1 sb1Var, com.google.gson.reflect.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type = aVar.getType();
        com.google.gson.reflect.a<?> aVar2 = aVar;
        Class<?> rawType = cls;
        while (rawType != Object.class) {
            Field[] declaredFields = rawType.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean zC = c(field, true);
                boolean zC2 = c(field, z);
                if (zC || zC2) {
                    this.e.b(field);
                    Type typeP = C$Gson$Types.p(aVar2.getType(), rawType, field.getGenericType());
                    List<String> listF = f(field);
                    int size = listF.size();
                    c cVar = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = listF.get(i2);
                        boolean z2 = i2 != 0 ? false : zC;
                        int i3 = i2;
                        c cVar2 = cVar;
                        int i4 = size;
                        List<String> list = listF;
                        Field field2 = field;
                        cVar = cVar2 == null ? (c) linkedHashMap.put(str, b(sb1Var, field, str, com.google.gson.reflect.a.get(typeP), z2, zC2)) : cVar2;
                        i2 = i3 + 1;
                        zC = z2;
                        listF = list;
                        size = i4;
                        field = field2;
                    }
                    c cVar3 = cVar;
                    if (cVar3 != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + cVar3.f28289a);
                    }
                }
                i++;
                z = false;
            }
            aVar2 = com.google.gson.reflect.a.get(C$Gson$Types.p(aVar2.getType(), rawType, rawType.getGenericSuperclass()));
            rawType = aVar2.getRawType();
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        ph3 ph3Var = (ph3) field.getAnnotation(ph3.class);
        if (ph3Var == null) {
            return Collections.singletonList(this.f28285b.translateName(field));
        }
        String strValue = ph3Var.value();
        String[] strArrAlternate = ph3Var.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        for (String str : strArrAlternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // defpackage.o14
    public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        if (Object.class.isAssignableFrom(rawType)) {
            return new b(this.f28284a.a(aVar), e(sb1Var, aVar, rawType));
        }
        return null;
    }

    public boolean c(Field field, boolean z) {
        return d(field, z, this.f28286c);
    }
}
