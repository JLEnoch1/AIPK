package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class yu0 extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f28510a = new a();

    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // defpackage.b0
    public Random getImpl() {
        Random random = this.f28510a.get();
        pn1.e(random, "implStorage.get()");
        return random;
    }
}
