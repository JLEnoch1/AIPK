package g0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private LayoutInflater f10535l;

    public c(Context context, int i6, Cursor cursor, boolean z5) {
        super(context, cursor, z5);
        this.f10534k = i6;
        this.f10533j = i6;
        this.f10535l = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // g0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f10535l.inflate(this.f10534k, viewGroup, false);
    }

    @Override // g0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f10535l.inflate(this.f10533j, viewGroup, false);
    }
}
