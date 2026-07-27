package com.bytedance.sdk.component.vl.xt.xt;

import android.content.Context;
import com.bykv.vk.component.ttvideo.DataLoaderHelper;
import com.bykv.vk.component.ttvideo.IPreLoaderItemCallBackListener;
import com.bykv.vk.component.ttvideo.PreLoaderItemCallBackInfo;
import com.bykv.vk.component.ttvideo.PreloaderURLItem;
import com.bykv.vk.component.ttvideo.TTVideoEngine;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.m.cw;
import com.bykv.vk.openvk.component.video.api.up.j;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bykv.vk.openvk.component.video.api.up.j {
    public static volatile int cw;
    public static volatile int j;
    public static volatile int r;
    private static Object up = new Object();
    public static volatile int xt;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[PHI: r1
      0x0022: PHI (r1v3 long) = (r1v2 long), (r1v11 long) binds: [B:6:0x0015, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bykv.vk.openvk.component.video.api.up.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(Context context, final r rVar, final j.InterfaceC0185j interfaceC0185j) {
        long j2;
        int i;
        long jM = rVar.m();
        if (rVar.jy()) {
            jM = 2147483647L;
        }
        int iXt = rVar.xt();
        if (iXt > 0) {
            jM = iXt;
            j2 = jM >= rVar.vl() ? 2147483647L : jM;
        }
        DataLoaderHelper.DataLoaderCacheInfo cacheInfoByFilePath = TTVideoEngine.getCacheInfoByFilePath(rVar.i(), rVar.up());
        cw.j("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload: sourceType = ", 0, " preloadSize = ", Long.valueOf(j2));
        if (cacheInfoByFilePath != null) {
            i = (j2 != 2147483647L ? cacheInfoByFilePath.mCacheSizeFromZero < j2 : cacheInfoByFilePath.mCacheSizeFromZero < rVar.vl() && cacheInfoByFilePath.mCacheSizeFromZero < cacheInfoByFilePath.mMediaSize) ? 0 : 1;
            cw.j("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload: cacheInfo.mCacheSizeFromZero = ", Long.valueOf(cacheInfoByFilePath.mCacheSizeFromZero), " cacheInfo.mMediaSize = ", Long.valueOf(cacheInfoByFilePath.mMediaSize), " sourceType = ", Integer.valueOf(i));
        } else {
            i = 0;
        }
        rVar.g(i);
        PreloaderURLItem preloaderURLItem = new PreloaderURLItem(rVar.i(), null, j2, new String[]{rVar.av()}, rVar.up());
        preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: com.bytedance.sdk.component.vl.xt.xt.j.1
            @Override // com.bykv.vk.component.ttvideo.IPreLoaderItemCallBackListener
            public void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                synchronized (j.up) {
                    if (preLoaderItemCallBackInfo == null) {
                        return;
                    }
                    int key = preLoaderItemCallBackInfo.getKey();
                    cw.j("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload: callback key =", Integer.valueOf(key), "  fileHash =", rVar.i());
                    if (key == 2) {
                        j.InterfaceC0185j interfaceC0185j2 = interfaceC0185j;
                        if (interfaceC0185j2 != null) {
                            interfaceC0185j2.j(rVar, preLoaderItemCallBackInfo.getKey());
                        }
                        j.xt++;
                    } else if (key == 3) {
                        j.InterfaceC0185j interfaceC0185j3 = interfaceC0185j;
                        if (interfaceC0185j3 != null) {
                            interfaceC0185j3.j(rVar, preLoaderItemCallBackInfo.getKey(), "error");
                        }
                        j.cw++;
                    } else if (key == 5) {
                        j.InterfaceC0185j interfaceC0185j4 = interfaceC0185j;
                        if (interfaceC0185j4 != null) {
                            interfaceC0185j4.xt(rVar, preLoaderItemCallBackInfo.getKey());
                        }
                        j.r++;
                    }
                    cw.j("TTVideoPreloadImp", "preloadItemInfo:  preTime = ", Integer.valueOf(j.j), "  callback =", Integer.valueOf(j.xt + j.cw + j.r), "  callback2 =", Integer.valueOf(j.xt), "  callback3=", Integer.valueOf(j.cw), "  callback5 =", Integer.valueOf(j.r));
                }
            }
        });
        cw.j("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload start: fileName = ", rVar.i(), " url =", rVar.av(), " isH265=", Boolean.valueOf(rVar.ws()), " presize=", Integer.valueOf(rVar.m()), " path=", rVar.up());
        synchronized (up) {
            j++;
        }
        TTVideoEngine.addTask(preloaderURLItem);
        cw.j("TTVideoPreloadImp", "TTMediaPlayer execVideoPreload end: fileName = ", rVar.i());
    }
}
