package d0;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9317b;

    public e(Object obj, Object obj2) {
        this.f9316a = obj;
        this.f9317b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return d.a(eVar.f9316a, this.f9316a) && d.a(eVar.f9317b, this.f9317b);
    }

    public int hashCode() {
        Object obj = this.f9316a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f9317b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f9316a + " " + this.f9317b + "}";
    }
}
