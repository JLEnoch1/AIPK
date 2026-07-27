package com.beizi.fusion.events;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.tool.aa;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SparseArray<String> f7280a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SparseArray<String> f7281b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SparseArray<String> f7282c = new SparseArray<>();
    public static SparseArray<String> d = new SparseArray<>();
    public static SparseArray<String> e = new SparseArray<>();
    public static SparseArray<String> f = new SparseArray<>();
    public static SparseArray<String> g = new SparseArray<>();
    public static SparseArray<String> h = new SparseArray<>();
    public static SparseArray<String> i = new SparseArray<>();
    public static SparseArray<String> j = new SparseArray<>();
    public static SparseArray<String> k = new SparseArray<>();
    private HashMap<String, Pair<AdSpacesBean.BuyerBean, AdSpacesBean.ForwardBean>> l = new HashMap<>();
    private HashMap<String, EventBean> m = new HashMap<>();
    private EventBean n;

    /* JADX INFO: renamed from: com.beizi.fusion.events.a$a, reason: collision with other inner class name */
    public class C0158a extends l {
        public C0158a() {
            super();
        }
    }

    public class b extends l {
        public b() {
            super();
        }
    }

    public class c extends l {
        public c() {
            super();
        }
    }

    public class d extends l {
        public d() {
            super();
        }
    }

    public class e extends l {
        public e() {
            super();
        }
    }

    public class f extends l {
        public f() {
            super();
        }
    }

    public class g extends l {
        public g() {
            super();
        }
    }

    public class h extends l {
        public h() {
            super();
        }
    }

    public class i extends l {
        public i() {
            super();
        }
    }

    public class j extends l {
        public j() {
            super();
        }
    }

    public class k extends l {
        public k() {
            super();
        }
    }

    static {
        f7280a.put(1, "100.000");
        f7280a.put(2, "100.200");
        f7281b.put(-1, "210.400");
        f7281b.put(-2, "210.999");
        f7281b.put(1, "200.001");
        f7281b.put(2, "210.100");
        f7281b.put(3, "210.200");
        f7281b.put(4, "210.401");
        f7281b.put(5, "210.402");
        f7281b.put(6, "210.403");
        f7281b.put(7, "210.404");
        f7282c.put(-1, "220.400");
        f7282c.put(-2, "220.999");
        f7282c.put(1, "220.000");
        f7282c.put(2, "200.000");
        f7282c.put(3, "220.401");
        f7282c.put(4, "220.402");
        f7282c.put(5, "220.403");
        f7282c.put(6, "220.404");
        d.put(-1, "230.400");
        d.put(-2, "230.999");
        d.put(1, "230.000");
        d.put(2, "230.200");
        d.put(3, "230.401");
        d.put(4, "230.402");
        e.put(-1, "245.400");
        e.put(-2, "245.999");
        e.put(1, "240.000");
        e.put(2, "245.000");
        e.put(3, "245.200");
        e.put(4, "245.401");
        e.put(5, "245.402");
        e.put(6, "245.403");
        e.put(7, "245.404");
        e.put(8, "245.300");
        e.put(9, "240.100");
        e.put(10, "245.405");
        f.put(-1, "249.400");
        f.put(-2, "249.999");
        f.put(1, "248.000");
        f.put(2, "249.000");
        f.put(3, "248.401");
        f.put(4, "248.402");
        f.put(5, "249.401");
        f.put(6, "249.402");
        g.put(-1, "280.600");
        g.put(1, "250.100");
        g.put(2, "250.200");
        g.put(16, "250.401");
        g.put(3, "255.200");
        g.put(4, "280.200");
        g.put(5, "280.280");
        g.put(6, "280.300");
        g.put(12, "280.350");
        g.put(7, "290.300");
        g.put(17, "290.301");
        g.put(8, "280.400");
        g.put(9, "280.450");
        g.put(11, "280.500");
        g.put(13, "280.301");
        g.put(14, "280.302");
        g.put(15, "280.303");
        g.put(18, "250.000");
        g.put(19, "250.400");
        g.put(20, "280.000");
        g.put(21, "250.500");
        g.put(22, "290.500");
        h.put(1, "280.210");
        h.put(-2, "280.249");
        h.put(2, "280.220");
        h.put(3, "280.250");
        h.put(4, "280.241");
        h.put(5, "280.240");
        h.put(6, "280.242");
        h.put(7, "280.243");
        h.put(8, "280.260");
        h.put(9, "280.270");
        i.put(1, "280.261");
        i.put(2, "280.262");
        i.put(3, "280.263");
        i.put(4, "280.264");
        k.put(1, "212.000");
        k.put(2, "212.400");
        k.put(3, "212.401");
        k.put(4, "212.999");
        k.put(5, "214.000");
        k.put(6, "214.200");
        k.put(7, "216.200");
        k.put(8, "216.401");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EventBean b(String str) {
        EventBean eventBean = this.n;
        if (eventBean == null || str == null) {
            return null;
        }
        try {
            EventBean eventBeanM100clone = eventBean.m100clone();
            eventBeanM100clone.setEventCode(str);
            eventBeanM100clone.setEventTime(String.valueOf(System.currentTimeMillis()));
            return eventBeanM100clone;
        } catch (CloneNotSupportedException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private Pair<AdSpacesBean.BuyerBean, AdSpacesBean.ForwardBean> c(String str) {
        if (this.l.containsKey(str)) {
            return this.l.get(str);
        }
        return null;
    }

    public static String a(l lVar) {
        if (lVar instanceof i) {
            return f7280a.get(lVar.a());
        }
        if (lVar instanceof h) {
            return f7281b.get(lVar.a());
        }
        if (lVar instanceof k) {
            return f7282c.get(lVar.a());
        }
        if (lVar instanceof g) {
            return d.get(lVar.a());
        }
        return lVar instanceof j ? j.get(lVar.a()) : "0";
    }

    public class l extends Observable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7294a = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Map<String, Integer> f7296c = new HashMap();

        public l() {
        }

        public void a(int i) {
            if (this.f7294a != i) {
                this.f7294a = i;
                EventBean eventBeanB = a.this.b(a.a(this));
                setChanged();
                notifyObservers(eventBeanB);
            }
        }

        public int a() {
            return this.f7294a;
        }

        public void a(String str, int i) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Map<String, Integer> map = this.f7296c;
            if (((map == null || !map.containsKey(str)) ? 0 : this.f7296c.get(str).intValue()) != i || i == 17) {
                this.f7296c.put(str, Integer.valueOf(i));
                String strA = a.a(str, this);
                aa.b("BeiZis", "changeStatus channel = " + str + ",eventCode = " + strA);
                EventBean eventBeanA = a.this.a(str, strA);
                if ("290.300".equalsIgnoreCase(strA)) {
                    aa.b("BeiZis", "eventBean = " + eventBeanA);
                }
                setChanged();
                notifyObservers(eventBeanA);
            }
        }

        public int a(String str) {
            Map<String, Integer> map;
            if (TextUtils.isEmpty(str) || (map = this.f7296c) == null || !map.containsKey(str)) {
                return 0;
            }
            return this.f7296c.get(str).intValue();
        }
    }

    public static String a(String str, l lVar) {
        if (lVar instanceof d) {
            return e.get(lVar.a(str));
        }
        if (lVar instanceof e) {
            return f.get(lVar.a(str));
        }
        if (lVar instanceof f) {
            return g.get(lVar.a(str));
        }
        if (lVar instanceof c) {
            return h.get(lVar.a(str));
        }
        if (lVar instanceof b) {
            return i.get(lVar.a(str));
        }
        return lVar instanceof C0158a ? k.get(lVar.a(str)) : "0";
    }

    public void a(EventBean eventBean) {
        this.n = eventBean;
    }

    public EventBean a(String str) {
        if (this.m.containsKey(str)) {
            try {
                EventBean eventBean = this.m.get(str);
                if (eventBean != null) {
                    EventBean eventBeanM100clone = eventBean.m100clone();
                    this.m.put(str, eventBeanM100clone);
                    return eventBeanM100clone;
                }
            } catch (CloneNotSupportedException e2) {
                e2.printStackTrace();
            }
        } else {
            EventBean eventBean2 = this.n;
            if (eventBean2 != null) {
                try {
                    EventBean eventBeanM100clone2 = eventBean2.m100clone();
                    this.m.put(str, eventBeanM100clone2);
                    return eventBeanM100clone2;
                } catch (CloneNotSupportedException e3) {
                    e3.printStackTrace();
                }
            }
        }
        EventBean eventBean3 = new EventBean(com.beizi.fusion.c.b.f7202b, "", "", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), "");
        this.m.put(str, eventBean3);
        return eventBean3;
    }

    public void a(String str, EventBean eventBean) {
        if (TextUtils.isEmpty(str) || eventBean == null) {
            return;
        }
        this.m.put(str, eventBean);
    }

    public void a(AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean) {
        Pair<AdSpacesBean.BuyerBean, AdSpacesBean.ForwardBean> pair = new Pair<>(buyerBean, forwardBean);
        if (buyerBean == null || TextUtils.isEmpty(buyerBean.getBuyerSpaceUuId())) {
            return;
        }
        this.l.put(buyerBean.getBuyerSpaceUuId(), pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EventBean a(String str, String str2) {
        Pair<AdSpacesBean.BuyerBean, AdSpacesBean.ForwardBean> pairC = c(str);
        StringBuilder sb = new StringBuilder();
        sb.append("getChannelEventBean eventCode = ");
        sb.append(str2);
        sb.append(",channelData == null ");
        sb.append(pairC == null);
        aa.b("BeiZis", sb.toString());
        if (pairC != null) {
            AdSpacesBean.BuyerBean buyerBean = (AdSpacesBean.BuyerBean) pairC.first;
            AdSpacesBean.ForwardBean forwardBean = (AdSpacesBean.ForwardBean) pairC.second;
            EventBean eventBeanA = a(str);
            if (eventBeanA == null || buyerBean == null || forwardBean == null) {
                return eventBeanA;
            }
            eventBeanA.setEventCode(str2);
            eventBeanA.setEventTime(String.valueOf(System.currentTimeMillis()));
            a(eventBeanA, str, buyerBean, forwardBean);
            this.m.put(str, eventBeanA);
            return eventBeanA;
        }
        aa.c("BeiZis", "getChannelEventBean eventCode = " + str2 + ",but channelData is null !!!");
        return null;
    }

    private static void a(EventBean eventBean, String str, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean) {
        if (eventBean == null) {
            return;
        }
        eventBean.setBuyerId(String.valueOf(com.beizi.fusion.e.b.a(buyerBean.getId())));
        eventBean.setBuyerAppId(buyerBean.getAppId());
        eventBean.setBuyerSpaceId(buyerBean.getSpaceId());
        eventBean.setChannelFilterSsid(buyerBean.getFilterSsid());
        eventBean.setRenderViewSsid(buyerBean.getRenderViewSsid());
        eventBean.setBeiZiPrice(String.valueOf(buyerBean.getAvgPrice()));
        eventBean.setBeiZiBaseId(com.beizi.fusion.e.b.b(forwardBean.getBaseId()));
        if (!"BPDI".equalsIgnoreCase(buyerBean.getBidType()) && !AMPSConstants.BiddingType.BIDDING_TYPE_C2S.equalsIgnoreCase(buyerBean.getBidType()) && !AMPSConstants.BiddingType.BIDDING_TYPE_S2S.equalsIgnoreCase(buyerBean.getBidType())) {
            eventBean.setBeiZiSrcType(0);
        } else {
            eventBean.setBeiZiSrcType(1);
            if (buyerBean.getBidPrice() > 0.0d) {
                eventBean.setBidPrice(String.valueOf(buyerBean.getBidPrice()));
            } else {
                eventBean.setBidPrice("0");
            }
        }
        if (forwardBean != null) {
            eventBean.setForwardId(forwardBean.getForwardId());
            eventBean.setParentId(forwardBean.getParentForwardId());
            eventBean.setLevel(forwardBean.getLevel());
            eventBean.setBuyerSpaceUuId(forwardBean.getBuyerSpaceUuId());
        }
    }
}
