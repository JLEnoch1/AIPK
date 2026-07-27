package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MicrophoneInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioFocusRequestCompat;
import androidx.media.AudioManagerCompat;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.facebook.stetho.dumpapp.Framer;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xyz.adscope.amps.report.AMPSReportConstants;

/* JADX INFO: loaded from: classes4.dex */
public class w7 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f27301c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BinaryMessenger f27302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel f27303b;

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AudioFocusRequestCompat f27306c;
        private BroadcastReceiver d;
        private BroadcastReceiver e;
        private Context f;
        private AudioManager g;
        private Object h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f27304a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<w7> f27305b = new ArrayList();
        private List<AudioDeviceInfo> i = new ArrayList();

        /* JADX INFO: renamed from: w7$a$a, reason: collision with other inner class name */
        class C0724a extends AudioDeviceCallback {
            C0724a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                a.this.v0("onAudioDevicesAdded", a.f0(audioDeviceInfoArr));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                a.this.v0("onAudioDevicesRemoved", a.f0(audioDeviceInfoArr));
            }
        }

        class b extends BroadcastReceiver {
            b() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    a.this.v0("onBecomingNoisy", new Object[0]);
                }
            }
        }

        class c extends BroadcastReceiver {
            c() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                a.this.v0("onScoAudioStateUpdated", Integer.valueOf(intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1)), Integer.valueOf(intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -1)));
            }
        }

        public a(Context context) {
            this.f = context;
            this.g = (AudioManager) context.getSystemService(MediaFormat.KEY_AUDIO);
            if (Build.VERSION.SDK_INT >= 23) {
                u0();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object A0() {
            return Boolean.valueOf(this.g.isMicrophoneMute());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object B0() {
            return Boolean.valueOf(this.g.isMusicActive());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object C0() {
            return Boolean.valueOf(this.g.isSpeakerphoneOn());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object D0(int i) {
            w7.g(23);
            return Boolean.valueOf(this.g.isStreamMute(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object E0() {
            w7.g(21);
            return Boolean.valueOf(this.g.isVolumeFixed());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void F0(int i) {
            if (i == -1) {
                b();
            }
            v0("onAudioFocusChanged", Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object G0() {
            this.g.loadSoundEffects();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object H0(int i, Double d) {
            if (d != null) {
                this.g.playSoundEffect(i, (float) d.doubleValue());
                return null;
            }
            this.g.playSoundEffect(i);
            return null;
        }

        private void I0() {
            if (this.d != null) {
                return;
            }
            b bVar = new b();
            this.d = bVar;
            this.f.registerReceiver(bVar, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        }

        private void J0() {
            if (this.e != null) {
                return;
            }
            c cVar = new c();
            this.e = cVar;
            this.f.registerReceiver(cVar, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean L0(List<?> list) {
            if (this.f27306c != null) {
                return true;
            }
            Map map = (Map) list.get(0);
            AudioFocusRequestCompat.Builder builder = new AudioFocusRequestCompat.Builder(((Integer) map.get("gainType")).intValue());
            builder.setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: v7
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    this.f26996a.F0(i);
                }
            });
            if (map.get("audioAttributes") != null) {
                builder.setAudioAttributes(a0((Map) map.get("audioAttributes")));
            }
            if (map.get("willPauseWhenDucked") != null) {
                builder.setWillPauseWhenDucked(((Boolean) map.get("willPauseWhenDucked")).booleanValue());
            }
            AudioFocusRequestCompat audioFocusRequestCompatBuild = builder.build();
            this.f27306c = audioFocusRequestCompatBuild;
            boolean z = AudioManagerCompat.requestAudioFocus(this.g, audioFocusRequestCompatBuild) == 1;
            if (z) {
                I0();
                J0();
            }
            return z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object M0(int i) {
            w7.g(29);
            this.g.setAllowedCapturePolicy(i);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object N0(boolean z) {
            this.g.setBluetoothScoOn(z);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean O0(Integer num) {
            w7.g(31);
            for (AudioDeviceInfo audioDeviceInfo : this.i) {
                if (audioDeviceInfo.getId() == num.intValue()) {
                    return this.g.setCommunicationDevice(audioDeviceInfo);
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object P0(boolean z) {
            this.g.setMicrophoneMute(z);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object Q0(int i) {
            this.g.setMode(i);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object R0(String str) {
            this.g.setParameters(str);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object S0(int i) {
            this.g.setRingerMode(i);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object T0(boolean z) {
            this.g.setSpeakerphoneOn(z);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object U0(int i, int i2, int i3) {
            this.g.setStreamVolume(i, i2, i3);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object V0() {
            this.g.startBluetoothSco();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object W(int i, int i2, int i3) {
            this.g.adjustStreamVolume(i, i2, i3);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object W0() {
            this.g.stopBluetoothSco();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object X(int i, int i2, int i3) {
            this.g.adjustSuggestedStreamVolume(i, i2, i3);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object X0() {
            this.g.unloadSoundEffects();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object Y(int i, int i2) {
            this.g.adjustVolume(i, i2);
            return null;
        }

        private void Y0() {
            Context context;
            BroadcastReceiver broadcastReceiver = this.d;
            if (broadcastReceiver == null || (context = this.f) == null) {
                return;
            }
            context.unregisterReceiver(broadcastReceiver);
            this.d = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object Z() {
            w7.g(31);
            this.g.clearCommunicationDevice();
            return null;
        }

        private void Z0() {
            Context context;
            BroadcastReceiver broadcastReceiver = this.e;
            if (broadcastReceiver == null || (context = this.f) == null) {
                return;
            }
            context.unregisterReceiver(broadcastReceiver);
            this.e = null;
        }

        private AudioAttributesCompat a0(Map<?, ?> map) {
            AudioAttributesCompat.Builder builder = new AudioAttributesCompat.Builder();
            if (map.get("contentType") != null) {
                builder.setContentType(((Integer) map.get("contentType")).intValue());
            }
            if (map.get(Constants.KEY_FLAGS) != null) {
                builder.setFlags(((Integer) map.get(Constants.KEY_FLAGS)).intValue());
            }
            if (map.get("usage") != null) {
                builder.setUsage(((Integer) map.get("usage")).intValue());
            }
            return builder.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            if (this.f == null) {
                return false;
            }
            Y0();
            Z0();
            AudioFocusRequestCompat audioFocusRequestCompat = this.f27306c;
            if (audioFocusRequestCompat == null) {
                return true;
            }
            int iAbandonAudioFocusRequest = AudioManagerCompat.abandonAudioFocusRequest(this.g, audioFocusRequestCompat);
            this.f27306c = null;
            return iAbandonAudioFocusRequest == 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object b0(Map<?, ?> map) {
            w7.g(19);
            this.g.dispatchMediaKeyEvent(new KeyEvent(w7.d(map.get("downTime")).longValue(), w7.d(map.get(AMPSReportConstants.EVENT_TIME_KEY)).longValue(), ((Integer) map.get(com.umeng.ccg.a.z)).intValue(), ((Integer) map.get("code")).intValue(), ((Integer) map.get("repeat")).intValue(), ((Integer) map.get("metaState")).intValue(), ((Integer) map.get("deviceId")).intValue(), ((Integer) map.get("scancode")).intValue(), ((Integer) map.get(Constants.KEY_FLAGS)).intValue(), ((Integer) map.get("source")).intValue()));
            return null;
        }

        private void d0() {
            this.g.unregisterAudioDeviceCallback((AudioDeviceCallback) this.h);
        }

        private static Map<String, Object> e0(AudioDeviceInfo audioDeviceInfo) {
            return w7.f("id", Integer.valueOf(audioDeviceInfo.getId()), "productName", audioDeviceInfo.getProductName(), "address", audioDeviceInfo.getAddress(), "isSource", Boolean.valueOf(audioDeviceInfo.isSource()), "isSink", Boolean.valueOf(audioDeviceInfo.isSink()), "sampleRates", audioDeviceInfo.getSampleRates(), "channelMasks", audioDeviceInfo.getChannelMasks(), "channelIndexMasks", audioDeviceInfo.getChannelIndexMasks(), "channelCounts", audioDeviceInfo.getChannelCounts(), "encodings", audioDeviceInfo.getEncodings(), "type", Integer.valueOf(audioDeviceInfo.getType()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static List<?> f0(AudioDeviceInfo[] audioDeviceInfoArr) {
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                arrayList.add(e0(audioDeviceInfo));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object g0() {
            w7.g(21);
            return Integer.valueOf(this.g.generateAudioSessionId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object h0() {
            w7.g(29);
            return Integer.valueOf(this.g.getAllowedCapturePolicy());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<Map<String, Object>> i0() {
            w7.g(31);
            this.i = this.g.getAvailableCommunicationDevices();
            ArrayList arrayList = new ArrayList();
            Iterator<AudioDeviceInfo> it = this.i.iterator();
            while (it.hasNext()) {
                arrayList.add(e0(it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, Object> j0() {
            w7.g(31);
            return e0(this.g.getCommunicationDevice());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object k0(int i) {
            w7.g(23);
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : this.g.getDevices(i)) {
                arrayList.add(w7.f("id", Integer.valueOf(audioDeviceInfo.getId()), "productName", audioDeviceInfo.getProductName(), "address", Build.VERSION.SDK_INT >= 28 ? audioDeviceInfo.getAddress() : null, "isSource", Boolean.valueOf(audioDeviceInfo.isSource()), "isSink", Boolean.valueOf(audioDeviceInfo.isSink()), "sampleRates", w7.e(audioDeviceInfo.getSampleRates()), "channelMasks", w7.e(audioDeviceInfo.getChannelMasks()), "channelIndexMasks", w7.e(audioDeviceInfo.getChannelIndexMasks()), "channelCounts", w7.e(audioDeviceInfo.getChannelCounts()), "encodings", w7.e(audioDeviceInfo.getEncodings()), "type", Integer.valueOf(audioDeviceInfo.getType())));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object l0() throws IOException {
            w7.g(28);
            ArrayList arrayList = new ArrayList();
            for (MicrophoneInfo microphoneInfo : this.g.getMicrophones()) {
                ArrayList arrayList2 = new ArrayList();
                for (Pair pair : microphoneInfo.getFrequencyResponse()) {
                    arrayList2.add(new ArrayList(Arrays.asList(Double.valueOf(((Float) pair.first).floatValue()), Double.valueOf(((Float) pair.second).floatValue()))));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Pair pair2 : microphoneInfo.getChannelMapping()) {
                    arrayList3.add(new ArrayList(Arrays.asList((Integer) pair2.first, (Integer) pair2.second)));
                }
                arrayList.add(w7.f("description", microphoneInfo.getDescription(), "id", Integer.valueOf(microphoneInfo.getId()), "type", Integer.valueOf(microphoneInfo.getType()), "address", microphoneInfo.getAddress(), MapController.LOCATION_LAYER_TAG, Integer.valueOf(microphoneInfo.getLocation()), "group", Integer.valueOf(microphoneInfo.getGroup()), "indexInTheGroup", Integer.valueOf(microphoneInfo.getIndexInTheGroup()), "position", w7.b(microphoneInfo.getPosition()), "orientation", w7.b(microphoneInfo.getOrientation()), "frequencyResponse", arrayList2, "channelMapping", arrayList3, "sensitivity", Float.valueOf(microphoneInfo.getSensitivity()), "maxSpl", Float.valueOf(microphoneInfo.getMaxSpl()), "minSpl", Float.valueOf(microphoneInfo.getMinSpl()), "directionality", Integer.valueOf(microphoneInfo.getDirectionality())));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object m0() {
            return Integer.valueOf(this.g.getMode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object n0(String str) {
            return this.g.getParameters(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object o0(String str) {
            w7.g(17);
            return this.g.getProperty(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object p0() {
            return Integer.valueOf(this.g.getRingerMode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object q0(int i) {
            return Integer.valueOf(this.g.getStreamMaxVolume(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object r0(int i) {
            w7.g(28);
            return Integer.valueOf(this.g.getStreamMinVolume(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object s0(int i) {
            return Integer.valueOf(this.g.getStreamVolume(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object t0(int i, int i2, int i3) {
            w7.g(28);
            return Float.valueOf(this.g.getStreamVolumeDb(i, i2, i3));
        }

        private void u0() {
            C0724a c0724a = new C0724a();
            this.h = c0724a;
            this.g.registerAudioDeviceCallback(c0724a, this.f27304a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v0(String str, Object... objArr) {
            for (w7 w7Var : this.f27305b) {
                w7Var.f27303b.invokeMethod(str, new ArrayList(Arrays.asList(objArr)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object w0() {
            return Boolean.valueOf(this.g.isBluetoothScoAvailableOffCall());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object x0() {
            return Boolean.valueOf(this.g.isBluetoothScoOn());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object z0() {
            w7.g(29);
            return Boolean.valueOf(AudioManager.isHapticPlaybackSupported());
        }

        public void K0(w7 w7Var) {
            this.f27305b.remove(w7Var);
        }

        public void V(w7 w7Var) {
            this.f27305b.add(w7Var);
        }

        public void c0() {
            b();
            if (Build.VERSION.SDK_INT >= 23) {
                d0();
            }
            this.f = null;
            this.g = null;
        }

        public boolean y0() {
            return this.f27305b.size() == 0;
        }
    }

    public w7(Context context, BinaryMessenger binaryMessenger) {
        if (f27301c == null) {
            f27301c = new a(context);
        }
        this.f27302a = binaryMessenger;
        this.f27303b = new MethodChannel(binaryMessenger, "com.ryanheise.android_audio_manager");
        f27301c.V(this);
        this.f27303b.setMethodCallHandler(this);
    }

    static ArrayList<Double> b(MicrophoneInfo.Coordinate3F coordinate3F) {
        ArrayList<Double> arrayList = new ArrayList<>();
        arrayList.add(Double.valueOf(coordinate3F.x));
        arrayList.add(Double.valueOf(coordinate3F.y));
        arrayList.add(Double.valueOf(coordinate3F.z));
        return arrayList;
    }

    static Long d(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    static ArrayList<Integer> e(int[] iArr) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    static Map<String, Object> f(Object... objArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < objArr.length; i += 2) {
            map.put((String) objArr[i], objArr[i + 1]);
        }
        return map;
    }

    static void g(int i) {
        if (Build.VERSION.SDK_INT >= i) {
            return;
        }
        throw new RuntimeException("Requires API level " + i);
    }

    public void c() {
        this.f27303b.setMethodCallHandler(null);
        f27301c.K0(this);
        if (f27301c.y0()) {
            f27301c.c0();
            f27301c = null;
        }
        this.f27303b = null;
        this.f27302a = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0205  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        byte b2;
        try {
            List list = (List) methodCall.arguments;
            String str = methodCall.method;
            switch (str.hashCode()) {
                case -1758921066:
                    b2 = !str.equals("getCommunicationDevice") ? (byte) -1 : (byte) 17;
                    break;
                case -1698305881:
                    if (str.equals("getDevices")) {
                        b2 = 40;
                        break;
                    }
                    break;
                case -1679670739:
                    if (str.equals("isMicrophoneMute")) {
                        b2 = 29;
                        break;
                    }
                    break;
                case -1582239800:
                    if (str.equals("getStreamMaxVolume")) {
                        b2 = 8;
                        break;
                    }
                    break;
                case -1562927400:
                    if (str.equals("isSpeakerphoneOn")) {
                        b2 = 20;
                        break;
                    }
                    break;
                case -1524320654:
                    if (str.equals("isHapticPlaybackSupported")) {
                        b2 = 42;
                        break;
                    }
                    break;
                case -1504647535:
                    if (str.equals("requestAudioFocus")) {
                        b2 = 0;
                        break;
                    }
                    break;
                case -1413157019:
                    if (str.equals("setMicrophoneMute")) {
                        b2 = 28;
                        break;
                    }
                    break;
                case -1296413680:
                    if (str.equals("setSpeakerphoneOn")) {
                        b2 = 19;
                        break;
                    }
                    break;
                case -1285190630:
                    if (str.equals("isBluetoothScoOn")) {
                        b2 = 27;
                        break;
                    }
                    break;
                case -1197068311:
                    if (str.equals("adjustStreamVolume")) {
                        b2 = 4;
                        break;
                    }
                    break;
                case -1091382445:
                    if (str.equals("getMicrophones")) {
                        b2 = 41;
                        break;
                    }
                    break;
                case -1079290158:
                    if (str.equals("setAllowedCapturePolicy")) {
                        b2 = 21;
                        break;
                    }
                    break;
                case -1018676910:
                    if (str.equals("setBluetoothScoOn")) {
                        b2 = 26;
                        break;
                    }
                    break;
                case -809761226:
                    if (str.equals("getStreamMinVolume")) {
                        b2 = 9;
                        break;
                    }
                    break;
                case -763512583:
                    if (str.equals("loadSoundEffects")) {
                        b2 = 37;
                        break;
                    }
                    break;
                case -694417919:
                    if (str.equals("isMusicActive")) {
                        b2 = 32;
                        break;
                    }
                    break;
                case -580980717:
                    if (str.equals("startBluetoothSco")) {
                        b2 = 24;
                        break;
                    }
                    break;
                case -445792758:
                    if (str.equals("setCommunicationDevice")) {
                        b2 = 16;
                        break;
                    }
                    break;
                case -380792370:
                    if (str.equals("getStreamVolumeDb")) {
                        b2 = 11;
                        break;
                    }
                    break;
                case -75324903:
                    if (str.equals("getMode")) {
                        b2 = 31;
                        break;
                    }
                    break;
                case 152385829:
                    if (str.equals("dispatchMediaKeyEvent")) {
                        b2 = 2;
                        break;
                    }
                    break;
                case 160987616:
                    if (str.equals("getParameters")) {
                        b2 = 35;
                        break;
                    }
                    break;
                case 186762163:
                    if (str.equals("stopBluetoothSco")) {
                        b2 = 25;
                        break;
                    }
                    break;
                case 276698416:
                    if (str.equals("getStreamVolume")) {
                        b2 = 10;
                        break;
                    }
                    break;
                case 469094495:
                    if (str.equals("isBluetoothScoAvailableOffCall")) {
                        b2 = 23;
                        break;
                    }
                    break;
                case 623794710:
                    if (str.equals("getRingerMode")) {
                        b2 = 7;
                        break;
                    }
                    break;
                case 935118828:
                    if (str.equals("setParameters")) {
                        b2 = 34;
                        break;
                    }
                    break;
                case 954131337:
                    if (str.equals("adjustVolume")) {
                        b2 = 5;
                        break;
                    }
                    break;
                case 976310915:
                    if (str.equals("isStreamMute")) {
                        b2 = ei.l;
                        break;
                    }
                    break;
                case 1084758859:
                    if (str.equals("getProperty")) {
                        b2 = 39;
                        break;
                    }
                    break;
                case 1163405254:
                    if (str.equals("getAllowedCapturePolicy")) {
                        b2 = 22;
                        break;
                    }
                    break;
                case 1187450940:
                    if (str.equals("setStreamVolume")) {
                        b2 = ei.k;
                        break;
                    }
                    break;
                case 1241312831:
                    if (str.equals("clearCommunicationDevice")) {
                        b2 = 18;
                        break;
                    }
                    break;
                case 1258134830:
                    if (str.equals("adjustSuggestedStreamVolume")) {
                        b2 = 6;
                        break;
                    }
                    break;
                case 1357290231:
                    if (str.equals("abandonAudioFocus")) {
                        b2 = 1;
                        break;
                    }
                    break;
                case 1378317714:
                    if (str.equals("unloadSoundEffects")) {
                        b2 = 38;
                        break;
                    }
                    break;
                case 1397925922:
                    if (str.equals("setRingerMode")) {
                        b2 = 12;
                        break;
                    }
                    break;
                case 1504508844:
                    if (str.equals("playSoundEffect")) {
                        b2 = 36;
                        break;
                    }
                    break;
                case 1570996442:
                    if (str.equals("getAvailableCommunicationDevices")) {
                        b2 = ei.m;
                        break;
                    }
                    break;
                case 1984784677:
                    if (str.equals("setMode")) {
                        b2 = 30;
                        break;
                    }
                    break;
                case 1986792688:
                    if (str.equals("isVolumeFixed")) {
                        b2 = 3;
                        break;
                    }
                    break;
                case 2093966320:
                    if (str.equals("generateAudioSessionId")) {
                        b2 = Framer.ENTER_FRAME_PREFIX;
                        break;
                    }
                    break;
                default:
                    break;
            }
            switch (b2) {
                case 0:
                    result.success(Boolean.valueOf(f27301c.L0(list)));
                    break;
                case 1:
                    result.success(Boolean.valueOf(f27301c.b()));
                    break;
                case 2:
                    result.success(f27301c.b0((Map) list.get(0)));
                    break;
                case 3:
                    result.success(f27301c.E0());
                    break;
                case 4:
                    result.success(f27301c.W(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                    break;
                case 5:
                    result.success(f27301c.Y(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue()));
                    break;
                case 6:
                    result.success(f27301c.X(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                    break;
                case 7:
                    result.success(f27301c.p0());
                    break;
                case 8:
                    result.success(f27301c.q0(((Integer) list.get(0)).intValue()));
                    break;
                case 9:
                    result.success(f27301c.r0(((Integer) list.get(0)).intValue()));
                    break;
                case 10:
                    result.success(f27301c.s0(((Integer) list.get(0)).intValue()));
                    break;
                case 11:
                    result.success(f27301c.t0(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                    break;
                case 12:
                    result.success(f27301c.S0(((Integer) list.get(0)).intValue()));
                    break;
                case 13:
                    result.success(f27301c.U0(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue()));
                    break;
                case 14:
                    result.success(f27301c.D0(((Integer) list.get(0)).intValue()));
                    break;
                case 15:
                    result.success(f27301c.i0());
                    break;
                case 16:
                    result.success(Boolean.valueOf(f27301c.O0((Integer) list.get(0))));
                    break;
                case 17:
                    result.success(f27301c.j0());
                    break;
                case 18:
                    result.success(f27301c.Z());
                    break;
                case 19:
                    result.success(f27301c.T0(((Boolean) list.get(0)).booleanValue()));
                    break;
                case 20:
                    result.success(f27301c.C0());
                    break;
                case 21:
                    result.success(f27301c.M0(((Integer) list.get(0)).intValue()));
                    break;
                case 22:
                    result.success(f27301c.h0());
                    break;
                case 23:
                    result.success(f27301c.w0());
                    break;
                case 24:
                    result.success(f27301c.V0());
                    break;
                case 25:
                    result.success(f27301c.W0());
                    break;
                case 26:
                    result.success(f27301c.N0(((Boolean) list.get(0)).booleanValue()));
                    break;
                case 27:
                    result.success(f27301c.x0());
                    break;
                case 28:
                    result.success(f27301c.P0(((Boolean) list.get(0)).booleanValue()));
                    break;
                case 29:
                    result.success(f27301c.A0());
                    break;
                case 30:
                    result.success(f27301c.Q0(((Integer) list.get(0)).intValue()));
                    break;
                case 31:
                    result.success(f27301c.m0());
                    break;
                case 32:
                    result.success(f27301c.B0());
                    break;
                case 33:
                    result.success(f27301c.g0());
                    break;
                case 34:
                    result.success(f27301c.R0((String) list.get(0)));
                    break;
                case 35:
                    result.success(f27301c.n0((String) list.get(0)));
                    break;
                case 36:
                    result.success(f27301c.H0(((Integer) list.get(0)).intValue(), (Double) list.get(1)));
                    break;
                case 37:
                    result.success(f27301c.G0());
                    break;
                case 38:
                    result.success(f27301c.X0());
                    break;
                case 39:
                    result.success(f27301c.o0((String) list.get(0)));
                    break;
                case 40:
                    result.success(f27301c.k0(((Integer) list.get(0)).intValue()));
                    break;
                case 41:
                    result.success(f27301c.l0());
                    break;
                case 42:
                    result.success(f27301c.z0());
                    break;
                default:
                    result.notImplemented();
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.error("Error: " + e, null, null);
        }
    }
}
