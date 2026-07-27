package defpackage;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class wu {
    public static final wu g = new wu(-1, ViewCompat.MEASURED_STATE_MASK, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27555c;
    public final int d;
    public final int e;

    @Nullable
    public final Typeface f;

    public wu(int i, int i2, int i3, int i4, int i5, @Nullable Typeface typeface) {
        this.f27553a = i;
        this.f27554b = i2;
        this.f27555c = i3;
        this.d = i4;
        this.e = i5;
        this.f = typeface;
    }

    @RequiresApi(19)
    public static wu a(CaptioningManager.CaptionStyle captionStyle) {
        return p54.f25124a >= 21 ? c(captionStyle) : b(captionStyle);
    }

    @RequiresApi(19)
    private static wu b(CaptioningManager.CaptionStyle captionStyle) {
        return new wu(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @RequiresApi(21)
    private static wu c(CaptioningManager.CaptionStyle captionStyle) {
        return new wu(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : g.f27553a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : g.f27554b, captionStyle.hasWindowColor() ? captionStyle.windowColor : g.f27555c, captionStyle.hasEdgeType() ? captionStyle.edgeType : g.d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : g.e, captionStyle.getTypeface());
    }
}
