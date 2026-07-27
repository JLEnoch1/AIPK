package l3;

import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f12046c = new C0191a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f12047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f12048b;

    /* JADX INFO: renamed from: l3.a$a, reason: collision with other inner class name */
    class C0191a implements q {
        C0191a() {
        }

        @Override // com.google.gson.q
        public p a(com.google.gson.d dVar, p3.a aVar) {
            Type typeD = aVar.d();
            if (!(typeD instanceof GenericArrayType) && (!(typeD instanceof Class) || !((Class) typeD).isArray())) {
                return null;
            }
            Type typeG = com.google.gson.internal.b.g(typeD);
            return new a(dVar, dVar.l(p3.a.b(typeG)), com.google.gson.internal.b.k(typeG));
        }
    }

    public a(com.google.gson.d dVar, p pVar, Class cls) {
        this.f12048b = new k(dVar, pVar, cls);
        this.f12047a = cls;
    }

    @Override // com.google.gson.p
    public Object b(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(this.f12048b.b(jsonReader));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f12047a, size);
        for (int i6 = 0; i6 < size; i6++) {
            Array.set(objNewInstance, i6, arrayList.get(i6));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.p
    public void d(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray();
        int length = Array.getLength(obj);
        for (int i6 = 0; i6 < length; i6++) {
            this.f12048b.d(jsonWriter, Array.get(obj, i6));
        }
        jsonWriter.endArray();
    }
}
