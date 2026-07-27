package com.baidu.platform.comapi.bmsdk;

import android.os.Bundle;
import android.text.TextUtils;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(int r10, int r11, int r12, boolean r13, boolean r14) {
        /*
            r9 = this;
            r0 = 3
            long[] r0 = new long[r0]
            r0 = {x00a2: FILL_ARRAY_DATA , data: [0, 0, -1} // fill-array
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            long r1 = r9.nativeInstance
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r0
            r7 = r8
            boolean r10 = nativeSDKHandleClick(r1, r3, r4, r5, r6, r7)
            if (r10 == 0) goto La0
            com.baidu.platform.comapi.bmsdk.c r11 = r9.f5746b
            if (r11 == 0) goto La0
            r11 = 0
            r1 = r0[r11]
            r3 = 0
            int r12 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r12 == 0) goto La0
        L25:
            java.util.ArrayList<com.baidu.platform.comapi.bmsdk.BmDrawItem> r12 = r9.f5745a
            int r12 = r12.size()
            if (r11 >= r12) goto La0
            java.util.ArrayList<com.baidu.platform.comapi.bmsdk.BmDrawItem> r12 = r9.f5745a
            java.lang.Object r12 = r12.get(r11)
            com.baidu.platform.comapi.bmsdk.BmDrawItem r12 = (com.baidu.platform.comapi.bmsdk.BmDrawItem) r12
            long r5 = r12.nativeInstance
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 != 0) goto L9d
            r11 = 1
            r1 = r0[r11]
            int r11 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r11 == 0) goto L5a
            boolean r11 = r12 instanceof com.baidu.platform.comapi.bmsdk.BmBaseMarker
            if (r11 == 0) goto L4e
            r11 = r12
            com.baidu.platform.comapi.bmsdk.BmBaseMarker r11 = (com.baidu.platform.comapi.bmsdk.BmBaseMarker) r11
            com.baidu.platform.comapi.bmsdk.ui.BmBaseUI r11 = r11.b(r1)
            goto L5b
        L4e:
            boolean r11 = r12 instanceof com.baidu.platform.comapi.bmsdk.Bm3DModel
            if (r11 == 0) goto L5a
            r11 = r12
            com.baidu.platform.comapi.bmsdk.Bm3DModel r11 = (com.baidu.platform.comapi.bmsdk.Bm3DModel) r11
            com.baidu.platform.comapi.bmsdk.ui.BmBaseUI r11 = r11.b(r1)
            goto L5b
        L5a:
            r11 = 0
        L5b:
            java.lang.String r0 = "hole_index"
            boolean r1 = r8.containsKey(r0)
            if (r1 == 0) goto L6b
            int r0 = r8.getInt(r0)
            long r0 = (long) r0
            r12.a(r0)
        L6b:
            java.lang.String r0 = "multipoint_index"
            boolean r1 = r8.containsKey(r0)
            if (r1 == 0) goto L7d
            r1 = r12
            com.baidu.platform.comapi.bmsdk.BmMultiPoint r1 = (com.baidu.platform.comapi.bmsdk.BmMultiPoint) r1
            int r0 = r8.getInt(r0)
            r1.d(r0)
        L7d:
            if (r13 == 0) goto L8f
            if (r14 == 0) goto La0
            if (r11 == 0) goto L89
            com.baidu.platform.comapi.bmsdk.c r13 = r9.f5746b
            r13.a(r12, r11)
            goto La0
        L89:
            com.baidu.platform.comapi.bmsdk.c r11 = r9.f5746b
            r11.a(r12)
            goto La0
        L8f:
            if (r11 == 0) goto L97
            com.baidu.platform.comapi.bmsdk.c r13 = r9.f5746b
            r13.a(r12, r11)
            goto La0
        L97:
            com.baidu.platform.comapi.bmsdk.c r11 = r9.f5746b
            r11.a(r12)
            goto La0
        L9d:
            int r11 = r11 + 1
            goto L25
        La0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.bmsdk.BmLayer.a(int, int, int, boolean, boolean):boolean");
    }

    public void a(c cVar) {
        this.f5746b = cVar;
    }
}
