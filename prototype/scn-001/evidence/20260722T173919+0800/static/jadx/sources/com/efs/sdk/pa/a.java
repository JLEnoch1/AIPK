package com.efs.sdk.pa;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements PAANRListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PAFactory f8908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PATraceListener f8909b;

    public a(PAFactory pAFactory) {
        this.f8908a = pAFactory;
        this.f8909b = pAFactory.getTraceListener();
        boolean zEnableTracer = pAFactory.getConfigManager().enableTracer();
        PATraceListener pATraceListener = this.f8909b;
        if (pATraceListener != null) {
            pATraceListener.onCheck(zEnableTracer);
        }
    }

    @Override // com.efs.sdk.pa.PAANRListener
    public final void anrStack(String str) {
        if (str == null || str.length() <= 200) {
            return;
        }
        c.a(this.f8908a, "patrace", str);
        PATraceListener pATraceListener = this.f8909b;
        if (pATraceListener != null) {
            pATraceListener.onAnrTrace();
        }
    }

    @Override // com.efs.sdk.pa.PAANRListener
    public final void unexcept(Object obj) {
        PATraceListener pATraceListener = this.f8909b;
        if (pATraceListener != null) {
            pATraceListener.onUnexcept(obj);
        }
    }
}
