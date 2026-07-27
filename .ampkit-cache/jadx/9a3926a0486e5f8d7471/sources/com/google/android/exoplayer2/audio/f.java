package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f3489c = new f(new int[]{2}, 8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f f3490d = new f(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f3491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3492b;

    public f(int[] iArr, int i6) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f3491a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f3491a = new int[0];
        }
        this.f3492b = i6;
    }

    private static boolean a() {
        return com.google.android.exoplayer2.util.s0.f4801a >= 17 && "Amazon".equals(com.google.android.exoplayer2.util.s0.f4803c);
    }

    public static f b(Context context) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    static f c(Context context, Intent intent) {
        return (a() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? f3490d : (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f3489c : new f(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    }

    public int d() {
        return this.f3492b;
    }

    public boolean e(int i6) {
        return Arrays.binarySearch(this.f3491a, i6) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Arrays.equals(this.f3491a, fVar.f3491a) && this.f3492b == fVar.f3492b;
    }

    public int hashCode() {
        return this.f3492b + (Arrays.hashCode(this.f3491a) * 31);
    }

    public String toString() {
        int i6 = this.f3492b;
        String string = Arrays.toString(this.f3491a);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 67);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i6);
        sb.append(", supportedEncodings=");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }
}
