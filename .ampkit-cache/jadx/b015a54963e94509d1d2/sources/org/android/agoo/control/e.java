package org.android.agoo.control;

/* JADX INFO: loaded from: classes5.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f24938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f24939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AgooFactory f24940c;

    e(AgooFactory agooFactory, String str, String str2) {
        this.f24940c = agooFactory;
        this.f24938a = str;
        this.f24939b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f24940c.updateMsgStatus(this.f24938a, this.f24939b);
    }
}
