package com.netease.nimlib.push.net;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.biz.d.a;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.d.g;
import com.netease.nimlib.push.a.c.f;
import com.netease.nimlib.push.net.d;
import com.netease.nimlib.push.packet.symmetry.SymmetryType;
import com.netease.nimlib.sdk.NimHandshakeType;
import java.nio.ByteBuffer;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f16005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16006c;
    private a.C0542a d;
    private com.netease.nimlib.push.packet.asymmetric.b e;
    private c f;
    private d g;
    private d.b h;
    private String i;
    private boolean j = false;
    private com.netease.nimlib.push.net.lbs.b k;

    /* JADX INFO: renamed from: com.netease.nimlib.push.net.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16007a;

        static {
            int[] iArr = new int[SymmetryType.values().length];
            f16007a = iArr;
            try {
                iArr[SymmetryType.RC4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16007a[SymmetryType.AES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16007a[SymmetryType.SM4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f16009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.netease.nimlib.push.packet.symmetry.c f16010c;
        private final com.netease.nimlib.push.packet.symmetry.c d;
        private final SymmetryType e;

        a(SymmetryType symmetryType) {
            this.e = symmetryType;
            byte[] bArrA = com.netease.nimlib.push.packet.symmetry.d.a(symmetryType);
            this.f16009b = bArrA;
            this.f16010c = com.netease.nimlib.push.packet.symmetry.d.a(symmetryType, bArrA);
            this.d = com.netease.nimlib.push.packet.symmetry.d.b(symmetryType, bArrA);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
            byte[] bArrB = this.f16010c.b(bVar.b().array(), 0, bVar.a());
            if (bArrB == null) {
                return bVar;
            }
            com.netease.nimlib.push.packet.c.b bVar2 = new com.netease.nimlib.push.packet.c.b();
            bVar2.a(com.netease.nimlib.push.packet.c.d.a(bArrB.length));
            bVar2.a(bArrB);
            return bVar2;
        }

        public byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArrC = this.d.c(bArr, i, i2);
            return bArrC == null ? bArr : bArrC;
        }
    }

    public interface b {
        void a();

        void a(a.C0542a c0542a, boolean z);
    }

    public e(Context context, d.b bVar, String str, b bVar2) {
        this.f16004a = context.getApplicationContext();
        this.f16005b = bVar2;
        this.h = bVar;
        this.i = str;
        a(g.n() == NimHandshakeType.V0);
    }

    private com.netease.nimlib.push.packet.c.b c(a.C0542a c0542a) {
        if (this.f16006c) {
            return this.f.a(c0542a, false);
        }
        this.f16006c = true;
        this.d = c0542a;
        return this.f.a(this.f.a(c0542a), true);
    }

    private com.netease.nimlib.push.packet.c.b b(a.C0542a c0542a) {
        if (this.f16006c) {
            return this.f.a(c0542a, false);
        }
        this.f16006c = true;
        this.d = c0542a;
        return this.f.b(c0542a);
    }

    private class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f16015b;
        private int d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f16016c = new byte[4];
        private int e = 0;
        private int f = 0;

        d(a aVar) {
            this.f16015b = aVar;
            a();
        }

        private byte[] b(ByteBuffer byteBuffer) throws com.netease.nimlib.push.packet.c.g {
            if (this.d <= 5) {
                if (byteBuffer.remaining() < 4) {
                    return null;
                }
                byteBuffer.get(this.f16016c);
                com.netease.nimlib.push.net.a.c.b().a(this.f16016c);
                this.f16015b.a(this.f16016c, 0, 4);
                int iA = com.netease.nimlib.push.packet.c.d.a(this.f16016c);
                this.d = iA;
                if (iA <= 5) {
                    a();
                    throw new com.netease.nimlib.push.packet.c.g();
                }
                this.d = iA + com.netease.nimlib.push.packet.c.d.b(iA);
            }
            com.netease.nimlib.log.c.b.a.b("core", String.format("received packetSize: %d, readableBytes: %d", Integer.valueOf(this.d), Integer.valueOf(byteBuffer.remaining())));
            int i = this.d - 4;
            if (byteBuffer.remaining() < i) {
                return null;
            }
            byte[] bArr = new byte[this.d];
            System.arraycopy(this.f16016c, 0, bArr, 0, 4);
            byteBuffer.get(bArr, 4, i);
            com.netease.nimlib.push.net.a.c.b().a(this.d, bArr);
            this.f16015b.a(bArr, 4, i);
            com.netease.nimlib.push.net.a.c.b().b(this.d, bArr);
            a();
            return bArr;
        }

        private byte[] c(ByteBuffer byteBuffer) {
            if (this.d <= 17) {
                if (byteBuffer.remaining() < 4) {
                    return null;
                }
                byteBuffer.get(this.f16016c);
                int iA = com.netease.nimlib.push.packet.c.d.a(this.f16016c);
                this.f = iA;
                int length = com.netease.nimlib.push.packet.c.d.a(iA).length;
                this.e = length;
                int i = length + this.f;
                this.d = i;
                if (i < 17) {
                    a();
                    throw new com.netease.nimlib.push.packet.c.g();
                }
            }
            com.netease.nimlib.log.c.b.a.b("core", String.format("received packetSize: %d, readableBytes: %d", Integer.valueOf(this.d), Integer.valueOf(byteBuffer.remaining())));
            if (byteBuffer.remaining() < this.d - 4) {
                return null;
            }
            byte[] bArr = new byte[this.f];
            byte[] bArr2 = this.f16016c;
            int i2 = this.e;
            System.arraycopy(bArr2, i2, bArr, 0, 4 - i2);
            byteBuffer.get(bArr, 4 - this.e, this.d - 4);
            byte[] bArrA = this.f16015b.a(bArr, 0, this.f);
            a();
            return bArrA;
        }

        void a() {
            this.d = -1;
            this.e = 0;
            this.f = 0;
        }

        byte[] a(ByteBuffer byteBuffer) {
            if (AnonymousClass1.f16007a[this.f16015b.e.ordinal()] != 1) {
                return c(byteBuffer);
            }
            return b(byteBuffer);
        }
    }

    public void a(com.netease.nimlib.push.net.lbs.b bVar) {
        this.k = bVar;
    }

    private class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f16012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PublicKey f16013c;
        private final int d;

        public c(a aVar, PublicKey publicKey, int i) {
            this.f16012b = aVar;
            this.f16013c = publicKey;
            this.d = i;
        }

        private byte[] c(a.C0542a c0542a) {
            if (c0542a == null) {
                return null;
            }
            com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
            bVar.b(this.f16012b.f16009b);
            bVar.a(e.this.a(c0542a, false).b());
            return com.netease.nimlib.push.packet.asymmetric.d.a(this.f16013c, bVar.b().array(), 0, bVar.a());
        }

        private byte[] d(a.C0542a c0542a) {
            if (c0542a == null) {
                return null;
            }
            com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a((Integer) 0, this.f16012b.f16009b);
            bVar.a(cVar);
            bVar.a(e.this.a(c0542a, false).b());
            return e.this.e.g().a(this.f16013c, bVar.b().array(), 0, bVar.a());
        }

        public a.C0542a a(a.C0542a c0542a) {
            try {
                com.netease.nimlib.push.a.b.a aVar = new com.netease.nimlib.push.a.b.a(this.d, c(c0542a));
                return new a.C0542a(aVar.i(), aVar.a().b());
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.c("core", "pack first pack error", th);
                throw th;
            }
        }

        public com.netease.nimlib.push.packet.c.b b(a.C0542a c0542a) {
            com.netease.nimlib.push.a.b.e eVar = new com.netease.nimlib.push.a.b.e(a(), d(c0542a));
            com.netease.nimlib.push.packet.c.b bVarA = e.this.a(new a.C0542a(eVar.i(), eVar.a().b()), true);
            if (c0542a != null) {
                e.this.a("sendNew " + c0542a.f14429a);
            }
            return bVarA;
        }

        public com.netease.nimlib.push.packet.c.b a(a.C0542a c0542a, boolean z) {
            com.netease.nimlib.push.packet.c.b bVarA = e.this.a(c0542a, true);
            e.this.a("send " + c0542a.f14429a);
            return !z ? this.f16012b.a(bVarA) : bVarA;
        }

        private com.netease.nimlib.push.packet.b.c a() {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a(0, 100206);
            cVar.a(1, com.netease.nimlib.c.n() ? 1 : 0);
            cVar.a(2, e.this.e.f());
            cVar.a(3, e.this.e.a().getValue());
            cVar.a(4, e.this.e.b().getValue());
            cVar.a(7, 0);
            cVar.a(8, TextUtils.isEmpty(e.this.i) ? com.netease.nimlib.c.d() : e.this.i);
            return cVar;
        }
    }

    private void a(boolean z) {
        this.f = null;
        this.g = null;
        this.f16006c = false;
        this.j = z;
    }

    public void b() {
        d dVar = this.g;
        if (dVar != null) {
            dVar.a();
        }
    }

    private void b(a.C0543a c0543a) {
        com.netease.nimlib.push.a.c.a aVar = new com.netease.nimlib.push.a.c.a();
        aVar.a(c0543a.f14604a);
        int iR = aVar.r();
        try {
            if (iR == 201) {
                aVar.a(c0543a.f14605b);
                this.e.a(aVar.a(), aVar.b(), aVar.c());
                a(false);
                com.netease.nimlib.log.c.b.a.d("core", "public key updated to: " + aVar.a());
                b bVar = this.f16005b;
                if (bVar != null) {
                    bVar.a(this.d, true);
                }
            } else if (iR != 200) {
                com.netease.nimlib.log.c.b.a.d("core", "Handshake fail[code=" + aVar.j().m() + "]");
                this.e.j();
                b bVar2 = this.f16005b;
                if (bVar2 != null) {
                    bVar2.a();
                }
            } else {
                b bVar3 = this.f16005b;
                if (bVar3 != null) {
                    bVar3.a(this.d, false);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.d = null;
    }

    public void a() {
        com.netease.nimlib.push.packet.asymmetric.b bVarA = com.netease.nimlib.push.packet.asymmetric.b.a(this.f16004a);
        this.e = bVarA;
        this.f16006c = false;
        if (this.j) {
            bVarA.d();
            a aVar = new a(this.e.b());
            this.f = new c(aVar, this.e.e(), this.e.f());
            this.g = new d(aVar);
            return;
        }
        bVarA.c();
        a aVar2 = new a(SymmetryType.RC4);
        this.f = new c(aVar2, this.e.h(), this.e.i());
        this.g = new d(aVar2);
    }

    public final com.netease.nimlib.push.packet.c.b a(a.C0542a c0542a) {
        if (this.j) {
            return b(c0542a);
        }
        return c(c0542a);
    }

    public final a.C0543a a(ByteBuffer byteBuffer) throws com.netease.nimlib.push.packet.c.g {
        byte[] bArrA;
        d dVar = this.g;
        if (dVar == null || (bArrA = dVar.a(byteBuffer)) == null) {
            return null;
        }
        a.C0543a c0543aA = a(bArrA);
        if (c0543aA.f14604a.j() == 1) {
            byte bK = c0543aA.f14604a.k();
            if (bK == 5) {
                a(c0543aA);
                return null;
            }
            if (bK == 1) {
                b(c0543aA);
                return null;
            }
        }
        if (c0543aA.f14604a.l() < 0 || c0543aA.f14604a.n() < 0) {
            throw new com.netease.nimlib.push.packet.c.g("invalid headers, connection may be corrupted");
        }
        return c0543aA;
    }

    private void a(a.C0543a c0543a) {
        f fVar = new f();
        fVar.a(c0543a.f14604a);
        int iR = fVar.r();
        try {
            if (iR == 201) {
                fVar.a(c0543a.f14605b, this.e.a());
                this.e.g().a(fVar.a(), fVar.b(), fVar.c(), fVar.d());
                a(true);
                com.netease.nimlib.log.c.b.a.d("core", "public key updated to: " + fVar.a());
                b bVar = this.f16005b;
                if (bVar != null) {
                    bVar.a(this.d, true);
                }
            } else if (iR != 200) {
                com.netease.nimlib.log.c.b.a.d("core", "Handshake fail[code=" + fVar.j().m() + "]");
                this.e.j();
                b bVar2 = this.f16005b;
                if (bVar2 != null) {
                    bVar2.a();
                }
            } else {
                b bVar3 = this.f16005b;
                if (bVar3 != null) {
                    bVar3.a(this.d, false);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.d = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.netease.nimlib.push.packet.c.b a(a.C0542a c0542a, boolean z) {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        int iLimit = c0542a.f14430b.limit();
        ByteBuffer byteBufferA = c0542a.f14430b;
        if (z && iLimit >= 1024 && !c0542a.f14429a.d()) {
            byteBufferA = com.netease.nimlib.push.packet.c.e.a(c0542a.f14430b);
            iLimit = byteBufferA.limit();
            c0542a.f14429a.f();
        }
        com.netease.nimlib.push.packet.a aVar = c0542a.f14429a;
        aVar.b(aVar.i() + iLimit);
        bVar.a(c0542a.f14429a);
        bVar.a(byteBufferA);
        return bVar;
    }

    private a.C0543a a(byte[] bArr) {
        com.netease.nimlib.push.packet.c.f fVar = new com.netease.nimlib.push.packet.c.f(bArr);
        com.netease.nimlib.push.packet.a aVar = new com.netease.nimlib.push.packet.a();
        fVar.a(aVar);
        a("received " + aVar);
        if (aVar.d()) {
            com.netease.nimlib.push.packet.c.f fVar2 = new com.netease.nimlib.push.packet.c.f(com.netease.nimlib.push.packet.c.e.a(fVar));
            aVar.h();
            fVar = fVar2;
        }
        a.C0543a c0543a = new a.C0543a();
        c0543a.f14604a = aVar;
        c0543a.f14605b = fVar;
        return c0543a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.netease.nimlib.push.net.d.a(str, this.h);
    }
}
