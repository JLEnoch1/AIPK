package r1;

import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n1.e;
import n1.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f13146c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f13147a = com.google.common.base.b.f5713c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f13148b = com.google.common.base.b.f5712b.newDecoder();

    private String c(ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder;
        try {
            string = this.f13147a.decode(byteBuffer).toString();
            charsetDecoder = this.f13147a;
        } catch (CharacterCodingException unused) {
            this.f13147a.reset();
            byteBuffer.rewind();
            try {
                string = this.f13148b.decode(byteBuffer).toString();
                charsetDecoder = this.f13148b;
            } catch (CharacterCodingException unused2) {
                this.f13148b.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.f13148b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } catch (Throwable th2) {
            this.f13147a.reset();
            byteBuffer.rewind();
            throw th2;
        }
        charsetDecoder.reset();
        byteBuffer.rewind();
        return string;
    }

    @Override // n1.h
    protected n1.a b(e eVar, ByteBuffer byteBuffer) {
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new n1.a(new c(bArr, null, null));
        }
        Matcher matcher = f13146c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strS0 = s0.S0(matcher.group(1));
            String strGroup = matcher.group(2);
            if (strS0 != null) {
                if (strS0.equals("streamurl")) {
                    str2 = strGroup;
                } else if (strS0.equals("streamtitle")) {
                    str = strGroup;
                }
            }
        }
        return new n1.a(new c(bArr, str, str2));
    }
}
