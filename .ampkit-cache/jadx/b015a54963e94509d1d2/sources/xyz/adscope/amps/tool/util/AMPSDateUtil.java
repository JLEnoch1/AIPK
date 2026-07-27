package xyz.adscope.amps.tool.util;

import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSDateUtil {
    public static long getTimeMillisBeforeDay(int i) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, -i);
            return calendar.getTimeInMillis();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
}
