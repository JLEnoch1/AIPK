package com.beizi.ad.internal.i;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes2.dex */
class e extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f6684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.beizi.ad.internal.i.a.b f6685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f6686c;

    public e(h hVar, com.beizi.ad.internal.i.a.b bVar) {
        super(hVar, bVar);
        this.f6685b = bVar;
        this.f6684a = hVar;
    }

    private String b(d dVar) throws m, IOException {
        String strC = this.f6684a.c();
        boolean z = !TextUtils.isEmpty(strC);
        int iA = this.f6685b.d() ? this.f6685b.a() : this.f6684a.a();
        boolean z2 = iA >= 0;
        boolean z3 = dVar.f6683c;
        long j = iA;
        if (z3) {
            j -= dVar.f6682b;
        }
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f6683c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? String.format("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z4 ? String.format("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.f6682b), Integer.valueOf(iA - 1), Integer.valueOf(iA)) : "");
        sb.append(z ? String.format("Content-Type: %s\n", strC) : "");
        sb.append("\n");
        return sb.toString();
    }

    public void a(b bVar) {
        this.f6686c = bVar;
    }

    public void a(d dVar, Socket socket) throws m, IOException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(b(dVar).getBytes("UTF-8"));
        long j = dVar.f6682b;
        if (a(dVar)) {
            a(bufferedOutputStream, j);
        } else {
            b(bufferedOutputStream, j);
        }
    }

    private boolean a(d dVar) throws m {
        int iA = this.f6684a.a();
        return ((iA > 0) && dVar.f6683c && ((float) dVar.f6682b) > ((float) this.f6685b.a()) + (((float) iA) * 0.2f)) ? false : true;
    }

    private void a(OutputStream outputStream, long j) throws m, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int iA = a(bArr, j, 8192);
            if (iA != -1) {
                outputStream.write(bArr, 0, iA);
                j += (long) iA;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    private void b(OutputStream outputStream, long j) throws m, IOException {
        h hVar = new h(this.f6684a);
        try {
            hVar.a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int iA = hVar.a(bArr);
                if (iA != -1) {
                    outputStream.write(bArr, 0, iA);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            hVar.b();
        }
    }

    @Override // com.beizi.ad.internal.i.l
    protected void a(int i) {
        b bVar = this.f6686c;
        if (bVar != null) {
            bVar.a(this.f6685b.f6670a, this.f6684a.d(), i);
        }
    }
}
