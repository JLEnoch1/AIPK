package io.sentry;

import androidx.media2.session.SessionCommand;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import defpackage.ld3;
import defpackage.mb3;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class SentryReplayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f22354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f22355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f22356c = new CopyOnWriteArraySet();
    private Set<String> d = new CopyOnWriteArraySet();
    private String e = null;
    private String f = null;
    private SentryReplayQuality g = SentryReplayQuality.MEDIUM;
    private int h = 1;
    private long i = 30000;
    private long j = PushUIConfig.dismissTime;
    private long k = 3600000;
    private boolean l = true;
    private ld3 m;

    public enum SentryReplayQuality {
        LOW(0.8f, SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, 10),
        MEDIUM(1.0f, 75000, 30),
        HIGH(1.0f, ComplexPt.TEN_THOUSAND, 50);

        public final int bitRate;
        public final int screenshotQuality;
        public final float sizeScale;

        SentryReplayQuality(float f, int i, int i2) {
            this.sizeScale = f;
            this.bitRate = i;
            this.screenshotQuality = i2;
        }

        public String serializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public SentryReplayOptions(boolean z, ld3 ld3Var) {
        if (z) {
            return;
        }
        s(true);
        r(true);
        this.f22356c.add("android.webkit.WebView");
        this.f22356c.add("android.widget.VideoView");
        this.f22356c.add("androidx.media3.ui.PlayerView");
        this.f22356c.add("com.google.android.exoplayer2.ui.PlayerView");
        this.f22356c.add("com.google.android.exoplayer2.ui.StyledPlayerView");
        this.m = ld3Var;
    }

    public void a(String str) {
        this.f22356c.add(str);
    }

    public void b(String str) {
        this.d.add(str);
    }

    @ApiStatus.Internal
    public long c() {
        return this.i;
    }

    @ApiStatus.Internal
    public int d() {
        return this.h;
    }

    public Set<String> e() {
        return this.f22356c;
    }

    @ApiStatus.Internal
    public String f() {
        return this.e;
    }

    public Double g() {
        return this.f22355b;
    }

    @ApiStatus.Internal
    public SentryReplayQuality h() {
        return this.g;
    }

    @ApiStatus.Internal
    public ld3 i() {
        return this.m;
    }

    @ApiStatus.Internal
    public long j() {
        return this.k;
    }

    public Double k() {
        return this.f22354a;
    }

    @ApiStatus.Internal
    public long l() {
        return this.j;
    }

    public Set<String> m() {
        return this.d;
    }

    @ApiStatus.Internal
    public String n() {
        return this.f;
    }

    public boolean o() {
        return k() != null && k().doubleValue() > 0.0d;
    }

    public boolean p() {
        return g() != null && g().doubleValue() > 0.0d;
    }

    @ApiStatus.Internal
    public boolean q() {
        return this.l;
    }

    public void r(boolean z) {
        if (z) {
            a("android.widget.ImageView");
            this.d.remove("android.widget.ImageView");
        } else {
            b("android.widget.ImageView");
            this.f22356c.remove("android.widget.ImageView");
        }
    }

    public void s(boolean z) {
        if (z) {
            a("android.widget.TextView");
            this.d.remove("android.widget.TextView");
        } else {
            b("android.widget.TextView");
            this.f22356c.remove("android.widget.TextView");
        }
    }

    public void t(Double d) {
        if (mb3.c(d)) {
            this.f22355b = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void u(SentryReplayQuality sentryReplayQuality) {
        this.g = sentryReplayQuality;
    }

    @ApiStatus.Internal
    public void v(ld3 ld3Var) {
        this.m = ld3Var;
    }

    public void w(Double d) {
        if (mb3.c(d)) {
            this.f22354a = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    @ApiStatus.Internal
    public void x(boolean z) {
        this.l = z;
    }
}
