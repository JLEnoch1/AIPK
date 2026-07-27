package defpackage;

import com.google.gson.internal.C$Gson$Types;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class my implements o14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u20 f24433a;

    private static final class a<E> extends n14<Collection<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n14<E> f24434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final el2<? extends Collection<E>> f24435b;

        public a(sb1 sb1Var, Type type, n14<E> n14Var, el2<? extends Collection<E>> el2Var) {
            this.f24434a = new p14(sb1Var, n14Var, type);
            this.f24435b = el2Var;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<E> read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Collection<E> collectionA = this.f24435b.a();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                collectionA.add(this.f24434a.read(jsonReader));
            }
            jsonReader.endArray();
            return collectionA;
        }

        @Override // defpackage.n14
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Collection<E> collection) throws IOException {
            if (collection == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginArray();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f24434a.write(jsonWriter, it.next());
            }
            jsonWriter.endArray();
        }
    }

    public my(u20 u20Var) {
        this.f24433a = u20Var;
    }

    @Override // defpackage.o14
    public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeH = C$Gson$Types.h(type, rawType);
        return new a(sb1Var, typeH, sb1Var.k(com.google.gson.reflect.a.get(typeH)), this.f24433a.a(aVar));
    }
}
