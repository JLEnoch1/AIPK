package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.webkit.ProxyConfig;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f24327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f24328b;

    public static String a(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f24327a = point.x;
            f24328b = point.y;
        } catch (Throwable unused) {
        }
        return f24327a + ProxyConfig.MATCH_ALL_SCHEMES + f24328b;
    }
}
