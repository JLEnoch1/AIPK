package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class u25 {
    public static void a(Context context, boolean z) {
        context.getSharedPreferences("shared_msg_sdk", 0).edit().putBoolean("hasDefaultChannelCreated", z).commit();
    }

    public static boolean b(Context context) {
        return context.getSharedPreferences("shared_msg_sdk", 0).getBoolean("hasDefaultChannelCreated", false);
    }
}
