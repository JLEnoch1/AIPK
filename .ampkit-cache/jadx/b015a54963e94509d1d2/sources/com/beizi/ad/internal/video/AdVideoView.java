package com.beizi.ad.internal.video;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.AssetFileDescriptor;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.beizi.ad.internal.activity.b;
import com.beizi.ad.internal.h;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.h.s;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.i.f;
import com.beizi.ad.internal.video.a;
import com.beizi.ad.internal.view.AdViewImpl;
import com.beizi.ad.internal.view.AdWebView;
import com.beizi.ad.internal.view.InterstitialAdViewImpl;
import com.beizi.ad.internal.view.c;
import com.beizi.ad.model.f;
import com.google.android.material.badge.BadgeDrawable;
import com.umeng.analytics.pro.ei;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdVideoView extends TextureView implements MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected MediaPlayer f6755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a.b f6756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6757c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private a k;
    private Pair<String, Integer> l;
    private int m;
    public AdWebView mAdWebView;
    private long n;
    private float o;
    private float p;
    private boolean q;

    private enum a {
        NRF_NONE,
        NRF_START,
        NRF_PAUSE
    }

    public AdVideoView(AdWebView adWebView) {
        super(new MutableContextWrapper(adWebView.getContextFromMutableContext()));
        this.f6757c = false;
        this.i = false;
        this.j = false;
        this.k = a.NRF_NONE;
        this.l = null;
        this.f6756b = a.b.FIT_CENTER;
        this.m = -1;
        this.mAdWebView = adWebView;
    }

    private void setDataSource(@NonNull AssetFileDescriptor assetFileDescriptor) throws IOException {
        setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        assetFileDescriptor.close();
    }

    @Override // com.beizi.ad.internal.view.c
    public void destroy() {
        stop();
        u.a(this);
    }

    @Override // com.beizi.ad.internal.view.c
    public boolean failed() {
        return this.f6757c;
    }

    public AdWebView getAdWebView() {
        return this.mAdWebView;
    }

    @Override // com.beizi.ad.internal.view.c
    public int getCreativeHeight() {
        return this.g;
    }

    public int getCreativeLeft() {
        return this.d;
    }

    public int getCreativeTop() {
        return this.e;
    }

    @Override // com.beizi.ad.internal.view.c
    public int getCreativeWidth() {
        return this.f;
    }

    public int getCurrentPosition() {
        return this.f6755a.getCurrentPosition();
    }

    public int getDuration() {
        return this.f6755a.getDuration();
    }

    @Override // com.beizi.ad.internal.view.c
    public int getRefreshInterval() {
        return this.h;
    }

    public int getVideoHeight() {
        return this.f6755a.getVideoHeight();
    }

    public int getVideoWidth() {
        return this.f6755a.getVideoWidth();
    }

    @Override // com.beizi.ad.internal.view.c
    public View getView() {
        return this;
    }

    public boolean isLooping() {
        return this.f6755a.isLooping();
    }

    public boolean isPlaying() {
        return this.f6755a.isPlaying();
    }

    @Override // com.beizi.ad.internal.view.c
    public void onDestroy() {
        destroy();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f6755a == null) {
            return;
        }
        if (isPlaying()) {
            stop();
        }
        release();
    }

    @Override // com.beizi.ad.internal.view.c
    public void onPause() {
        if (this.k == a.NRF_START) {
            pause();
            this.k = a.NRF_PAUSE;
        }
    }

    @Override // com.beizi.ad.internal.view.c
    public void onResume() {
        if (this.k == a.NRF_PAUSE) {
            start(1);
            this.k = a.NRF_START;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        MediaPlayer mediaPlayer = this.f6755a;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        AdWebView adWebView;
        AdViewImpl adViewImpl;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.n;
                Log.d("lance", "ACTION_UP:" + jCurrentTimeMillis);
                if (jCurrentTimeMillis < 1000 && this.q && (adWebView = this.mAdWebView) != null && (adViewImpl = adWebView.adViewImpl) != null && adViewImpl.getAdDispatcher() != null) {
                    AdViewImpl adViewImpl2 = this.mAdWebView.adViewImpl;
                    adViewImpl2.clickCount++;
                    adViewImpl2.getAdDispatcher().d();
                    AdWebView adWebView2 = this.mAdWebView;
                    adWebView2.ad.a(adWebView2.adViewImpl.getOpensNativeBrowser());
                }
            } else if (action == 2 && this.q && a(this.o, this.p, motionEvent.getX(), motionEvent.getY()) > 15.0f) {
                this.q = false;
            }
            z = false;
        } else {
            this.n = System.currentTimeMillis();
            this.o = motionEvent.getX();
            this.p = motionEvent.getY();
            this.q = true;
            Log.d("lance", "ACTION_DOWN");
            z = true;
        }
        return super.onTouchEvent(motionEvent) || z;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        b(getWindowVisibility(), i);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        b(i, getVisibility());
    }

    public void pause() {
        MediaPlayer mediaPlayer = this.f6755a;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            this.mAdWebView.ad.a(this);
        }
    }

    public void prepare(@Nullable MediaPlayer.OnPreparedListener onPreparedListener) throws IllegalStateException, IOException {
        this.f6755a.setOnPreparedListener(onPreparedListener);
        this.f6755a.prepare();
    }

    public void prepareAsync(@Nullable MediaPlayer.OnPreparedListener onPreparedListener) throws IllegalStateException {
        this.f6755a.setOnPreparedListener(onPreparedListener);
        this.f6755a.prepareAsync();
    }

    public void release() {
        reset();
        this.f6755a.release();
        this.f6755a = null;
    }

    public void reset() {
        this.f6755a.reset();
    }

    public void seekTo(int i) {
        MediaPlayer mediaPlayer = this.f6755a;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(i);
        }
    }

    public void setAssetData(@NonNull String str) throws IOException {
        setDataSource(getContext().getAssets().openFd(str));
    }

    public void setCreativeLeft(int i) {
        this.d = i;
    }

    public void setCreativeTop(int i) {
        this.e = i;
    }

    public void setLooping(boolean z) {
        MediaPlayer mediaPlayer = this.f6755a;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z);
        }
    }

    public void setOnCompletionListener(@Nullable MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f6755a.setOnCompletionListener(onCompletionListener);
    }

    public void setOnErrorListener(@Nullable MediaPlayer.OnErrorListener onErrorListener) {
        this.f6755a.setOnErrorListener(onErrorListener);
    }

    public void setOnInfoListener(@Nullable MediaPlayer.OnInfoListener onInfoListener) {
        this.f6755a.setOnInfoListener(onInfoListener);
    }

    public void setRawData(@RawRes int i) throws IOException {
        setDataSource(getResources().openRawResourceFd(i));
    }

    public void setRefreshInterval(int i) {
        this.h = i;
    }

    public void setScalableType(a.b bVar) {
        this.f6756b = bVar;
        a(getVideoWidth(), getVideoHeight());
    }

    public void setVolume(float f, float f2) {
        MediaPlayer mediaPlayer = this.f6755a;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f2);
        }
    }

    public void start(int i) {
        MediaPlayer mediaPlayer = this.f6755a;
        if (mediaPlayer != null) {
            mediaPlayer.start();
            this.mAdWebView.ad.a(this, i);
        }
    }

    public void stop() {
        MediaPlayer mediaPlayer = this.f6755a;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public boolean toggleMute() {
        boolean z = !this.j;
        this.j = z;
        if (z) {
            setVolume(0.0f, 0.0f);
        } else {
            setVolume(1.0f, 1.0f);
        }
        return this.j;
    }

    public void transferAd(final AdWebView adWebView, String str) {
        int creativeWidth;
        int creativeHeight;
        if (o.a(str)) {
            return;
        }
        this.g = adWebView.getCreativeHeight();
        this.f = adWebView.getCreativeWidth();
        this.e = adWebView.getCreativeTop();
        this.d = adWebView.getCreativeLeft();
        this.h = adWebView.getRefreshInterval();
        try {
            new URI(str);
            this.f6756b = a.b.FIT_CENTER;
            a(adWebView.getAdExtras());
            try {
                f fVarB = h.a().b();
                if (!s.a(h.a().e()) && this.mAdWebView.IsVideoWifiOnly() && !fVarB.b(str)) {
                    failed();
                    return;
                }
                setDataSource(fVarB.a(str));
                boolean zIsMuted = adWebView.isMuted();
                this.j = zIsMuted;
                if (zIsMuted) {
                    setVolume(0.0f, 0.0f);
                } else {
                    setVolume(1.0f, 1.0f);
                }
                float fG = h.a().g();
                float fH = h.a().h();
                if (getCreativeWidth() == 1 && getCreativeHeight() == 1) {
                    creativeHeight = -1;
                    creativeWidth = -1;
                } else {
                    creativeWidth = (int) ((getCreativeWidth() * fG) + 0.5f);
                    creativeHeight = (int) ((getCreativeHeight() * fH) + 0.5f);
                }
                if (getCreativeLeft() == 0 && getCreativeTop() == 0) {
                    setLayoutParams(new FrameLayout.LayoutParams(creativeWidth, creativeHeight, 17));
                } else {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(creativeWidth, creativeHeight, BadgeDrawable.TOP_START);
                    layoutParams.setMargins((int) ((getCreativeLeft() * fG) + 0.5f), (int) ((getCreativeTop() * fH) + 0.5f), 0, 0);
                    setLayoutParams(layoutParams);
                    setScalableType(a.b.FIT_START);
                }
                setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.beizi.ad.internal.video.AdVideoView.1
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public void onCompletion(MediaPlayer mediaPlayer) {
                        AdVideoView.this.mAdWebView.ad.y();
                        if (AdVideoView.this.l != null) {
                            AdVideoView.this.mAdWebView.adViewImpl.getAdDispatcher().a((String) AdVideoView.this.l.first, ((Integer) AdVideoView.this.l.second).intValue());
                        }
                        if (!AdVideoView.this.mAdWebView.loadAdBy(1)) {
                            Log.d("lance", "We can't go next, just stand here");
                            return;
                        }
                        AdViewImpl adViewImpl = adWebView.adViewImpl;
                        if (adViewImpl instanceof InterstitialAdViewImpl) {
                            if (((InterstitialAdViewImpl) adViewImpl).getAdImplementation() != null) {
                                ((b) ((InterstitialAdViewImpl) adWebView.adViewImpl).getAdImplementation()).g();
                            } else {
                                Log.d("lance", "Error in incentive video ad adaptation model !");
                            }
                        }
                    }
                });
                setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.beizi.ad.internal.video.AdVideoView.2
                    @Override // android.media.MediaPlayer.OnInfoListener
                    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                        AdWebView adWebView2;
                        AdViewImpl adViewImpl;
                        if (i != 3 || (adWebView2 = AdVideoView.this.mAdWebView) == null || (adViewImpl = adWebView2.adViewImpl) == null || adViewImpl.getAdDispatcher() == null) {
                            return false;
                        }
                        AdVideoView.this.mAdWebView.adViewImpl.getAdDispatcher().f();
                        return false;
                    }
                });
                prepareAsync(new MediaPlayer.OnPreparedListener() { // from class: com.beizi.ad.internal.video.AdVideoView.3
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        AdVideoView.this.m = mediaPlayer.getDuration() / 1000;
                        Log.d("lance", "mPlayTime:" + AdVideoView.this.m);
                        if (!AdVideoView.this.i) {
                            AdVideoView.this.k = a.NRF_PAUSE;
                        } else {
                            AdVideoView.this.start(0);
                            AdVideoView.this.k = a.NRF_START;
                        }
                    }
                });
            } catch (IOException | NullPointerException unused) {
                failed();
            }
        } catch (NullPointerException | URISyntaxException unused2) {
            failed();
        }
    }

    @Override // com.beizi.ad.internal.view.c
    public void visible() {
        this.mAdWebView.setVisibility(0);
        this.mAdWebView.adViewImpl.showAdLogo(this);
        AdWebView adWebView = this.mAdWebView;
        if (adWebView == null || !adWebView.shouldDisplayButton()) {
            return;
        }
        AdWebView adWebView2 = this.mAdWebView;
        if (adWebView2.adViewImpl != null) {
            int autoCloseTime = adWebView2.getAutoCloseTime();
            int i = this.m;
            if (autoCloseTime > i) {
                AdWebView adWebView3 = this.mAdWebView;
                adWebView3.adViewImpl.addCloseButton(i, adWebView3.getShowCloseBtnTime(), this.m, this, this.mAdWebView.ad.x() == f.a.ADP_IVIDEO);
            } else {
                AdWebView adWebView4 = this.mAdWebView;
                adWebView4.adViewImpl.addCloseButton(i, adWebView4.getShowCloseBtnTime(), this.mAdWebView.getAutoCloseTime(), this, this.mAdWebView.ad.x() == f.a.ADP_IVIDEO);
                this.mAdWebView.adViewImpl.addMuteButton(this, this.j);
            }
        }
        AdViewImpl adViewImpl = this.mAdWebView.adViewImpl;
        if (adViewImpl == null || adViewImpl.getAdDispatcher() == null) {
            return;
        }
        this.mAdWebView.adViewImpl.getAdDispatcher().a();
        AdWebView adWebView5 = this.mAdWebView;
        adWebView5.ad.a(this, adWebView5.adViewImpl.getAdParameters().a());
    }

    private void b(int i, int i2) {
        if (i == 0 && i2 == 0) {
            onResume();
            this.i = true;
        } else {
            onPause();
            this.i = false;
        }
    }

    public void prepare() throws IllegalStateException, IOException {
        prepare(null);
    }

    public void prepareAsync() throws IllegalStateException {
        prepareAsync(null);
    }

    public void setDataSource(@NonNull String str) throws IOException {
        a();
        this.f6755a.setDataSource(str);
    }

    private void a(int i, int i2) {
        Matrix matrixA;
        if (i == 0 || i2 == 0 || (matrixA = new com.beizi.ad.internal.video.a(new a.c(getWidth(), getHeight()), new a.c(i, i2)).a(this.f6756b)) == null) {
            return;
        }
        setTransform(matrixA);
    }

    public void setDataSource(@NonNull Context context, @NonNull Uri uri, @Nullable Map<String, String> map) throws IOException {
        a();
        this.f6755a.setDataSource(context, uri, map);
    }

    public void setDataSource(@NonNull Context context, @NonNull Uri uri) throws IOException {
        a();
        this.f6755a.setDataSource(context, uri);
    }

    private void a() {
        if (this.f6755a == null) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f6755a = mediaPlayer;
            mediaPlayer.setOnVideoSizeChangedListener(this);
            setSurfaceTextureListener(this);
            return;
        }
        reset();
    }

    public void setDataSource(@NonNull FileDescriptor fileDescriptor, long j, long j2) throws IOException {
        a();
        this.f6755a.setDataSource(fileDescriptor, j, j2);
    }

    public void setDataSource(@NonNull FileDescriptor fileDescriptor) throws IOException {
        a();
        this.f6755a.setDataSource(fileDescriptor);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(HashMap map) {
        if (map.isEmpty()) {
            return;
        }
        if (map.containsKey("SCALE")) {
            String str = (String) map.get("SCALE");
            str.hashCode();
            byte b2 = -1;
            switch (str.hashCode()) {
                case -2092301763:
                    if (str.equals("RIGHT_TOP_CROP")) {
                        b2 = 0;
                    }
                    break;
                case -1943089714:
                    if (str.equals("RIGHT_BOTTOM")) {
                        b2 = 1;
                    }
                    break;
                case -1923874824:
                    if (str.equals("RIGHT_CENTER")) {
                        b2 = 2;
                    }
                    break;
                case -1792626435:
                    if (str.equals("LEFT_TOP")) {
                        b2 = 3;
                    }
                    break;
                case -1629510025:
                    if (str.equals("RIGHT_CENTER_CROP")) {
                        b2 = 4;
                    }
                    break;
                case -1130639214:
                    if (str.equals("LEFT_TOP_CROP")) {
                        b2 = 5;
                    }
                    break;
                case -1092027392:
                    if (str.equals("END_INSIDE")) {
                        b2 = 6;
                    }
                    break;
                case -1025888925:
                    if (str.equals("LEFT_BOTTOM")) {
                        b2 = 7;
                    }
                    break;
                case -1006674035:
                    if (str.equals("LEFT_CENTER")) {
                        b2 = 8;
                    }
                    break;
                case -440887238:
                    if (str.equals("CENTER_CROP")) {
                        b2 = 9;
                    }
                    break;
                case -438941894:
                    if (str.equals("CENTER_BOTTOM_CROP")) {
                        b2 = 10;
                    }
                    break;
                case -188276732:
                    if (str.equals("CENTER_TOP_CROP")) {
                        b2 = 11;
                    }
                    break;
                case -172377086:
                    if (str.equals("LEFT_CENTER_CROP")) {
                        b2 = 12;
                    }
                    break;
                case -128849043:
                    if (str.equals("FIT_END")) {
                        b2 = ei.k;
                    }
                    break;
                case 378209945:
                    if (str.equals("START_INSIDE")) {
                        b2 = ei.l;
                    }
                    break;
                case 384437857:
                    if (str.equals("RIGHT_BOTTOM_CROP")) {
                        b2 = ei.m;
                    }
                    break;
                case 743229044:
                    if (str.equals("FIT_START")) {
                        b2 = 16;
                    }
                    break;
                case 1093733475:
                    if (str.equals("FIT_CENTER")) {
                        b2 = 17;
                    }
                    break;
                case 1218764914:
                    if (str.equals("RIGHT_TOP")) {
                        b2 = 18;
                    }
                    break;
                case 1477882197:
                    if (str.equals("CENTER_BOTTOM")) {
                        b2 = 19;
                    }
                    break;
                case 1648362059:
                    if (str.equals("CENTER_TOP")) {
                        b2 = 20;
                    }
                    break;
                case 1677322022:
                    if (str.equals("CENTER_INSIDE")) {
                        b2 = 21;
                    }
                    break;
                case 1841570796:
                    if (str.equals("LEFT_BOTTOM_CROP")) {
                        b2 = 22;
                    }
                    break;
                case 1984282709:
                    if (str.equals("CENTER")) {
                        b2 = 23;
                    }
                    break;
                case 2074054159:
                    if (str.equals("FIT_XY")) {
                        b2 = 24;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    this.f6756b = a.b.RIGHT_TOP_CROP;
                    break;
                case 1:
                    this.f6756b = a.b.RIGHT_BOTTOM;
                    break;
                case 2:
                    this.f6756b = a.b.RIGHT_CENTER;
                    break;
                case 3:
                    this.f6756b = a.b.LEFT_TOP;
                    break;
                case 4:
                    this.f6756b = a.b.RIGHT_CENTER_CROP;
                    break;
                case 5:
                    this.f6756b = a.b.LEFT_TOP_CROP;
                    break;
                case 6:
                    this.f6756b = a.b.END_INSIDE;
                    break;
                case 7:
                    this.f6756b = a.b.LEFT_BOTTOM;
                    break;
                case 8:
                    this.f6756b = a.b.LEFT_CENTER;
                    break;
                case 9:
                    this.f6756b = a.b.CENTER_CROP;
                    break;
                case 10:
                    this.f6756b = a.b.CENTER_BOTTOM_CROP;
                    break;
                case 11:
                    this.f6756b = a.b.CENTER_TOP_CROP;
                    break;
                case 12:
                    this.f6756b = a.b.LEFT_CENTER_CROP;
                    break;
                case 13:
                    this.f6756b = a.b.FIT_END;
                    break;
                case 14:
                    this.f6756b = a.b.START_INSIDE;
                    break;
                case 15:
                    this.f6756b = a.b.RIGHT_BOTTOM_CROP;
                    break;
                case 16:
                    this.f6756b = a.b.FIT_START;
                    break;
                case 17:
                    this.f6756b = a.b.FIT_CENTER;
                    break;
                case 18:
                    this.f6756b = a.b.RIGHT_TOP;
                    break;
                case 19:
                    this.f6756b = a.b.CENTER_BOTTOM;
                    break;
                case 20:
                    this.f6756b = a.b.CENTER_TOP;
                    break;
                case 21:
                    this.f6756b = a.b.CENTER_INSIDE;
                    break;
                case 22:
                    this.f6756b = a.b.LEFT_BOTTOM_CROP;
                    break;
                case 23:
                    this.f6756b = a.b.CENTER;
                    break;
                case 24:
                    this.f6756b = a.b.FIT_XY;
                    break;
                default:
                    this.f6756b = a.b.FIT_CENTER;
                    break;
            }
        }
        if (map.containsKey("REWARD_ITEM")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("REWARD_ITEM"));
                String strOptString = jSONObject.optString("type");
                Integer numValueOf = Integer.valueOf(jSONObject.optInt("amount"));
                if (!TextUtils.isEmpty(strOptString)) {
                    this.l = Pair.create(strOptString, numValueOf);
                } else {
                    this.l = Pair.create("coin", 10);
                }
            } catch (JSONException unused) {
                this.l = Pair.create("coin", 10);
            }
        }
    }

    private static float a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return a((float) Math.sqrt((f5 * f5) + (f6 * f6)));
    }

    private static float a(float f) {
        return f / h.a().j().density;
    }
}
