package defpackage;

import freemarker.debug.EnvironmentSuspendedEvent;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.EventListener;

/* JADX INFO: loaded from: classes5.dex */
public interface p90 extends Remote, EventListener {
    void a(EnvironmentSuspendedEvent environmentSuspendedEvent) throws RemoteException;
}
