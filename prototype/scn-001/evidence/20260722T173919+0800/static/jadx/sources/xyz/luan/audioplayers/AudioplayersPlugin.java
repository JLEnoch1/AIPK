package xyz.luan.audioplayers;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.umeng.analytics.pro.f;
import defpackage.e50;
import defpackage.eh;
import defpackage.en3;
import defpackage.f50;
import defpackage.jj0;
import defpackage.k14;
import defpackage.k34;
import defpackage.lq;
import defpackage.np0;
import defpackage.nr;
import defpackage.pn1;
import defpackage.qi;
import defpackage.s31;
import defpackage.t44;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.text.StringsKt__StringsKt;
import xyz.luan.audioplayers.AudioplayersPlugin;
import xyz.luan.audioplayers.player.WrappedPlayer;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioplayersPlugin implements FlutterPlugin, xyz.luan.audioplayers.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel f28233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MethodChannel f28234c;
    private np0 d;
    private Context e;
    private BinaryMessenger f;
    private en3 g;
    private Runnable j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e50 f28232a = f50.a(jj0.c());
    private final ConcurrentHashMap<String, WrappedPlayer> h = new ConcurrentHashMap<>();
    private final Handler i = new Handler(Looper.getMainLooper());
    private eh k = new eh();

    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<ConcurrentMap<String, WrappedPlayer>> f28235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference<MethodChannel> f28236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference<Handler> f28237c;
        private final WeakReference<xyz.luan.audioplayers.a> d;

        public a(ConcurrentMap<String, WrappedPlayer> concurrentMap, MethodChannel methodChannel, Handler handler, xyz.luan.audioplayers.a aVar) {
            pn1.f(concurrentMap, "mediaPlayers");
            pn1.f(methodChannel, "methodChannel");
            pn1.f(handler, "handler");
            pn1.f(aVar, "updateCallback");
            this.f28235a = new WeakReference<>(concurrentMap);
            this.f28236b = new WeakReference<>(methodChannel);
            this.f28237c = new WeakReference<>(handler);
            this.d = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            ConcurrentMap<String, WrappedPlayer> concurrentMap = this.f28235a.get();
            MethodChannel methodChannel = this.f28236b.get();
            Handler handler = this.f28237c.get();
            xyz.luan.audioplayers.a aVar = this.d.get();
            if (concurrentMap == null || methodChannel == null || handler == null || aVar == null) {
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            }
            boolean z = false;
            for (WrappedPlayer wrappedPlayer : concurrentMap.values()) {
                if (wrappedPlayer.t()) {
                    Integer numH = wrappedPlayer.h();
                    np0 np0VarJ = wrappedPlayer.j();
                    Pair[] pairArr = new Pair[1];
                    pairArr[0] = k14.a("value", Integer.valueOf(numH != null ? numH.intValue() : 0));
                    np0VarJ.c("audio.onCurrentPosition", b0.j(pairArr));
                    z = true;
                }
            }
            if (z) {
                handler.postDelayed(this, 200L);
            } else {
                aVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(AudioplayersPlugin audioplayersPlugin, String str) {
        pn1.f(audioplayersPlugin, "this$0");
        pn1.f(str, "$message");
        np0 np0Var = audioplayersPlugin.d;
        if (np0Var == null) {
            pn1.x("globalEvents");
            np0Var = null;
        }
        np0Var.c("audio.onLog", b0.j(k14.a("value", str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(WrappedPlayer wrappedPlayer, String str) {
        pn1.f(wrappedPlayer, "$player");
        pn1.f(str, "$message");
        wrappedPlayer.j().c("audio.onLog", b0.j(k14.a("value", str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(WrappedPlayer wrappedPlayer, boolean z) {
        pn1.f(wrappedPlayer, "$player");
        wrappedPlayer.j().c("audio.onPrepared", b0.j(k14.a("value", Boolean.valueOf(z))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "$player");
        np0.d(wrappedPlayer.j(), "audio.onSeekComplete", null, 2, null);
        np0 np0VarJ = wrappedPlayer.j();
        Pair[] pairArr = new Pair[1];
        Integer numH = wrappedPlayer.h();
        pairArr[0] = k14.a("value", Integer.valueOf(numH != null ? numH.intValue() : 0));
        np0VarJ.c("audio.onCurrentPosition", b0.j(pairArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void J(MethodCall methodCall, MethodChannel.Result result) {
        final String str = (String) methodCall.argument("playerId");
        if (str == null) {
            return;
        }
        PlayerMode playerModeValueOf = null;
        en3 en3Var = null;
        ReleaseMode releaseModeValueOf = null;
        if (pn1.a(methodCall.method, "create")) {
            BinaryMessenger binaryMessenger = this.f;
            if (binaryMessenger == null) {
                pn1.x("binaryMessenger");
                binaryMessenger = null;
            }
            np0 np0Var = new np0(new EventChannel(binaryMessenger, "xyz.luan/audioplayers/events/" + str));
            ConcurrentHashMap<String, WrappedPlayer> concurrentHashMap = this.h;
            eh ehVarC = eh.c(this.k, false, false, 0, 0, null, 0, 63, null);
            en3 en3Var2 = this.g;
            if (en3Var2 == null) {
                pn1.x("soundPoolManager");
            } else {
                en3Var = en3Var2;
            }
            concurrentHashMap.put(str, new WrappedPlayer(this, np0Var, ehVarC, en3Var));
            result.success(1);
            return;
        }
        final WrappedPlayer wrappedPlayerQ = q(str);
        try {
            String str2 = methodCall.method;
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -1757019252:
                        if (str2.equals("getCurrentPosition")) {
                            Integer numH = wrappedPlayerQ.h();
                            result.success(Integer.valueOf(numH != null ? numH.intValue() : 0));
                            return;
                        }
                        break;
                    case -1722943962:
                        if (str2.equals("setPlayerMode")) {
                            String str3 = (String) methodCall.argument("playerMode");
                            if (str3 != null) {
                                pn1.e(str3, "argument<String>(name) ?: return null");
                                playerModeValueOf = PlayerMode.valueOf(qi.c((String) CollectionsKt___CollectionsKt.W(StringsKt__StringsKt.h0(str3, new char[]{'.'}, false, 0, 6, null))));
                            }
                            if (playerModeValueOf == null) {
                                throw new IllegalStateException("playerMode is required".toString());
                            }
                            wrappedPlayerQ.G(playerModeValueOf);
                            result.success(1);
                            return;
                        }
                        break;
                    case -1660487654:
                        if (str2.equals("setBalance")) {
                            Double d = (Double) methodCall.argument("balance");
                            if (d == null) {
                                throw new IllegalStateException("balance is required".toString());
                            }
                            wrappedPlayerQ.F((float) d.doubleValue());
                            result.success(1);
                            return;
                        }
                        break;
                    case -1630329231:
                        if (str2.equals("emitLog")) {
                            String str4 = (String) methodCall.argument("message");
                            if (str4 == null) {
                                throw new IllegalStateException("message is required".toString());
                            }
                            wrappedPlayerQ.r(str4);
                            result.success(1);
                            return;
                        }
                        break;
                    case -934426579:
                        if (str2.equals("resume")) {
                            wrappedPlayerQ.C();
                            result.success(1);
                            return;
                        }
                        break;
                    case -402284771:
                        if (str2.equals("setPlaybackRate")) {
                            Double d2 = (Double) methodCall.argument("playbackRate");
                            if (d2 == null) {
                                throw new IllegalStateException("playbackRate is required".toString());
                            }
                            wrappedPlayerQ.I((float) d2.doubleValue());
                            result.success(1);
                            return;
                        }
                        break;
                    case -159032046:
                        if (str2.equals("setSourceUrl")) {
                            String str5 = (String) methodCall.argument("url");
                            if (str5 == null) {
                                throw new IllegalStateException("url is required".toString());
                            }
                            Boolean bool = (Boolean) methodCall.argument("isLocal");
                            if (bool == null) {
                                bool = Boolean.FALSE;
                            }
                            wrappedPlayerQ.K(new t44(str5, bool.booleanValue()));
                            result.success(1);
                            return;
                        }
                        break;
                    case 3526264:
                        if (str2.equals("seek")) {
                            Integer num = (Integer) methodCall.argument("position");
                            if (num == null) {
                                throw new IllegalStateException("position is required".toString());
                            }
                            wrappedPlayerQ.E(num.intValue());
                            result.success(1);
                            return;
                        }
                        break;
                    case 3540994:
                        if (str2.equals("stop")) {
                            wrappedPlayerQ.N();
                            result.success(1);
                            return;
                        }
                        break;
                    case 85887754:
                        if (str2.equals("getDuration")) {
                            Integer numI = wrappedPlayerQ.i();
                            result.success(Integer.valueOf(numI != null ? numI.intValue() : 0));
                            return;
                        }
                        break;
                    case 106440182:
                        if (str2.equals("pause")) {
                            wrappedPlayerQ.B();
                            result.success(1);
                            return;
                        }
                        break;
                    case 670514716:
                        if (str2.equals("setVolume")) {
                            Double d3 = (Double) methodCall.argument("volume");
                            if (d3 == null) {
                                throw new IllegalStateException("volume is required".toString());
                            }
                            wrappedPlayerQ.L((float) d3.doubleValue());
                            result.success(1);
                            return;
                        }
                        break;
                    case 910310901:
                        if (str2.equals("emitError")) {
                            String str6 = (String) methodCall.argument("code");
                            if (str6 == null) {
                                throw new IllegalStateException("code is required".toString());
                            }
                            String str7 = (String) methodCall.argument("message");
                            if (str7 == null) {
                                throw new IllegalStateException("message is required".toString());
                            }
                            wrappedPlayerQ.q(str6, str7, null);
                            result.success(1);
                            return;
                        }
                        break;
                    case 1090594823:
                        if (str2.equals("release")) {
                            wrappedPlayerQ.D();
                            result.success(1);
                            return;
                        }
                        break;
                    case 1671767583:
                        if (str2.equals("dispose")) {
                            this.i.post(new Runnable() { // from class: li
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AudioplayersPlugin.K(wrappedPlayerQ, this, str);
                                }
                            });
                            result.success(1);
                            return;
                        }
                        break;
                    case 1771699022:
                        if (str2.equals("setSourceBytes")) {
                            byte[] bArr = (byte[]) methodCall.argument("bytes");
                            if (bArr == null) {
                                throw new IllegalStateException("bytes are required".toString());
                            }
                            if (Build.VERSION.SDK_INT < 23) {
                                throw new IllegalStateException("Operation not supported on Android <= M".toString());
                            }
                            wrappedPlayerQ.K(new nr(bArr));
                            result.success(1);
                            return;
                        }
                        break;
                    case 1902436987:
                        if (str2.equals("setAudioContext")) {
                            wrappedPlayerQ.O(qi.b(methodCall));
                            result.success(1);
                            return;
                        }
                        break;
                    case 2096116872:
                        if (str2.equals("setReleaseMode")) {
                            String str8 = (String) methodCall.argument("releaseMode");
                            if (str8 != null) {
                                pn1.e(str8, "argument<String>(name) ?: return null");
                                releaseModeValueOf = ReleaseMode.valueOf(qi.c((String) CollectionsKt___CollectionsKt.W(StringsKt__StringsKt.h0(str8, new char[]{'.'}, false, 0, 6, null))));
                            }
                            if (releaseModeValueOf == null) {
                                throw new IllegalStateException("releaseMode is required".toString());
                            }
                            wrappedPlayerQ.J(releaseModeValueOf);
                            result.success(1);
                            return;
                        }
                        break;
                }
            }
            result.notImplemented();
        } catch (Exception e) {
            result.error("AndroidAudioError", e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(WrappedPlayer wrappedPlayer, AudioplayersPlugin audioplayersPlugin, String str) {
        pn1.f(wrappedPlayer, "$player");
        pn1.f(audioplayersPlugin, "this$0");
        pn1.f(str, "$playerId");
        wrappedPlayer.e();
        audioplayersPlugin.h.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(AudioplayersPlugin audioplayersPlugin, MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(audioplayersPlugin, "this$0");
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "response");
        audioplayersPlugin.N(methodCall, result, new AudioplayersPlugin$onAttachedToEngine$1$1(audioplayersPlugin));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(AudioplayersPlugin audioplayersPlugin, MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(audioplayersPlugin, "this$0");
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "response");
        audioplayersPlugin.N(methodCall, result, new AudioplayersPlugin$onAttachedToEngine$2$1(audioplayersPlugin));
    }

    private final void N(MethodCall methodCall, MethodChannel.Result result, s31<? super MethodCall, ? super MethodChannel.Result, k34> s31Var) {
        lq.b(this.f28232a, jj0.b(), null, new AudioplayersPlugin$safeCall$1(s31Var, methodCall, result, null), 2, null);
    }

    private final WrappedPlayer q(String str) {
        WrappedPlayer wrappedPlayer = this.h.get(str);
        if (wrappedPlayer != null) {
            return wrappedPlayer;
        }
        throw new IllegalStateException("Player has not yet been created or has already been disposed.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1630329231) {
                if (iHashCode != 910310901) {
                    if (iHashCode == 1902436987 && str.equals("setAudioContext")) {
                        AudioManager audioManagerP = p();
                        audioManagerP.setMode(this.k.e());
                        audioManagerP.setSpeakerphoneOn(this.k.g());
                        this.k = qi.b(methodCall);
                        result.success(1);
                        return;
                    }
                } else if (str.equals("emitError")) {
                    String str2 = (String) methodCall.argument("code");
                    if (str2 == null) {
                        throw new IllegalStateException("code is required".toString());
                    }
                    String str3 = (String) methodCall.argument("message");
                    if (str3 == null) {
                        throw new IllegalStateException("message is required".toString());
                    }
                    y(str2, str3, null);
                    result.success(1);
                    return;
                }
            } else if (str.equals("emitLog")) {
                String str4 = (String) methodCall.argument("message");
                if (str4 == null) {
                    throw new IllegalStateException("message is required".toString());
                }
                A(str4);
                result.success(1);
                return;
            }
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "$player");
        np0.d(wrappedPlayer.j(), "audio.onComplete", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "$player");
        np0 np0VarJ = wrappedPlayer.j();
        Pair[] pairArr = new Pair[1];
        Integer numI = wrappedPlayer.i();
        pairArr[0] = k14.a("value", Integer.valueOf(numI != null ? numI.intValue() : 0));
        np0VarJ.c("audio.onDuration", b0.j(pairArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(WrappedPlayer wrappedPlayer, String str, String str2, Object obj) {
        pn1.f(wrappedPlayer, "$player");
        wrappedPlayer.j().b(str, str2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(AudioplayersPlugin audioplayersPlugin, String str, String str2, Object obj) {
        pn1.f(audioplayersPlugin, "this$0");
        np0 np0Var = audioplayersPlugin.d;
        if (np0Var == null) {
            pn1.x("globalEvents");
            np0Var = null;
        }
        np0Var.b(str, str2, obj);
    }

    public final void A(final String str) {
        pn1.f(str, "message");
        this.i.post(new Runnable() { // from class: mi
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.B(this.f24243a, str);
            }
        });
    }

    public final void C() {
        O();
    }

    public final void D(final WrappedPlayer wrappedPlayer, final String str) {
        pn1.f(wrappedPlayer, "player");
        pn1.f(str, "message");
        this.i.post(new Runnable() { // from class: ki
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.E(wrappedPlayer, str);
            }
        });
    }

    public final void F(final WrappedPlayer wrappedPlayer, final boolean z) {
        pn1.f(wrappedPlayer, "player");
        this.i.post(new Runnable() { // from class: ii
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.G(wrappedPlayer, z);
            }
        });
    }

    public final void H(final WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "player");
        this.i.post(new Runnable() { // from class: pi
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.I(wrappedPlayer);
            }
        });
    }

    public void O() {
        Runnable runnable = this.j;
        if (runnable != null) {
            this.i.post(runnable);
        }
    }

    @Override // xyz.luan.audioplayers.a
    public void a() {
        Runnable runnable = this.j;
        if (runnable != null) {
            this.i.removeCallbacks(runnable);
        }
    }

    public final Context o() {
        Context context = this.e;
        if (context == null) {
            pn1.x(f.X);
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        pn1.e(applicationContext, "context.applicationContext");
        return applicationContext;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "binding.applicationContext");
        this.e = applicationContext;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "binding.binaryMessenger");
        this.f = binaryMessenger;
        this.g = new en3(this);
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "xyz.luan/audioplayers");
        this.f28233b = methodChannel;
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: fi
            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                AudioplayersPlugin.L(this.f20822a, methodCall, result);
            }
        });
        MethodChannel methodChannel2 = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "xyz.luan/audioplayers.global");
        this.f28234c = methodChannel2;
        methodChannel2.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: hi
            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                AudioplayersPlugin.M(this.f21878a, methodCall, result);
            }
        });
        ConcurrentHashMap<String, WrappedPlayer> concurrentHashMap = this.h;
        MethodChannel methodChannel3 = this.f28233b;
        if (methodChannel3 == null) {
            pn1.x("methods");
            methodChannel3 = null;
        }
        this.j = new a(concurrentHashMap, methodChannel3, this.i, this);
        this.d = new np0(new EventChannel(flutterPluginBinding.getBinaryMessenger(), "xyz.luan/audioplayers.global/events"));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        a();
        np0 np0Var = null;
        this.i.removeCallbacksAndMessages(null);
        this.j = null;
        Collection<WrappedPlayer> collectionValues = this.h.values();
        pn1.e(collectionValues, "players.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((WrappedPlayer) it.next()).e();
        }
        this.h.clear();
        f50.c(this.f28232a, null, 1, null);
        en3 en3Var = this.g;
        if (en3Var == null) {
            pn1.x("soundPoolManager");
            en3Var = null;
        }
        en3Var.d();
        np0 np0Var2 = this.d;
        if (np0Var2 == null) {
            pn1.x("globalEvents");
        } else {
            np0Var = np0Var2;
        }
        np0Var.a();
    }

    public final AudioManager p() {
        Context context = this.e;
        if (context == null) {
            pn1.x(f.X);
            context = null;
        }
        Object systemService = context.getApplicationContext().getSystemService(MediaFormat.KEY_AUDIO);
        pn1.d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    public final void s(final WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "player");
        this.i.post(new Runnable() { // from class: gi
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.t(wrappedPlayer);
            }
        });
    }

    public final void u(final WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "player");
        this.i.post(new Runnable() { // from class: ni
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.v(wrappedPlayer);
            }
        });
    }

    public final void w(final WrappedPlayer wrappedPlayer, final String str, final String str2, final Object obj) {
        pn1.f(wrappedPlayer, "player");
        this.i.post(new Runnable() { // from class: oi
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.x(wrappedPlayer, str, str2, obj);
            }
        });
    }

    public final void y(final String str, final String str2, final Object obj) {
        this.i.post(new Runnable() { // from class: ji
            @Override // java.lang.Runnable
            public final void run() {
                AudioplayersPlugin.z(this.f23084a, str, str2, obj);
            }
        });
    }
}
