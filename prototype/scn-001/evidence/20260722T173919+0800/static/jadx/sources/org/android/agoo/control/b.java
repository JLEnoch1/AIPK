package org.android.agoo.control;

import com.taobao.accs.base.TaoBaseService;

/* JADX INFO: loaded from: classes5.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ byte[] f24931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f24932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaoBaseService.ExtraInfo f24933c;
    final /* synthetic */ AgooFactory d;

    b(AgooFactory agooFactory, byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo) {
        this.d = agooFactory;
        this.f24931a = bArr;
        this.f24932b = str;
        this.f24933c = extraInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.d.msgReceiverPreHandler(this.f24931a, this.f24932b, this.f24933c, true);
    }
}
