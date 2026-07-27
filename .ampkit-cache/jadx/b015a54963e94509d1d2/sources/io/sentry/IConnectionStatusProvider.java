package io.sentry;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public interface IConnectionStatusProvider {

    public enum ConnectionStatus {
        UNKNOWN,
        CONNECTED,
        DISCONNECTED,
        NO_PERMISSION
    }

    public interface a {
        void b(ConnectionStatus connectionStatus);
    }

    String a();

    ConnectionStatus b();

    boolean c(a aVar);

    void d(a aVar);
}
