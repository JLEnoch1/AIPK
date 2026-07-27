package defpackage;

import com.bumptech.glide.load.DataSource;
import defpackage.f04;

/* JADX INFO: loaded from: classes2.dex */
public class nf2<R> implements f04<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final nf2<?> f24559a = new nf2<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g04<?> f24560b = new a();

    public static class a<R> implements g04<R> {
        @Override // defpackage.g04
        public f04<R> a(DataSource dataSource, boolean z) {
            return nf2.f24559a;
        }
    }

    public static <R> g04<R> b() {
        return (g04<R>) f24560b;
    }

    @Override // defpackage.f04
    public boolean a(Object obj, f04.a aVar) {
        return false;
    }
}
