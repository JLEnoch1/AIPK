package l3;

import com.google.gson.p;
import com.google.gson.q;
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

/* JADX INFO: loaded from: classes.dex */
public final class j implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.c f12077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.c f12078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.gson.internal.d f12079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f12080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n3.b f12081e = n3.b.a();

    class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Field f12082d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f12083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p f12084f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ com.google.gson.d f12085g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ p3.a f12086h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f12087i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z5, boolean z6, Field field, boolean z7, p pVar, com.google.gson.d dVar, p3.a aVar, boolean z8) {
            super(str, z5, z6);
            this.f12082d = field;
            this.f12083e = z7;
            this.f12084f = pVar;
            this.f12085g = dVar;
            this.f12086h = aVar;
            this.f12087i = z8;
        }

        @Override // l3.j.c
        void a(JsonReader jsonReader, Object obj) throws IllegalAccessException {
            Object objB = this.f12084f.b(jsonReader);
            if (objB == null && this.f12087i) {
                return;
            }
            this.f12082d.set(obj, objB);
        }

        @Override // l3.j.c
        void b(JsonWriter jsonWriter, Object obj) throws IllegalAccessException {
            (this.f12083e ? this.f12084f : new k(this.f12085g, this.f12084f, this.f12086h.d())).d(jsonWriter, this.f12082d.get(obj));
        }

        @Override // l3.j.c
        public boolean c(Object obj) {
            return this.f12092b && this.f12082d.get(obj) != obj;
        }
    }

    public static final class b extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.internal.i f12089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f12090b;

        b(com.google.gson.internal.i iVar, Map map) {
            this.f12089a = iVar;
            this.f12090b = map;
        }

        @Override // com.google.gson.p
        public Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Object objA = this.f12089a.a();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    c cVar = (c) this.f12090b.get(jsonReader.nextName());
                    if (cVar == null || !cVar.f12093c) {
                        jsonReader.skipValue();
                    } else {
                        cVar.a(jsonReader, objA);
                    }
                }
                jsonReader.endObject();
                return objA;
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (IllegalStateException e7) {
                throw new com.google.gson.l(e7);
            }
        }

        @Override // com.google.gson.p
        public void d(JsonWriter jsonWriter, Object obj) throws IOException {
            if (obj == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                for (c cVar : this.f12090b.values()) {
                    if (cVar.c(obj)) {
                        jsonWriter.name(cVar.f12091a);
                        cVar.b(jsonWriter, obj);
                    }
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            }
        }
    }

    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f12091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f12092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f12093c;

        protected c(String str, boolean z5, boolean z6) {
            this.f12091a = str;
            this.f12092b = z5;
            this.f12093c = z6;
        }

        abstract void a(JsonReader jsonReader, Object obj);

        abstract void b(JsonWriter jsonWriter, Object obj);

        abstract boolean c(Object obj);
    }

    public j(com.google.gson.internal.c cVar, com.google.gson.c cVar2, com.google.gson.internal.d dVar, e eVar) {
        this.f12077a = cVar;
        this.f12078b = cVar2;
        this.f12079c = dVar;
        this.f12080d = eVar;
    }

    private c b(com.google.gson.d dVar, Field field, String str, p3.a aVar, boolean z5, boolean z6) {
        boolean zA = com.google.gson.internal.k.a(aVar.c());
        k3.b bVar = (k3.b) field.getAnnotation(k3.b.class);
        p pVarB = bVar != null ? this.f12080d.b(this.f12077a, dVar, aVar, bVar) : null;
        boolean z7 = pVarB != null;
        if (pVarB == null) {
            pVarB = dVar.l(aVar);
        }
        return new a(str, z5, z6, field, z7, pVarB, dVar, aVar, zA);
    }

    static boolean d(Field field, boolean z5, com.google.gson.internal.d dVar) {
        return (dVar.c(field.getType(), z5) || dVar.f(field, z5)) ? false : true;
    }

    private Map e(com.google.gson.d dVar, p3.a aVar, Class cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type typeD = aVar.d();
        p3.a aVarB = aVar;
        Class clsC = cls;
        while (clsC != Object.class) {
            Field[] declaredFields = clsC.getDeclaredFields();
            int length = declaredFields.length;
            boolean z5 = false;
            int i6 = 0;
            while (i6 < length) {
                Field field = declaredFields[i6];
                boolean zC = c(field, true);
                boolean zC2 = c(field, z5);
                if (zC || zC2) {
                    this.f12081e.b(field);
                    Type typeP = com.google.gson.internal.b.p(aVarB.d(), clsC, field.getGenericType());
                    List listF = f(field);
                    int size = listF.size();
                    c cVar = null;
                    int i7 = 0;
                    while (i7 < size) {
                        String str = (String) listF.get(i7);
                        boolean z6 = i7 != 0 ? false : zC;
                        int i8 = i7;
                        c cVar2 = cVar;
                        int i9 = size;
                        List list = listF;
                        Field field2 = field;
                        cVar = cVar2 == null ? (c) linkedHashMap.put(str, b(dVar, field, str, p3.a.b(typeP), z6, zC2)) : cVar2;
                        i7 = i8 + 1;
                        zC = z6;
                        listF = list;
                        size = i9;
                        field = field2;
                    }
                    c cVar3 = cVar;
                    if (cVar3 != null) {
                        throw new IllegalArgumentException(typeD + " declares multiple JSON fields named " + cVar3.f12091a);
                    }
                }
                i6++;
                z5 = false;
            }
            aVarB = p3.a.b(com.google.gson.internal.b.p(aVarB.d(), clsC, clsC.getGenericSuperclass()));
            clsC = aVarB.c();
        }
        return linkedHashMap;
    }

    private List f(Field field) {
        k3.c cVar = (k3.c) field.getAnnotation(k3.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f12078b.translateName(field));
        }
        String strValue = cVar.value();
        String[] strArrAlternate = cVar.alternate();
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

    @Override // com.google.gson.q
    public p a(com.google.gson.d dVar, p3.a aVar) {
        Class clsC = aVar.c();
        if (Object.class.isAssignableFrom(clsC)) {
            return new b(this.f12077a.a(aVar), e(dVar, aVar, clsC));
        }
        return null;
    }

    public boolean c(Field field, boolean z5) {
        return d(field, z5, this.f12079c);
    }
}
