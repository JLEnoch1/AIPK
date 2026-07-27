package x0;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class d extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PointF f14591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MotionEvent f14592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f14593h;

    public interface a {
        void a(MotionEvent motionEvent);

        void b(MotionEvent motionEvent);

        boolean c(MotionEvent motionEvent, boolean z5, float f6, float f7);

        void d(MotionEvent motionEvent, float f6, float f7);
    }

    public d(Context context) {
        super(context);
    }

    private void a(MotionEvent motionEvent, MotionEvent... motionEventArr) {
        if (motionEvent == null) {
            return;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt != null) {
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                if (rect.contains((int) motionEventObtainNoHistory.getX(), (int) motionEventObtainNoHistory.getY())) {
                    float f6 = -childAt.getLeft();
                    float f7 = -childAt.getTop();
                    boolean z5 = false;
                    if (motionEventArr != null) {
                        boolean zDispatchTouchEvent = false;
                        for (MotionEvent motionEvent2 : motionEventArr) {
                            if (motionEvent2 != null) {
                                MotionEvent motionEventObtainNoHistory2 = MotionEvent.obtainNoHistory(motionEvent2);
                                motionEventObtainNoHistory2.offsetLocation(f6, f7);
                                zDispatchTouchEvent |= childAt.dispatchTouchEvent(motionEventObtainNoHistory2);
                            }
                        }
                        z5 = zDispatchTouchEvent;
                    }
                    motionEventObtainNoHistory.offsetLocation(f6, f7);
                    if ((childAt.dispatchTouchEvent(motionEventObtainNoHistory) | z5) != 0) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    private MotionEvent b(MotionEvent motionEvent, int i6) {
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        motionEventObtainNoHistory.setAction(i6);
        return motionEventObtainNoHistory;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f14593h == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f14591f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.f14592g = MotionEvent.obtainNoHistory(motionEvent);
            this.f14588c = true;
            boolean zC = this.f14593h.c(motionEvent, false, 0.0f, 0.0f);
            this.f14587b = zC;
            this.f14589d = zC;
            this.f14590e = false;
            return zC;
        }
        if (actionMasked != 2) {
            return false;
        }
        if (this.f14591f == null) {
            this.f14591f = new PointF(motionEvent.getX(), motionEvent.getY());
        }
        boolean zC2 = this.f14593h.c(motionEvent, true, motionEvent.getX() - this.f14591f.x, motionEvent.getY() - this.f14591f.y);
        this.f14587b = zC2;
        return zC2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r0 != 3) goto L43;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f14593h != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        if (this.f14591f == null) {
                            this.f14591f = new PointF(motionEvent.getX(), motionEvent.getY());
                        }
                        float x5 = motionEvent.getX() - this.f14591f.x;
                        float y5 = motionEvent.getY() - this.f14591f.y;
                        boolean zC = this.f14593h.c(motionEvent, true, x5, y5);
                        this.f14587b = zC;
                        if (zC) {
                            if (!this.f14589d) {
                                this.f14589d = true;
                                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(this.f14592g);
                                motionEventObtainNoHistory.setLocation(motionEvent.getX(), motionEvent.getY());
                                this.f14593h.b(motionEventObtainNoHistory);
                                this.f14591f = new PointF(motionEvent.getX(), motionEvent.getY());
                                x5 = 0.0f;
                                y5 = 0.0f;
                            }
                            if (!this.f14590e) {
                                this.f14590e = true;
                                a(b(motionEvent, 3), new MotionEvent[0]);
                            }
                            this.f14593h.d(motionEvent, x5, y5);
                            this.f14588c = true;
                            return true;
                        }
                        if (this.f14588c) {
                            this.f14588c = false;
                            MotionEvent motionEventObtainNoHistory2 = MotionEvent.obtainNoHistory(this.f14592g);
                            motionEventObtainNoHistory2.setLocation(motionEvent.getX(), motionEvent.getY());
                            a(motionEvent, motionEventObtainNoHistory2);
                        } else {
                            a(motionEvent, new MotionEvent[0]);
                        }
                        this.f14589d = false;
                        this.f14590e = false;
                    }
                }
                this.f14589d = false;
                if (this.f14587b) {
                    this.f14593h.a(motionEvent);
                }
                if (!this.f14590e) {
                    this.f14590e = true;
                    if (this.f14588c) {
                        this.f14588c = false;
                        MotionEvent motionEventObtainNoHistory3 = MotionEvent.obtainNoHistory(this.f14592g);
                        motionEventObtainNoHistory3.setLocation(motionEvent.getX(), motionEvent.getY());
                        a(motionEvent, motionEventObtainNoHistory3);
                    } else {
                        a(motionEvent, new MotionEvent[0]);
                    }
                }
                return true;
            }
            if (this.f14587b) {
                this.f14593h.b(motionEvent);
                a(motionEvent, new MotionEvent[0]);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollInterceptionListener(a aVar) {
        this.f14593h = aVar;
    }
}
