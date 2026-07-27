package defpackage;

import android.media.SoundPool;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import xyz.luan.audioplayers.player.WrappedPlayer;

/* JADX INFO: loaded from: classes6.dex */
public final class fn3 implements px2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WrappedPlayer f20861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final en3 f20862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f20863c;
    private Integer d;
    private eh e;
    private gn3 f;

    public fn3(WrappedPlayer wrappedPlayer, en3 en3Var) {
        pn1.f(wrappedPlayer, "wrappedPlayer");
        pn1.f(en3Var, "soundPoolManager");
        this.f20861a = wrappedPlayer;
        this.f20862b = en3Var;
        eh context = wrappedPlayer.getContext();
        this.e = context;
        en3Var.b(32, context);
        gn3 gn3VarE = en3Var.e(this.e);
        if (gn3VarE != null) {
            this.f = gn3VarE;
            return;
        }
        throw new IllegalStateException(("Could not create SoundPool " + this.e).toString());
    }

    private final SoundPool i() {
        return this.f.c();
    }

    private final int l(boolean z) {
        return z ? -1 : 0;
    }

    private final void m(eh ehVar) {
        if (!pn1.a(this.e.a(), ehVar.a())) {
            release();
            this.f20862b.b(32, ehVar);
            gn3 gn3VarE = this.f20862b.e(ehVar);
            if (gn3VarE == null) {
                throw new IllegalStateException(("Could not create SoundPool " + ehVar).toString());
            }
            this.f = gn3VarE;
        }
        this.e = ehVar;
    }

    private final Void o(String str) {
        throw new UnsupportedOperationException("LOW_LATENCY mode does not support: " + str);
    }

    @Override // defpackage.px2
    public void a(eh ehVar) {
        pn1.f(ehVar, f.X);
        m(ehVar);
    }

    @Override // defpackage.px2
    public void b(hn3 hn3Var) {
        pn1.f(hn3Var, "source");
        hn3Var.b(this);
    }

    @Override // defpackage.px2
    public boolean c() {
        return false;
    }

    @Override // defpackage.px2
    public boolean d() {
        return false;
    }

    @Override // defpackage.px2
    public void e(float f) {
        Integer num = this.d;
        if (num != null) {
            i().setRate(num.intValue(), f);
        }
    }

    public Void f() {
        return null;
    }

    public Void g() {
        return null;
    }

    @Override // defpackage.px2
    public /* bridge */ /* synthetic */ Integer getCurrentPosition() {
        return (Integer) f();
    }

    @Override // defpackage.px2
    public /* bridge */ /* synthetic */ Integer getDuration() {
        return (Integer) g();
    }

    public final Integer h() {
        return this.f20863c;
    }

    public final t44 j() {
        hn3 hn3VarO = this.f20861a.o();
        if (hn3VarO instanceof t44) {
            return (t44) hn3VarO;
        }
        return null;
    }

    public final WrappedPlayer k() {
        return this.f20861a;
    }

    public final void n(t44 t44Var) {
        pn1.f(t44Var, "urlSource");
        if (this.f20863c != null) {
            release();
        }
        synchronized (this.f.d()) {
            Map<t44, List<fn3>> mapD = this.f.d();
            List<fn3> arrayList = mapD.get(t44Var);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                mapD.put(t44Var, arrayList);
            }
            List<fn3> list = arrayList;
            fn3 fn3Var = (fn3) CollectionsKt___CollectionsKt.O(list);
            if (fn3Var != null) {
                boolean zM = fn3Var.f20861a.m();
                this.f20861a.H(zM);
                this.f20863c = fn3Var.f20863c;
                this.f20861a.r("Reusing soundId " + this.f20863c + " for " + t44Var + " is prepared=" + zM + ' ' + this);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f20861a.H(false);
                this.f20861a.r("Fetching actual URL for " + t44Var);
                String strD = t44Var.d();
                this.f20861a.r("Now loading " + strD);
                int iLoad = i().load(strD, 1);
                this.f.b().put(Integer.valueOf(iLoad), this);
                this.f20863c = Integer.valueOf(iLoad);
                this.f20861a.r("time to call load() for " + t44Var + ": " + (System.currentTimeMillis() - jCurrentTimeMillis) + " player=" + this);
            }
            list.add(this);
        }
    }

    @Override // defpackage.px2
    public void pause() {
        Integer num = this.d;
        if (num != null) {
            i().pause(num.intValue());
        }
    }

    @Override // defpackage.px2
    public void prepare() {
    }

    @Override // defpackage.px2
    public void release() {
        stop();
        Integer num = this.f20863c;
        if (num != null) {
            int iIntValue = num.intValue();
            t44 t44VarJ = j();
            if (t44VarJ == null) {
                return;
            }
            synchronized (this.f.d()) {
                List<fn3> list = this.f.d().get(t44VarJ);
                if (list == null) {
                    return;
                }
                if (CollectionsKt___CollectionsKt.e0(list) == this) {
                    this.f.d().remove(t44VarJ);
                    i().unload(iIntValue);
                    this.f.b().remove(Integer.valueOf(iIntValue));
                    this.f20861a.r("unloaded soundId " + iIntValue);
                } else {
                    list.remove(this);
                }
                this.f20863c = null;
                k34 k34Var = k34.f23233a;
            }
        }
    }

    @Override // defpackage.px2
    public void reset() {
    }

    @Override // defpackage.px2
    public void seekTo(int i) {
        if (i != 0) {
            o("seek");
            throw new KotlinNothingValueException();
        }
        Integer num = this.d;
        if (num != null) {
            int iIntValue = num.intValue();
            stop();
            if (this.f20861a.l()) {
                i().resume(iIntValue);
            }
        }
    }

    @Override // defpackage.px2
    public void setLooping(boolean z) {
        Integer num = this.d;
        if (num != null) {
            i().setLoop(num.intValue(), l(z));
        }
    }

    @Override // defpackage.px2
    public void setVolume(float f, float f2) {
        Integer num = this.d;
        if (num != null) {
            i().setVolume(num.intValue(), f, f2);
        }
    }

    @Override // defpackage.px2
    public void start() {
        Integer num = this.d;
        Integer num2 = this.f20863c;
        if (num != null) {
            i().resume(num.intValue());
        } else if (num2 != null) {
            this.d = Integer.valueOf(i().play(num2.intValue(), this.f20861a.p(), this.f20861a.p(), 0, l(this.f20861a.u()), this.f20861a.n()));
        }
    }

    @Override // defpackage.px2
    public void stop() {
        Integer num = this.d;
        if (num != null) {
            i().stop(num.intValue());
            this.d = null;
        }
    }
}
