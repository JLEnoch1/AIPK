package com.facebook.imagepipeline.memory;

import defpackage.ay2;
import defpackage.c72;
import defpackage.zx2;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class i extends g {
    public i(c72 c72Var, zx2 zx2Var, ay2 ay2Var) {
        super(c72Var, zx2Var, ay2Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.g
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public NativeMemoryChunk a(int i) {
        return new NativeMemoryChunk(i);
    }
}
