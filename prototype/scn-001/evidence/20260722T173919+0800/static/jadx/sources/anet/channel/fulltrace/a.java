package anet.channel.fulltrace;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile IFullTraceAnalysis f1583a = new C0016a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f1584b = false;

    /* JADX INFO: renamed from: anet.channel.fulltrace.a$a, reason: collision with other inner class name */
    private static class C0016a implements IFullTraceAnalysis {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IFullTraceAnalysis f1585a;

        C0016a(IFullTraceAnalysis iFullTraceAnalysis) {
            this.f1585a = iFullTraceAnalysis;
            boolean unused = a.f1584b = true;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public void commitRequest(String str, RequestStatistic requestStatistic) {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (a.f1584b && (iFullTraceAnalysis = this.f1585a) != null) {
                try {
                    iFullTraceAnalysis.commitRequest(str, requestStatistic);
                } catch (Throwable th) {
                    boolean unused = a.f1584b = false;
                    ALog.e("anet.AnalysisFactory", "fulltrace commit fail.", null, th, new Object[0]);
                }
            }
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public String createRequest() {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (!a.f1584b || (iFullTraceAnalysis = this.f1585a) == null) {
                return null;
            }
            try {
                return iFullTraceAnalysis.createRequest();
            } catch (Throwable th) {
                boolean unused = a.f1584b = false;
                ALog.e("anet.AnalysisFactory", "createRequest fail.", null, th, new Object[0]);
                return null;
            }
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public b getSceneInfo() {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (!a.f1584b || (iFullTraceAnalysis = this.f1585a) == null) {
                return null;
            }
            try {
                return iFullTraceAnalysis.getSceneInfo();
            } catch (Throwable th) {
                boolean unused = a.f1584b = false;
                ALog.e("anet.AnalysisFactory", "getSceneInfo fail", null, th, new Object[0]);
                return null;
            }
        }
    }

    public static IFullTraceAnalysis a() {
        return f1583a;
    }

    public static void a(IFullTraceAnalysis iFullTraceAnalysis) {
        f1583a = new C0016a(iFullTraceAnalysis);
    }
}
