package defpackage;

import com.google.gson.reflect.a;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import defpackage.y43;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
final class p14<T> extends n14<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sb1 f25108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n14<T> f25109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f25110c;

    p14(sb1 sb1Var, n14<T> n14Var, Type type) {
        this.f25108a = sb1Var;
        this.f25109b = n14Var;
        this.f25110c = type;
    }

    private Type a(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // defpackage.n14
    public T read(JsonReader jsonReader) throws IOException {
        return this.f25109b.read(jsonReader);
    }

    @Override // defpackage.n14
    public void write(JsonWriter jsonWriter, T t) throws IOException {
        n14<T> n14VarK = this.f25109b;
        Type typeA = a(this.f25110c, t);
        if (typeA != this.f25110c) {
            n14VarK = this.f25108a.k(a.get(typeA));
            if (n14VarK instanceof y43.b) {
                n14<T> n14Var = this.f25109b;
                if (!(n14Var instanceof y43.b)) {
                    n14VarK = n14Var;
                }
            }
        }
        n14VarK.write(jsonWriter, t);
    }
}
