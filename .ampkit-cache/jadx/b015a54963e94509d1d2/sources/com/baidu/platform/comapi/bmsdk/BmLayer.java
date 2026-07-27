package com.baidu.platform.comapi.bmsdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class BmLayer extends BmObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<BmDrawItem> f5745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f5746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f5747c;

    public BmLayer() {
        super(1, nativeCreate());
        this.f5745a = new ArrayList<>();
        this.f5746b = null;
        this.f5747c = 0L;
    }

    private static native boolean nativeAddDrawItem(long j, long j2);

    private static native boolean nativeAddDrawItemAbove(long j, long j2, long j3);

    private static native boolean nativeAddDrawItemBelow(long j, long j2, long j3);

    private static native boolean nativeAddDrawItemByZIndex(long j, long j2, int i);

    private static native boolean nativeClearDrawItems(long j);

    private static native boolean nativeCommitUpdate(long j);

    private static native long nativeCreate();

    private static native Bundle nativeGetDrawItemRect(long j, int i, int i2, int i3, int i4);

    private static native long nativeGetLayerId(long j);

    private static native boolean nativeHandleClick(long j, int i, int i2, int i3, long[] jArr);

    private static native boolean nativeRemoveDrawItem(long j, long j2);

    private static native boolean nativeSDKHandleClick(long j, int i, int i2, int i3, long[] jArr, Bundle bundle);

    private static native boolean nativeSetClickable(long j, boolean z);

    private static native boolean nativeSetCollideByArea(long j, boolean z);

    private static native boolean nativeSetCollisionBaseMap(long j, boolean z);

    private static native boolean nativeSetShowLevel(long j, int i, int i2);

    private static native boolean nativeSetVisibility(long j, int i);

    public boolean a(BmDrawItem bmDrawItem, short s) {
        this.f5745a.add(bmDrawItem);
        return nativeAddDrawItemByZIndex(this.nativeInstance, bmDrawItem.getNativeInstance(), s);
    }

    public boolean b() {
        return nativeCommitUpdate(this.nativeInstance);
    }

    public long c() {
        if (this.f5747c == 0) {
            this.f5747c = nativeGetLayerId(this.nativeInstance);
        }
        return this.f5747c;
    }

    public boolean a(String str, BmDrawItem bmDrawItem) {
        long j;
        if (TextUtils.isEmpty(str)) {
            j = 0;
        } else {
            int size = this.f5745a.size();
            for (int i = 0; i < size; i++) {
                if (str.equals(this.f5745a.get(i).getName())) {
                    long nativeInstance = this.f5745a.get(i).getNativeInstance();
                    this.f5745a.add(i + 1, bmDrawItem);
                    j = nativeInstance;
                    break;
                }
            }
            j = 0;
        }
        if (j == 0) {
            this.f5745a.add(bmDrawItem);
        }
        return nativeAddDrawItemAbove(this.nativeInstance, j, bmDrawItem.getNativeInstance());
    }

    public BmLayer(boolean z) {
        super(1, nativeCreate());
        this.f5745a = new ArrayList<>();
        this.f5746b = null;
        this.f5747c = 0L;
        nativeSetCollisionBaseMap(this.nativeInstance, z);
    }

    public boolean a(BmDrawItem bmDrawItem) {
        this.f5745a.remove(bmDrawItem);
        return nativeRemoveDrawItem(this.nativeInstance, bmDrawItem.getNativeInstance());
    }

    public boolean a() {
        this.f5745a.clear();
        return nativeClearDrawItems(this.nativeInstance);
    }

    public BmDrawItem a(String str) {
        for (BmDrawItem bmDrawItem : this.f5745a) {
            if (!str.isEmpty() && bmDrawItem.getName().equals(str)) {
                return bmDrawItem;
            }
        }
        return null;
    }

    public BmDrawItem a(int i, int i2, int i3) {
        long[] jArr = {0, 0, -1};
        if (!nativeSDKHandleClick(this.nativeInstance, i, i2, i3, jArr, new Bundle()) || this.f5746b == null) {
            return null;
        }
        long j = jArr[0];
        if (j == 0) {
            return null;
        }
        for (int i4 = 0; i4 < this.f5745a.size(); i4++) {
            BmDrawItem bmDrawItem = this.f5745a.get(i4);
            if (bmDrawItem.nativeInstance == j) {
                return bmDrawItem;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(int i, int i2, int i3, boolean z, boolean z2) {
        BmBaseUI bmBaseUIB;
        long[] jArr = {0, 0, -1};
        Bundle bundle = new Bundle();
        boolean zNativeSDKHandleClick = nativeSDKHandleClick(this.nativeInstance, i, i2, i3, jArr, bundle);
        if (zNativeSDKHandleClick && this.f5746b != null) {
            int i4 = 0;
            long j = jArr[0];
            if (j != 0) {
                while (true) {
                    if (i4 >= this.f5745a.size()) {
                        break;
                    }
                    BmDrawItem bmDrawItem = this.f5745a.get(i4);
                    if (bmDrawItem.nativeInstance == j) {
                        long j2 = jArr[1];
                        if (j2 != 0) {
                            if (bmDrawItem instanceof BmBaseMarker) {
                                bmBaseUIB = ((BmBaseMarker) bmDrawItem).b(j2);
                            } else if (bmDrawItem instanceof Bm3DModel) {
                                bmBaseUIB = ((Bm3DModel) bmDrawItem).b(j2);
                            }
                            if (bundle.containsKey("hole_index")) {
                            }
                            if (bundle.containsKey("multipoint_index")) {
                            }
                            if (z) {
                            }
                        } else {
                            bmBaseUIB = null;
                            if (bundle.containsKey("hole_index")) {
                                bmDrawItem.a(bundle.getInt("hole_index"));
                            }
                            if (bundle.containsKey("multipoint_index")) {
                                ((BmMultiPoint) bmDrawItem).d(bundle.getInt("multipoint_index"));
                            }
                            if (z) {
                                if (bmBaseUIB != null) {
                                    this.f5746b.a(bmDrawItem, bmBaseUIB);
                                } else {
                                    this.f5746b.a(bmDrawItem);
                                }
                            } else if (z2) {
                                if (bmBaseUIB != null) {
                                    this.f5746b.a(bmDrawItem, bmBaseUIB);
                                } else {
                                    this.f5746b.a(bmDrawItem);
                                }
                            }
                        }
                    } else {
                        i4++;
                    }
                }
            }
        }
        return zNativeSDKHandleClick;
    }

    public void a(c cVar) {
        this.f5746b = cVar;
    }
}
