package okhttp3.dnsoverhttps;

import io.jsonwebtoken.JwtParser;
import java.io.EOFException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.n;
import kotlin.collections.v;
import kotlin.jvm.internal.l;
import kotlin.text.x;
import okio.Buffer;
import okio.ByteString;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class DnsRecordCodec {
    private static final int NXDOMAIN = 3;
    private static final int SERVFAIL = 2;
    public static final int TYPE_A = 1;
    public static final int TYPE_AAAA = 28;
    private static final int TYPE_PTR = 12;
    public static final DnsRecordCodec INSTANCE = new DnsRecordCodec();
    private static final Charset ASCII = StandardCharsets.US_ASCII;

    private DnsRecordCodec() {
    }

    private final void skipName(Buffer buffer) throws EOFException {
        byte b6 = buffer.readByte();
        if (b6 < 0) {
            buffer.skip(1L);
            return;
        }
        while (b6 > 0) {
            buffer.skip(b6);
            b6 = buffer.readByte();
        }
    }

    public final List<InetAddress> decodeAnswers(String str, ByteString byteString) throws EOFException, UnknownHostException {
        l.d(str, "hostname");
        l.d(byteString, "byteString");
        ArrayList arrayList = new ArrayList();
        Buffer buffer = new Buffer();
        buffer.write(byteString);
        buffer.readShort();
        int i6 = buffer.readShort() & 65535;
        int i7 = 0;
        if (!((i6 >> 15) != 0)) {
            throw new IllegalArgumentException("not a response".toString());
        }
        int i8 = i6 & 15;
        if (i8 == 2) {
            throw new UnknownHostException(l.i(str, ": SERVFAIL"));
        }
        if (i8 == 3) {
            throw new UnknownHostException(l.i(str, ": NXDOMAIN"));
        }
        int i9 = buffer.readShort() & 65535;
        int i10 = buffer.readShort() & 65535;
        buffer.readShort();
        buffer.readShort();
        int i11 = 0;
        while (i11 < i9) {
            i11++;
            skipName(buffer);
            buffer.readShort();
            buffer.readShort();
        }
        while (i7 < i10) {
            i7++;
            skipName(buffer);
            int i12 = buffer.readShort() & 65535;
            buffer.readShort();
            buffer.readInt();
            int i13 = buffer.readShort() & 65535;
            if (i12 == 1 || i12 == 28) {
                byte[] bArr = new byte[i13];
                buffer.read(bArr);
                InetAddress byAddress = InetAddress.getByAddress(bArr);
                l.c(byAddress, "getByAddress(bytes)");
                arrayList.add(byAddress);
            } else {
                buffer.skip(i13);
            }
        }
        return arrayList;
    }

    public final ByteString encodeQuery(String str, int i6) {
        List<String> listF;
        l.d(str, "host");
        Buffer buffer = new Buffer();
        buffer.writeShort(0);
        buffer.writeShort(256);
        buffer.writeShort(1);
        buffer.writeShort(0);
        buffer.writeShort(0);
        buffer.writeShort(0);
        Buffer buffer2 = new Buffer();
        List listJ0 = x.j0(str, new char[]{JwtParser.SEPARATOR_CHAR}, false, 0, 6, null);
        if (listJ0.isEmpty()) {
            listF = n.f();
        } else {
            ListIterator listIterator = listJ0.listIterator(listJ0.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    listF = v.M(listJ0, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listF = n.f();
        }
        for (String str2 : listF) {
            long jSize$default = Utf8.size$default(str2, 0, 0, 3, null);
            if (!(jSize$default == ((long) str2.length()))) {
                throw new IllegalArgumentException(l.i("non-ascii hostname: ", str).toString());
            }
            buffer2.writeByte((int) jSize$default);
            buffer2.writeUtf8(str2);
        }
        buffer2.writeByte(0);
        buffer2.copyTo(buffer, 0L, buffer2.size());
        buffer.writeShort(i6);
        buffer.writeShort(1);
        return buffer.readByteString();
    }
}
