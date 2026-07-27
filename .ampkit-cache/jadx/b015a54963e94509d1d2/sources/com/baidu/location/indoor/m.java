package com.baidu.location.indoor;

import android.location.Location;
import android.os.Handler;
import com.baidu.location.BDLocation;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f4525a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BDLocation f4527c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4526b = 450;
    private b d = null;
    private b e = null;
    private b f = new b();
    private b g = new b();
    private b h = new b();
    private b i = new b();
    private BDLocation j = null;
    private long k = -1;
    private boolean l = false;
    private Handler m = new Handler();
    private Runnable n = new Runnable() { // from class: com.baidu.location.indoor.m.1
        @Override // java.lang.Runnable
        public void run() {
            m mVar = m.this;
            b bVarA = mVar.a(mVar.e);
            if (bVarA != null && m.this.f4525a != null) {
                m mVar2 = m.this;
                mVar2.e = mVar2.e.b(bVarA);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!bVarA.b(2.0E-6d) && jCurrentTimeMillis - m.this.k > m.this.f4526b) {
                    BDLocation bDLocation = new BDLocation(m.this.f4527c);
                    bDLocation.setLatitude(m.this.e.f4530a);
                    bDLocation.setLongitude(m.this.e.f4531b);
                    m.this.f4525a.a(bDLocation);
                    m.this.k = jCurrentTimeMillis;
                }
            }
            m.this.m.postDelayed(m.this.o, 450L);
        }
    };
    private Runnable o = new Runnable() { // from class: com.baidu.location.indoor.m.2
        @Override // java.lang.Runnable
        public void run() {
            if (m.this.j != null && m.this.f4525a != null) {
                BDLocation bDLocation = new BDLocation(m.this.f4527c);
                bDLocation.setLatitude(m.this.j.getLatitude());
                bDLocation.setLongitude(m.this.j.getLongitude());
                m.this.f4525a.a(bDLocation);
            }
            m.this.m.postDelayed(m.this.o, m.this.f4526b);
        }
    };

    public interface a {
        void a(BDLocation bDLocation);
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f4530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f4531b;

        public b() {
            this.f4530a = 0.0d;
            this.f4531b = 0.0d;
        }

        public b(double d, double d2) {
            this.f4530a = d;
            this.f4531b = d2;
        }

        public b(b bVar) {
            this.f4530a = bVar.f4530a;
            this.f4531b = bVar.f4531b;
        }

        public b a(double d) {
            return m.this.new b(this.f4530a * d, this.f4531b * d);
        }

        public b a(b bVar) {
            return m.this.new b(this.f4530a - bVar.f4530a, this.f4531b - bVar.f4531b);
        }

        public b b(b bVar) {
            return m.this.new b(this.f4530a + bVar.f4530a, this.f4531b + bVar.f4531b);
        }

        public boolean b(double d) {
            double dAbs = Math.abs(this.f4530a);
            double dAbs2 = Math.abs(this.f4531b);
            return dAbs > 0.0d && dAbs < d && dAbs2 > 0.0d && dAbs2 < d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b a(b bVar) {
        b bVar2 = this.d;
        if (bVar2 == null || bVar == null) {
            return null;
        }
        b bVarA = bVar2.a(bVar);
        this.i = this.i.b(bVarA);
        b bVarA2 = this.h.a(this.f);
        this.f = new b(this.h);
        this.h = new b(bVarA);
        b bVarA3 = bVarA.a(0.2d);
        b bVarA4 = this.i.a(0.01d);
        return bVarA3.b(bVarA4).b(bVarA2.a(-0.02d));
    }

    public void a() {
        if (this.l) {
            this.l = false;
            this.m.removeCallbacks(this.o);
            b();
        }
    }

    public void a(long j) {
        this.f4526b = j;
    }

    public synchronized void a(BDLocation bDLocation) {
        double latitude = bDLocation.getLatitude();
        double longitude = bDLocation.getLongitude();
        this.f4527c = bDLocation;
        this.d = new b(latitude, longitude);
        if (this.e == null) {
            this.e = new b(latitude, longitude);
        }
        BDLocation bDLocation2 = this.j;
        if (bDLocation2 == null) {
            this.j = new BDLocation(bDLocation);
        } else {
            double latitude2 = bDLocation2.getLatitude();
            double longitude2 = this.j.getLongitude();
            double latitude3 = bDLocation.getLatitude();
            double longitude3 = bDLocation.getLongitude();
            float[] fArr = new float[2];
            Location.distanceBetween(latitude2, longitude2, latitude3, longitude3, fArr);
            if (fArr[0] > 10.0f) {
                this.j.setLatitude(latitude3);
                this.j.setLongitude(longitude3);
            } else {
                this.j.setLatitude((latitude2 + latitude3) / 2.0d);
                this.j.setLongitude((longitude2 + longitude3) / 2.0d);
            }
        }
    }

    public void b() {
        this.k = -1L;
        this.e = null;
        this.d = null;
        this.f = new b();
        this.g = new b();
        this.h = new b();
        this.i = new b();
    }

    public boolean c() {
        return this.l;
    }
}
