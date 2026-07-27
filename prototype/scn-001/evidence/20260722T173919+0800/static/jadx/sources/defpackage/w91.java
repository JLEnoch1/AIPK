package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public class w91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f27331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f27332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f27333c;
    boolean d;
    long e;
    float f;
    float g;

    public interface a {
        boolean onClick();
    }

    public w91(Context context) {
        this.f27332b = ViewConfiguration.get(context).getScaledTouchSlop();
        a();
    }

    public static w91 c(Context context) {
        return new w91(context);
    }

    public void a() {
        this.f27331a = null;
        e();
    }

    public boolean b() {
        return this.f27333c;
    }

    public boolean d(MotionEvent motionEvent) {
        a aVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f27333c = true;
            this.d = true;
            this.e = motionEvent.getEventTime();
            this.f = motionEvent.getX();
            this.g = motionEvent.getY();
        } else if (action == 1) {
            this.f27333c = false;
            if (Math.abs(motionEvent.getX() - this.f) > this.f27332b || Math.abs(motionEvent.getY() - this.g) > this.f27332b) {
                this.d = false;
            }
            if (this.d && motionEvent.getEventTime() - this.e <= ViewConfiguration.getLongPressTimeout() && (aVar = this.f27331a) != null) {
                aVar.onClick();
            }
            this.d = false;
        } else if (action != 2) {
            if (action == 3) {
                this.f27333c = false;
                this.d = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f) > this.f27332b || Math.abs(motionEvent.getY() - this.g) > this.f27332b) {
            this.d = false;
        }
        return true;
    }

    public void e() {
        this.f27333c = false;
        this.d = false;
    }

    public void f(a aVar) {
        this.f27331a = aVar;
    }
}
