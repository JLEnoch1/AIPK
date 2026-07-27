package xyz.adscope.amps.adapter.gdt;

import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.pi.IBidding;
import java.util.HashMap;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.tool.AMPSLogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class GDTAdManagerHolder {
    public static String getBidSdkInfo(String str) {
        try {
            return GDTAdSdk.getGDTAdManger().getSDKInfo(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getBidToken() {
        try {
            return GDTAdSdk.getGDTAdManger().getBuyerId(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void sendLossNotification(IBidding iBidding, int i) {
        if (iBidding == null) {
            return;
        }
        AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK sendLossNotification reason:" + i);
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 10001;
            }
        }
        HashMap map = new HashMap();
        map.put("lossReason", Integer.valueOf(i2));
        map.put("adnId", 3);
        iBidding.sendLossNotification(map);
    }

    public static void sendWinNotification(IBidding iBidding, int i) {
        if (iBidding == null) {
            return;
        }
        AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK sendWinNotification ecpm:" + i);
        HashMap map = new HashMap();
        map.put(IBidding.EXPECT_COST_PRICE, Integer.valueOf(i));
        map.put("highestLossPrice", Integer.valueOf(i + (-1)));
        iBidding.sendWinNotification(map);
    }
}
