package com.netease.nimlib.net.b.b;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends com.netease.nimlib.net.b.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f15795b;

    protected a() {
    }

    @Override // com.netease.nimlib.net.b.c.a, com.netease.nimlib.net.b.c.d
    public void a(Object obj) {
        if (!(obj instanceof ByteBuffer)) {
            super.a(obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        try {
            try {
                try {
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    byteBuffer.flip();
                    ByteBuffer byteBuffer2 = this.f15795b;
                    if (byteBuffer2 == null) {
                        this.f15795b = byteBuffer;
                    } else {
                        if (byteBuffer2.capacity() - this.f15795b.limit() < byteBuffer.remaining()) {
                            a(this.f15797a, byteBuffer.remaining());
                        } else {
                            ByteBuffer byteBuffer3 = this.f15795b;
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer3.remaining() + byteBuffer.remaining());
                            this.f15795b = byteBufferAllocate;
                            byteBufferAllocate.put(byteBuffer3);
                            this.f15795b.flip();
                        }
                        ByteBuffer byteBuffer4 = this.f15795b;
                        byteBuffer4.position(byteBuffer4.limit()).limit(this.f15795b.capacity());
                        this.f15795b.put(byteBuffer);
                        this.f15795b.flip();
                    }
                    a(this.f15795b, arrayList);
                    ByteBuffer byteBuffer5 = this.f15795b;
                    if (byteBuffer5 != null && byteBuffer5.remaining() <= 0) {
                        this.f15795b = null;
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        super.a(arrayList.get(i));
                        i++;
                    }
                } catch (b e) {
                    throw e;
                }
            } catch (Throwable th) {
                throw new b(th);
            }
        } catch (Throwable th2) {
            ByteBuffer byteBuffer6 = this.f15795b;
            if (byteBuffer6 != null && byteBuffer6.remaining() <= 0) {
                this.f15795b = null;
            }
            int size2 = arrayList.size();
            while (i < size2) {
                super.a(arrayList.get(i));
                i++;
            }
            throw th2;
        }
    }

    protected abstract void b(ByteBuffer byteBuffer, List<Object> list) throws Exception;

    protected void c(ByteBuffer byteBuffer, List<Object> list) throws Exception {
        b(byteBuffer, list);
    }

    @Override // com.netease.nimlib.net.b.c.a, com.netease.nimlib.net.b.c.d
    public void k() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        try {
            try {
                ByteBuffer byteBuffer = this.f15795b;
                if (byteBuffer != null) {
                    a(byteBuffer, arrayList);
                    c(this.f15795b, arrayList);
                } else {
                    c(ByteBuffer.allocate(0), arrayList);
                }
            } catch (b e) {
                throw e;
            } catch (Exception e2) {
                throw new b(e2);
            }
        } finally {
            if (this.f15795b != null) {
                this.f15795b = null;
            }
            int size = arrayList.size();
            while (i < size) {
                super.a(arrayList.get(i));
                i++;
            }
            super.k();
        }
    }

    @Override // com.netease.nimlib.net.b.c.a, com.netease.nimlib.net.b.c.d
    public void l() {
        super.l();
    }

    private void a(com.netease.nimlib.net.b.a.d dVar, int i) {
        ByteBuffer byteBuffer = this.f15795b;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining() + i);
        this.f15795b = byteBufferAllocate;
        byteBufferAllocate.put(byteBuffer);
        this.f15795b.flip();
    }

    protected void a(ByteBuffer byteBuffer, List<Object> list) {
        while (byteBuffer.remaining() > 0) {
            try {
                int size = list.size();
                int iRemaining = byteBuffer.remaining();
                b(byteBuffer, list);
                if (size == list.size()) {
                    if (iRemaining == byteBuffer.remaining()) {
                        return;
                    }
                } else if (iRemaining == byteBuffer.remaining()) {
                    throw new b(getClass().getSimpleName() + ".decode() did not read anything but decoded a message.");
                }
            } catch (b e) {
                throw e;
            } catch (Throwable th) {
                throw new b(th);
            }
        }
    }
}
