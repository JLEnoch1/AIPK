package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class m04 implements l04 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<qo0> f24069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f24070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p04 f24071c;

    m04(Set<qo0> set, k04 k04Var, p04 p04Var) {
        this.f24069a = set;
        this.f24070b = k04Var;
        this.f24071c = p04Var;
    }

    @Override // defpackage.l04
    public <T> i04<T> a(String str, Class<T> cls, qo0 qo0Var, d04<T, byte[]> d04Var) {
        if (this.f24069a.contains(qo0Var)) {
            return new o04(this.f24070b, str, qo0Var, d04Var, this.f24071c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", qo0Var, this.f24069a));
    }
}
