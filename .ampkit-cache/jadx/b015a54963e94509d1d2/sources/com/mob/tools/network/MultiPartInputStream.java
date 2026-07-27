package com.mob.tools.network;

import com.mob.tools.proguard.PublicMemberKeeper;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class MultiPartInputStream extends InputStream implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<InputStream> f13910a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13911b;

    MultiPartInputStream() {
    }

    private boolean a() {
        ArrayList<InputStream> arrayList = this.f13910a;
        return arrayList == null || arrayList.size() <= 0;
    }

    public void addInputStream(InputStream inputStream) throws Throwable {
        this.f13910a.add(inputStream);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (a()) {
            return 0;
        }
        return this.f13910a.get(this.f13911b).available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Iterator<InputStream> it = this.f13910a.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (a()) {
            return -1;
        }
        int i = this.f13910a.get(this.f13911b).read();
        while (i < 0) {
            int i2 = this.f13911b + 1;
            this.f13911b = i2;
            if (i2 >= this.f13910a.size()) {
                break;
            }
            i = this.f13910a.get(this.f13911b).read();
        }
        return i;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        throw new IOException();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (a()) {
            return -1;
        }
        int i3 = this.f13910a.get(this.f13911b).read(bArr, i, i2);
        while (i3 < 0) {
            int i4 = this.f13911b + 1;
            this.f13911b = i4;
            if (i4 >= this.f13910a.size()) {
                break;
            }
            i3 = this.f13910a.get(this.f13911b).read(bArr, i, i2);
        }
        return i3;
    }
}
