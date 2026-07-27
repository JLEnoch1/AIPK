package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.audio.b;
import com.google.android.exoplayer2.audio.i;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.mediacodec.h;
import com.google.android.exoplayer2.mediacodec.j;
import com.google.android.exoplayer2.mediacodec.l;
import com.google.android.exoplayer2.metadata.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class dg0 implements z53 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20162a;
    private boolean e;
    private boolean g;
    private boolean h;
    private boolean i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f20163b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20164c = 0;
    private long d = PushUIConfig.dismissTime;
    private l f = l.f9557a;

    public dg0(Context context) {
        this.f20162a = context;
    }

    @Override // defpackage.z53
    public c2[] a(Handler handler, u74 u74Var, b bVar, pv3 pv3Var, ga2 ga2Var) {
        ArrayList<c2> arrayList = new ArrayList<>();
        h(this.f20162a, this.f20164c, this.f, this.e, handler, u74Var, this.d, arrayList);
        AudioSink audioSinkC = c(this.f20162a, this.g, this.h, this.i);
        if (audioSinkC != null) {
            b(this.f20162a, this.f20164c, this.f, this.e, audioSinkC, handler, bVar, arrayList);
        }
        g(this.f20162a, pv3Var, handler.getLooper(), this.f20164c, arrayList);
        e(this.f20162a, ga2Var, handler.getLooper(), this.f20164c, arrayList);
        d(this.f20162a, this.f20164c, arrayList);
        f(this.f20162a, handler, this.f20164c, arrayList);
        return (c2[]) arrayList.toArray(new c2[0]);
    }

    protected void b(Context context, int i, l lVar, boolean z, AudioSink audioSink, Handler handler, b bVar, ArrayList<c2> arrayList) {
        int i2;
        int i3;
        int i4;
        arrayList.add(new i(context, i(), lVar, z, handler, bVar, audioSink));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (c2) Class.forName("com.google.android.exoplayer2.decoder.midi.MidiRenderer").getConstructor(new Class[0]).newInstance(new Object[0]));
                    yy1.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating MIDI extension", e);
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            try {
                i3 = i2 + 1;
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating Opus extension", e2);
            }
        } catch (ClassNotFoundException unused3) {
        }
        try {
            arrayList.add(i2, (c2) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, b.class, AudioSink.class).newInstance(handler, bVar, audioSink));
            yy1.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
        } catch (ClassNotFoundException unused4) {
            i2 = i3;
            i3 = i2;
        }
        try {
            try {
                i4 = i3 + 1;
                try {
                    arrayList.add(i3, (c2) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, b.class, AudioSink.class).newInstance(handler, bVar, audioSink));
                    yy1.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (ClassNotFoundException unused5) {
                    i3 = i4;
                    i4 = i3;
                }
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating FLAC extension", e3);
            }
        } catch (ClassNotFoundException unused6) {
        }
        try {
            arrayList.add(i4, (c2) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, b.class, AudioSink.class).newInstance(handler, bVar, audioSink));
            yy1.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
        } catch (ClassNotFoundException unused7) {
        } catch (Exception e4) {
            throw new RuntimeException("Error instantiating FFmpeg extension", e4);
        }
    }

    @Nullable
    protected AudioSink c(Context context, boolean z, boolean z2, boolean z3) {
        return new DefaultAudioSink.f().g(dh.c(context)).i(z).h(z2).j(z3 ? 1 : 0).f();
    }

    protected void d(Context context, int i, ArrayList<c2> arrayList) {
        arrayList.add(new ft());
    }

    protected void e(Context context, ga2 ga2Var, Looper looper, int i, ArrayList<c2> arrayList) {
        arrayList.add(new a(ga2Var, looper));
    }

    protected void f(Context context, Handler handler, int i, ArrayList<c2> arrayList) {
    }

    protected void g(Context context, pv3 pv3Var, Looper looper, int i, ArrayList<c2> arrayList) {
        arrayList.add(new qv3(pv3Var, looper));
    }

    protected void h(Context context, int i, l lVar, boolean z, Handler handler, u74 u74Var, long j, ArrayList<c2> arrayList) {
        int i2;
        arrayList.add(new v22(context, i(), lVar, j, z, handler, u74Var, 50));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (c2) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, u74.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, u74Var, 50));
                    yy1.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            arrayList.add(i2, (c2) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, u74.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, u74Var, 50));
            yy1.f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused3) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating AV1 extension", e2);
        }
    }

    protected j.b i() {
        return this.f20163b;
    }
}
