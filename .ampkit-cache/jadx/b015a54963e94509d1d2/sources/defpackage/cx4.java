package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.Semaphore;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public class cx4 implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19966b;
    public Semaphore h;
    public a i;
    public Thread j;
    public Context l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19965a = cx4.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaPlayer f19967c = null;
    public HashMap<Integer, Integer> d = new HashMap<>();
    public int[] e = {0, 2, 3, 1};
    public int[] f = {-1, 0, 1, 3, 2, 6};
    public int[] g = {1, 2, 3, 4, 5, 8, 9, 10, 11, 12, 13};
    public int k = -1;
    public float m = 1.0f;

    public class a extends l55<cx4> {
        public a(Looper looper, cx4 cx4Var) {
            super(looper, cx4Var);
        }
    }

    public cx4() {
    }

    public static void d(cx4 cx4Var, int i) {
        synchronized (cx4Var) {
            cx4Var.k = i;
            MediaPlayer mediaPlayer = cx4Var.f19967c;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.reset();
                    cx4Var.f19967c.release();
                    cx4Var.f19967c = null;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    MediaPlayer mediaPlayerCreate = MediaPlayer.create(cx4Var.l, cx4Var.d.get(Integer.valueOf(i)).intValue());
                    cx4Var.f19967c = mediaPlayerCreate;
                    float f = cx4Var.m;
                    mediaPlayerCreate.setVolume(f, f);
                    cx4Var.f19967c.setOnPreparedListener(cx4Var);
                    cx4Var.f19967c.setOnErrorListener(cx4Var);
                    cx4Var.f19967c.setOnCompletionListener(cx4Var);
                    cx4Var.f19966b = -1;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Log.e(cx4Var.f19965a, "start:" + e2.toString());
                }
            } else {
                MediaPlayer mediaPlayerCreate2 = MediaPlayer.create(cx4Var.l, cx4Var.d.get(Integer.valueOf(i)).intValue());
                cx4Var.f19967c = mediaPlayerCreate2;
                float f2 = cx4Var.m;
                mediaPlayerCreate2.setVolume(f2, f2);
                cx4Var.f19967c.setOnPreparedListener(cx4Var);
                cx4Var.f19967c.setOnErrorListener(cx4Var);
                cx4Var.f19967c.setOnCompletionListener(cx4Var);
                cx4Var.f19966b = -1;
            }
        }
    }

    public final void a() {
        if (this.f19967c != null && x25.b(this.f, this.f19966b)) {
            try {
                this.f19967c.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                this.f19967c.reset();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                this.f19967c.release();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            this.f19967c = null;
        }
        this.f19966b = 5;
    }

    public synchronized void b(int i) {
        try {
            this.h.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
            String str = this.f19965a;
            StringBuilder sbA = ko4.a("acquire:");
            sbA.append(e.toString());
            Log.e(str, sbA.toString());
        }
        this.i.obtainMessage(100, Integer.valueOf(i)).sendToTarget();
        this.k = i;
        long j = i == 12 ? 1000L : 2000L;
        if (i == 13) {
            j = 1500;
        }
        this.i.postDelayed(new nt4(this), j);
    }

    public final void c(Context context) {
        this.d.put(1, Integer.valueOf(context.getResources().getIdentifier("audio_keepstill", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(2, Integer.valueOf(context.getResources().getIdentifier("audio_nodhead", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(3, Integer.valueOf(context.getResources().getIdentifier("audio_shakehead", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(4, Integer.valueOf(context.getResources().getIdentifier("audio_blinkeye", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(5, Integer.valueOf(context.getResources().getIdentifier("audio_openmouth", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(6, Integer.valueOf(context.getResources().getIdentifier("audio_lookup", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(7, Integer.valueOf(context.getResources().getIdentifier("audio_lookdown", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(8, Integer.valueOf(context.getResources().getIdentifier("audio_lookleft", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(9, Integer.valueOf(context.getResources().getIdentifier("audio_lookright", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(10, Integer.valueOf(context.getResources().getIdentifier("audio_movenear", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(11, Integer.valueOf(context.getResources().getIdentifier("audio_movefar", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(12, Integer.valueOf(context.getResources().getIdentifier("audio_good", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(13, Integer.valueOf(context.getResources().getIdentifier("audio_verygood", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(21, Integer.valueOf(context.getResources().getIdentifier("audio_keepstill_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(22, Integer.valueOf(context.getResources().getIdentifier("audio_nodhead_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(23, Integer.valueOf(context.getResources().getIdentifier("audio_shakehead_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(24, Integer.valueOf(context.getResources().getIdentifier("audio_blinkeye_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(25, Integer.valueOf(context.getResources().getIdentifier("audio_openmouth_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(26, Integer.valueOf(context.getResources().getIdentifier("audio_lookup_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(27, Integer.valueOf(context.getResources().getIdentifier("audio_lookdown_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(28, Integer.valueOf(context.getResources().getIdentifier("audio_lookleft_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(29, Integer.valueOf(context.getResources().getIdentifier("audio_lookright_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(30, Integer.valueOf(context.getResources().getIdentifier("audio_movenear_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(31, Integer.valueOf(context.getResources().getIdentifier("audio_movefar_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(32, Integer.valueOf(context.getResources().getIdentifier("audio_good_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
        this.d.put(33, Integer.valueOf(context.getResources().getIdentifier("audio_verygood_en", ResIdentify.RES_TYPE_RAW, context.getPackageName())));
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.f19966b = 4;
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.f19966b = 0;
        if (x25.b(this.e, 0)) {
            try {
                this.f19967c.start();
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            this.f19966b = 1;
        }
    }

    public cx4(Context context) {
        this.l = context;
        c(context);
        HandlerThread handlerThread = new HandlerThread("hisign-mediaplayer");
        this.j = handlerThread;
        handlerThread.start();
        a aVar = this.i;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(this);
            this.i = null;
        }
        this.i = new a(((HandlerThread) this.j).getLooper(), this);
        this.h = new Semaphore(1);
    }
}
