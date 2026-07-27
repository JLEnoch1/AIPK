package defpackage;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class wp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f27523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f27524b;

    public wp0() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f27523a = byteArrayOutputStream;
        this.f27524b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(EventMessage eventMessage) {
        this.f27523a.reset();
        try {
            b(this.f27524b, eventMessage.f9567a);
            String str = eventMessage.f9568b;
            if (str == null) {
                str = "";
            }
            b(this.f27524b, str);
            this.f27524b.writeLong(eventMessage.f9569c);
            this.f27524b.writeLong(eventMessage.d);
            this.f27524b.write(eventMessage.e);
            this.f27524b.flush();
            return this.f27523a.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
