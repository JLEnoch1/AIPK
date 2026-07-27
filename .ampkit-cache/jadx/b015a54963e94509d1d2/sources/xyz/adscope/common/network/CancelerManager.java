package xyz.adscope.common.network;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class CancelerManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Request, Canceller> f28049a = new ConcurrentHashMap();

    public void addCancel(Request request, Canceller canceller) {
        this.f28049a.put(request, canceller);
    }

    public void cancel(Object obj) {
        for (Map.Entry<Request, Canceller> entry : this.f28049a.entrySet()) {
            Object objTag = entry.getKey().tag();
            if (obj == objTag || (obj != null && obj.equals(objTag))) {
                entry.getValue().cancel();
            }
        }
    }

    public void removeCancel(Request request) {
        this.f28049a.remove(request);
    }
}
