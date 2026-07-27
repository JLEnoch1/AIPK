package com.alibaba.sdk.android.man.util;

import com.alibaba.sdk.android.man.MANTracker;
import com.alibaba.sdk.android.man.customperf.MANCustomPerformance;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class EventCommitTool {
    private static final String TAG = "MAN_EventCommitTool";

    public static void commitCustomPerformanceEvent(MANCustomPerformance mANCustomPerformance) {
        if (!Aggregation.getInstance().addCustomPerfToAggregation(mANCustomPerformance)) {
            commitEventToUT("UT", MANConfig.CUSTOM_PERFORMANCE_EVENT_ID, mANCustomPerformance.getEventLabel(), "", String.valueOf(mANCustomPerformance.getDuration()), mANCustomPerformance.getProperties());
            return;
        }
        if (MANLog.isPrintLog()) {
            MANLog.Logi(TAG, "ToAggregation : 66602, duration=" + mANCustomPerformance.getDuration() + ", label=" + mANCustomPerformance.getEventLabel());
        }
    }

    public static void commitEvent(int i, String str, Map<String, String> map) {
        if (str == null || map == null) {
            MANLog.Logw(TAG, "[commitEvent] - eventLabel: " + str + ", property : " + map);
            return;
        }
        if (!Aggregation.getInstance().addToNetPerfAggregation(map)) {
            commitEventDirectly(i, str, map);
            return;
        }
        MANLog.Logi(TAG, "ToAggregation : " + i + ", " + map.toString());
    }

    static void commitEventDirectly(int i, String str, Map<String, String> map) {
        if (str != null && map != null) {
            commitEventToUT("UT", i, str, "", "", map);
            return;
        }
        MANLog.Logf(TAG, "[commitEvent] - eventLabel: " + str + ", property : " + map);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018 A[Catch: all -> 0x006a, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0018, B:9:0x0052), top: B:15:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static synchronized void commitEventToUT(String str, int i, String str2, String str3, String str4, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
            Map<String, String> map2 = map;
            map2.put(MANConfig.SDK_VERSION_KEY, MANConfig.SDK_VERSION_VALUE);
            if (MANLog.isPrintLog()) {
                MANLog.Logd(TAG, "commitEventFinally : eventId=" + i + ", arg1=" + str2 + ", arg2=" + str3 + ", arg3=" + str4 + ", " + map2.toString());
            }
            MANTracker.getInstance().send(new UTOriginalCustomHitBuilder(str, i, str2, str3, str4, map2).build());
        } else {
            Map<String, String> map22 = map;
            map22.put(MANConfig.SDK_VERSION_KEY, MANConfig.SDK_VERSION_VALUE);
            if (MANLog.isPrintLog()) {
            }
            MANTracker.getInstance().send(new UTOriginalCustomHitBuilder(str, i, str2, str3, str4, map22).build());
        }
    }
}
