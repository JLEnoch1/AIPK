package com.bytedance.msdk.core.xt;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.Period;
import java.time.ZoneOffset;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final l j = l.j("tt_user_live_day_time", com.bytedance.msdk.core.xt.getContext());
    private static final SimpleDateFormat xt = new SimpleDateFormat("yyyy-MM-dd");
    private static final Calendar cw = Calendar.getInstance();

    public static void ae(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return;
        }
        String strXt = xt(str, "_show_current_time_");
        String strXt2 = xt(str, "_show_last_time_");
        l lVar = j;
        String strXt3 = lVar.xt("_show_gap_time_day");
        String strAe = ae();
        com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "recordSameDayTwoAdIntervalTime curKey:" + strXt + ",lastKey :" + strXt2 + ",today:" + strAe + ",recordDate:" + strXt3);
        if (TextUtils.equals(strXt3, strAe)) {
            lVar.j(strXt2, lVar.r(strXt));
            lVar.j(strXt, System.currentTimeMillis());
        } else {
            lVar.j(strXt2, 0L);
            lVar.j(strXt, System.currentTimeMillis());
            lVar.j("_show_gap_time_day", strAe);
        }
    }

    public static void cw(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return;
        }
        j(str, "_show_count_");
    }

    private static int g(String str) {
        String str2;
        if (str == null) {
            return 0;
        }
        String[] strArrSplit = str.split(HXBridgeUtil.UNDERLINE_STR);
        if (strArrSplit.length != 2 || (str2 = strArrSplit[1]) == null) {
            return 0;
        }
        return Integer.parseInt(str2);
    }

    public static void j() {
        com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "recordUserLiveDay start => enableDynamicPolicy:" + com.bytedance.msdk.core.xt.xt().ed());
        if (com.bytedance.msdk.core.xt.xt().ed()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strAe = ae();
            com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "当前日期(key)：".concat(String.valueOf(strAe)));
            l lVar = j;
            if (lVar.up(strAe)) {
                com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "key=" + strAe + "，同一天，不再重新记录");
                return;
            }
            if (TextUtils.isEmpty(lVar.xt("start_index"))) {
                lVar.j("start_index", strAe);
                com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "START_INDEX=".concat(String.valueOf(strAe)));
            }
            lVar.j(strAe, true);
            lVar.j("user_live_times", lVar.xt("user_live_times", 0) + 1);
            String strXt = lVar.xt("start_index");
            if (TextUtils.equals(strXt, strAe)) {
                com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "startDay:" + strXt + ",key=" + strAe + "，同一天，不处理");
            } else {
                try {
                    SimpleDateFormat simpleDateFormat = xt;
                    Date date = simpleDateFormat.parse(strXt);
                    Date date2 = simpleDateFormat.parse(strAe);
                    if (date2 == null) {
                        date2 = new Date();
                    }
                    if (date != null) {
                        int iJ = j(date.getTime(), date2.getTime());
                        int iE = com.bytedance.msdk.core.xt.xt().e();
                        if (iE - iJ < 0) {
                            int i = iJ - iE;
                            String strJ = j(date, i);
                            if (!TextUtils.isEmpty(strJ)) {
                                lVar.j("start_index", strJ);
                                j(strXt, date, i);
                            }
                            com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "old-startIndex:" + strXt + ",diff=" + i + ",new-startIndex:" + strJ);
                        }
                    }
                } catch (ParseException e) {
                    com.bytedance.msdk.j.up.cw.r("AdLoadDynamicParamHandler", "计算生成日期出错：" + e.getMessage());
                }
            }
            com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "recordUserLiveDay方法，执行耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
    }

    public static int m(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return -1;
        }
        return g(j.xt(xt(str, "_click_count_")));
    }

    public static int r(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return -1;
        }
        return g(j.xt(xt(str, "_show_count_")));
    }

    public static long tl(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return -1L;
        }
        String strXt = xt(str, "_show_current_time_");
        String strXt2 = xt(str, "_show_last_time_");
        l lVar = j;
        if (!TextUtils.equals(lVar.xt("_show_gap_time_day"), ae())) {
            return 0L;
        }
        if (lVar.r(strXt2) == 0) {
            return 0L;
        }
        return Math.round((lVar.r(strXt) - r5) / 1000);
    }

    public static void up(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return;
        }
        j(str, "_click_count_");
    }

    public static int xt() {
        if (com.bytedance.msdk.core.xt.xt().ed()) {
            return j.xt("user_live_times", 0);
        }
        return -1;
    }

    public static void cw() {
        com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "recordSameDaySdkStartTimes start => enableDynamicPolicy:" + com.bytedance.msdk.core.xt.xt().ed());
        if (com.bytedance.msdk.core.xt.xt().ed()) {
            j((String) null, "tt_sdk_start_count_");
        }
    }

    public static int up() {
        if (com.bytedance.msdk.core.xt.xt().ed()) {
            return j(com.bytedance.msdk.core.j.qv().cw(), System.currentTimeMillis());
        }
        return -1;
    }

    public static int xt(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return -1;
        }
        return g(j.xt(xt(str, "_dislike_count_")));
    }

    public static long m() {
        if (!com.bytedance.msdk.core.xt.xt().ed()) {
            return -1L;
        }
        float fUp = com.bytedance.msdk.core.j.qv().up() / 60000.0f;
        if (fUp <= 0.0f || fUp >= 1.0f) {
            return Math.round(fUp);
        }
        return 1L;
    }

    public static int r() {
        if (com.bytedance.msdk.core.xt.xt().ed()) {
            return g(j.xt("tt_sdk_start_count_"));
        }
        return -1;
    }

    private static String xt(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str + str2;
    }

    private static String ae() {
        return xt.format(new Date());
    }

    private static void j(String str, Date date, int i) {
        if (i == 1) {
            l lVar = j;
            if (lVar.up(str)) {
                lVar.j("user_live_times", Math.max(lVar.cw("user_live_times") - 1, 0));
            }
            lVar.m(str);
            return;
        }
        int i2 = 0;
        while (i2 < i) {
            i2++;
            String strJ = j(date, i2);
            l lVar2 = j;
            if (lVar2.up(strJ)) {
                lVar2.j("user_live_times", Math.max(lVar2.cw("user_live_times") - 1, 0));
            }
            lVar2.m(strJ);
        }
    }

    public static void j(String str) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return;
        }
        j(str, "_dislike_count_");
    }

    private static void j(String str, String str2) {
        String strXt = xt(str, str2);
        String strAe = ae();
        l lVar = j;
        String strXt2 = lVar.xt(strXt);
        com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "saveToSpByAction key:" + strXt + ",old value:" + strXt2);
        int i = 1;
        if (!TextUtils.isEmpty(strXt2)) {
            String[] strArrSplit = strXt2.split(HXBridgeUtil.UNDERLINE_STR);
            if (strArrSplit.length == 2) {
                String str3 = strArrSplit[0];
                if (!TextUtils.isEmpty(str3) && TextUtils.equals(strAe, str3)) {
                    i = 1 + Integer.parseInt(strArrSplit[1]);
                    strAe = str3;
                }
                strXt2 = j(strAe, i);
            }
            com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "saveToSpByAction key:" + strXt + "，new value：" + strXt2);
            lVar.j(strXt, strXt2);
            return;
        }
        lVar.j(strXt, j(strAe, 1));
        com.bytedance.msdk.j.up.cw.xt("AdLoadDynamicParamHandler", "saveToSpByAction 首次记录 key:" + strXt + "，new value：" + j(strAe, 1));
    }

    private static String j(String str, int i) {
        return str + HXBridgeUtil.UNDERLINE_STR + i;
    }

    private static int j(long j2, long j3) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Period.between(Instant.ofEpochMilli(j2).atZone(ZoneOffset.systemDefault()).toLocalDate(), Instant.ofEpochMilli(j3).atZone(ZoneOffset.systemDefault()).toLocalDate()).getDays();
        }
        return (int) ((j3 - j2) / 86400000);
    }

    private static String j(Date date, int i) {
        if (date == null) {
            return null;
        }
        Calendar calendar = cw;
        calendar.setTime(date);
        calendar.add(5, i);
        return xt.format(calendar.getTime());
    }

    public static void j(List<com.bytedance.msdk.xt.cw> list, com.bytedance.msdk.core.oq.xt xtVar) {
        if (!com.bytedance.msdk.core.xt.xt().ed() || list == null || xtVar == null) {
            return;
        }
        for (com.bytedance.msdk.xt.cw cwVar : list) {
            if (cwVar != null) {
                cwVar.p().put(MediationConstant.KEY_GM_PRIME_RIT, xtVar.rn());
            }
        }
    }
}
