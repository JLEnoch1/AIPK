package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.rc1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class yr3 implements rc1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("messagePool")
    private static final List<b> f28488b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f28489a;

    private static final class b implements rc1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Message f28490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private yr3 f28491b;

        private b() {
        }

        private void b() {
            this.f28490a = null;
            this.f28491b = null;
            yr3.o(this);
        }

        @Override // rc1.a
        public void a() {
            ((Message) mf.e(this.f28490a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) mf.e(this.f28490a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        @CanIgnoreReturnValue
        public b d(Message message, yr3 yr3Var) {
            this.f28490a = message;
            this.f28491b = yr3Var;
            return this;
        }
    }

    public yr3(Handler handler) {
        this.f28489a = handler;
    }

    private static b n() {
        b bVar;
        List<b> list = f28488b;
        synchronized (list) {
            bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(b bVar) {
        List<b> list = f28488b;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(bVar);
            }
        }
    }

    @Override // defpackage.rc1
    public rc1.a a(int i) {
        return n().d(this.f28489a.obtainMessage(i), this);
    }

    @Override // defpackage.rc1
    public boolean b(int i) {
        return this.f28489a.hasMessages(i);
    }

    @Override // defpackage.rc1
    public rc1.a c(int i, int i2, int i3, @Nullable Object obj) {
        return n().d(this.f28489a.obtainMessage(i, i2, i3, obj), this);
    }

    @Override // defpackage.rc1
    public rc1.a d(int i, @Nullable Object obj) {
        return n().d(this.f28489a.obtainMessage(i, obj), this);
    }

    @Override // defpackage.rc1
    public void e(@Nullable Object obj) {
        this.f28489a.removeCallbacksAndMessages(obj);
    }

    @Override // defpackage.rc1
    public Looper f() {
        return this.f28489a.getLooper();
    }

    @Override // defpackage.rc1
    public rc1.a g(int i, int i2, int i3) {
        return n().d(this.f28489a.obtainMessage(i, i2, i3), this);
    }

    @Override // defpackage.rc1
    public boolean h(rc1.a aVar) {
        return ((b) aVar).c(this.f28489a);
    }

    @Override // defpackage.rc1
    public boolean i(Runnable runnable) {
        return this.f28489a.post(runnable);
    }

    @Override // defpackage.rc1
    public boolean j(int i) {
        return this.f28489a.sendEmptyMessage(i);
    }

    @Override // defpackage.rc1
    public boolean k(int i, long j) {
        return this.f28489a.sendEmptyMessageAtTime(i, j);
    }

    @Override // defpackage.rc1
    public void l(int i) {
        this.f28489a.removeMessages(i);
    }
}
