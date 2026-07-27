package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.ScrollingView;
import io.sentry.android.core.internal.gestures.c;
import io.sentry.internal.gestures.UiElement;
import io.sentry.internal.gestures.a;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class o8 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24760a;

    public o8(boolean z) {
        this.f24760a = z;
    }

    private UiElement b(View view) {
        try {
            return new UiElement(view, fx.a(view), c.b(view), null, "old_view_system");
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    private static boolean c(View view, boolean z) {
        if (z) {
            return ScrollingView.class.isAssignableFrom(view.getClass());
        }
        return false;
    }

    private static boolean d(View view, boolean z) {
        return (c(view, z) || AbsListView.class.isAssignableFrom(view.getClass()) || ScrollView.class.isAssignableFrom(view.getClass())) && view.getVisibility() == 0;
    }

    private static boolean e(View view) {
        return view.isClickable() && view.getVisibility() == 0;
    }

    @Override // io.sentry.internal.gestures.a
    public UiElement a(Object obj, float f, float f2, UiElement.Type type) {
        if (!(obj instanceof View)) {
            return null;
        }
        View view = (View) obj;
        if (type == UiElement.Type.CLICKABLE && e(view)) {
            return b(view);
        }
        if (type == UiElement.Type.SCROLLABLE && d(view, this.f24760a)) {
            return b(view);
        }
        return null;
    }
}
