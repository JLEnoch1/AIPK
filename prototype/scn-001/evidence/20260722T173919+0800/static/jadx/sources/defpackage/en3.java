package defpackage;

import android.media.AudioAttributes;
import android.media.SoundPool;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.o;
import xyz.luan.audioplayers.AudioplayersPlugin;

/* JADX INFO: loaded from: classes6.dex */
public final class en3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioplayersPlugin f20524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<AudioAttributes, gn3> f20525b;

    public en3(AudioplayersPlugin audioplayersPlugin) {
        pn1.f(audioplayersPlugin, "ref");
        this.f20524a = audioplayersPlugin;
        this.f20525b = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(en3 en3Var, gn3 gn3Var, SoundPool soundPool, int i, int i2) {
        pn1.f(en3Var, "this$0");
        pn1.f(gn3Var, "$soundPoolWrapper");
        en3Var.f20524a.A("Loaded " + i);
        fn3 fn3Var = gn3Var.b().get(Integer.valueOf(i));
        t44 t44VarJ = fn3Var != null ? fn3Var.j() : null;
        if (t44VarJ != null) {
            s14.c(gn3Var.b()).remove(fn3Var.h());
            synchronized (gn3Var.d()) {
                List<fn3> listJ = gn3Var.d().get(t44VarJ);
                if (listJ == null) {
                    listJ = o.j();
                }
                for (fn3 fn3Var2 : listJ) {
                    fn3Var2.k().r("Marking " + fn3Var2 + " as loaded");
                    fn3Var2.k().H(true);
                    if (fn3Var2.k().l()) {
                        fn3Var2.k().r("Delayed start of " + fn3Var2);
                        fn3Var2.start();
                    }
                }
                k34 k34Var = k34.f23233a;
            }
        }
    }

    public final void b(int i, eh ehVar) {
        pn1.f(ehVar, "audioContext");
        AudioAttributes audioAttributesA = ehVar.a();
        if (this.f20525b.containsKey(audioAttributesA)) {
            return;
        }
        SoundPool soundPoolBuild = new SoundPool.Builder().setAudioAttributes(audioAttributesA).setMaxStreams(i).build();
        this.f20524a.A("Create SoundPool with " + audioAttributesA);
        pn1.e(soundPoolBuild, "soundPool");
        final gn3 gn3Var = new gn3(soundPoolBuild);
        gn3Var.c().setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: dn3
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public final void onLoadComplete(SoundPool soundPool, int i2, int i3) {
                en3.c(this.f20216a, gn3Var, soundPool, i2, i3);
            }
        });
        this.f20525b.put(audioAttributesA, gn3Var);
    }

    public final void d() {
        Iterator<Map.Entry<AudioAttributes, gn3>> it = this.f20525b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
        this.f20525b.clear();
    }

    public final gn3 e(eh ehVar) {
        pn1.f(ehVar, "audioContext");
        return this.f20525b.get(ehVar.a());
    }
}
