package defpackage;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.drawee.generic.a;
import com.facebook.drawee.view.DraweeView;
import me.relex.photodraweeview.Attacher;

/* JADX INFO: loaded from: classes5.dex */
public class qf0 implements GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Attacher f25540a;

    public qf0(Attacher attacher) {
        a(attacher);
    }

    public void a(Attacher attacher) {
        this.f25540a = attacher;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        Attacher attacher = this.f25540a;
        if (attacher == null) {
            return false;
        }
        try {
            float scale = attacher.getScale();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (scale < this.f25540a.getMediumScale()) {
                Attacher attacher2 = this.f25540a;
                attacher2.setScale(attacher2.getMediumScale(), x, y, true);
            } else if (scale < this.f25540a.getMediumScale() || scale >= this.f25540a.getMaximumScale()) {
                Attacher attacher3 = this.f25540a;
                attacher3.setScale(attacher3.getMinimumScale(), x, y, true);
            } else {
                Attacher attacher4 = this.f25540a;
                attacher4.setScale(attacher4.getMaximumScale(), x, y, true);
            }
        } catch (Exception unused) {
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        DraweeView<a> draweeViewN;
        RectF rectFK;
        Attacher attacher = this.f25540a;
        if (attacher == null || (draweeViewN = attacher.n()) == null) {
            return false;
        }
        if (this.f25540a.getOnPhotoTapListener() != null && (rectFK = this.f25540a.k()) != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (rectFK.contains(x, y)) {
                this.f25540a.getOnPhotoTapListener().onPhotoTap(draweeViewN, (x - rectFK.left) / rectFK.width(), (y - rectFK.top) / rectFK.height());
                return true;
            }
        }
        if (this.f25540a.getOnViewTapListener() == null) {
            return false;
        }
        this.f25540a.getOnViewTapListener().onViewTap(draweeViewN, motionEvent.getX(), motionEvent.getY());
        return true;
    }
}
