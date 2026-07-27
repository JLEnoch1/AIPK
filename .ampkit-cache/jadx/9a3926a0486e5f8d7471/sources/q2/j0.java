package q2;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f13007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f13008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f13009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f13010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f13011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f13012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InetSocketAddress f13013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f13014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f13015n;

    public static final class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public j0() {
        this(2000);
    }

    @Override // q2.l
    public long b(o oVar) throws a {
        DatagramSocket datagramSocket;
        Uri uri = oVar.f13022a;
        this.f13009h = uri;
        String host = uri.getHost();
        int port = this.f13009h.getPort();
        s(oVar);
        try {
            this.f13012k = InetAddress.getByName(host);
            this.f13013l = new InetSocketAddress(this.f13012k, port);
            if (this.f13012k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f13013l);
                this.f13011j = multicastSocket;
                multicastSocket.joinGroup(this.f13012k);
                datagramSocket = this.f13011j;
            } else {
                datagramSocket = new DatagramSocket(this.f13013l);
            }
            this.f13010i = datagramSocket;
            try {
                this.f13010i.setSoTimeout(this.f13006e);
                this.f13014m = true;
                t(oVar);
                return -1L;
            } catch (SocketException e6) {
                throw new a(e6);
            }
        } catch (IOException e7) {
            throw new a(e7);
        }
    }

    @Override // q2.l
    public void close() {
        this.f13009h = null;
        MulticastSocket multicastSocket = this.f13011j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f13012k);
            } catch (IOException unused) {
            }
            this.f13011j = null;
        }
        DatagramSocket datagramSocket = this.f13010i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f13010i = null;
        }
        this.f13012k = null;
        this.f13013l = null;
        this.f13015n = 0;
        if (this.f13014m) {
            this.f13014m = false;
            r();
        }
    }

    @Override // q2.l
    public Uri k() {
        return this.f13009h;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws a {
        if (i7 == 0) {
            return 0;
        }
        if (this.f13015n == 0) {
            try {
                this.f13010i.receive(this.f13008g);
                int length = this.f13008g.getLength();
                this.f13015n = length;
                q(length);
            } catch (IOException e6) {
                throw new a(e6);
            }
        }
        int length2 = this.f13008g.getLength();
        int i8 = this.f13015n;
        int iMin = Math.min(i8, i7);
        System.arraycopy(this.f13007f, length2 - i8, bArr, i6, iMin);
        this.f13015n -= iMin;
        return iMin;
    }

    public j0(int i6) {
        this(i6, 8000);
    }

    public j0(int i6, int i7) {
        super(true);
        this.f13006e = i7;
        byte[] bArr = new byte[i6];
        this.f13007f = bArr;
        this.f13008g = new DatagramPacket(bArr, 0, i6);
    }
}
