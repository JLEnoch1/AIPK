package defpackage;

import android.media.SoundPool;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class gn3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SoundPool f21612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, fn3> f21613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<t44, List<fn3>> f21614c;

    public gn3(SoundPool soundPool) {
        pn1.f(soundPool, "soundPool");
        this.f21612a = soundPool;
        Map<Integer, fn3> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        pn1.e(mapSynchronizedMap, "synchronizedMap(mutableM…<Int, SoundPoolPlayer>())");
        this.f21613b = mapSynchronizedMap;
        Map<t44, List<fn3>> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap());
        pn1.e(mapSynchronizedMap2, "synchronizedMap(mutableM…List<SoundPoolPlayer>>())");
        this.f21614c = mapSynchronizedMap2;
    }

    public final void a() {
        this.f21612a.release();
        this.f21613b.clear();
        this.f21614c.clear();
    }

    public final Map<Integer, fn3> b() {
        return this.f21613b;
    }

    public final SoundPool c() {
        return this.f21612a;
    }

    public final Map<t44, List<fn3>> d() {
        return this.f21614c;
    }
}
