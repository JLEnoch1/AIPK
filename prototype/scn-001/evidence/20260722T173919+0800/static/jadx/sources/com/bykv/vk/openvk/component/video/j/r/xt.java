package com.bykv.vk.openvk.component.video.j.r;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.component.sdk.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.vl;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends com.bykv.vk.openvk.component.video.j.r.j {
    private volatile boolean ae;
    private final j cw;
    private final Object m;
    private com.bykv.vk.openvk.component.video.j.j.j r;
    private Surface up;
    private final MediaPlayer xt;

    private static class j implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<xt> j;

        public j(xt xtVar) {
            this.j = new WeakReference<>(xtVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            try {
                xt xtVar = this.j.get();
                if (xtVar != null) {
                    xtVar.j(i);
                }
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onBufferingUpdate error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                xt xtVar = this.j.get();
                if (xtVar != null) {
                    xtVar.cw();
                }
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onCompletion error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO", "onError: ", Integer.valueOf(i), Integer.valueOf(i2));
                xt xtVar = this.j.get();
                if (xtVar != null) {
                    if (xtVar.j(i, i2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onError error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO", "onInfo: ");
                xt xtVar = this.j.get();
                if (xtVar != null) {
                    if (xtVar.xt(i, i2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onInfo error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                xt xtVar = this.j.get();
                if (xtVar != null) {
                    xtVar.xt();
                }
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onPrepared error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                xt xtVar = this.j.get();
                if (xtVar != null) {
                    xtVar.r();
                }
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onSeekComplete error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                xt xtVar = this.j.get();
                if (xtVar != null) {
                    xtVar.j(i, i2, 1, 1);
                }
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onVideoSizeChanged error: ", th);
            }
        }
    }

    public xt() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.m = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.xt = mediaPlayer;
        }
        j(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "setAudioStreamType error: ", th);
        }
        this.cw = new j(this);
        av();
    }

    private void av() {
        this.xt.setOnPreparedListener(this.cw);
        this.xt.setOnBufferingUpdateListener(this.cw);
        this.xt.setOnCompletionListener(this.cw);
        this.xt.setOnSeekCompleteListener(this.cw);
        this.xt.setOnVideoSizeChangedListener(this.cw);
        this.xt.setOnErrorListener(this.cw);
        this.xt.setOnInfoListener(this.cw);
    }

    private void az() {
        com.bykv.vk.openvk.component.video.j.j.j jVar;
        if (Build.VERSION.SDK_INT < 23 || (jVar = this.r) == null) {
            return;
        }
        try {
            jVar.close();
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "releaseMediaDataSource error: ", th);
        }
        this.r = null;
    }

    private void i() {
        try {
            Surface surface = this.up;
            if (surface != null) {
                surface.release();
                this.up = null;
            }
        } catch (Throwable unused) {
        }
    }

    private void j(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(com.bykv.vk.openvk.component.video.api.cw.getContext(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable th) {
                try {
                    com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "subtitleInstance error: ", th);
                } finally {
                    declaredField.setAccessible(false);
                }
            }
        } catch (Throwable th2) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "setSubtitleController error: ", th2);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void ae() throws Throwable {
        this.xt.pause();
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void cw(boolean z) throws Throwable {
        this.xt.setLooping(z);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        i();
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public long g() {
        try {
            return this.xt.getCurrentPosition();
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "getCurrentPosition error: ", th);
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public int jy() {
        MediaPlayer mediaPlayer = this.xt;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void m() throws Throwable {
        this.xt.stop();
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public long oq() {
        try {
            return this.xt.getDuration();
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "getDuration error: ", th);
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void qv() throws Throwable {
        synchronized (this.m) {
            if (!this.ae) {
                this.xt.release();
                this.ae = true;
                i();
                az();
                j();
                av();
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void r(boolean z) throws Throwable {
        MediaPlayer mediaPlayer = this.xt;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void tl() {
        MediaPlayer mediaPlayer = this.xt;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void up() throws Throwable {
        this.xt.start();
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void vl() throws Throwable {
        try {
            this.xt.reset();
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO", "reset error: ", th);
        }
        az();
        j();
        av();
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public int ws() {
        MediaPlayer mediaPlayer = this.xt;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void xt(boolean z) throws Throwable {
        this.xt.setScreenOnWhilePlaying(z);
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void up(boolean z) {
        try {
            MediaPlayer mediaPlayer = this.xt;
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(z);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void j(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.m) {
            try {
            } finally {
            }
            if (!this.ae && surfaceHolder != null && surfaceHolder.getSurface() != null && this.j) {
                this.xt.setDisplay(surfaceHolder);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    @TargetApi(14)
    public void j(Surface surface) {
        i();
        this.up = surface;
        this.xt.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    @RequiresApi(api = 23)
    public void j(com.bykv.vk.openvk.component.video.api.xt xtVar) throws Throwable {
        if (Build.VERSION.SDK_INT >= 23) {
            this.xt.setPlaybackParams(this.xt.getPlaybackParams().setSpeed(xtVar.j()));
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void j(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.xt.setDataSource(uri.getPath());
        } else {
            this.xt.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void j(FileDescriptor fileDescriptor) throws Throwable {
        this.xt.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    @RequiresApi(api = 23)
    public synchronized void j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        this.r = com.bykv.vk.openvk.component.video.j.j.j.j(com.bykv.vk.openvk.component.video.api.cw.getContext(), rVar);
        com.bykv.vk.openvk.component.video.j.j.xt.cw.j(rVar);
        this.xt.setDataSource(this.r);
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void j(long j2, int i) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            this.xt.seekTo((int) j2);
            return;
        }
        if (i == 0) {
            this.xt.seekTo((int) j2, 0);
            return;
        }
        if (i == 1) {
            this.xt.seekTo((int) j2, 1);
            return;
        }
        if (i == 2) {
            this.xt.seekTo((int) j2, 2);
        } else if (i != 3) {
            this.xt.seekTo((int) j2);
        } else {
            this.xt.seekTo((int) j2, 3);
        }
    }
}
