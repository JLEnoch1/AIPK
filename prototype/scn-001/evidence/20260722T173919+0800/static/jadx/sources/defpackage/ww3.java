package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class ww3 extends xn3 {

    private class a extends bx {
        a() {
            C(0.0f);
        }

        @Override // defpackage.vn3
        public ValueAnimator r() {
            float[] fArr = {0.0f, 0.4f, 0.8f, 1.0f};
            wn3 wn3Var = new wn3(this);
            Float fValueOf = Float.valueOf(0.0f);
            return wn3Var.l(fArr, fValueOf, Float.valueOf(1.0f), fValueOf, fValueOf).c(1400L).d(fArr).b();
        }
    }

    @Override // defpackage.xn3
    public void N(vn3... vn3VarArr) {
        super.N(vn3VarArr);
        vn3VarArr[1].t(160);
        vn3VarArr[2].t(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME);
    }

    @Override // defpackage.xn3
    public vn3[] O() {
        return new vn3[]{new a(), new a(), new a()};
    }

    @Override // defpackage.xn3, defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = rectA.width() / 8;
        int iCenterY = rectA.centerY() - iWidth;
        int iCenterY2 = rectA.centerY() + iWidth;
        for (int i = 0; i < L(); i++) {
            int iWidth2 = ((rectA.width() * i) / 3) + rectA.left;
            K(i).v(iWidth2, iCenterY, (iWidth * 2) + iWidth2, iCenterY2);
        }
    }
}
