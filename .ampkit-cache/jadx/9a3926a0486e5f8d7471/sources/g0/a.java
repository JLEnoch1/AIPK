package g0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import g0.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f10522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f10523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Cursor f10524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Context f10525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f10526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected C0166a f10527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected DataSetObserver f10528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected g0.b f10529i;

    /* JADX INFO: renamed from: g0.a$a, reason: collision with other inner class name */
    private class C0166a extends ContentObserver {
        C0166a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z5) {
            a.this.i();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f10522b = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f10522b = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z5) {
        f(context, cursor, z5 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    @Override // g0.b.a
    public Cursor b() {
        return this.f10524d;
    }

    public abstract CharSequence c(Cursor cursor);

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i6) {
        b bVar;
        if ((i6 & 1) == 1) {
            i6 |= 2;
            this.f10523c = true;
        } else {
            this.f10523c = false;
        }
        boolean z5 = cursor != null;
        this.f10524d = cursor;
        this.f10522b = z5;
        this.f10525e = context;
        this.f10526f = z5 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i6 & 2) == 2) {
            this.f10527g = new C0166a();
            bVar = new b();
        } else {
            bVar = null;
            this.f10527g = null;
        }
        this.f10528h = bVar;
        if (z5) {
            C0166a c0166a = this.f10527g;
            if (c0166a != null) {
                cursor.registerContentObserver(c0166a);
            }
            DataSetObserver dataSetObserver = this.f10528h;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f10522b || (cursor = this.f10524d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f10522b) {
            return null;
        }
        this.f10524d.moveToPosition(i6);
        if (view == null) {
            view = g(this.f10525e, this.f10524d, viewGroup);
        }
        e(view, this.f10525e, this.f10524d);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f10529i == null) {
            this.f10529i = new g0.b(this);
        }
        return this.f10529i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i6) {
        Cursor cursor;
        if (!this.f10522b || (cursor = this.f10524d) == null) {
            return null;
        }
        cursor.moveToPosition(i6);
        return this.f10524d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        Cursor cursor;
        if (this.f10522b && (cursor = this.f10524d) != null && cursor.moveToPosition(i6)) {
            return this.f10524d.getLong(this.f10526f);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f10522b) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f10524d.moveToPosition(i6)) {
            if (view == null) {
                view = h(this.f10525e, this.f10524d, viewGroup);
            }
            e(view, this.f10525e, this.f10524d);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i6);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f10523c || (cursor = this.f10524d) == null || cursor.isClosed()) {
            return;
        }
        this.f10522b = this.f10524d.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f10524d;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0166a c0166a = this.f10527g;
            if (c0166a != null) {
                cursor2.unregisterContentObserver(c0166a);
            }
            DataSetObserver dataSetObserver = this.f10528h;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f10524d = cursor;
        if (cursor != null) {
            C0166a c0166a2 = this.f10527g;
            if (c0166a2 != null) {
                cursor.registerContentObserver(c0166a2);
            }
            DataSetObserver dataSetObserver2 = this.f10528h;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f10526f = cursor.getColumnIndexOrThrow("_id");
            this.f10522b = true;
            notifyDataSetChanged();
        } else {
            this.f10526f = -1;
            this.f10522b = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
