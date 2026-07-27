package l0;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Stream;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f11622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f11623b;

        a() {
        }
    }

    static long a(RandomAccessFile randomAccessFile, a aVar) throws IOException {
        CRC32 crc32 = new CRC32();
        long j6 = aVar.f11623b;
        randomAccessFile.seek(aVar.f11622a);
        int iMin = (int) Math.min(Http2Stream.EMIT_BUFFER_SIZE, j6);
        byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        while (true) {
            int i6 = randomAccessFile.read(bArr, 0, iMin);
            if (i6 == -1) {
                break;
            }
            crc32.update(bArr, 0, i6);
            j6 -= (long) i6;
            if (j6 == 0) {
                break;
            }
            iMin = (int) Math.min(Http2Stream.EMIT_BUFFER_SIZE, j6);
        }
        return crc32.getValue();
    }

    static a b(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length() - 22;
        if (length < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j6 = length - 65536;
        long j7 = j6 >= 0 ? j6 : 0L;
        int iReverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(length);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                a aVar = new a();
                aVar.f11623b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                aVar.f11622a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                return aVar;
            }
            length--;
        } while (length >= j7);
        throw new ZipException("End Of Central Directory signature not found");
    }

    static long c(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            return a(randomAccessFile, b(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }
}
