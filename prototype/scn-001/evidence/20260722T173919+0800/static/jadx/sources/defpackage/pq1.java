package defpackage;

import com.google.gson.reflect.a;

/* JADX INFO: loaded from: classes4.dex */
public final class pq1 implements o14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u20 f25307a;

    public pq1(u20 u20Var) {
        this.f25307a = u20Var;
    }

    @Override // defpackage.o14
    public <T> n14<T> a(sb1 sb1Var, a<T> aVar) {
        oq1 oq1Var = (oq1) aVar.getRawType().getAnnotation(oq1.class);
        if (oq1Var == null) {
            return null;
        }
        return (n14<T>) b(this.f25307a, sb1Var, aVar, oq1Var);
    }

    n14<?> b(u20 u20Var, sb1 sb1Var, a<?> aVar, oq1 oq1Var) {
        n14<?> v04Var;
        Object objA = u20Var.a(a.get((Class) oq1Var.value())).a();
        if (objA instanceof n14) {
            v04Var = (n14) objA;
        } else if (objA instanceof o14) {
            v04Var = ((o14) objA).a(sb1Var, aVar);
        } else {
            boolean z = objA instanceof sr1;
            if (!z && !(objA instanceof yq1)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            v04Var = new v04<>(z ? (sr1) objA : null, objA instanceof yq1 ? (yq1) objA : null, sb1Var, aVar, null);
        }
        return (v04Var == null || !oq1Var.nullSafe()) ? v04Var : v04Var.nullSafe();
    }
}
