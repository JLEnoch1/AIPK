package xyz.adscope.common;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import xyz.adscope.common.v2.persistent.db.IBaseDatabaseModel;
import xyz.adscope.common.v2.thread.timer.task.ICommonTimeoutTask;

/* JADX INFO: loaded from: classes6.dex */
final class p<E extends IBaseDatabaseModel> extends CopyOnWriteArrayList<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p<E>.b f28213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a<E> f28214c;

    public interface a<E extends IBaseDatabaseModel> {
        void a(List<E> list);
    }

    private class b extends ICommonTimeoutTask {
        public b(long j) {
            super(j);
        }

        @Override // xyz.adscope.common.v2.thread.timer.task.ICommonTimeoutTask
        protected void onScheduleTimeout() {
            synchronized (p.this) {
                p.this.b();
            }
        }
    }

    p(int i, long j) {
        this.f28212a = i <= 0 ? 1 : i;
        this.f28213b = new b(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f28213b.cancelCountDown();
        a(a());
    }

    void a(a<E> aVar) {
        this.f28214c = aVar;
    }

    private void a(List<E> list) {
        a<E> aVar = this.f28214c;
        if (aVar != null) {
            aVar.a(list);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(E e) {
        boolean zAdd;
        synchronized (this) {
            zAdd = super.add(e);
            if (zAdd && size() == 1) {
                this.f28213b.startCountDown();
            }
            if (zAdd && size() == this.f28212a) {
                b();
            }
        }
        return zAdd;
    }

    private List<E> a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this);
            clear();
        }
        return arrayList;
    }
}
