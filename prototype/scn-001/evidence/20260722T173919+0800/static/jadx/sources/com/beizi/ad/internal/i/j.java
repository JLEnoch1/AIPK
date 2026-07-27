package com.beizi.ad.internal.i;

import android.text.TextUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f6705a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6707c;

    private class a implements Callable<Boolean> {
        private a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            return Boolean.valueOf(j.this.a());
        }
    }

    j(String str, int i) {
        this.f6706b = (String) k.a(str);
        this.f6707c = i;
    }

    private String b() {
        String strB = com.beizi.ad.lance.a.b.b("aHR0cDovLyVzOiVkLyVz");
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return String.format(Locale.US, strB, this.f6706b, Integer.valueOf(this.f6707c), "ping");
    }

    boolean a(int i, int i2) {
        k.a(i >= 1);
        k.a(i2 > 0);
        int i3 = 0;
        while (i3 < i) {
            if (((Boolean) this.f6705a.submit(new a()).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        return false;
    }

    boolean a(String str) {
        return "ping".equals(str);
    }

    void a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() throws m {
        h hVar = new h(b());
        try {
            byte[] bytes = "ping ok".getBytes();
            hVar.a(0);
            byte[] bArr = new byte[bytes.length];
            hVar.a(bArr);
            return Arrays.equals(bytes, bArr);
        } catch (m unused) {
            return false;
        } finally {
            hVar.b();
        }
    }
}
