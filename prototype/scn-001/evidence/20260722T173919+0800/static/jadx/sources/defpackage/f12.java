package defpackage;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class f12 implements o14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u20 f20669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f20670b;

    private final class a<K, V> extends n14<Map<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n14<K> f20671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n14<V> f20672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final el2<? extends Map<K, V>> f20673c;

        public a(sb1 sb1Var, Type type, n14<K> n14Var, Type type2, n14<V> n14Var2, el2<? extends Map<K, V>> el2Var) {
            this.f20671a = new p14(sb1Var, n14Var, type);
            this.f20672b = new p14(sb1Var, n14Var2, type2);
            this.f20673c = el2Var;
        }

        private String a(zq1 zq1Var) {
            if (!zq1Var.n()) {
                if (zq1Var.l()) {
                    return "null";
                }
                throw new AssertionError();
            }
            lr1 lr1VarF = zq1Var.f();
            if (lr1VarF.v()) {
                return String.valueOf(lr1VarF.s());
            }
            if (lr1VarF.t()) {
                return Boolean.toString(lr1VarF.o());
            }
            if (lr1VarF.x()) {
                return lr1VarF.j();
            }
            throw new AssertionError();
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<K, V> read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map<K, V> mapA = this.f20673c.a();
            if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginArray();
                    K k = this.f20671a.read(jsonReader);
                    if (mapA.put(k, this.f20672b.read(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + k);
                    }
                    jsonReader.endArray();
                }
                jsonReader.endArray();
            } else {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    nr1.INSTANCE.promoteNameToValue(jsonReader);
                    K k2 = this.f20671a.read(jsonReader);
                    if (mapA.put(k2, this.f20672b.read(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + k2);
                    }
                }
                jsonReader.endObject();
            }
            return mapA;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Map<K, V> map) throws IOException {
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!f12.this.f20670b) {
                jsonWriter.beginObject();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.name(String.valueOf(entry.getKey()));
                    this.f20672b.write(jsonWriter, entry.getValue());
                }
                jsonWriter.endObject();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                zq1 jsonTree = this.f20671a.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                z |= jsonTree.k() || jsonTree.m();
            }
            if (!z) {
                jsonWriter.beginObject();
                int size = arrayList.size();
                while (i < size) {
                    jsonWriter.name(a((zq1) arrayList.get(i)));
                    this.f20672b.write(jsonWriter, (V) arrayList2.get(i));
                    i++;
                }
                jsonWriter.endObject();
                return;
            }
            jsonWriter.beginArray();
            int size2 = arrayList.size();
            while (i < size2) {
                jsonWriter.beginArray();
                dq3.b((zq1) arrayList.get(i), jsonWriter);
                this.f20672b.write(jsonWriter, (V) arrayList2.get(i));
                jsonWriter.endArray();
                i++;
            }
            jsonWriter.endArray();
        }
    }

    public f12(u20 u20Var, boolean z) {
        this.f20669a = u20Var;
        this.f20670b = z;
    }

    private n14<?> b(sb1 sb1Var, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? q14.f : sb1Var.k(com.google.gson.reflect.a.get(type));
    }

    @Override // defpackage.o14
    public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        if (!Map.class.isAssignableFrom(aVar.getRawType())) {
            return null;
        }
        Type[] typeArrJ = C$Gson$Types.j(type, C$Gson$Types.k(type));
        return new a(sb1Var, typeArrJ[0], b(sb1Var, typeArrJ[0]), typeArrJ[1], sb1Var.k(com.google.gson.reflect.a.get(typeArrJ[1])), this.f20669a.a(aVar));
    }
}
