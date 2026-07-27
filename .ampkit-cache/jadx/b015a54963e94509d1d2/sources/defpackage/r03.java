package defpackage;

import android.os.Process;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class r03 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25776c;
    private final AtomicInteger d = new AtomicInteger(1);

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f25777a;

        a(Runnable runnable) {
            this.f25777a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process.setThreadPriority(r03.this.f25774a);
            } catch (Throwable unused) {
            }
            this.f25777a.run();
        }
    }

    public r03(int i, String str, boolean z) {
        this.f25774a = i;
        this.f25775b = str;
        this.f25776c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str;
        a aVar = new a(runnable);
        if (this.f25776c) {
            str = this.f25775b + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.d.getAndIncrement();
        } else {
            str = this.f25775b;
        }
        return new Thread(aVar, str);
    }
}
