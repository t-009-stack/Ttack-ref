package com.github.luben.zstd;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdOutputStream extends FilterOutputStream {
    private ZstdOutputStreamNoFinalizer inner;

    @Deprecated
    public ZstdOutputStream(OutputStream outputStream, int i10, boolean z3, boolean z10) throws IOException {
        super(outputStream);
        ZstdOutputStreamNoFinalizer zstdOutputStreamNoFinalizer = new ZstdOutputStreamNoFinalizer(outputStream, i10);
        this.inner = zstdOutputStreamNoFinalizer;
        zstdOutputStreamNoFinalizer.setCloseFrameOnFlush(z3);
        this.inner.setChecksum(z10);
    }

    public static long recommendedCOutSize() {
        return ZstdOutputStreamNoFinalizer.recommendedCOutSize();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inner.close();
    }

    public void finalize() throws Throwable {
        close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.inner.flush();
    }

    public ZstdOutputStream setChainLog(int i10) throws IOException {
        this.inner.setChainLog(i10);
        return this;
    }

    public ZstdOutputStream setChecksum(boolean z3) throws IOException {
        this.inner.setChecksum(z3);
        return this;
    }

    public ZstdOutputStream setCloseFrameOnFlush(boolean z3) {
        this.inner.setCloseFrameOnFlush(z3);
        return this;
    }

    public ZstdOutputStream setDict(byte[] bArr) throws IOException {
        this.inner.setDict(bArr);
        return this;
    }

    public ZstdOutputStream setHashLog(int i10) throws IOException {
        this.inner.setHashLog(i10);
        return this;
    }

    public ZstdOutputStream setJobSize(int i10) throws IOException {
        this.inner.setJobSize(i10);
        return this;
    }

    public ZstdOutputStream setLevel(int i10) throws IOException {
        this.inner.setLevel(i10);
        return this;
    }

    public ZstdOutputStream setLong(int i10) throws IOException {
        this.inner.setLong(i10);
        return this;
    }

    public ZstdOutputStream setMinMatch(int i10) throws IOException {
        this.inner.setMinMatch(i10);
        return this;
    }

    public ZstdOutputStream setOverlapLog(int i10) throws IOException {
        this.inner.setOverlapLog(i10);
        return this;
    }

    public ZstdOutputStream setSearchLog(int i10) throws IOException {
        this.inner.setSearchLog(i10);
        return this;
    }

    public ZstdOutputStream setStrategy(int i10) throws IOException {
        this.inner.setStrategy(i10);
        return this;
    }

    public ZstdOutputStream setTargetLength(int i10) throws IOException {
        this.inner.setTargetLength(i10);
        return this;
    }

    public ZstdOutputStream setWindowLog(int i10) throws IOException {
        this.inner.setWindowLog(i10);
        return this;
    }

    public ZstdOutputStream setWorkers(int i10) throws IOException {
        this.inner.setWorkers(i10);
        return this;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.inner.write(bArr, i10, i11);
    }

    public ZstdOutputStream setDict(ZstdDictCompress zstdDictCompress) throws IOException {
        this.inner.setDict(zstdDictCompress);
        return this;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        this.inner.write(i10);
    }

    @Deprecated
    public ZstdOutputStream(OutputStream outputStream, int i10, boolean z3) throws IOException {
        super(outputStream);
        ZstdOutputStreamNoFinalizer zstdOutputStreamNoFinalizer = new ZstdOutputStreamNoFinalizer(outputStream, i10);
        this.inner = zstdOutputStreamNoFinalizer;
        zstdOutputStreamNoFinalizer.setCloseFrameOnFlush(z3);
    }

    public ZstdOutputStream(OutputStream outputStream, int i10) throws IOException {
        this(outputStream, NoPool.INSTANCE);
        this.inner.setLevel(i10);
    }

    public ZstdOutputStream(OutputStream outputStream) throws IOException {
        this(outputStream, NoPool.INSTANCE);
    }

    public ZstdOutputStream(OutputStream outputStream, BufferPool bufferPool, int i10) throws IOException {
        this(outputStream, bufferPool);
        this.inner.setLevel(i10);
    }

    public ZstdOutputStream(OutputStream outputStream, BufferPool bufferPool) throws IOException {
        super(outputStream);
        this.inner = new ZstdOutputStreamNoFinalizer(outputStream, bufferPool);
    }

    @Deprecated
    public void setFinalize(boolean z3) {
    }
}
