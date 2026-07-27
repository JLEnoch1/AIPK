package defpackage;

import android.os.Handler;
import android.view.Window;
import androidx.annotation.RequiresApi;
import defpackage.gg3;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hg3 {
    @RequiresApi(api = 24)
    public static void a(gg3.c cVar, Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, Handler handler) {
        window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
    }

    @RequiresApi(api = 24)
    public static void b(gg3.c cVar, Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
        window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
    }
}
