package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ss.android.downloadlib.up.j;

/* JADX INFO: loaded from: classes5.dex */
public class tk5 {

    static class a implements b<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f26526a;

        a(Runnable runnable) {
            this.f26526a = runnable;
        }

        @Override // tk5.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void xt() {
            this.f26526a.run();
            return null;
        }
    }

    public interface b<T> {
        T xt();
    }

    public static <T> T a(b<T> bVar) {
        return (T) b(true, null, bVar);
    }

    public static <T> T b(boolean z, String str, @NonNull b<T> bVar) {
        try {
            return bVar.xt();
        } catch (Throwable th) {
            if (th instanceof j) {
                throw th;
            }
            cz4.a().e(z, th, str);
            if (TextUtils.isEmpty(str)) {
                throw th;
            }
            return null;
        }
    }

    public static void c(Runnable runnable) {
        a(new a(runnable));
    }
}
