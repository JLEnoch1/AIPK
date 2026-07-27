package com.bytedance.j.xt.tl;

import android.annotation.TargetApi;
import android.os.Debug;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    static final j j = new C0223xt();

    private static class j {
        private j() {
        }

        public int cw(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int j(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int xt(Debug.MemoryInfo memoryInfo) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.j.xt.tl.xt$xt, reason: collision with other inner class name */
    @TargetApi(19)
    private static class C0223xt extends j {
        private C0223xt() {
            super();
        }

        @Override // com.bytedance.j.xt.tl.xt.j
        public int cw(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }

        @Override // com.bytedance.j.xt.tl.xt.j
        public int j(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }

        @Override // com.bytedance.j.xt.tl.xt.j
        public int xt(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }
    }

    public static int cw(Debug.MemoryInfo memoryInfo) {
        return j.cw(memoryInfo);
    }

    public static int j(Debug.MemoryInfo memoryInfo) {
        return j.j(memoryInfo);
    }

    public static int xt(Debug.MemoryInfo memoryInfo) {
        return j.xt(memoryInfo);
    }
}
