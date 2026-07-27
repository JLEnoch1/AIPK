package com.netease.nimlib.ipc.a;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.netease.nimlib.biz.e.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: com.netease.nimlib.ipc.a.d.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            d dVarA = b.a(parcel);
            if (dVarA != null) {
                dVarA.d.flip();
            }
            return dVarA;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i) {
            return new d[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f15216c;
    private ByteBuffer d;
    private boolean e;
    private int f;
    private long g;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicInteger f15217a = new AtomicInteger(0);

        public static int a() {
            return f15217a.incrementAndGet();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        b.a(parcel, this);
    }

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int g() {
        return this.d.remaining();
    }

    public ByteBuffer c() {
        return this.d;
    }

    public boolean d() {
        return this.e;
    }

    public int e() {
        return this.f15215b;
    }

    public long f() {
        return this.g;
    }

    public d(com.netease.nimlib.biz.d.a aVar) throws Exception {
        this.f15214a = a.a();
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        aVar.i().a(bVar);
        this.f15216c = bVar.b();
        com.netease.nimlib.push.packet.c.b bVarA = aVar.a();
        if (bVarA != null) {
            this.d = bVarA.b();
        } else {
            this.d = ByteBuffer.allocate(0);
        }
        this.f15215b = aVar.k();
        this.e = aVar.l();
    }

    public com.netease.nimlib.push.packet.a b() {
        if (this.f15216c == null) {
            return null;
        }
        com.netease.nimlib.push.packet.a aVar = new com.netease.nimlib.push.packet.a();
        aVar.a(new com.netease.nimlib.push.packet.c.f(this.f15216c));
        return aVar;
    }

    public List<d> a() {
        return b.a(this);
    }

    public void a(com.netease.nimlib.push.packet.c.b bVar) {
        if (bVar != null) {
            this.d = bVar.b();
        } else {
            this.d = ByteBuffer.allocate(0);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseArray<d> f15218a = new SparseArray<>();

        static List<d> a(d dVar) {
            dVar.f = dVar.g();
            int i = ((dVar.f - 1) / 131072) + 1;
            ArrayList arrayList = new ArrayList(i);
            arrayList.add(dVar);
            for (int i2 = 1; i2 < i; i2++) {
                d dVar2 = new d();
                dVar2.f15214a = dVar.f15214a;
                dVar2.f15215b = dVar.f15215b;
                dVar2.g = dVar.g;
                dVar2.d = dVar.d.duplicate();
                dVar2.d.position(dVar.d.position() + (i2 * 131072));
                dVar2.e = dVar.e;
                arrayList.add(dVar2);
            }
            return arrayList;
        }

        static d b(Parcel parcel) {
            d dVar = new d();
            dVar.f15214a = parcel.readInt();
            dVar.f15215b = parcel.readInt();
            dVar.g = parcel.readLong();
            if (parcel.readInt() > 0) {
                dVar.f15216c = ByteBuffer.wrap(parcel.createByteArray());
            }
            dVar.f = parcel.readInt();
            int i = parcel.readInt();
            if (i > 0) {
                byte[] bArrCreateByteArray = parcel.createByteArray();
                if (dVar.f <= 0) {
                    dVar.d = ByteBuffer.wrap(bArrCreateByteArray, 0, i);
                } else if (dVar.f == i) {
                    dVar.d = ByteBuffer.wrap(bArrCreateByteArray);
                    dVar.d.position(i);
                } else {
                    dVar.d = ByteBuffer.allocate(dVar.f);
                    dVar.d.put(bArrCreateByteArray);
                }
            } else {
                dVar.d = ByteBuffer.allocate(0);
            }
            dVar.e = parcel.readInt() > 0;
            return dVar;
        }

        static d a(Parcel parcel) {
            d dVarB = b(parcel);
            if (b(dVarB)) {
                return dVarB;
            }
            if (dVarB.f > 0) {
                f15218a.put(dVarB.f15214a, dVarB);
                return null;
            }
            d dVar = f15218a.get(dVarB.f15214a);
            if (dVar == null) {
                return null;
            }
            dVar.d.put(dVarB.d);
            if (!b(dVar)) {
                return null;
            }
            f15218a.remove(dVar.f15214a);
            return dVar;
        }

        private static boolean b(d dVar) {
            return dVar.d.capacity() == 0 || (dVar.f > 0 && dVar.d.position() == dVar.f);
        }

        static void a(Parcel parcel, d dVar) {
            parcel.writeInt(dVar.f15214a);
            parcel.writeInt(dVar.f15215b);
            parcel.writeLong(dVar.g);
            if (dVar.f15216c != null && dVar.f15216c.remaining() > 0) {
                parcel.writeInt(dVar.f15216c.limit());
                parcel.writeByteArray(dVar.f15216c.array(), 0, dVar.f15216c.limit());
            } else {
                parcel.writeInt(0);
            }
            parcel.writeInt(dVar.f);
            if (dVar.d.remaining() > 0) {
                int iMin = Math.min(dVar.d.remaining(), 131072);
                parcel.writeInt(iMin);
                parcel.writeByteArray(dVar.d.array(), dVar.d.position(), iMin);
            } else {
                parcel.writeInt(0);
            }
            parcel.writeInt(dVar.e ? 1 : 0);
        }
    }

    public d(a.C0543a c0543a) {
        this.f15214a = a.a();
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        c0543a.f14604a.a(bVar);
        this.f15216c = bVar.b();
        com.netease.nimlib.push.packet.c.f fVar = c0543a.f14605b;
        if (fVar != null) {
            this.d = fVar.b();
        } else {
            this.d = ByteBuffer.allocate(0);
        }
        this.f15215b = c0543a.f14606c;
        this.g = c0543a.f14604a.q();
    }
}
