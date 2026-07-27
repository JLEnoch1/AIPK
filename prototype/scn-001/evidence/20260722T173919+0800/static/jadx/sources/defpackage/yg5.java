package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class yg5 implements ac5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f28410a = new CountDownLatch(1);

    @Override // defpackage.ac5
    public final void a(cj5 cj5Var) {
        this.f28410a.countDown();
    }
}
