package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class jp0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f23138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f23139b;

    public Class<T> getType() {
        return this.f23138a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f23138a, this.f23139b);
    }
}
