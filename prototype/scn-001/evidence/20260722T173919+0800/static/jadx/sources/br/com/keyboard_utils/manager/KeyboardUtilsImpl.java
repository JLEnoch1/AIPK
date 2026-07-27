package br.com.keyboard_utils.manager;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewTreeObserver;
import br.com.keyboard_utils.manager.KeyboardUtilsImpl;
import defpackage.c31;
import defpackage.e31;
import defpackage.k34;
import defpackage.lt1;
import defpackage.pn1;
import defpackage.wh0;
import defpackage.xh0;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class KeyboardUtilsImpl implements lt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f2219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f2220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e31<? super Integer, k34> f2221c;
    private c31<k34> d;
    private boolean e;
    private int f;
    private final wh0 g;
    private ArrayList<Integer> h;
    private CountDownTimer i;

    public static final class a extends CountDownTimer {
        a() {
            super(150L, 1L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Integer num = (Integer) CollectionsKt___CollectionsKt.Y(KeyboardUtilsImpl.this.h);
            if (num != null) {
                KeyboardUtilsImpl keyboardUtilsImpl = KeyboardUtilsImpl.this;
                int iIntValue = num.intValue();
                if (iIntValue > 0 && keyboardUtilsImpl.f != iIntValue) {
                    Resources resources = keyboardUtilsImpl.f2219a.getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    keyboardUtilsImpl.f2221c.invoke(Integer.valueOf(dimensionPixelSize > 100 ? dimensionPixelSize + iIntValue : iIntValue));
                    keyboardUtilsImpl.f = -1;
                } else if (iIntValue <= 0) {
                    keyboardUtilsImpl.d.invoke();
                }
                keyboardUtilsImpl.e = false;
                CountDownTimer countDownTimer = keyboardUtilsImpl.i;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                keyboardUtilsImpl.h.clear();
                keyboardUtilsImpl.f = iIntValue;
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            KeyboardUtilsImpl.this.h.add(Integer.valueOf(KeyboardUtilsImpl.this.g.a()));
        }
    }

    public KeyboardUtilsImpl(Activity activity) {
        pn1.f(activity, "activity");
        this.f2219a = activity;
        View viewFindViewById = activity.findViewById(R.id.content);
        pn1.e(viewFindViewById, "activity.findViewById(android.R.id.content)");
        this.f2220b = viewFindViewById;
        this.f2221c = new e31<Integer, k34>() { // from class: br.com.keyboard_utils.manager.KeyboardUtilsImpl$keyboardOpenedEvent$1
            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Integer num) {
                invoke(num.intValue());
                return k34.f23233a;
            }

            public final void invoke(int i) {
            }
        };
        this.d = new c31<k34>() { // from class: br.com.keyboard_utils.manager.KeyboardUtilsImpl$keyboardClosedEvent$1
            @Override // defpackage.c31
            public /* bridge */ /* synthetic */ k34 invoke() {
                invoke2();
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        };
        this.h = new ArrayList<>();
        this.g = new xh0(activity, this.f2220b);
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n() {
    }

    private final void p() {
        ViewTreeObserver viewTreeObserver = this.f2220b.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: nt1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    KeyboardUtilsImpl.q(this.f24643a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(KeyboardUtilsImpl keyboardUtilsImpl) {
        pn1.f(keyboardUtilsImpl, "this$0");
        if (!keyboardUtilsImpl.e || (keyboardUtilsImpl.h.size() == 0 && keyboardUtilsImpl.e)) {
            keyboardUtilsImpl.e = true;
            CountDownTimer countDownTimer = keyboardUtilsImpl.i;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
        }
    }

    @Override // defpackage.lt1
    public void a(e31<? super Integer, k34> e31Var) {
        pn1.f(e31Var, com.umeng.ccg.a.z);
        this.f2221c = e31Var;
    }

    @Override // defpackage.lt1
    public void b(c31<k34> c31Var) {
        pn1.f(c31Var, com.umeng.ccg.a.z);
        this.d = c31Var;
    }

    @Override // defpackage.lt1
    public void dispose() {
        this.f2220b.getViewTreeObserver().removeOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: mt1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                KeyboardUtilsImpl.n();
            }
        });
        CountDownTimer countDownTimer = this.i;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public void o() {
        this.i = new a();
    }

    @Override // defpackage.lt1
    public void start() {
        p();
    }
}
