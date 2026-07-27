package defpackage;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.agoo.a.a.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class bz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ph3("code")
    private Object f2314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ph3("message")
    private Object f2315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ph3(b.JSON_SUCCESS)
    private boolean f2316c;

    @ph3("result")
    private List<a> d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ph3("group")
        private String f2317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ph3("valueList")
        private List<C0021a> f2318b;

        /* JADX INFO: renamed from: bz1$a$a, reason: collision with other inner class name */
        public static class C0021a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @ph3("ZCYAndroidLogConfig")
            private String f2319a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @ph3("SupplierAndroidLogConfig")
            private String f2320b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @ph3("FoodAndroidLogConfig")
            private String f2321c;

            @ph3("IntegrationAndroidLogConfig")
            private String d;

            @ph3("ReimburseAndroidLogConfig")
            private String e;
            private C0022a f;
            private C0022a g;
            private C0022a h;
            private C0022a i;
            private C0022a j;

            /* JADX INFO: renamed from: bz1$a$a$a, reason: collision with other inner class name */
            public static class C0022a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                @ph3("repeatTime")
                private long f2322a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                @ph3("numToTrack")
                private int f2323b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                @ph3("pageSize")
                private int f2324c;

                @ph3("changedTrack")
                private C0023a d;

                /* JADX INFO: renamed from: bz1$a$a$a$a, reason: collision with other inner class name */
                public static class C0023a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private List<c> f2325a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private List<C0024a> f2326b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private List<b> f2327c;

                    /* JADX INFO: renamed from: bz1$a$a$a$a$a, reason: collision with other inner class name */
                    public static class C0024a {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        private String f2328a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        private int f2329b;

                        public String a() {
                            return this.f2328a;
                        }

                        public int b() {
                            return this.f2329b;
                        }

                        public void c(String str) {
                            this.f2328a = str;
                        }

                        public void d(int i) {
                            this.f2329b = i;
                        }
                    }

                    /* JADX INFO: renamed from: bz1$a$a$a$a$b */
                    public static class b {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        private int f2330a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        private int f2331b;

                        public int a() {
                            return this.f2330a;
                        }

                        public int b() {
                            return this.f2331b;
                        }

                        public void c(int i) {
                            this.f2330a = i;
                        }

                        public void d(int i) {
                            this.f2331b = i;
                        }
                    }

                    /* JADX INFO: renamed from: bz1$a$a$a$a$c */
                    public static class c {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        private String f2332a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        private int f2333b;

                        public String a() {
                            return this.f2332a;
                        }

                        public int b() {
                            return this.f2333b;
                        }

                        public void c(String str) {
                            this.f2332a = str;
                        }

                        public void d(int i) {
                            this.f2333b = i;
                        }
                    }

                    public List<C0024a> a() {
                        return this.f2326b;
                    }

                    public List<b> b() {
                        return this.f2327c;
                    }

                    public void c(List<C0024a> list) {
                        this.f2326b = list;
                    }

                    public void d(List<b> list) {
                        this.f2327c = list;
                    }

                    public void e(List<c> list) {
                        this.f2325a = list;
                    }

                    public List<c> getType() {
                        return this.f2325a;
                    }
                }

                public C0023a a() {
                    return this.d;
                }

                public int b() {
                    return this.f2323b;
                }

                public int c() {
                    return this.f2324c;
                }

                public long d() {
                    return this.f2322a;
                }

                public void e(C0023a c0023a) {
                    this.d = c0023a;
                }

                public void f(int i) {
                    this.f2323b = i;
                }

                public void g(int i) {
                    this.f2324c = i;
                }

                public void h(long j) {
                    this.f2322a = j;
                }
            }

            public C0022a a() {
                br1 br1VarE = new kr1().a(this.f2321c).e();
                this.h = new C0022a();
                if (br1VarE.u("repeatTime")) {
                    this.h.h(br1VarE.t("repeatTime").i());
                }
                if (br1VarE.u("numToTrack")) {
                    this.h.f(br1VarE.t("numToTrack").a());
                }
                if (br1VarE.u("pageSize")) {
                    this.h.g(br1VarE.t("pageSize").a());
                }
                if (br1VarE.u("changedTrack")) {
                    br1 br1VarE2 = br1VarE.t("changedTrack").e();
                    C0022a.C0023a c0023a = new C0022a.C0023a();
                    if (br1VarE2.u("type")) {
                        qq1 qq1VarC = br1VarE2.t("type").c();
                        ArrayList arrayList = new ArrayList();
                        for (zq1 zq1Var : qq1VarC) {
                            C0022a.C0023a.c cVar = new C0022a.C0023a.c();
                            cVar.c(zq1Var.e().t("name").j());
                            cVar.d(zq1Var.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList.add(cVar);
                        }
                        c0023a.e(arrayList);
                    }
                    if (br1VarE2.u("position")) {
                        qq1 qq1VarC2 = br1VarE2.t("position").c();
                        ArrayList arrayList2 = new ArrayList();
                        for (zq1 zq1Var2 : qq1VarC2) {
                            C0022a.C0023a.C0024a c0024a = new C0022a.C0023a.C0024a();
                            c0024a.c(zq1Var2.e().t("name").j());
                            c0024a.d(zq1Var2.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList2.add(c0024a);
                        }
                        c0023a.c(arrayList2);
                    }
                    if (br1VarE2.u(RemoteMessageConst.Notification.PRIORITY)) {
                        qq1 qq1VarC3 = br1VarE2.t(RemoteMessageConst.Notification.PRIORITY).c();
                        ArrayList arrayList3 = new ArrayList();
                        for (zq1 zq1Var3 : qq1VarC3) {
                            C0022a.C0023a.b bVar = new C0022a.C0023a.b();
                            bVar.c(zq1Var3.e().t("name").a());
                            bVar.d(zq1Var3.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList3.add(bVar);
                        }
                        c0023a.d(arrayList3);
                    }
                    this.h.e(c0023a);
                }
                return this.h;
            }

            public C0022a b() {
                br1 br1VarE = new kr1().a(this.d).e();
                this.i = new C0022a();
                if (br1VarE.u("repeatTime")) {
                    this.i.h(br1VarE.t("repeatTime").i());
                }
                if (br1VarE.u("numToTrack")) {
                    this.i.f(br1VarE.t("numToTrack").a());
                }
                if (br1VarE.u("pageSize")) {
                    this.i.g(br1VarE.t("pageSize").a());
                }
                if (br1VarE.u("changedTrack")) {
                    br1 br1VarE2 = br1VarE.t("changedTrack").e();
                    C0022a.C0023a c0023a = new C0022a.C0023a();
                    if (br1VarE2.u("type")) {
                        qq1 qq1VarC = br1VarE2.t("type").c();
                        ArrayList arrayList = new ArrayList();
                        for (zq1 zq1Var : qq1VarC) {
                            C0022a.C0023a.c cVar = new C0022a.C0023a.c();
                            cVar.c(zq1Var.e().t("name").j());
                            cVar.d(zq1Var.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList.add(cVar);
                        }
                        c0023a.e(arrayList);
                    }
                    if (br1VarE2.u("position")) {
                        qq1 qq1VarC2 = br1VarE2.t("position").c();
                        ArrayList arrayList2 = new ArrayList();
                        for (zq1 zq1Var2 : qq1VarC2) {
                            C0022a.C0023a.C0024a c0024a = new C0022a.C0023a.C0024a();
                            c0024a.c(zq1Var2.e().t("name").j());
                            c0024a.d(zq1Var2.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList2.add(c0024a);
                        }
                        c0023a.c(arrayList2);
                    }
                    if (br1VarE2.u(RemoteMessageConst.Notification.PRIORITY)) {
                        qq1 qq1VarC3 = br1VarE2.t(RemoteMessageConst.Notification.PRIORITY).c();
                        ArrayList arrayList3 = new ArrayList();
                        for (zq1 zq1Var3 : qq1VarC3) {
                            C0022a.C0023a.b bVar = new C0022a.C0023a.b();
                            bVar.c(zq1Var3.e().t("name").a());
                            bVar.d(zq1Var3.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList3.add(bVar);
                        }
                        c0023a.d(arrayList3);
                    }
                    this.i.e(c0023a);
                }
                return this.i;
            }

            public C0022a c() {
                this.j = new C0022a();
                if (this.e != null) {
                    br1 br1VarE = new kr1().a(this.e).e();
                    if (br1VarE.u("repeatTime")) {
                        this.j.h(br1VarE.t("repeatTime").i());
                    }
                    if (br1VarE.u("numToTrack")) {
                        this.j.f(br1VarE.t("numToTrack").a());
                    }
                    if (br1VarE.u("pageSize")) {
                        this.j.g(br1VarE.t("pageSize").a());
                    }
                    if (br1VarE.u("changedTrack")) {
                        br1 br1VarE2 = br1VarE.t("changedTrack").e();
                        C0022a.C0023a c0023a = new C0022a.C0023a();
                        if (br1VarE2.u("type")) {
                            qq1 qq1VarC = br1VarE2.t("type").c();
                            ArrayList arrayList = new ArrayList();
                            for (zq1 zq1Var : qq1VarC) {
                                C0022a.C0023a.c cVar = new C0022a.C0023a.c();
                                cVar.c(zq1Var.e().t("name").j());
                                cVar.d(zq1Var.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                                arrayList.add(cVar);
                            }
                            c0023a.e(arrayList);
                        }
                        if (br1VarE2.u("position")) {
                            qq1 qq1VarC2 = br1VarE2.t("position").c();
                            ArrayList arrayList2 = new ArrayList();
                            for (zq1 zq1Var2 : qq1VarC2) {
                                C0022a.C0023a.C0024a c0024a = new C0022a.C0023a.C0024a();
                                c0024a.c(zq1Var2.e().t("name").j());
                                c0024a.d(zq1Var2.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                                arrayList2.add(c0024a);
                            }
                            c0023a.c(arrayList2);
                        }
                        if (br1VarE2.u(RemoteMessageConst.Notification.PRIORITY)) {
                            qq1 qq1VarC3 = br1VarE2.t(RemoteMessageConst.Notification.PRIORITY).c();
                            ArrayList arrayList3 = new ArrayList();
                            for (zq1 zq1Var3 : qq1VarC3) {
                                C0022a.C0023a.b bVar = new C0022a.C0023a.b();
                                bVar.c(zq1Var3.e().t("name").a());
                                bVar.d(zq1Var3.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                                arrayList3.add(bVar);
                            }
                            c0023a.d(arrayList3);
                        }
                        this.j.e(c0023a);
                    }
                }
                return this.j;
            }

            public C0022a d() {
                br1 br1VarE = new kr1().a(this.f2320b).e();
                this.g = new C0022a();
                if (br1VarE.u("repeatTime")) {
                    this.g.h(br1VarE.t("repeatTime").i());
                }
                if (br1VarE.u("numToTrack")) {
                    this.g.f(br1VarE.t("numToTrack").a());
                }
                if (br1VarE.u("pageSize")) {
                    this.g.g(br1VarE.t("pageSize").a());
                }
                if (br1VarE.u("changedTrack")) {
                    br1 br1VarE2 = br1VarE.t("changedTrack").e();
                    C0022a.C0023a c0023a = new C0022a.C0023a();
                    if (br1VarE2.u("type")) {
                        qq1 qq1VarC = br1VarE2.t("type").c();
                        ArrayList arrayList = new ArrayList();
                        for (zq1 zq1Var : qq1VarC) {
                            C0022a.C0023a.c cVar = new C0022a.C0023a.c();
                            cVar.c(zq1Var.e().t("name").j());
                            cVar.d(zq1Var.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList.add(cVar);
                        }
                        c0023a.e(arrayList);
                    }
                    if (br1VarE2.u("position")) {
                        qq1 qq1VarC2 = br1VarE2.t("position").c();
                        ArrayList arrayList2 = new ArrayList();
                        for (zq1 zq1Var2 : qq1VarC2) {
                            C0022a.C0023a.C0024a c0024a = new C0022a.C0023a.C0024a();
                            c0024a.c(zq1Var2.e().t("name").j());
                            c0024a.d(zq1Var2.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList2.add(c0024a);
                        }
                        c0023a.c(arrayList2);
                    }
                    if (br1VarE2.u(RemoteMessageConst.Notification.PRIORITY)) {
                        qq1 qq1VarC3 = br1VarE2.t(RemoteMessageConst.Notification.PRIORITY).c();
                        ArrayList arrayList3 = new ArrayList();
                        for (zq1 zq1Var3 : qq1VarC3) {
                            C0022a.C0023a.b bVar = new C0022a.C0023a.b();
                            bVar.c(zq1Var3.e().t("name").a());
                            bVar.d(zq1Var3.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList3.add(bVar);
                        }
                        c0023a.d(arrayList3);
                    }
                    this.g.e(c0023a);
                }
                return this.g;
            }

            public C0022a e() {
                br1 br1VarE = new kr1().a(this.f2319a).e();
                this.f = new C0022a();
                if (br1VarE.u("repeatTime")) {
                    this.f.h(br1VarE.t("repeatTime").i());
                }
                if (br1VarE.u("numToTrack")) {
                    this.f.f(br1VarE.t("numToTrack").a());
                }
                if (br1VarE.u("pageSize")) {
                    this.f.g(br1VarE.t("pageSize").a());
                }
                if (br1VarE.u("changedTrack")) {
                    br1 br1VarE2 = br1VarE.t("changedTrack").e();
                    C0022a.C0023a c0023a = new C0022a.C0023a();
                    if (br1VarE2.u("type")) {
                        qq1 qq1VarC = br1VarE2.t("type").c();
                        ArrayList arrayList = new ArrayList();
                        for (zq1 zq1Var : qq1VarC) {
                            C0022a.C0023a.c cVar = new C0022a.C0023a.c();
                            cVar.c(zq1Var.e().t("name").j());
                            cVar.d(zq1Var.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList.add(cVar);
                        }
                        c0023a.e(arrayList);
                    }
                    if (br1VarE2.u("position")) {
                        qq1 qq1VarC2 = br1VarE2.t("position").c();
                        ArrayList arrayList2 = new ArrayList();
                        for (zq1 zq1Var2 : qq1VarC2) {
                            C0022a.C0023a.C0024a c0024a = new C0022a.C0023a.C0024a();
                            c0024a.c(zq1Var2.e().t("name").j());
                            c0024a.d(zq1Var2.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList2.add(c0024a);
                        }
                        c0023a.c(arrayList2);
                    }
                    if (br1VarE2.u(RemoteMessageConst.Notification.PRIORITY)) {
                        qq1 qq1VarC3 = br1VarE2.t(RemoteMessageConst.Notification.PRIORITY).c();
                        ArrayList arrayList3 = new ArrayList();
                        for (zq1 zq1Var3 : qq1VarC3) {
                            C0022a.C0023a.b bVar = new C0022a.C0023a.b();
                            bVar.c(zq1Var3.e().t("name").a());
                            bVar.d(zq1Var3.e().t(RemoteMessageConst.Notification.PRIORITY).a());
                            arrayList3.add(bVar);
                        }
                        c0023a.d(arrayList3);
                    }
                    this.f.e(c0023a);
                }
                return this.f;
            }
        }

        public List<C0021a> a() {
            return this.f2318b;
        }
    }

    public List<a> a() {
        return this.d;
    }

    public void setResult(List<a> list) {
        this.d = list;
    }
}
