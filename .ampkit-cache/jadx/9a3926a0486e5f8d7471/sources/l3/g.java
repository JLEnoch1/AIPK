package l3;

import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.c f12062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f12063b;

    private final class a extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f12064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p f12065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.gson.internal.i f12066c;

        public a(com.google.gson.d dVar, Type type, p pVar, Type type2, p pVar2, com.google.gson.internal.i iVar) {
            this.f12064a = new k(dVar, pVar, type);
            this.f12065b = new k(dVar, pVar2, type2);
            this.f12066c = iVar;
        }

        private String e(com.google.gson.f fVar) {
            if (!fVar.g()) {
                if (fVar.e()) {
                    return "null";
                }
                throw new AssertionError();
            }
            com.google.gson.k kVarC = fVar.c();
            if (kVarC.m()) {
                return String.valueOf(kVarC.i());
            }
            if (kVarC.k()) {
                return Boolean.toString(kVarC.h());
            }
            if (kVarC.n()) {
                return kVarC.j();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map b(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map map = (Map) this.f12066c.a();
            if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginArray();
                    Object objB = this.f12064a.b(jsonReader);
                    if (map.put(objB, this.f12065b.b(jsonReader)) != null) {
                        throw new com.google.gson.l("duplicate key: " + objB);
                    }
                    jsonReader.endArray();
                }
                jsonReader.endArray();
            } else {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    com.google.gson.internal.f.INSTANCE.promoteNameToValue(jsonReader);
                    Object objB2 = this.f12064a.b(jsonReader);
                    if (map.put(objB2, this.f12065b.b(jsonReader)) != null) {
                        throw new com.google.gson.l("duplicate key: " + objB2);
                    }
                }
                jsonReader.endObject();
            }
            return map;
        }

        @Override // com.google.gson.p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(JsonWriter jsonWriter, Map map) throws IOException {
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!g.this.f12063b) {
                jsonWriter.beginObject();
                for (Map.Entry entry : map.entrySet()) {
                    jsonWriter.name(String.valueOf(entry.getKey()));
                    this.f12065b.d(jsonWriter, entry.getValue());
                }
                jsonWriter.endObject();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i6 = 0;
            boolean z5 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                com.google.gson.f fVarC = this.f12064a.c(entry2.getKey());
                arrayList.add(fVarC);
                arrayList2.add(entry2.getValue());
                z5 |= fVarC.d() || fVarC.f();
            }
            if (!z5) {
                jsonWriter.beginObject();
                int size = arrayList.size();
                while (i6 < size) {
                    jsonWriter.name(e((com.google.gson.f) arrayList.get(i6)));
                    this.f12065b.d(jsonWriter, arrayList2.get(i6));
                    i6++;
                }
                jsonWriter.endObject();
                return;
            }
            jsonWriter.beginArray();
            int size2 = arrayList.size();
            while (i6 < size2) {
                jsonWriter.beginArray();
                com.google.gson.internal.l.a((com.google.gson.f) arrayList.get(i6), jsonWriter);
                this.f12065b.d(jsonWriter, arrayList2.get(i6));
                jsonWriter.endArray();
                i6++;
            }
            jsonWriter.endArray();
        }
    }

    public g(com.google.gson.internal.c cVar, boolean z5) {
        this.f12062a = cVar;
        this.f12063b = z5;
    }

    private p b(com.google.gson.d dVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? l.f12102f : dVar.l(p3.a.b(type));
    }

    @Override // com.google.gson.q
    public p a(com.google.gson.d dVar, p3.a aVar) {
        Type typeD = aVar.d();
        if (!Map.class.isAssignableFrom(aVar.c())) {
            return null;
        }
        Type[] typeArrJ = com.google.gson.internal.b.j(typeD, com.google.gson.internal.b.k(typeD));
        return new a(dVar, typeArrJ[0], b(dVar, typeArrJ[0]), typeArrJ[1], dVar.l(p3.a.b(typeArrJ[1])), this.f12062a.a(aVar));
    }
}
