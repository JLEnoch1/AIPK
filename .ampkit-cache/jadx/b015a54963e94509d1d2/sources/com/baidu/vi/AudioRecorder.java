package com.baidu.vi;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public class AudioRecorder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    private static Handler f6152a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile AudioRecord f6153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6154c;
    private int d;
    private int e;
    private boolean f;
    private int g;
    private int h;
    private volatile boolean i = false;
    private Object j = new Object();
    private Thread k = new b(AudioRecorder.class.getSimpleName() + "-Record");

    static class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AudioRecorder audioRecorder = ((c) message.obj).f6156a;
            int i = message.what;
            if (i != 1) {
                if (i == 2 && audioRecorder.i) {
                    audioRecorder.onReadError();
                    return;
                }
                return;
            }
            if (audioRecorder.i) {
                c cVar = (c) message.obj;
                audioRecorder.onReadData(cVar.f6157b, cVar.f6158c);
            }
        }
    }

    class b extends Thread {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            AudioRecorder.this.f6153b.startRecording();
            int i = 0;
            while (AudioRecorder.this.i) {
                byte[] bArr = new byte[AudioRecorder.this.g];
                if (AudioRecorder.this.f6153b != null) {
                    i = AudioRecorder.this.f6153b.read(bArr, 0, AudioRecorder.this.g);
                }
                if (i == -3 || i == -2 || i == -1 || i == 0) {
                    AudioRecorder.this.a();
                } else {
                    AudioRecorder.this.a(bArr, i);
                }
            }
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        AudioRecorder f6156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte[] f6157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6158c;

        public c(AudioRecorder audioRecorder, byte[] bArr, int i) {
            this.f6156a = audioRecorder;
            this.f6157b = bArr;
            this.f6158c = i;
        }
    }

    public AudioRecorder(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f = true;
        if (i3 == 8) {
            this.e = 3;
        } else {
            this.e = 2;
        }
        if (i4 == 2) {
            this.d = 3;
        } else {
            this.d = 2;
        }
        this.f = i7 == 1;
        this.f6154c = i2;
        this.h = i5;
        this.g = i6;
    }

    native void onReadData(byte[] bArr, int i);

    native void onReadError();

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f) {
            c cVar = new c(this, null, 0);
            Handler handler = f6152a;
            handler.sendMessage(handler.obtainMessage(2, cVar));
        } else if (this.i) {
            onReadError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr, int i) {
        if (this.f) {
            c cVar = new c(this, bArr, i);
            Handler handler = f6152a;
            handler.sendMessage(handler.obtainMessage(1, cVar));
        } else if (this.i) {
            onReadData(bArr, i);
        }
    }
}
