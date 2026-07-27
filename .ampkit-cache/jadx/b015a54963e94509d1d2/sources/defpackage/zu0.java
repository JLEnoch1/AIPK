package defpackage;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class zu0 implements Cursor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CursorWindow f28785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28787c;

    public zu0(CursorWindow cursorWindow) {
        this.f28785a = cursorWindow;
        this.f28787c = cursorWindow.getNumRows();
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void deactivate() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i) {
        return this.f28785a.getBlob(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String getColumnName(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.f28785a.getNumRows();
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        return this.f28785a.getDouble(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        return this.f28785a.getFloat(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        return this.f28785a.getInt(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        return this.f28785a.getLong(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f28786b;
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        return this.f28785a.getShort(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public String getString(int i) {
        return this.f28785a.getString(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.f28786b == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f28786b == this.f28787c - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.f28785a.isNull(this.f28786b, i);
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return moveToPosition(this.f28786b + i);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        this.f28786b = 0;
        return this.f28787c > 0;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        int i = this.f28787c;
        if (i <= 0) {
            return false;
        }
        this.f28786b = i - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        int i = this.f28786b;
        if (i >= this.f28787c - 1) {
            return false;
        }
        this.f28786b = i + 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        if (i < 0 || i >= this.f28787c) {
            return false;
        }
        this.f28786b = i;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i = this.f28786b;
        if (i <= 0) {
            return false;
        }
        this.f28786b = i - 1;
        return true;
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean requery() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }
}
