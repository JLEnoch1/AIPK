package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BmDrawableResource extends BmObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f5770a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List<WeakReference<BmDrawableResource>> f5771b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f5772c;

    public interface a {
    }

    private BmDrawableResource() {
        super(55, 0L);
        this.f5772c = null;
    }

    private static native boolean nativeSetListener(long j, boolean z);

    protected BmDrawableResource(int i, long j) {
        super(i, j);
        this.f5772c = null;
    }
}
