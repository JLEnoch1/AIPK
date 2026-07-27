package com.beizi.ad.a.a;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AdSpacesBean.BuyerBean.FullScreenClickBean f6265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdSpacesBean.BuyerBean.FullScreenClickBean f6266c;
    private int e;
    private a d = null;
    private boolean f = false;

    public interface a {
        void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public b(Context context, AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClickBean, String str) {
        this.f6264a = context;
        this.f6265b = fullScreenClickBean;
        AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBeanA = a(fullScreenClickBean.getOrderData(), str);
        if (orderDataFullScreenClickBeanA != null && orderDataFullScreenClickBeanA.getFullScreenClick() != null) {
            this.f6266c = orderDataFullScreenClickBeanA.getFullScreenClick();
        }
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClickBean2 = this.f6266c;
        if (fullScreenClickBean2 != null) {
            this.e = fullScreenClickBean2.getRandomClickNum();
            return;
        }
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClickBean3 = this.f6265b;
        if (fullScreenClickBean3 != null) {
            this.e = fullScreenClickBean3.getRandomClickNum();
        }
    }

    public void a(View view, final a aVar) {
        if (view == null || aVar == null || !a(this.e)) {
            return;
        }
        this.f = true;
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.beizi.ad.a.a.b.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            float f6267a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            float f6268b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            float f6269c;
            float d;
            float e;
            float f;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                a aVar2;
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f6267a = motionEvent.getX();
                    this.f6268b = motionEvent.getY();
                    this.f6269c = motionEvent.getRawX();
                    this.d = motionEvent.getRawY();
                    this.e = motionEvent.getX();
                    this.f = motionEvent.getY();
                } else if (action != 1) {
                    if (action == 2) {
                        this.e = motionEvent.getX();
                        this.f = motionEvent.getY();
                    }
                } else if (Math.abs(this.e - this.f6267a) <= 15.0f && Math.abs(this.f - this.f6268b) <= 15.0f && (aVar2 = aVar) != null) {
                    aVar2.a(String.valueOf(this.f6267a), String.valueOf(this.f6268b), String.valueOf(this.f6269c), String.valueOf(this.d), String.valueOf(this.f6267a), String.valueOf(this.f6268b), String.valueOf(this.f6269c), String.valueOf(this.d));
                }
                return true;
            }
        });
    }

    public void b() {
        this.f6265b = null;
        this.f6266c = null;
        this.d = null;
        this.f6264a = null;
    }

    public static boolean a(int i) {
        return ((int) ((Math.random() * 100.0d) + 1.0d)) <= i;
    }

    private AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean a(List<AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean> list, String str) {
        if (list != null && str != null) {
            for (AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBean : list) {
                List<String> orderList = orderDataFullScreenClickBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataFullScreenClickBean;
                }
            }
        }
        return null;
    }

    public boolean a() {
        return this.f;
    }
}
