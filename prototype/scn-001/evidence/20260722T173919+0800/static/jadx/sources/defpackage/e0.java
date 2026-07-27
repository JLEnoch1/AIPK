package defpackage;

import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.d;

/* JADX INFO: loaded from: classes4.dex */
abstract class e0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a<T, ?> f20321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final d<T> f20322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final String f20323c;
    protected final String[] d;
    protected final Thread e = Thread.currentThread();

    protected e0(a<T, ?> aVar, String str, String[] strArr) {
        this.f20321a = aVar;
        this.f20322b = new d<>(aVar);
        this.f20323c = str;
        this.d = strArr;
    }

    protected static String[] b(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        return strArr;
    }

    protected void a() {
        if (Thread.currentThread() != this.e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
    }
}
