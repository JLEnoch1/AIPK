package xyz.adscope.common.v2.tool.date;

import java.util.Calendar;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class DateUtil {
    private static final long DAY_1_MILLISECOND = 86400000;

    public static long getTimeMillisBeforeDay(int i) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, -i);
            return calendar.getTimeInMillis();
        } catch (Exception e) {
            SDKLog.stack(e);
            return 0L;
        }
    }

    public static boolean timestampIsInDay(long j, int i) {
        return System.currentTimeMillis() - j < ((long) i) * 86400000;
    }
}
