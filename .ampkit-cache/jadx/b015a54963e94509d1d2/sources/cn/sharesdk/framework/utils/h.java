package cn.sharesdk.framework.utils;

import android.content.Context;
import com.mob.tools.utils.ResHelper;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f2892a = 1.5f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f2893b = 540;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f2894c;

    public static void a(Context context) {
        Context context2 = f2894c;
        if (context2 == null || context2 != context.getApplicationContext()) {
            f2894c = context;
        }
    }

    public static int b(int i) {
        return ResHelper.designToDevice(f2894c, f2893b, i);
    }

    public static int a(int i) {
        return ResHelper.designToDevice(f2894c, f2892a, i);
    }
}
