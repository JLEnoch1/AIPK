package org.greenrobot.greendao.async;

import android.os.Handler;
import android.os.Message;
import defpackage.b70;
import defpackage.c33;
import defpackage.m80;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.async.AsyncOperation;

/* JADX INFO: loaded from: classes4.dex */
class a implements Runnable, Handler.Callback {
    private static ExecutorService h = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f25025b;
    private int e;
    private int f;
    private int g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<AsyncOperation> f25024a = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f25026c = 50;
    private volatile int d = 50;

    /* JADX INFO: renamed from: org.greenrobot.greendao.async.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0712a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25027a;

        static {
            int[] iArr = new int[AsyncOperation.OperationType.values().length];
            f25027a = iArr;
            try {
                iArr[AsyncOperation.OperationType.Delete.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25027a[AsyncOperation.OperationType.DeleteInTxIterable.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25027a[AsyncOperation.OperationType.DeleteInTxArray.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25027a[AsyncOperation.OperationType.Insert.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25027a[AsyncOperation.OperationType.InsertInTxIterable.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25027a[AsyncOperation.OperationType.InsertInTxArray.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25027a[AsyncOperation.OperationType.InsertOrReplace.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25027a[AsyncOperation.OperationType.InsertOrReplaceInTxIterable.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25027a[AsyncOperation.OperationType.InsertOrReplaceInTxArray.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25027a[AsyncOperation.OperationType.Update.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25027a[AsyncOperation.OperationType.UpdateInTxIterable.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f25027a[AsyncOperation.OperationType.UpdateInTxArray.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f25027a[AsyncOperation.OperationType.TransactionRunnable.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f25027a[AsyncOperation.OperationType.TransactionCallable.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f25027a[AsyncOperation.OperationType.QueryList.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f25027a[AsyncOperation.OperationType.QueryUnique.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f25027a[AsyncOperation.OperationType.DeleteByKey.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f25027a[AsyncOperation.OperationType.DeleteAll.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f25027a[AsyncOperation.OperationType.Load.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f25027a[AsyncOperation.OperationType.LoadAll.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f25027a[AsyncOperation.OperationType.Count.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f25027a[AsyncOperation.OperationType.Refresh.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    a() {
    }

    private void b(AsyncOperation asyncOperation) {
        asyncOperation.f = System.currentTimeMillis();
        try {
            switch (C0712a.f25027a[asyncOperation.f25021a.ordinal()]) {
                case 1:
                    asyncOperation.f25022b.delete(asyncOperation.d);
                    break;
                case 2:
                    asyncOperation.f25022b.deleteInTx((Iterable<Object>) asyncOperation.d);
                    break;
                case 3:
                    asyncOperation.f25022b.deleteInTx((Object[]) asyncOperation.d);
                    break;
                case 4:
                    asyncOperation.f25022b.insert(asyncOperation.d);
                    break;
                case 5:
                    asyncOperation.f25022b.insertInTx((Iterable<Object>) asyncOperation.d);
                    break;
                case 6:
                    asyncOperation.f25022b.insertInTx((Object[]) asyncOperation.d);
                    break;
                case 7:
                    asyncOperation.f25022b.insertOrReplace(asyncOperation.d);
                    break;
                case 8:
                    asyncOperation.f25022b.insertOrReplaceInTx((Iterable<Object>) asyncOperation.d);
                    break;
                case 9:
                    asyncOperation.f25022b.insertOrReplaceInTx((Object[]) asyncOperation.d);
                    break;
                case 10:
                    asyncOperation.f25022b.update(asyncOperation.d);
                    break;
                case 11:
                    asyncOperation.f25022b.updateInTx((Iterable<Object>) asyncOperation.d);
                    break;
                case 12:
                    asyncOperation.f25022b.updateInTx((Object[]) asyncOperation.d);
                    break;
                case 13:
                    e(asyncOperation);
                    break;
                case 14:
                    d(asyncOperation);
                    break;
                case 15:
                    asyncOperation.k = ((c33) asyncOperation.d).d().f();
                    break;
                case 16:
                    asyncOperation.k = ((c33) asyncOperation.d).d().g();
                    break;
                case 17:
                    asyncOperation.f25022b.deleteByKey(asyncOperation.d);
                    break;
                case 18:
                    asyncOperation.f25022b.deleteAll();
                    break;
                case 19:
                    asyncOperation.k = asyncOperation.f25022b.load(asyncOperation.d);
                    break;
                case 20:
                    asyncOperation.k = asyncOperation.f25022b.loadAll();
                    break;
                case 21:
                    asyncOperation.k = Long.valueOf(asyncOperation.f25022b.count());
                    break;
                case 22:
                    asyncOperation.f25022b.refresh(asyncOperation.d);
                    break;
                default:
                    throw new DaoException("Unsupported operation: " + asyncOperation.f25021a);
            }
        } catch (Throwable th) {
            asyncOperation.i = th;
        }
        asyncOperation.g = System.currentTimeMillis();
    }

    private void c(AsyncOperation asyncOperation) {
        b(asyncOperation);
        f(asyncOperation);
    }

    private void d(AsyncOperation asyncOperation) throws Exception {
        m80 m80VarA = asyncOperation.a();
        m80VarA.a();
        try {
            asyncOperation.k = ((Callable) asyncOperation.d).call();
            m80VarA.c();
        } finally {
            m80VarA.e();
        }
    }

    private void e(AsyncOperation asyncOperation) {
        m80 m80VarA = asyncOperation.a();
        m80VarA.a();
        try {
            ((Runnable) asyncOperation.d).run();
            m80VarA.c();
        } finally {
            m80VarA.e();
        }
    }

    private void f(AsyncOperation asyncOperation) {
        asyncOperation.f();
        synchronized (this) {
            int i = this.f + 1;
            this.f = i;
            if (i == this.e) {
                notifyAll();
            }
        }
    }

    private void g(AsyncOperation asyncOperation, AsyncOperation asyncOperation2) {
        boolean z;
        ArrayList<AsyncOperation> arrayList = new ArrayList();
        arrayList.add(asyncOperation);
        arrayList.add(asyncOperation2);
        m80 m80VarA = asyncOperation.a();
        m80VarA.a();
        boolean z2 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                AsyncOperation asyncOperation3 = (AsyncOperation) arrayList.get(i);
                b(asyncOperation3);
                if (asyncOperation3.b()) {
                    break;
                }
                z = true;
                if (i == arrayList.size() - 1) {
                    AsyncOperation asyncOperationPeek = this.f25024a.peek();
                    if (i >= this.f25026c || !asyncOperation3.d(asyncOperationPeek)) {
                        m80VarA.c();
                        break;
                    }
                    AsyncOperation asyncOperationRemove = this.f25024a.remove();
                    if (asyncOperationRemove != asyncOperationPeek) {
                        throw new DaoException("Internal error: peeked op did not match removed op");
                    }
                    arrayList.add(asyncOperationRemove);
                }
            } catch (Throwable th) {
                try {
                    m80VarA.e();
                } catch (RuntimeException e) {
                    b70.d("Async transaction could not be ended, success so far was: false", e);
                }
                throw th;
            }
        }
        z = false;
        try {
            m80VarA.e();
            z2 = z;
        } catch (RuntimeException e2) {
            b70.d("Async transaction could not be ended, success so far was: " + z, e2);
        }
        if (z2) {
            int size = arrayList.size();
            for (AsyncOperation asyncOperation4 : arrayList) {
                asyncOperation4.l = size;
                f(asyncOperation4);
            }
            return;
        }
        b70.c("Reverted merged transaction because one of the operations failed. Executing operations one by one instead...");
        for (AsyncOperation asyncOperation5 : arrayList) {
            asyncOperation5.e();
            c(asyncOperation5);
        }
    }

    public void a(AsyncOperation asyncOperation) {
        synchronized (this) {
            int i = this.g + 1;
            this.g = i;
            asyncOperation.m = i;
            this.f25024a.add(asyncOperation);
            this.e++;
            if (!this.f25025b) {
                this.f25025b = true;
                h.execute(this);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        AsyncOperation asyncOperationPoll;
        AsyncOperation asyncOperationPoll2;
        while (true) {
            try {
                asyncOperationPoll = this.f25024a.poll(1L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                b70.f(Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f25025b = false;
            }
            if (asyncOperationPoll == null) {
                synchronized (this) {
                    asyncOperationPoll = this.f25024a.poll();
                    if (asyncOperationPoll == null) {
                        return;
                    }
                    b70.f(Thread.currentThread().getName() + " was interruppted", e);
                    return;
                }
            }
            if (!asyncOperationPoll.c() || (asyncOperationPoll2 = this.f25024a.poll(this.d, TimeUnit.MILLISECONDS)) == null) {
                c(asyncOperationPoll);
            } else if (asyncOperationPoll.d(asyncOperationPoll2)) {
                g(asyncOperationPoll, asyncOperationPoll2);
            } else {
                c(asyncOperationPoll);
                c(asyncOperationPoll2);
            }
        }
    }
}
