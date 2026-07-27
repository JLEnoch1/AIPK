package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @NonNull
    public static final Parcelable.Creator<DataHolder> CREATOR = new c();
    private static final a k = new b(new String[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f10456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Bundle f10457c;
    private final CursorWindow[] d;
    private final int e;

    @Nullable
    private final Bundle f;
    int[] g;
    int h;
    boolean i = false;
    private boolean j = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f10458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f10459b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HashMap f10460c = new HashMap();
    }

    DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, @Nullable Bundle bundle) {
        this.f10455a = i;
        this.f10456b = strArr;
        this.d = cursorWindowArr;
        this.e = i2;
        this.f = bundle;
    }

    public final void A() {
        this.f10457c = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.f10456b;
            if (i2 >= strArr.length) {
                break;
            }
            this.f10457c.putInt(strArr[i2], i2);
            i2++;
        }
        this.g = new int[this.d.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.d;
            if (i >= cursorWindowArr.length) {
                this.h = numRows;
                return;
            }
            this.g[i] = numRows;
            numRows += this.d[i].getNumRows() - (numRows - cursorWindowArr[i].getStartPosition());
            i++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.i) {
                this.i = true;
                int i = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.d;
                    if (i >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i].close();
                    i++;
                }
            }
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.j && this.d.length > 0 && !isClosed()) {
                close();
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
            }
        } finally {
            super.finalize();
        }
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.i;
        }
        return z;
    }

    @Nullable
    public Bundle q() {
        return this.f;
    }

    public int w() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        String[] strArr = this.f10456b;
        int iA = jb3.a(parcel);
        jb3.r(parcel, 1, strArr, false);
        jb3.t(parcel, 2, this.d, i, false);
        jb3.j(parcel, 3, w());
        jb3.d(parcel, 4, q(), false);
        jb3.j(parcel, 1000, this.f10455a);
        jb3.b(parcel, iA);
        if ((i & 1) != 0) {
            close();
        }
    }
}
