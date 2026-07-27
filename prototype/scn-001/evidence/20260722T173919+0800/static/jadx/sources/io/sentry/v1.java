package io.sentry;

import java.lang.Thread;

/* JADX INFO: loaded from: classes5.dex */
interface v1 {

    public static final class a implements v1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f22799a = new a();

        private a() {
        }

        static v1 c() {
            return f22799a;
        }

        @Override // io.sentry.v1
        public void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }

        @Override // io.sentry.v1
        public Thread.UncaughtExceptionHandler b() {
            return Thread.getDefaultUncaughtExceptionHandler();
        }
    }

    void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler);

    Thread.UncaughtExceptionHandler b();
}
