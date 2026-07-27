package defpackage;

import android.view.View;
import android.view.Window;
import io.sentry.android.replay.WindowSpy;

/* JADX INFO: loaded from: classes5.dex */
public final class kg4 {
    public static final Window a(View view) {
        pn1.f(view, "<this>");
        WindowSpy windowSpy = WindowSpy.f22556a;
        View rootView = view.getRootView();
        pn1.e(rootView, "rootView");
        return windowSpy.d(rootView);
    }
}
