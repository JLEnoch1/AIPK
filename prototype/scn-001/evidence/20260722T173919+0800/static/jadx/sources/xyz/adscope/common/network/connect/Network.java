package xyz.adscope.common.network.connect;

/* JADX INFO: loaded from: classes6.dex */
public interface Network {
    public static final Network DEFAULT = new Network() { // from class: xyz.adscope.common.network.connect.Network.1
        @Override // xyz.adscope.common.network.connect.Network
        public boolean isAvailable() {
            return true;
        }
    };

    boolean isAvailable();
}
