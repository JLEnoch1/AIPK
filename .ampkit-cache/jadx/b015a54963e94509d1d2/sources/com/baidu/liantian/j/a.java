package com.baidu.liantian.j;

import android.content.Context;
import android.os.Build;
import com.baidu.liantian.n.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f3987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f3988b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3989c = false;

    /* JADX INFO: renamed from: com.baidu.liantian.j.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3990a;

        static {
            int[] iArr = new int[b.a.values().length];
            f3990a = iArr;
            try {
                iArr[b.a.VIVO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3990a[b.a.XIAOMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3990a[b.a.HUA_WEI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3990a[b.a.UNSUPPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private a() {
    }

    public static a a() {
        if (f3987a == null) {
            synchronized (a.class) {
                if (f3987a == null) {
                    f3987a = new a();
                }
            }
        }
        return f3987a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:2:0x0000, B:5:0x0005, B:19:0x003a, B:21:0x003e, B:14:0x0022, B:15:0x0026, B:16:0x002b, B:17:0x002e, B:18:0x0034), top: B:26:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // com.baidu.liantian.j.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, c cVar) {
        b cVar2;
        b bVar;
        try {
            if (this.f3989c) {
                return;
            }
            this.f3989c = true;
            int i = AnonymousClass1.f3990a[b.a.a(Build.MANUFACTURER).ordinal()];
            if (i == 1) {
                cVar2 = new com.baidu.liantian.l.c();
            } else if (i == 2) {
                cVar2 = new com.baidu.liantian.m.b();
            } else {
                if (i != 3) {
                    if (i == 4) {
                        this.f3988b = null;
                    }
                    bVar = this.f3988b;
                    if (bVar == null) {
                        bVar.a(context, cVar);
                        return;
                    }
                    return;
                }
                cVar2 = new com.baidu.liantian.k.b();
            }
            this.f3988b = cVar2;
            bVar = this.f3988b;
            if (bVar == null) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.liantian.j.b
    public final String b() {
        b bVar = this.f3988b;
        if (bVar == null) {
            return null;
        }
        try {
            return bVar.b();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
