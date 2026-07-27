package defpackage;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class v04<T> extends n14<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sr1<T> f26957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yq1<T> f26958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final sb1 f26959c;
    private final com.google.gson.reflect.a<T> d;
    private final o14 e;
    private final v04<T>.b f = new b();
    private n14<T> g;

    private final class b implements qr1, wq1 {
        private b() {
        }
    }

    private static final class c implements o14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.reflect.a<?> f26961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f26962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<?> f26963c;
        private final sr1<?> d;
        private final yq1<?> e;

        c(Object obj, com.google.gson.reflect.a<?> aVar, boolean z, Class<?> cls) {
            sr1<?> sr1Var = obj instanceof sr1 ? (sr1) obj : null;
            this.d = sr1Var;
            yq1<?> yq1Var = obj instanceof yq1 ? (yq1) obj : null;
            this.e = yq1Var;
            defpackage.a.a((sr1Var == null && yq1Var == null) ? false : true);
            this.f26961a = aVar;
            this.f26962b = z;
            this.f26963c = cls;
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            com.google.gson.reflect.a<?> aVar2 = this.f26961a;
            if (aVar2 != null ? aVar2.equals(aVar) || (this.f26962b && this.f26961a.getType() == aVar.getRawType()) : this.f26963c.isAssignableFrom(aVar.getRawType())) {
                return new v04(this.d, this.e, sb1Var, aVar, this);
            }
            return null;
        }
    }

    public v04(sr1<T> sr1Var, yq1<T> yq1Var, sb1 sb1Var, com.google.gson.reflect.a<T> aVar, o14 o14Var) {
        this.f26957a = sr1Var;
        this.f26958b = yq1Var;
        this.f26959c = sb1Var;
        this.d = aVar;
        this.e = o14Var;
    }

    private n14<T> a() {
        n14<T> n14Var = this.g;
        if (n14Var != null) {
            return n14Var;
        }
        n14<T> n14VarM = this.f26959c.m(this.e, this.d);
        this.g = n14VarM;
        return n14VarM;
    }

    public static o14 b(com.google.gson.reflect.a<?> aVar, Object obj) {
        return new c(obj, aVar, aVar.getType() == aVar.getRawType(), null);
    }

    @Override // defpackage.n14
    public T read(JsonReader jsonReader) throws IOException {
        if (this.f26958b == null) {
            return a().read(jsonReader);
        }
        zq1 zq1VarA = dq3.a(jsonReader);
        if (zq1VarA.l()) {
            return null;
        }
        return this.f26958b.a(zq1VarA, this.d.getType(), this.f);
    }

    @Override // defpackage.n14
    public void write(JsonWriter jsonWriter, T t) throws IOException {
        sr1<T> sr1Var = this.f26957a;
        if (sr1Var == null) {
            a().write(jsonWriter, t);
        } else if (t == null) {
            jsonWriter.nullValue();
        } else {
            dq3.b(sr1Var.serialize(t, this.d.getType(), this.f), jsonWriter);
        }
    }
}
