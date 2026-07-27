package x0;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends ScrollView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x0.b f14574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f14575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f14576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MotionEvent f14580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewGroup f14581k;

    /* JADX INFO: renamed from: x0.a$a, reason: collision with other inner class name */
    class RunnableC0222a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f14582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MotionEvent f14583b;

        RunnableC0222a(ViewGroup viewGroup, MotionEvent motionEvent) {
            this.f14582a = viewGroup;
            this.f14583b = motionEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14582a.dispatchTouchEvent(this.f14583b);
        }
    }

    static class b extends View.BaseSavedState {
        public static final Parcelable.Creator<b> CREATOR = new C0223a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14586b;

        /* JADX INFO: renamed from: x0.a$b$a, reason: collision with other inner class name */
        class C0223a implements Parcelable.Creator {
            C0223a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i6) {
                return new b[i6];
            }
        }

        private b(Parcel parcel) {
            super(parcel);
            this.f14585a = parcel.readInt();
            this.f14586b = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f14585a);
            parcel.writeInt(this.f14586b);
        }

        /* synthetic */ b(Parcel parcel, RunnableC0222a runnableC0222a) {
            this(parcel);
        }

        b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public a(Context context) {
        super(context);
    }

    private void a() {
        x0.b bVar = this.f14574d;
        if (bVar != null) {
            bVar.b();
        }
        if (this.f14575e != null) {
            for (int i6 = 0; i6 < this.f14575e.size(); i6++) {
                ((x0.b) this.f14575e.get(i6)).b();
            }
        }
    }

    private void b(int i6, boolean z5, boolean z6) {
        x0.b bVar = this.f14574d;
        if (bVar != null) {
            bVar.c(i6, z5, z6);
        }
        if (this.f14575e != null) {
            for (int i7 = 0; i7 < this.f14575e.size(); i7++) {
                ((x0.b) this.f14575e.get(i7)).c(i6, z5, z6);
            }
        }
    }

    private void c(c cVar) {
        x0.b bVar = this.f14574d;
        if (bVar != null) {
            bVar.a(cVar);
        }
        if (this.f14575e != null) {
            for (int i6 = 0; i6 < this.f14575e.size(); i6++) {
                ((x0.b) this.f14575e.get(i6)).a(cVar);
            }
        }
    }

    private boolean d() {
        return this.f14574d == null && this.f14575e == null;
    }

    public int getCurrentScrollY() {
        return this.f14573c;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (d()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f14578h = true;
            this.f14577g = true;
            a();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        b bVar = (b) parcelable;
        this.f14572b = bVar.f14585a;
        this.f14573c = bVar.f14586b;
        super.onRestoreInstanceState(bVar.getSuperState());
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f14585a = this.f14572b;
        bVar.f14586b = this.f14573c;
        return bVar;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i6, int i7, int i8, int i9) {
        c cVar;
        super.onScrollChanged(i6, i7, i8, i9);
        if (d()) {
            return;
        }
        this.f14573c = i7;
        b(i7, this.f14577g, this.f14578h);
        if (this.f14577g) {
            this.f14577g = false;
        }
        int i10 = this.f14572b;
        if (i10 >= i7) {
            if (i7 < i10) {
                cVar = c.DOWN;
            }
            this.f14572b = i7;
        }
        cVar = c.UP;
        this.f14576f = cVar;
        this.f14572b = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (d()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            this.f14579i = false;
            this.f14578h = false;
            c(this.f14576f);
        } else if (actionMasked == 2) {
            if (this.f14580j == null) {
                this.f14580j = motionEvent;
            }
            float y5 = motionEvent.getY() - this.f14580j.getY();
            this.f14580j = MotionEvent.obtainNoHistory(motionEvent);
            float currentScrollY = getCurrentScrollY() - y5;
            float left = 0.0f;
            if (currentScrollY <= 0.0f) {
                if (this.f14579i) {
                    return false;
                }
                ViewGroup viewGroup = this.f14581k;
                if (viewGroup == null) {
                    viewGroup = (ViewGroup) getParent();
                }
                float top = 0.0f;
                for (View view = this; view != null && view != viewGroup; view = (View) view.getParent()) {
                    left += view.getLeft() - view.getScrollX();
                    top += view.getTop() - view.getScrollY();
                }
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                motionEventObtainNoHistory.offsetLocation(left, top);
                if (!viewGroup.onInterceptTouchEvent(motionEventObtainNoHistory)) {
                    return super.onTouchEvent(motionEvent);
                }
                this.f14579i = true;
                motionEventObtainNoHistory.setAction(0);
                post(new RunnableC0222a(viewGroup, motionEventObtainNoHistory));
                return false;
            }
        } else if (actionMasked == 3) {
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollViewCallbacks(x0.b bVar) {
        this.f14574d = bVar;
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
        this.f14581k = viewGroup;
    }
}
