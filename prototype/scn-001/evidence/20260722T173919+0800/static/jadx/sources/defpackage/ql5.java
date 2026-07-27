package defpackage;

import android.annotation.TargetApi;
import android.os.AsyncTask;

/* JADX INFO: loaded from: classes5.dex */
public class ql5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f25625a = new c();

    private static class b {
        private b() {
        }

        public <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            throw null;
        }
    }

    @TargetApi(11)
    private static class c extends b {
        private c() {
            super();
        }

        @Override // ql5.b
        public <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, tArr);
            } catch (Throwable unused) {
            }
        }
    }

    public static <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
        f25625a.a(asyncTask, tArr);
    }
}
