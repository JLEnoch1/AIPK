package io.sentry.flutter;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import defpackage.k14;
import defpackage.pn1;
import defpackage.q43;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.a;
import io.sentry.flutter.SentryFlutterReplayRecorder;
import java.io.File;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class SentryFlutterReplayRecorder implements q43 {
    private final MethodChannel channel;
    private final ReplayIntegration integration;

    public SentryFlutterReplayRecorder(MethodChannel methodChannel, ReplayIntegration replayIntegration) {
        pn1.f(methodChannel, "channel");
        pn1.f(replayIntegration, "integration");
        this.channel = methodChannel;
        this.integration = replayIntegration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pause$lambda$2(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        pn1.f(sentryFlutterReplayRecorder, "this$0");
        try {
            sentryFlutterReplayRecorder.channel.invokeMethod("ReplayRecorder.pause", null);
        } catch (Exception e) {
            Log.w("Sentry", "Failed to pause replay recorder", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resume$lambda$1(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        pn1.f(sentryFlutterReplayRecorder, "this$0");
        try {
            sentryFlutterReplayRecorder.channel.invokeMethod("ReplayRecorder.resume", null);
        } catch (Exception e) {
            Log.w("Sentry", "Failed to resume replay recorder", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(SentryFlutterReplayRecorder sentryFlutterReplayRecorder, String str, a aVar) {
        pn1.f(sentryFlutterReplayRecorder, "this$0");
        pn1.f(aVar, "$recorderConfig");
        try {
            sentryFlutterReplayRecorder.channel.invokeMethod("ReplayRecorder.start", b0.k(k14.a("directory", str), k14.a(MediaFormat.KEY_WIDTH, Integer.valueOf(aVar.d())), k14.a(MediaFormat.KEY_HEIGHT, Integer.valueOf(aVar.c())), k14.a("frameRate", Integer.valueOf(aVar.b())), k14.a("replayId", sentryFlutterReplayRecorder.integration.T().toString())));
        } catch (Exception e) {
            Log.w("Sentry", "Failed to start replay recorder", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$3(SentryFlutterReplayRecorder sentryFlutterReplayRecorder) {
        pn1.f(sentryFlutterReplayRecorder, "this$0");
        try {
            sentryFlutterReplayRecorder.channel.invokeMethod("ReplayRecorder.stop", null);
        } catch (Exception e) {
            Log.w("Sentry", "Failed to stop replay recorder", e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        stop();
    }

    @Override // defpackage.q43
    public void pause() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: yf3
            @Override // java.lang.Runnable
            public final void run() {
                SentryFlutterReplayRecorder.pause$lambda$2(this.f28404a);
            }
        });
    }

    @Override // defpackage.q43
    public void resume() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: zf3
            @Override // java.lang.Runnable
            public final void run() {
                SentryFlutterReplayRecorder.resume$lambda$1(this.f28702a);
            }
        });
    }

    @Override // defpackage.q43
    public void start(final a aVar) {
        pn1.f(aVar, "recorderConfig");
        if (aVar.c() > 16 || aVar.d() > 16) {
            File fileP = this.integration.P();
            final String absolutePath = fileP != null ? fileP.getAbsolutePath() : null;
            if (absolutePath == null) {
                Log.w("Sentry", "Replay cache directory is null, can't start replay recorder.");
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ag3
                    @Override // java.lang.Runnable
                    public final void run() {
                        SentryFlutterReplayRecorder.start$lambda$0(this.f1269a, absolutePath, aVar);
                    }
                });
            }
        }
    }

    @Override // defpackage.q43
    public void stop() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: xf3
            @Override // java.lang.Runnable
            public final void run() {
                SentryFlutterReplayRecorder.stop$lambda$3(this.f27750a);
            }
        });
    }
}
