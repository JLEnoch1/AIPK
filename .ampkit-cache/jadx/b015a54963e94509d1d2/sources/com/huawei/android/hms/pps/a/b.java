package com.huawei.android.hms.pps.a;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public interface b extends IInterface {

    public static abstract class a {

        /* JADX INFO: renamed from: com.huawei.android.hms.pps.a.b$a$a, reason: collision with other inner class name */
        public static class C0475a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f12012a;

            public C0475a(IBinder iBinder) {
                this.f12012a = iBinder;
            }

            @Override // com.huawei.android.hms.pps.a.b
            public final native String a();

            @Override // android.os.IInterface
            public final native IBinder asBinder();

            @Override // com.huawei.android.hms.pps.a.b
            public final native boolean b();
        }
    }

    String a();

    boolean b();
}
