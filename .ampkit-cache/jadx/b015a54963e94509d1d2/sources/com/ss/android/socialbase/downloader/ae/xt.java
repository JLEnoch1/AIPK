package com.ss.android.socialbase.downloader.ae;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import com.umeng.analytics.pro.bx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class xt implements Parcelable {
    public static final Parcelable.Creator<xt> CREATOR = new Parcelable.Creator<xt>() { // from class: com.ss.android.socialbase.downloader.ae.xt.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public xt createFromParcel(Parcel parcel) {
            return new xt(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public xt[] newArray(int i) {
            return new xt[i];
        }
    };
    private static final String j = "xt";
    private int ae;
    private com.ss.android.socialbase.downloader.ws.xt az;
    private long cw;
    private long g;
    private boolean jy;
    private long m;
    private List<xt> oq;
    private xt qv;
    private AtomicLong r;
    private AtomicInteger tl;
    private long up;
    private int vl;
    private AtomicBoolean ws;
    private int xt;

    public static class j {
        private long ae;
        private long cw;
        private int j;
        private int m;
        private long r;
        private xt tl;
        private long up;
        private long xt;

        public j(int i) {
            this.j = i;
        }

        public j cw(long j) {
            this.r = j;
            return this;
        }

        public j j(long j) {
            this.xt = j;
            return this;
        }

        public j r(long j) {
            this.up = j;
            return this;
        }

        public j up(long j) {
            this.ae = j;
            return this;
        }

        public j xt(long j) {
            this.cw = j;
            return this;
        }

        public j j(int i) {
            this.m = i;
            return this;
        }

        public j j(xt xtVar) {
            this.tl = xtVar;
            return this;
        }

        public xt j() {
            return new xt(this);
        }
    }

    public List<xt> ae() {
        return this.oq;
    }

    public long av() {
        return this.up;
    }

    public long az() {
        long jWs = ws() - this.cw;
        if (m()) {
            jWs = 0;
            for (int i = 0; i < this.oq.size(); i++) {
                xt xtVar = this.oq.get(i);
                if (xtVar != null) {
                    jWs += xtVar.ws() - xtVar.vl();
                }
            }
        }
        return jWs;
    }

    public boolean cw() {
        AtomicBoolean atomicBoolean = this.ws;
        if (atomicBoolean == null) {
            return false;
        }
        return atomicBoolean.get();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean g() {
        long j2 = this.cw;
        if (r()) {
            long j3 = this.g;
            if (j3 > this.cw) {
                j2 = j3;
            }
        }
        return ws() - j2 >= this.m;
    }

    public long i() {
        return this.m;
    }

    public ContentValues j() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(bx.d, Integer.valueOf(this.xt));
        contentValues.put("chunkIndex", Integer.valueOf(this.ae));
        contentValues.put("startOffset", Long.valueOf(this.cw));
        contentValues.put("curOffset", Long.valueOf(ws()));
        contentValues.put("endOffset", Long.valueOf(this.up));
        contentValues.put("chunkContentLen", Long.valueOf(this.m));
        contentValues.put("hostChunkIndex", Integer.valueOf(xt()));
        return contentValues;
    }

    public long jy() {
        AtomicLong atomicLong = this.r;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public boolean m() {
        List<xt> list = this.oq;
        return list != null && list.size() > 0;
    }

    public int mi() {
        return this.ae;
    }

    public long oq() {
        xt xtVar = this.qv;
        if (xtVar != null && xtVar.ae() != null) {
            int iIndexOf = this.qv.ae().indexOf(this);
            boolean z = false;
            for (int i = 0; i < this.qv.ae().size(); i++) {
                xt xtVar2 = this.qv.ae().get(i);
                if (xtVar2 != null) {
                    if (z) {
                        return xtVar2.ws();
                    }
                    if (iIndexOf == i) {
                        z = true;
                    }
                }
            }
        }
        return -1L;
    }

    public int qv() {
        return this.xt;
    }

    public boolean r() {
        return xt() == -1;
    }

    public boolean tl() {
        xt xtVar = this.qv;
        if (xtVar == null) {
            return true;
        }
        if (!xtVar.m()) {
            return false;
        }
        for (int i = 0; i < this.qv.ae().size(); i++) {
            xt xtVar2 = this.qv.ae().get(i);
            if (xtVar2 != null) {
                int iIndexOf = this.qv.ae().indexOf(this);
                if (iIndexOf > i && !xtVar2.g()) {
                    return false;
                }
                if (iIndexOf == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public xt up() {
        xt xtVar = !r() ? this.qv : this;
        if (xtVar == null || !xtVar.m()) {
            return null;
        }
        return xtVar.ae().get(0);
    }

    public long vl() {
        return this.cw;
    }

    public void w() {
        this.g = ws();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.xt);
        parcel.writeLong(this.cw);
        AtomicLong atomicLong = this.r;
        parcel.writeLong(atomicLong != null ? atomicLong.get() : 0L);
        parcel.writeLong(this.up);
        parcel.writeLong(this.m);
        parcel.writeInt(this.ae);
        AtomicInteger atomicInteger = this.tl;
        parcel.writeInt(atomicInteger != null ? atomicInteger.get() : -1);
    }

    public long ws() {
        if (!r() || !m()) {
            return jy();
        }
        long jJy = 0;
        for (int i = 0; i < this.oq.size(); i++) {
            xt xtVar = this.oq.get(i);
            if (xtVar != null) {
                if (!xtVar.g()) {
                    return xtVar.jy();
                }
                if (jJy < xtVar.jy()) {
                    jJy = xtVar.jy();
                }
            }
        }
        return jJy;
    }

    public int xt() {
        AtomicInteger atomicInteger = this.tl;
        if (atomicInteger == null) {
            return -1;
        }
        return atomicInteger.get();
    }

    private xt(j jVar) {
        if (jVar == null) {
            return;
        }
        this.xt = jVar.j;
        this.cw = jVar.xt;
        this.r = new AtomicLong(jVar.cw);
        this.up = jVar.r;
        this.m = jVar.up;
        this.ae = jVar.m;
        this.g = jVar.ae;
        this.tl = new AtomicInteger(-1);
        j(jVar.tl);
        this.ws = new AtomicBoolean(false);
    }

    public void cw(int i) {
        this.ae = i;
    }

    public void xt(boolean z) {
        this.jy = z;
    }

    public long cw(boolean z) {
        long jWs = ws();
        long j2 = this.m;
        long j3 = this.g;
        long j4 = j2 - (jWs - j3);
        if (!z && jWs == j3) {
            j4 = j2 - (jWs - this.cw);
        }
        com.ss.android.socialbase.downloader.m.j.xt("DownloadChunk", "contentLength:" + this.m + " curOffset:" + ws() + " oldOffset:" + this.g + " retainLen:" + j4);
        if (j4 < 0) {
            return 0L;
        }
        return j4;
    }

    public void xt(int i) {
        this.xt = i;
    }

    public void xt(long j2) {
        AtomicLong atomicLong = this.r;
        if (atomicLong != null) {
            atomicLong.set(j2);
        } else {
            this.r = new AtomicLong(j2);
        }
    }

    public void j(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        this.vl = 0;
        sQLiteStatement.clearBindings();
        int i = this.vl + 1;
        this.vl = i;
        sQLiteStatement.bindLong(i, this.xt);
        int i2 = this.vl + 1;
        this.vl = i2;
        sQLiteStatement.bindLong(i2, this.ae);
        int i3 = this.vl + 1;
        this.vl = i3;
        sQLiteStatement.bindLong(i3, this.cw);
        int i4 = this.vl + 1;
        this.vl = i4;
        sQLiteStatement.bindLong(i4, ws());
        int i5 = this.vl + 1;
        this.vl = i5;
        sQLiteStatement.bindLong(i5, this.up);
        int i6 = this.vl + 1;
        this.vl = i6;
        sQLiteStatement.bindLong(i6, this.m);
        int i7 = this.vl + 1;
        this.vl = i7;
        sQLiteStatement.bindLong(i7, xt());
    }

    public xt(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        this.xt = cursor.getInt(cursor.getColumnIndex(bx.d));
        this.ae = cursor.getInt(cursor.getColumnIndex("chunkIndex"));
        this.cw = cursor.getLong(cursor.getColumnIndex("startOffset"));
        int columnIndex = cursor.getColumnIndex("curOffset");
        if (columnIndex != -1) {
            this.r = new AtomicLong(cursor.getLong(columnIndex));
        } else {
            this.r = new AtomicLong(0L);
        }
        this.up = cursor.getLong(cursor.getColumnIndex("endOffset"));
        int columnIndex2 = cursor.getColumnIndex("hostChunkIndex");
        if (columnIndex2 != -1) {
            this.tl = new AtomicInteger(cursor.getInt(columnIndex2));
        } else {
            this.tl = new AtomicInteger(-1);
        }
        int columnIndex3 = cursor.getColumnIndex("chunkContentLen");
        if (columnIndex3 != -1) {
            this.m = cursor.getLong(columnIndex3);
        }
        this.ws = new AtomicBoolean(false);
    }

    public void j(int i) {
        AtomicInteger atomicInteger = this.tl;
        if (atomicInteger == null) {
            this.tl = new AtomicInteger(i);
        } else {
            atomicInteger.set(i);
        }
    }

    public void j(com.ss.android.socialbase.downloader.ws.xt xtVar) {
        this.az = xtVar;
        w();
    }

    public void j(boolean z) {
        AtomicBoolean atomicBoolean = this.ws;
        if (atomicBoolean == null) {
            this.ws = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
        this.az = null;
    }

    protected xt(Parcel parcel) {
        this.xt = parcel.readInt();
        this.cw = parcel.readLong();
        this.r = new AtomicLong(parcel.readLong());
        this.up = parcel.readLong();
        this.m = parcel.readLong();
        this.ae = parcel.readInt();
        this.tl = new AtomicInteger(parcel.readInt());
    }

    public void j(xt xtVar) {
        this.qv = xtVar;
        if (xtVar != null) {
            j(xtVar.mi());
        }
    }

    public void j(List<xt> list) {
        this.oq = list;
    }

    public void j(long j2) {
        this.m = j2;
    }

    public List<xt> j(int i, long j2) {
        xt xtVar;
        long jAv;
        long jVl;
        long j3;
        long j4;
        xt xtVar2 = this;
        int i2 = i;
        if (!r() || m()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long jJy = jy();
        long jCw = xtVar2.cw(true);
        long j5 = jCw / ((long) i2);
        com.ss.android.socialbase.downloader.m.j.xt(j, "retainLen:" + jCw + " divideChunkForReuse chunkSize:" + j5 + " current host downloadChunk index:" + xtVar2.ae);
        int i3 = 0;
        while (i3 < i2) {
            if (i3 == 0) {
                jVl = vl();
            } else {
                int i4 = i2 - 1;
                if (i3 == i4) {
                    long jAv2 = av();
                    j3 = jAv2;
                    j4 = jAv2 > jJy ? (jAv2 - jJy) + 1 : jCw - (((long) i4) * j5);
                    jVl = jJy;
                    long j6 = jCw;
                    long j7 = j4;
                    xt xtVarJ = new j(xtVar2.xt).j((-i3) - 1).j(jVl).xt(jJy).up(jJy).cw(j3).r(j7).j(xtVar2).j();
                    com.ss.android.socialbase.downloader.m.j.xt(j, "divide sub chunk : " + i3 + " startOffset:" + jVl + " curOffset:" + jJy + " endOffset:" + j3 + " contentLen:" + j7);
                    arrayList.add(xtVarJ);
                    jJy += j5;
                    i3++;
                    xtVar2 = this;
                    i2 = i;
                    jCw = j6;
                } else {
                    jVl = jJy;
                }
            }
            j3 = (jJy + j5) - 1;
            j4 = j5;
            long j62 = jCw;
            long j72 = j4;
            xt xtVarJ2 = new j(xtVar2.xt).j((-i3) - 1).j(jVl).xt(jJy).up(jJy).cw(j3).r(j72).j(xtVar2).j();
            com.ss.android.socialbase.downloader.m.j.xt(j, "divide sub chunk : " + i3 + " startOffset:" + jVl + " curOffset:" + jJy + " endOffset:" + j3 + " contentLen:" + j72);
            arrayList.add(xtVarJ2);
            jJy += j5;
            i3++;
            xtVar2 = this;
            i2 = i;
            jCw = j62;
        }
        long jI = 0;
        for (int size = arrayList.size() - 1; size > 0; size--) {
            xt xtVar3 = arrayList.get(size);
            if (xtVar3 != null) {
                jI += xtVar3.i();
            }
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, "reuseChunkContentLen:".concat(String.valueOf(jI)));
        xt xtVar4 = arrayList.get(0);
        if (xtVar4 != null) {
            if (av() == 0) {
                jAv = j2 - vl();
            } else {
                jAv = (av() - vl()) + 1;
            }
            xtVar4.j(jAv - jI);
            xtVar = this;
            xtVar4.cw(xtVar.ae);
            com.ss.android.socialbase.downloader.ws.xt xtVar5 = xtVar.az;
            if (xtVar5 != null) {
                xtVar5.j(xtVar4.av(), i() - jI);
            }
        } else {
            xtVar = this;
        }
        xtVar.j(arrayList);
        return arrayList;
    }
}
