package com.netease.share.media;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.location.LocationRequestCompat;
import com.netease.nimlib.o.x;
import com.netease.share.media.internal.audio.AudioProcessModule;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f17563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f17564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17565c;
    private int d;
    private int e;
    private long f;
    private int g;
    private int h;
    private int i;
    private byte j;
    private byte k;
    private int l;
    private int m;
    private int n;
    private AtomicInteger o;
    private AtomicBoolean p;
    private int q;
    private byte[] r;
    private byte[] s;
    private AudioRecord t;
    private AtomicLong u;
    private Thread v;
    private int w;
    private Handler x;
    private c y;

    public a(Context context, String str, int i) throws UnsatisfiedLinkError, IllegalArgumentException {
        this(context, str, 1, i);
    }

    public a(Context context, String str, int i, int i2) throws UnsatisfiedLinkError, IllegalArgumentException {
        this.f17564b = new int[]{44100, 22050, 16000, 8000};
        this.o = new AtomicInteger(1);
        this.p = new AtomicBoolean(false);
        this.v = null;
        this.x = new Handler(Looper.getMainLooper());
        this.y = null;
        Log.d("AudioRecord", "AudioRecord() called");
        this.o.set(1);
        this.f17565c = str;
        this.g = 0;
        this.h = 16;
        this.i = 2;
        this.j = (byte) 16;
        this.k = (byte) 1;
        this.l = 44100;
        this.d = i;
        this.e = i2;
        this.m = 44100;
        this.f17563a = context;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Invalid path.");
        }
        int i3 = this.d;
        if (i3 < 1 || i3 > 2) {
            throw new IllegalArgumentException("Invalid audio codec.");
        }
        e();
        this.w = new Random().nextInt();
    }

    private void e() {
        x.a("ne_audio");
    }

    private void f() {
        boolean zI;
        boolean zCreateNewFile;
        Log.d("AudioRecord", "init() called");
        if (this.d == 1) {
            int i = 0;
            zI = false;
            while (true) {
                int[] iArr = this.f17564b;
                if (i >= iArr.length) {
                    break;
                }
                int i2 = iArr[i];
                this.l = i2;
                if (i2 <= this.m && (zI = i())) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            this.l = 8000;
            zI = i();
        }
        if (zI) {
            zI = AudioProcessModule.a(this.l, (byte) this.d, Runtime.getRuntime().availableProcessors() >= 2);
        }
        if (!zI) {
            h();
        }
        if (zI) {
            File file = new File(this.f17565c);
            if (file.exists()) {
                file.delete();
            }
            try {
                zCreateNewFile = file.createNewFile();
            } catch (IOException unused) {
                Log.e("AudioRecord", "create file error");
                zCreateNewFile = false;
            }
            if (zCreateNewFile) {
                this.p = new AtomicBoolean(false);
                this.u = new AtomicLong(0L);
                int i3 = this.e;
                if (i3 == Integer.MAX_VALUE) {
                    this.f = LocationRequestCompat.PASSIVE_INTERVAL;
                } else {
                    this.f = (((((long) this.l) * ((long) this.j)) * ((long) this.k)) * ((long) i3)) / 8000;
                }
                this.o.set(2);
            }
        }
    }

    private void g() {
        Log.d("AudioRecord", "releaseAudioProcessModule() called");
        AudioProcessModule.a();
    }

    private void h() {
        Log.d("AudioRecord", "releaseSystemAudioRecord() called");
        AudioRecord audioRecord = this.t;
        if (audioRecord != null) {
            audioRecord.release();
            this.t = null;
        }
    }

    private boolean i() {
        Log.d("AudioRecord", "initSystemAudioRecord() called");
        int i = this.l;
        this.q = (i * 30) / 1000;
        try {
            AudioRecord audioRecord = new AudioRecord(this.g, this.l, this.h, this.i, AudioRecord.getMinBufferSize(i, this.h, this.i) * 3);
            this.t = audioRecord;
            if (audioRecord.getState() != 1) {
                Log.e("AudioRecord", "init system audio record state error");
                return false;
            }
            this.r = new byte[((this.q * this.j) / 8) * this.k];
            this.s = new byte[8820];
            return true;
        } catch (IllegalArgumentException e) {
            Log.e("AudioRecord", "init system audio record error:" + e);
            return false;
        }
    }

    private void j() {
        AudioRecord audioRecord = this.t;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void k() {
        h();
        g();
        this.o.set(1);
    }

    public void b(int i) throws IllegalArgumentException {
        if (i < 1 || i > 2) {
            throw new IllegalArgumentException("Invalid audio codec.");
        }
        this.d = i;
    }

    public synchronized boolean c() throws IllegalStateException, IOException {
        Log.d("AudioRecord", "startRecording() called");
        if (-1 == this.f17563a.checkCallingOrSelfPermission("android.permission.RECORD_AUDIO")) {
            Log.d("AudioRecord", "startRecording() false-> No Permission");
            return false;
        }
        if (this.o.get() != 1) {
            throw new IllegalStateException("startRecording() called on error state.");
        }
        f();
        if (this.o.get() != 2) {
            throw new IllegalStateException("startRecording() called on an uninitialized AudioRecord.");
        }
        this.t.startRecording();
        if (this.t.getRecordingState() != 3) {
            k();
            throw new IOException("startRecording() called failed");
        }
        Log.d("AudioRecord", "startRecording() Ok");
        Thread thread = new Thread(new Runnable() { // from class: com.netease.share.media.a.1

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private BufferedOutputStream f17568c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f17567b = false;
            private int d = -1;
            private int e = -1;

            /* JADX WARN: Removed duplicated region for block: B:56:0x00c8 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:58:? A[LOOP:0: B:12:0x0042->B:58:?, LOOP_END, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Log.d("AudioRecord", "audio record read thread start");
                if (!this.f17567b) {
                    try {
                        Process.setThreadPriority(-19);
                        this.f17568c = new BufferedOutputStream(new FileOutputStream(a.this.f17565c), 4096);
                        if (a.this.d == 2) {
                            this.f17568c.write("#!AMR\n".getBytes());
                        }
                        this.f17567b = true;
                    } catch (Exception e) {
                        e.printStackTrace();
                        this.d = 2;
                    }
                }
                while (true) {
                    if (a.this.p.get() || a.this.t == null || !this.f17567b) {
                        break;
                    }
                    int i = a.this.t.read(a.this.r, 0, a.this.r.length);
                    if (i > 0) {
                        a aVar = a.this;
                        aVar.a(aVar.r, i);
                        try {
                            a aVar2 = a.this;
                            aVar2.a(this.f17568c, aVar2.r, i);
                            a.this.u.addAndGet(i);
                            if (a.this.u.get() < a.this.f) {
                                this.d = 1;
                                this.e = a.this.e;
                                break;
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                            this.d = 2;
                            com.netease.nimlib.log.c.b.a.d("AudioRecord", "processAudio Throwable:" + th, th);
                        }
                    } else if (i == -3) {
                        this.d = 2;
                        break;
                    } else if (a.this.u.get() < a.this.f) {
                    }
                }
                BufferedOutputStream bufferedOutputStream = this.f17568c;
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.flush();
                        this.f17568c.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                if (!a.this.p.get()) {
                    a.this.x.post(new Runnable() { // from class: com.netease.share.media.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                a.this.b();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    });
                    if (this.d != -1 && a.this.y != null) {
                        a.this.x.post(new Runnable() { // from class: com.netease.share.media.a.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (a.this.y != null) {
                                    a.this.y.onInfo(a.this.w, AnonymousClass1.this.d, AnonymousClass1.this.e);
                                }
                            }
                        });
                    }
                }
                Log.d("AudioRecord", "audio record read thread stop");
            }
        });
        this.v = thread;
        thread.start();
        this.o.set(3);
        return true;
    }

    public int d() {
        AtomicLong atomicLong = this.u;
        if (atomicLong == null) {
            return 0;
        }
        return (int) (((atomicLong.get() * 8) * 1000) / ((long) ((this.l * this.j) * this.k)));
    }

    public int a() {
        if (this.o.get() == 3) {
            int i = this.n;
            this.n = 0;
            return i;
        }
        this.n = 0;
        return 0;
    }

    public synchronized void b() throws IllegalStateException {
        Log.d("AudioRecord", "stopRecording() called");
        this.p.set(true);
        if (this.o.get() != 5) {
            int andSet = this.o.getAndSet(5);
            if (andSet != 2 && andSet != 3) {
                this.o.set(1);
            } else {
                j();
                k();
            }
        } else {
            throw new IllegalStateException("stopRecording() called on illegal state");
        }
    }

    public void a(int i) {
        this.m = i;
    }

    public void a(c cVar) {
        this.y = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(OutputStream outputStream, byte[] bArr, int i) throws IOException {
        int iA = AudioProcessModule.a(bArr, i, this.s);
        if (iA > 0) {
            outputStream.write(this.s, 0, iA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr, int i) {
        int i2 = 0;
        if (this.j != 16) {
            while (i2 < i) {
                byte b2 = bArr[i2];
                if (b2 > this.n) {
                    this.n = b2;
                }
                i2++;
            }
            return;
        }
        while (i2 < i / 2) {
            int i3 = i2 * 2;
            short s = (short) ((bArr[i3 + 1] << 8) | bArr[i3]);
            if (s > this.n) {
                this.n = s;
            }
            i2++;
        }
    }
}
