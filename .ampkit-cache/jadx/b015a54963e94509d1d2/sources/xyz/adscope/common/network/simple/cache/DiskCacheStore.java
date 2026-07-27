package xyz.adscope.common.network.simple.cache;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.secure.Encryption;
import xyz.adscope.common.network.secure.Secret;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DiskCacheStore implements CacheStore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Secret f28190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28191b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28193b;

        public DiskCacheStore build() {
            return new DiskCacheStore(this);
        }

        public Builder password(String str) {
            this.f28193b = str;
            return this;
        }

        private Builder(String str) {
            this.f28192a = str;
        }
    }

    private String a(String str) {
        return this.f28190a.decrypt(str);
    }

    private String b(String str) {
        return this.f28190a.encrypt(str);
    }

    private String c(String str) {
        return Encryption.getMD5ForString(this.f28191b + str);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // xyz.adscope.common.network.simple.cache.CacheStore
    public boolean clear() {
        return IOUtils.delFileOrFolder(this.f28191b);
    }

    @Override // xyz.adscope.common.network.simple.cache.CacheStore
    public Cache get(String str) throws Throwable {
        BufferedReader bufferedReader;
        String strC = c(str);
        BufferedReader bufferedReader2 = null;
        try {
            File file = new File(this.f28191b, strC);
            if (file.exists() && !file.isDirectory()) {
                Cache cache = new Cache();
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    cache.setCode(Integer.parseInt(a(bufferedReader.readLine())));
                    cache.setHeaders(Headers.fromJSONString(a(bufferedReader.readLine())));
                    cache.setBody(Encryption.hexToByteArray(a(bufferedReader.readLine())));
                    cache.setExpires(Long.parseLong(a(bufferedReader.readLine())));
                    IOUtils.closeQuietly(bufferedReader);
                    return cache;
                } catch (Exception unused) {
                    try {
                        IOUtils.delFileOrFolder(new File(this.f28191b, strC));
                        IOUtils.closeQuietly(bufferedReader);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        bufferedReader = bufferedReader2;
                        IOUtils.closeQuietly(bufferedReader);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    IOUtils.closeQuietly(bufferedReader);
                    throw th;
                }
            }
            IOUtils.closeQuietly(null);
            return null;
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = bufferedReader2;
            IOUtils.closeQuietly(bufferedReader);
            throw th;
        }
    }

    @Override // xyz.adscope.common.network.simple.cache.CacheStore
    public boolean remove(String str) {
        return IOUtils.delFileOrFolder(new File(this.f28191b, c(str)));
    }

    @Override // xyz.adscope.common.network.simple.cache.CacheStore
    public boolean replace(String str, Cache cache) {
        String strC = c(str);
        BufferedWriter bufferedWriter = null;
        try {
            if (!TextUtils.isEmpty(strC) && cache != null) {
                if (!IOUtils.createFolder(this.f28191b)) {
                    return false;
                }
                File file = new File(this.f28191b, strC);
                if (!IOUtils.createNewFile(file)) {
                    return false;
                }
                bufferedWriter = IOUtils.toBufferedWriter(new FileWriter(file));
                bufferedWriter.write(b(Integer.toString(cache.getCode())));
                bufferedWriter.newLine();
                bufferedWriter.write(b(Headers.toJSONString(cache.getHeaders())));
                bufferedWriter.newLine();
                bufferedWriter.write(b(Encryption.byteArrayToHex(cache.getBody())));
                bufferedWriter.newLine();
                bufferedWriter.write(b(Long.toString(cache.getExpires())));
                bufferedWriter.flush();
                IOUtils.closeQuietly(bufferedWriter);
                return true;
            }
            return false;
        } catch (Exception unused) {
            IOUtils.delFileOrFolder(new File(this.f28191b, strC));
            return false;
        } finally {
            IOUtils.closeQuietly(bufferedWriter);
        }
    }

    private DiskCacheStore(Builder builder) {
        this.f28191b = builder.f28192a;
        this.f28190a = Encryption.createSecret(TextUtils.isEmpty(builder.f28193b) ? this.f28191b : builder.f28193b);
    }
}
