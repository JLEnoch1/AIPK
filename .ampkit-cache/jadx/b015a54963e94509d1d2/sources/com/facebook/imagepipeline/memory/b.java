package com.facebook.imagepipeline.memory;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import defpackage.ay2;
import defpackage.c72;
import defpackage.kz2;
import defpackage.yn;
import defpackage.zx2;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
@TargetApi(21)
public class b extends BasePool<Bitmap> implements yn {
    public b(c72 c72Var, zx2 zx2Var, ay2 ay2Var) {
        super(c72Var, zx2Var, ay2Var);
        m();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int h(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int j(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Bitmap a(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(((double) i) / 2.0d), Bitmap.Config.RGB_565);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(Bitmap bitmap) {
        kz2.g(bitmap);
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int i(Bitmap bitmap) {
        kz2.g(bitmap);
        return bitmap.getAllocationByteCount();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    @Nullable
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Bitmap k(a<Bitmap> aVar) {
        Bitmap bitmap = (Bitmap) super.k(aVar);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public boolean o(Bitmap bitmap) {
        kz2.g(bitmap);
        return !bitmap.isRecycled() && bitmap.isMutable();
    }
}
