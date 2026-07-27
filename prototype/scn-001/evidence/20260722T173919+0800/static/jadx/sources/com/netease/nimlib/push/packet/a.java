package com.netease.nimlib.push.packet;

import com.netease.nimlib.push.packet.b.b;
import com.netease.nimlib.v2.e;
import com.netease.nimlib.v2.f;
import com.netease.nimlib.v2.g;

/* JADX INFO: loaded from: classes4.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f16038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f16039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f16040c;
    private byte d;
    private int e;
    private String f;
    private boolean g;
    private long h;
    private int i;

    public a() {
        this.i = 200;
        this.e = 0;
    }

    public a a() {
        a aVar = new a();
        aVar.f16038a = this.f16038a;
        aVar.f16039b = this.f16039b;
        aVar.f16040c = this.f16040c;
        aVar.d = this.d;
        aVar.e = this.e;
        aVar.i = this.i;
        aVar.f = this.f;
        aVar.h = this.h;
        aVar.g = this.g;
        return aVar;
    }

    public void b() {
        this.i = 200;
        this.d = (byte) 0;
        this.e = 0;
    }

    public boolean c() {
        return this.g || f.a((int) this.f16038a);
    }

    public boolean d() {
        return (this.d & 1) != 0;
    }

    public boolean e() {
        return (this.d & 2) != 0;
    }

    public void f() {
        this.d = (byte) (this.d | 1);
    }

    public void g() {
        this.d = (byte) (this.d | 2);
    }

    public void h() {
        this.d = (byte) (this.d & (-2));
    }

    public int i() {
        return e() ? 7 : 5;
    }

    public byte j() {
        return this.f16038a;
    }

    public byte k() {
        return this.f16039b;
    }

    public short l() {
        return this.f16040c;
    }

    public int m() {
        return this.i;
    }

    public byte n() {
        return this.d;
    }

    public int o() {
        return this.e;
    }

    public String p() {
        return this.f;
    }

    public long q() {
        return this.h;
    }

    public String toString() {
        return ("PacketHeader [SID " + ((int) this.f16038a) + " , CID " + ((int) this.f16039b) + " , SER " + ((int) this.f16040c) + " , RES " + this.i + " , TAG " + ((int) this.d) + " , LEN " + o() + " , V2 " + this.g) + "]";
    }

    public a(byte b2, byte b3) {
        this(b2, b3, false);
    }

    public void b(int i) {
        this.e = i;
    }

    public a(byte b2, byte b3, boolean z) {
        this.f16038a = b2;
        this.f16039b = b3;
        this.i = 200;
        this.e = 0;
        this.g = z;
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(com.netease.nimlib.push.packet.c.b bVar) {
        bVar.b(this.e);
        bVar.a(this.f16038a);
        bVar.a(this.f16039b);
        bVar.a(this.f16040c);
        bVar.a(this.d);
        if (e()) {
            if (c()) {
                bVar.a(e.b(this.i));
            } else {
                bVar.a((short) this.i);
            }
        }
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(com.netease.nimlib.push.packet.c.f fVar) {
        this.e = fVar.g();
        this.f16038a = fVar.c();
        this.f16039b = fVar.c();
        this.f16040c = fVar.j();
        this.d = fVar.c();
        if (e()) {
            short sJ = fVar.j();
            if (c()) {
                this.i = g.a(sJ);
            } else {
                this.i = sJ;
            }
        }
    }

    public void a(short s) {
        this.f16040c = s;
    }

    public void a(int i) {
        this.i = i;
        g();
    }

    public void a(String str) {
        this.f = str;
    }

    public void a(long j) {
        this.h = j;
    }

    public void a(boolean z) {
        this.g = z;
    }
}
