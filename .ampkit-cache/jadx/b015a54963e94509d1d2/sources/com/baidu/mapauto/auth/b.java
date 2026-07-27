package com.baidu.mapauto.auth;

import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ILicenseAuthListener f5181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AuthCore.AuthParam f5182c;
    public final /* synthetic */ AuthCore d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Map f5183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseLicenseAuthDataStandardProcess f5184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f5185c;
        public final /* synthetic */ CountDownLatch d;

        public a(HashMap map, BaseLicenseAuthDataStandardProcess baseLicenseAuthDataStandardProcess, AtomicReference atomicReference, CountDownLatch countDownLatch) {
            this.f5183a = map;
            this.f5184b = baseLicenseAuthDataStandardProcess;
            this.f5185c = atomicReference;
            this.d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    this.f5183a.putAll(this.f5184b.a(b.this.f5182c.a()));
                } catch (BaseLicenseAuthDataStandardProcess.ProcessException e) {
                    this.f5185c.set(e);
                }
            } finally {
                this.d.countDown();
            }
        }
    }

    public b(AuthCore authCore, int i, AuthCore.b bVar, AuthCore.AuthParam authParam) {
        this.d = authCore;
        this.f5180a = i;
        this.f5181b = bVar;
        this.f5182c = authParam;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (AuthCore.class) {
            ArrayList arrayList = new ArrayList(2);
            if ((this.f5180a & 1) == 1) {
                arrayList.add(this.d.e);
                LogUtil.getInstance().i(AuthCore.TAG, "添加 license file 授权流程");
            }
            if ((this.f5180a & 2) == 2) {
                arrayList.add(this.d.f);
                LogUtil.getInstance().i(AuthCore.TAG, "添加 license function 授权流程");
            }
            if (arrayList.isEmpty()) {
                this.f5181b.onSuccess(new HashMap(0));
                return;
            }
            HashMap map = new HashMap();
            CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
            AtomicReference atomicReference = new AtomicReference();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.d.d.submit(new a(map, (BaseLicenseAuthDataStandardProcess) it.next(), atomicReference, countDownLatch));
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                atomicReference.set(new BaseLicenseAuthDataStandardProcess.ProcessException(-1001, "获取数据取消异常"));
            }
            BaseLicenseAuthDataStandardProcess.ProcessException processException = (BaseLicenseAuthDataStandardProcess.ProcessException) atomicReference.get();
            if (processException != null) {
                this.f5181b.onError(processException.getCode(), processException.getMessage());
            } else {
                this.f5181b.onSuccess(map);
            }
        }
    }
}
