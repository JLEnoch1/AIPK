package io.sentry;

import io.sentry.IConnectionStatusProvider;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class s implements IConnectionStatusProvider {
    @Override // io.sentry.IConnectionStatusProvider
    public String a() {
        return null;
    }

    @Override // io.sentry.IConnectionStatusProvider
    public IConnectionStatusProvider.ConnectionStatus b() {
        return IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
    }

    @Override // io.sentry.IConnectionStatusProvider
    public boolean c(IConnectionStatusProvider.a aVar) {
        return false;
    }

    @Override // io.sentry.IConnectionStatusProvider
    public void d(IConnectionStatusProvider.a aVar) {
    }
}
