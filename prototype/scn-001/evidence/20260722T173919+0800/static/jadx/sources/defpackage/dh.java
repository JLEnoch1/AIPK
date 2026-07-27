package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.primitives.Ints;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class dh {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final dh f20166c = new dh(new int[]{2}, 8);
    private static final dh d = new dh(new int[]{2, 5, 6}, 8);
    private static final ImmutableMap<Integer, Integer> e = new ImmutableMap.b().d(5, 6).d(17, 6).d(7, 6).d(18, 6).d(6, 8).d(8, 8).d(14, 8).b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f20167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20168b;

    @RequiresApi(29)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AudioAttributes f20169a = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        /* JADX WARN: Multi-variable type inference failed */
        @DoNotInline
        public static int[] a() {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            r34 it = dh.e.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), f20169a)) {
                    aVarBuilder.a(Integer.valueOf(iIntValue));
                }
            }
            aVarBuilder.a(2);
            return Ints.n(aVarBuilder.l());
        }

        @DoNotInline
        public static int b(int i, int i2) {
            for (int i3 = 8; i3 > 0; i3--) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(p54.G(i3)).build(), f20169a)) {
                    return i3;
                }
            }
            return 0;
        }
    }

    public dh(@Nullable int[] iArr, int i) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f20167a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f20167a = new int[0];
        }
        this.f20168b = i;
    }

    private static boolean b() {
        if (p54.f25124a >= 17) {
            String str = p54.f25126c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static dh c(Context context) {
        return d(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    static dh d(Context context, @Nullable Intent intent) {
        return (b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? d : (p54.f25124a < 29 || !(p54.z0(context) || p54.u0(context))) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f20166c : new dh(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new dh(a.a(), 8);
    }

    private static int e(int i) {
        int i2 = p54.f25124a;
        if (i2 <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(p54.f25125b) && i == 1) {
            i = 2;
        }
        return p54.G(i);
    }

    private static int g(int i, int i2) {
        return p54.f25124a >= 29 ? a.b(i, i2) : ((Integer) mf.e(e.getOrDefault(Integer.valueOf(i), 0))).intValue();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh)) {
            return false;
        }
        dh dhVar = (dh) obj;
        return Arrays.equals(this.f20167a, dhVar.f20167a) && this.f20168b == dhVar.f20168b;
    }

    @Nullable
    public Pair<Integer, Integer> f(v0 v0Var) {
        int iF = eb2.f((String) mf.e(v0Var.l), v0Var.i);
        if (!e.containsKey(Integer.valueOf(iF))) {
            return null;
        }
        if (iF == 18 && !i(18)) {
            iF = 6;
        } else if (iF == 8 && !i(8)) {
            iF = 7;
        }
        if (!i(iF)) {
            return null;
        }
        int iG = v0Var.y;
        if (iG == -1 || iF == 18) {
            int i = v0Var.z;
            if (i == -1) {
                i = 48000;
            }
            iG = g(iF, i);
        } else if (iG > this.f20168b) {
            return null;
        }
        int iE = e(iG);
        if (iE == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iE));
    }

    public boolean h(v0 v0Var) {
        return f(v0Var) != null;
    }

    public int hashCode() {
        return this.f20168b + (Arrays.hashCode(this.f20167a) * 31);
    }

    public boolean i(int i) {
        return Arrays.binarySearch(this.f20167a, i) >= 0;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f20168b + ", supportedEncodings=" + Arrays.toString(this.f20167a) + "]";
    }
}
