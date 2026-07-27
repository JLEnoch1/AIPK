package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public class va2 implements MethodChannel.Result {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MethodChannel.Result f27018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f27019b = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f27020a;

        a(Object obj) {
            this.f27020a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            va2.this.f27018a.success(this.f27020a);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f27024c;

        b(String str, String str2, Object obj) {
            this.f27022a = str;
            this.f27023b = str2;
            this.f27024c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            va2.this.f27018a.error(this.f27022a, this.f27023b, this.f27024c);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            va2.this.f27018a.notImplemented();
        }
    }

    public va2(MethodChannel.Result result) {
        this.f27018a = result;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void error(String str, @Nullable String str2, @Nullable Object obj) {
        this.f27019b.post(new b(str, str2, obj));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void notImplemented() {
        this.f27019b.post(new c());
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void success(@Nullable Object obj) {
        this.f27019b.post(new a(obj));
    }
}
