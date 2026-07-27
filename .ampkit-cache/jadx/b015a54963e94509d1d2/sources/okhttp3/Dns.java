package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface Dns {
    public static final Dns SYSTEM = new Dns() { // from class: ck0
        @Override // okhttp3.Dns
        public final List lookup(String str) {
            return dk0.a(str);
        }
    };

    List<InetAddress> lookup(String str) throws UnknownHostException;
}
