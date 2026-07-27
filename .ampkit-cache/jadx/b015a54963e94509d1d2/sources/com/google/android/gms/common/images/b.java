package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.gms.common.images.ImageManager;
import defpackage.nf;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f10474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Bitmap f10475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f10476c;

    public b(ImageManager imageManager, @Nullable Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
        this.f10474a = uri;
        this.f10475b = bitmap;
        this.f10476c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nf.a("OnBitmapLoadedRunnable must be executed in the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.h(null).remove(this.f10474a);
        if (imageReceiver != null) {
            ArrayList arrayList = imageReceiver.f10468b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                c cVar = (c) arrayList.get(i);
                Bitmap bitmap = this.f10475b;
                if (bitmap != null) {
                    cVar.c(ImageManager.a(null), bitmap, false);
                } else {
                    ImageManager.f(null).put(this.f10474a, Long.valueOf(SystemClock.elapsedRealtime()));
                    cVar.b(ImageManager.a(null), ImageManager.c(null), false);
                }
                ImageManager.g(null).remove(cVar);
            }
        }
        this.f10476c.countDown();
        synchronized (ImageManager.f10465a) {
            ImageManager.f10466b.remove(this.f10474a);
        }
    }
}
