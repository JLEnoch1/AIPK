package io.sentry;

import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Experimental
public final class MonitorContexts extends ConcurrentHashMap<String, Object> implements pr1 {
    private static final long serialVersionUID = 3987329379811822556L;

    public MonitorContexts() {
    }

    private <T> T toContextType(String str, Class<T> cls) {
        Object obj = get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    public p1 getTrace() {
        return (p1) toContextType(AgooConstants.MESSAGE_TRACE, p1.class);
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        ArrayList<String> list = Collections.list(keys());
        Collections.sort(list);
        for (String str : list) {
            Object obj = get(str);
            if (obj != null) {
                pl2Var.f(str).d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void setTrace(p1 p1Var) {
        tl2.c(p1Var, "traceContext is required");
        put(AgooConstants.MESSAGE_TRACE, p1Var);
    }

    public MonitorContexts(MonitorContexts monitorContexts) {
        for (Map.Entry<String, Object> entry : monitorContexts.entrySet()) {
            if (entry != null) {
                Object value = entry.getValue();
                if (AgooConstants.MESSAGE_TRACE.equals(entry.getKey()) && (value instanceof p1)) {
                    setTrace(new p1((p1) value));
                } else {
                    put(entry.getKey(), value);
                }
            }
        }
    }
}
