package b1;

import okhttp3.CacheControl;
import okhttp3.Call;
import q2.a0;
import q2.i0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Call.Factory f3033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i0 f3035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CacheControl f3036e;

    public b(Call.Factory factory, String str) {
        this(factory, str, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q2.a0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a b(a0.f fVar) {
        a aVar = new a(this.f3033b, this.f3034c, this.f3036e, fVar);
        i0 i0Var = this.f3035d;
        if (i0Var != null) {
            aVar.i(i0Var);
        }
        return aVar;
    }

    public b(Call.Factory factory, String str, i0 i0Var, CacheControl cacheControl) {
        this.f3033b = factory;
        this.f3034c = str;
        this.f3035d = i0Var;
        this.f3036e = cacheControl;
    }
}
