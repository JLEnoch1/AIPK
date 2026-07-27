package e2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f9633g = new a(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f9639f;

    public a(int i6, int i7, int i8, int i9, int i10, Typeface typeface) {
        this.f9634a = i6;
        this.f9635b = i7;
        this.f9636c = i8;
        this.f9637d = i9;
        this.f9638e = i10;
        this.f9639f = typeface;
    }

    public static a a(CaptioningManager.CaptionStyle captionStyle) {
        return s0.f4801a >= 21 ? c(captionStyle) : b(captionStyle);
    }

    private static a b(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    private static a c(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f9633g.f9634a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f9633g.f9635b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f9633g.f9636c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f9633g.f9637d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f9633g.f9638e, captionStyle.getTypeface());
    }
}
