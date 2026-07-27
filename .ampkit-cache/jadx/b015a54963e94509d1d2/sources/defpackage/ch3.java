package defpackage;

import io.sentry.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class ch3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f2491a = new b();

    private static class b extends ThreadLocal<Random> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    public static Random a() {
        return f2491a.get();
    }
}
