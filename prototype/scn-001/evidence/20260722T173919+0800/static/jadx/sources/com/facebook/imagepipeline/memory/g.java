package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool;
import defpackage.ay2;
import defpackage.c72;
import defpackage.kz2;
import defpackage.w62;
import defpackage.zx2;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public abstract class g extends BasePool<w62> {
    private final int[] j;

    g(c72 c72Var, zx2 zx2Var, ay2 ay2Var) {
        super(c72Var, zx2Var, ay2Var);
        SparseIntArray sparseIntArray = zx2Var.f28809c;
        this.j = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.j;
            if (i >= iArr.length) {
                m();
                return;
            } else {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            }
        }
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int h(int i) {
        if (i <= 0) {
            throw new BasePool.InvalidSizeException(Integer.valueOf(i));
        }
        for (int i2 : this.j) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int j(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public abstract w62 a(int i);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(w62 w62Var) {
        kz2.g(w62Var);
        w62Var.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int i(w62 w62Var) {
        kz2.g(w62Var);
        return w62Var.getSize();
    }

    int x() {
        return this.j[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public boolean o(w62 w62Var) {
        kz2.g(w62Var);
        return !w62Var.isClosed();
    }
}
