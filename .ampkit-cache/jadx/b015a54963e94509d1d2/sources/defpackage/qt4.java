package defpackage;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import defpackage.m55;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class qt4 implements Handler.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m55 f25706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m55 f25707c;
    public jx4 d;
    public MediaMuxer e;
    public vt4 f;
    public boolean j;
    public boolean k;
    public boolean m;
    public j65 n;
    public Handler o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25705a = qt4.class.getSimpleName();
    public int g = -1;
    public int h = -1;
    public boolean i = false;
    public boolean l = false;

    public qt4(String str, z35 z35Var) {
        this.m = false;
        this.m = z35Var.d();
        int iC = z35Var.c();
        int iA = z35Var.a();
        MediaCodec mediaCodecC = fx4.c(iC, iA, fx4.a(), z35Var.i(), z35Var.b());
        Log.i("VideoRecorder", "h264Codec = " + mediaCodecC);
        this.f25706b = new m55(mediaCodecC, new z25(((iC * iA) * 3) / 2), new wo4(iC, iA, fx4.a()), new a());
        if (this.m) {
            int minBufferSize = AudioRecord.getMinBufferSize(z35Var.g(), z35Var.h(), 2);
            this.f25707c = new m55(fx4.b(minBufferSize, z35Var.g(), z35Var.e(), z35Var.f()), new z25(minBufferSize), new gp4(), new c());
            this.d = new jx4(new AudioRecord(1, z35Var.g(), z35Var.h(), 2, minBufferSize), minBufferSize, this.f25707c);
            this.f = new vt4(minBufferSize, z35Var.g(), z35Var.e(), 2);
        }
        this.e = new MediaMuxer(str, 0);
        this.o = new Handler(Looper.getMainLooper(), this);
    }

    public static void a(qt4 qt4Var) {
        synchronized (qt4Var) {
            if (!qt4Var.i && qt4Var.l) {
                if (qt4Var.m) {
                    if (qt4Var.h != -1 && qt4Var.g != -1) {
                        qt4Var.e.start();
                        qt4Var.i = true;
                        qt4Var.notifyAll();
                        Message messageObtainMessage = qt4Var.o.obtainMessage();
                        messageObtainMessage.what = 33;
                        messageObtainMessage.arg1 = 1;
                        qt4Var.o.sendMessage(messageObtainMessage);
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    while (true) {
                        try {
                            qt4Var.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        if (!qt4Var.l || (qt4Var.h != -1 && qt4Var.g != -1)) {
                            break;
                        }
                    }
                    Log.i("VideoRecorder", "wait... " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } else if (qt4Var.g != -1) {
                    qt4Var.e.start();
                    qt4Var.i = true;
                    qt4Var.notifyAll();
                    Message messageObtainMessage2 = qt4Var.o.obtainMessage();
                    messageObtainMessage2.what = 33;
                    messageObtainMessage2.arg1 = 1;
                    qt4Var.o.sendMessage(messageObtainMessage2);
                } else {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    while (true) {
                        qt4Var.wait();
                        if (!qt4Var.l) {
                            break;
                        }
                        break;
                        break;
                    }
                    Log.i("VideoRecorder", "wait... " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                }
            }
        }
    }

    public static void c(qt4 qt4Var) {
        synchronized (qt4Var) {
            if (qt4Var.i) {
                if (qt4Var.m) {
                    if (qt4Var.j && qt4Var.k) {
                        qt4Var.e.stop();
                        qt4Var.e.release();
                        qt4Var.i = false;
                        qt4Var.e = null;
                        Log.i("VideoRecorder", "mp4recorder release...");
                        Message messageObtainMessage = qt4Var.o.obtainMessage();
                        messageObtainMessage.what = 33;
                        messageObtainMessage.arg1 = 2;
                        qt4Var.o.sendMessage(messageObtainMessage);
                    }
                } else if (qt4Var.j) {
                    qt4Var.e.stop();
                    qt4Var.e.release();
                    qt4Var.i = false;
                    qt4Var.e = null;
                    Log.i("VideoRecorder", "mp4recorder release...");
                    Message messageObtainMessage2 = qt4Var.o.obtainMessage();
                    messageObtainMessage2.what = 33;
                    messageObtainMessage2.arg1 = 2;
                    qt4Var.o.sendMessage(messageObtainMessage2);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        j65 j65Var;
        if (message.what != 33) {
            return false;
        }
        int i = message.arg1;
        if (i == 1) {
            j65 j65Var2 = this.n;
            if (j65Var2 == null) {
                return false;
            }
            j65Var2.onRecorderStart();
            return false;
        }
        if (i != 2 || (j65Var = this.n) == null) {
            return false;
        }
        j65Var.onRecorderFinish();
        return false;
    }

    public class a implements m55.a {
        public a() {
        }

        @Override // m55.a
        public void a(MediaCodec mediaCodec) {
            qt4 qt4Var = qt4.this;
            qt4Var.g = qt4Var.e.addTrack(mediaCodec.getOutputFormat());
            StringBuilder sbA = ko4.a("Init h264Track... ");
            sbA.append(qt4.this.g);
            Log.i("VideoRecorder", sbA.toString());
            qt4.a(qt4.this);
        }

        @Override // m55.a
        public void b() {
            qt4.this.j = true;
            qt4.c(qt4.this);
        }

        @Override // m55.a
        public void c(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
            if ((bufferInfo.flags & 2) != 0) {
                bufferInfo.size = 0;
            }
            if (bufferInfo.size != 0) {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                try {
                    qt4 qt4Var = qt4.this;
                    qt4Var.e.writeSampleData(qt4Var.g, byteBuffer, bufferInfo);
                } catch (Exception e) {
                    String str = qt4.this.f25705a;
                    StringBuilder sbA = ko4.a("write video buffer error: ");
                    sbA.append(e.getMessage());
                    Log.i(str, sbA.toString());
                }
            }
        }

        @Override // m55.a
        public void b(MediaCodec mediaCodec, byte[] bArr, int i) {
            mediaCodec.queueInputBuffer(i, 0, bArr.length, System.nanoTime() / 1000, 1);
        }

        @Override // m55.a
        public void a() {
            qt4.this.g = -1;
        }
    }

    public class c implements m55.a {
        public c() {
        }

        @Override // m55.a
        public void a(MediaCodec mediaCodec) {
            qt4 qt4Var = qt4.this;
            qt4Var.h = qt4Var.e.addTrack(mediaCodec.getOutputFormat());
            StringBuilder sbA = ko4.a("Init aacTrack... ");
            sbA.append(qt4.this.h);
            Log.i("VideoRecorder", sbA.toString());
            qt4.a(qt4.this);
        }

        @Override // m55.a
        public void b() {
            qt4.this.k = true;
            qt4.c(qt4.this);
        }

        @Override // m55.a
        public void c(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
            if ((bufferInfo.flags & 2) != 0) {
                bufferInfo.size = 0;
            }
            if (bufferInfo.size != 0) {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                try {
                    qt4 qt4Var = qt4.this;
                    qt4Var.e.writeSampleData(qt4Var.h, byteBuffer, bufferInfo);
                } catch (Exception e) {
                    String str = qt4.this.f25705a;
                    StringBuilder sbA = ko4.a("write audio buffer error: ");
                    sbA.append(e.getMessage());
                    Log.i(str, sbA.toString());
                }
            }
        }

        @Override // m55.a
        public void b(MediaCodec mediaCodec, byte[] bArr, int i) {
            int length = bArr.length;
            vt4 vt4Var = qt4.this.f;
            long j = vt4Var.f27211c;
            vt4Var.f27211c = 1 + j;
            mediaCodec.queueInputBuffer(i, 0, length, vt4Var.f27209a + (j * vt4Var.f27210b), 0);
        }

        @Override // m55.a
        public void a() {
            qt4 qt4Var = qt4.this;
            qt4Var.h = -1;
            vt4 vt4Var = qt4Var.f;
            vt4Var.getClass();
            vt4Var.f27209a = System.nanoTime() / 1000;
            vt4Var.f27211c = 0L;
        }
    }
}
