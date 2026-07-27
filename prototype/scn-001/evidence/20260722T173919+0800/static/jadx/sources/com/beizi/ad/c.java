package com.beizi.ad;

import android.content.Context;
import android.util.TypedValue;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6302a = new c(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME, 50, "320x50_mb");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6303b = new c(468, 60, "468x60_as");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f6304c = new c(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME, 100, "320x100_as");
    public static final c d = new c(728, 90, "728x90_as");
    public static final c e = new c(300, 250, "300x250_as");
    public static final c f = new c(160, 600, "160x600_as");
    public static final c g = new c(-1, -2, "smart_banner");
    public static final c h = new c(-3, -4, "fluid");
    public static final c i = new c(-3, 0, "search_v2");
    private final int j;
    private final int k;
    private final String l;

    public c(int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2 == -1 ? "FULL" : String.valueOf(i2));
        sb.append("x");
        sb.append(i3 == -2 ? "AUTO" : String.valueOf(i3));
        sb.append("_as");
        this(i2, i3, sb.toString());
    }

    public int a() {
        return this.k;
    }

    public int b() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.j == cVar.j && this.k == cVar.k && this.l.equals(cVar.l);
    }

    public int hashCode() {
        return this.l.hashCode();
    }

    public String toString() {
        return this.l;
    }

    private c(int i2, int i3, String str) {
        if (i2 < 0 && i2 != -1 && i2 != -3) {
            throw new IllegalArgumentException("Invalid width for AdSize: " + i2);
        }
        if (i3 >= 0 || i3 == -2 || i3 == -4) {
            this.j = i2;
            this.k = i3;
            this.l = str;
        } else {
            throw new IllegalArgumentException("Invalid height for AdSize: " + i3);
        }
    }

    public int a(Context context) {
        int i2 = this.k;
        if (i2 == -4 || i2 == -3) {
            return -1;
        }
        return i2 != -2 ? (int) TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics()) : context.getResources().getDisplayMetrics().heightPixels;
    }

    public int b(Context context) {
        int i2 = this.j;
        if (i2 == -4 || i2 == -3) {
            return -1;
        }
        return i2 != -1 ? (int) TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics()) : context.getResources().getDisplayMetrics().widthPixels;
    }
}
