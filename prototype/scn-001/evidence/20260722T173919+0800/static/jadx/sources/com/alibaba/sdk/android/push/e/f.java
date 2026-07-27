package com.alibaba.sdk.android.push.e;

import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<Integer, a> f3548a = new ConcurrentHashMap<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3551c;

        public a(String str, String str2, long j) {
            this.f3549a = str;
            this.f3550b = str2;
            this.f3551c = j;
        }

        public String a() {
            return this.f3550b;
        }

        public long b() {
            return this.f3551c;
        }
    }

    private boolean a(long j, long j2) {
        return j2 - j >= PushUIConfig.dismissTime;
    }

    public a a(int i) {
        a aVar = this.f3548a.get(Integer.valueOf(i));
        if (aVar == null || a(aVar.b(), System.currentTimeMillis())) {
            return null;
        }
        return aVar;
    }

    public void a(int i, String str) {
        a aVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return;
                    } else {
                        aVar = new a(String.valueOf(4), str, jCurrentTimeMillis);
                    }
                } else {
                    aVar = new a(String.valueOf(3), str, jCurrentTimeMillis);
                }
            } else {
                aVar = new a(String.valueOf(2), str, jCurrentTimeMillis);
            }
        } else {
            aVar = new a(String.valueOf(1), str, jCurrentTimeMillis);
        }
        this.f3548a.put(Integer.valueOf(i2), aVar);
    }
}
