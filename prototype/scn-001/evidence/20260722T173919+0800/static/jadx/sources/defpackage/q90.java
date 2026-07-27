package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import freemarker.template.utility.UndeclaredThrowableException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
class q90 {
    private static final rz1 f = rz1.j("freemarker.debug.server");
    private static final Random g = new SecureRandom();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f25481a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Serializable f25483c;
    private ServerSocket e;
    private boolean d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25482b = rd3.a("freemarker.debug.port", 7011).intValue();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q90.this.g();
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Socket f25485a;

        b(Socket socket) {
            this.f25485a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(this.f25485a.getOutputStream());
                ObjectInputStream objectInputStream = new ObjectInputStream(this.f25485a.getInputStream());
                byte[] bArr = new byte[512];
                q90.g.nextBytes(bArr);
                objectOutputStream.writeInt(MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM);
                objectOutputStream.writeObject(bArr);
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                messageDigest.update(q90.this.f25481a);
                messageDigest.update(bArr);
                if (Arrays.equals((byte[]) objectInputStream.readObject(), messageDigest.digest())) {
                    objectOutputStream.writeObject(q90.this.f25483c);
                } else {
                    objectOutputStream.writeObject(null);
                }
            } catch (Exception e) {
                q90.f.z("Connection to " + this.f25485a.getInetAddress().getHostAddress() + " abruply broke", e);
            }
        }
    }

    public q90(Serializable serializable) {
        try {
            this.f25481a = rd3.c("freemarker.debug.password", "").getBytes("UTF-8");
            this.f25483c = serializable;
        } catch (UnsupportedEncodingException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            this.e = new ServerSocket(this.f25482b);
            while (!this.d) {
                new Thread(new b(this.e.accept())).start();
            }
        } catch (IOException e) {
            f.g("Debugger server shut down.", e);
        }
    }

    public void f() {
        new Thread(new a(), "FreeMarker Debugger Server Acceptor").start();
    }
}
