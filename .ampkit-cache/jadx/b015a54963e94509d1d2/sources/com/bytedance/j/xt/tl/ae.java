package com.bytedance.j.xt.tl;

import android.annotation.TargetApi;
import android.app.ActivityManager;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    static final j j = new xt();

    private static class j {
        private j() {
        }

        public long j(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }
    }

    @TargetApi(16)
    private static class xt extends j {
        private xt() {
            super();
        }

        @Override // com.bytedance.j.xt.tl.ae.j
        public long j(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    public static long j(ActivityManager.MemoryInfo memoryInfo) {
        return j.j(memoryInfo);
    }
}
