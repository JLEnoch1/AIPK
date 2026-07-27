package l3;

import com.google.gson.p;
import com.google.gson.q;

/* JADX INFO: loaded from: classes.dex */
public final class e implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.c f12056a;

    public e(com.google.gson.internal.c cVar) {
        this.f12056a = cVar;
    }

    @Override // com.google.gson.q
    public p a(com.google.gson.d dVar, p3.a aVar) {
        k3.b bVar = (k3.b) aVar.c().getAnnotation(k3.b.class);
        if (bVar == null) {
            return null;
        }
        return b(this.f12056a, dVar, aVar, bVar);
    }

    p b(com.google.gson.internal.c cVar, com.google.gson.d dVar, p3.a aVar, k3.b bVar) {
        p pVarA;
        Object objA = cVar.a(p3.a.a(bVar.value())).a();
        if (objA instanceof p) {
            pVarA = (p) objA;
        } else {
            if (!(objA instanceof q)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            pVarA = ((q) objA).a(dVar, aVar);
        }
        return (pVarA == null || !bVar.nullSafe()) ? pVarA : pVarA.a();
    }
}
