package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
final class ri0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f25920a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f25921b = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f25922a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25923b;

        a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f25924a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f25924a) {
                aVarPoll = this.f25924a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void b(a aVar) {
            synchronized (this.f25924a) {
                if (this.f25924a.size() < 10) {
                    this.f25924a.offer(aVar);
                }
            }
        }
    }

    ri0() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            aVarA = this.f25920a.get(str);
            if (aVarA == null) {
                aVarA = this.f25921b.a();
                this.f25920a.put(str, aVarA);
            }
            aVarA.f25923b++;
        }
        aVarA.f25922a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) pz2.d(this.f25920a.get(str));
            int i = aVar.f25923b;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f25923b);
            }
            int i2 = i - 1;
            aVar.f25923b = i2;
            if (i2 == 0) {
                a aVarRemove = this.f25920a.remove(str);
                if (!aVarRemove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                }
                this.f25921b.b(aVarRemove);
            }
        }
        aVar.f25922a.unlock();
    }
}
