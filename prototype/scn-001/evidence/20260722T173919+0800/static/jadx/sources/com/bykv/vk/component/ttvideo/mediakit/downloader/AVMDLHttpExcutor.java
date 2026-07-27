package com.bykv.vk.component.ttvideo.mediakit.downloader;

import android.annotation.SuppressLint;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLLog;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.az;
import com.bytedance.sdk.component.xt.j.jy;
import com.bytedance.sdk.component.xt.j.m;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.bytedance.sdk.component.xt.j.xt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class AVMDLHttpExcutor {
    private static final String TAG = "AVMDLHttpExcutor";
    private static vl okHttpClient;

    public static String buildRangeHeader(long j, long j2) {
        String strFormRangeStrBySize = formRangeStrBySize(j, j2);
        if (strFormRangeStrBySize == null) {
            return null;
        }
        return "bytes=".concat(strFormRangeStrBySize);
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static AVMDLResponse excute(AVMDLRequest aVMDLRequest, int i) throws Exception {
        ws.j jVar = new ws.j();
        jVar.j(aVMDLRequest.urls[i]);
        jVar.j("GET", (az) null);
        jVar.j(toOkHttpHeaders(aVMDLRequest));
        xt xtVarJ = getOkHttpClient().j(jVar.xt());
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            av avVarJ = xtVarJ.j();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            aVMDLRequest.mCurlUrlIndex = i;
            String.format("http open cost time:%d url:%s", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), aVMDLRequest.urls[i]);
            return new AVMDLResponse(aVMDLRequest, avVarJ, xtVarJ);
        } catch (Exception e) {
            AVMDLLog.e(TAG, "request exception is " + e.getLocalizedMessage());
            throw e;
        }
    }

    public static String formRangeStrByPos(long j, long j2) {
        if (j >= 0 && j2 > 0) {
            return j + Constants.ACCEPT_TIME_SEPARATOR_SERVER + j2;
        }
        if (j >= 0) {
            return j + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        if (j >= 0 || j2 <= 0) {
            return null;
        }
        return Constants.ACCEPT_TIME_SEPARATOR_SERVER.concat(String.valueOf(j2));
    }

    public static String formRangeStrBySize(long j, long j2) {
        return formRangeStrByPos(j, j2 > 0 ? (j2 + j) - 1 : -1L);
    }

    private static synchronized vl getOkHttpClient() {
        long j;
        if (okHttpClient == null) {
            AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
            long j2 = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            if (config != null) {
                long j3 = config.mOpenTimeOut > 0 ? r4 * 1000 : 10000L;
                int i = config.mRWTimeOut;
                if (i > 0) {
                    j2 = i * 1000;
                }
                long j4 = j2;
                j2 = j3;
                j = j4;
            } else {
                j = 10000;
            }
            vl.j jVar = new vl.j();
            jVar.j(Collections.singletonList(jy.HTTP_1_1));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jVar.j(j2, timeUnit).xt(j, timeUnit).cw(j, timeUnit);
            okHttpClient = jVar.j();
        }
        return okHttpClient;
    }

    private static m toOkHttpHeaders(AVMDLRequest aVMDLRequest) {
        m.j jVar = new m.j();
        HashMap<String, String> map = aVMDLRequest.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                entry.getKey();
                entry.getValue();
                jVar.xt(entry.getKey(), entry.getValue());
            }
        }
        String strBuildRangeHeader = buildRangeHeader(aVMDLRequest.reqOff, aVMDLRequest.size);
        if (strBuildRangeHeader != null) {
            jVar.xt(Headers.KEY_RANGE, strBuildRangeHeader);
        }
        jVar.xt("Accept-Encoding", "identity");
        return jVar.j();
    }
}
