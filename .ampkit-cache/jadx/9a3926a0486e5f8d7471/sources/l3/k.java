package l3;

import com.google.gson.p;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import l3.j;

/* JADX INFO: loaded from: classes.dex */
final class k extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.d f12094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f12095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f12096c;

    k(com.google.gson.d dVar, p pVar, Type type) {
        this.f12094a = dVar;
        this.f12095b = pVar;
        this.f12096c = type;
    }

    private Type e(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // com.google.gson.p
    public Object b(JsonReader jsonReader) {
        return this.f12095b.b(jsonReader);
    }

    @Override // com.google.gson.p
    public void d(JsonWriter jsonWriter, Object obj) {
        p pVarL = this.f12095b;
        Type typeE = e(this.f12096c, obj);
        if (typeE != this.f12096c) {
            pVarL = this.f12094a.l(p3.a.b(typeE));
            if (pVarL instanceof j.b) {
                p pVar = this.f12095b;
                if (!(pVar instanceof j.b)) {
                    pVarL = pVar;
                }
            }
        }
        pVarL.d(jsonWriter, obj);
    }
}
