package com.baidu.mshield.x0.h;

import android.content.Context;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x6.EngineImpl;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile long f5634a;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.h.a$a, reason: collision with other inner class name */
    public class C0110a extends com.baidu.mshield.x0.d.h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f5636c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ int e;

        public C0110a(a aVar, int i, long j, Context context, int i2) {
            this.f5635b = i;
            this.f5636c = j;
            this.d = context;
            this.e = i2;
        }

        @Override // com.baidu.mshield.x0.d.h.b
        public void a() {
            try {
                if (this.f5635b != 1) {
                    EngineImpl.getInstance(this.d).uccs(this.e, this.f5635b);
                    return;
                }
                synchronized (a.class) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (a.f5634a == 0 || jCurrentTimeMillis - a.f5634a >= this.f5636c) {
                        long unused = a.f5634a = jCurrentTimeMillis;
                        EngineImpl.getInstance(this.d).uccs(this.e, this.f5635b);
                    }
                }
            } catch (Throwable th) {
                d.a(th);
            }
        }
    }

    public void a(Context context, int i, int i2, long j) {
        com.baidu.mshield.x0.d.h.d.b().a(new C0110a(this, i2, j, context, i));
    }
}
