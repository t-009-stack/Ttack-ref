package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdDirectBufferCompressingStreamNoFinalizer implements Closeable, Flushable {
    private int level;
    private final long stream;
    private ByteBuffer target;
    private int consumed = 0;
    private int produced = 0;
    private boolean closed = false;
    private boolean initialized = false;
    private byte[] dict = null;
    private ZstdDictCompress fastDict = null;

    static {
        Native.load();
    }

    public ZstdDirectBufferCompressingStreamNoFinalizer(ByteBuffer byteBuffer, int i10) throws IOException {
        this.level = Zstd.defaultCompressionLevel();
        if (byteBuffer.isDirect()) {
            this.target = byteBuffer;
            this.level = i10;
            this.stream = createCStream();
            return;
        }
        throw new IllegalArgumentException("Target buffer should be a direct buffer");
    }

    private native long compressDirectByteBuffer(long j7, ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13);

    private static native long createCStream();

    private native long endStream(long j7, ByteBuffer byteBuffer, int i10, int i11);

    private native long flushStream(long j7, ByteBuffer byteBuffer, int i10, int i11);

    private static native long freeCStream(long j7);

    private native long initCStream(long j7, int i10);

    private native long initCStreamWithDict(long j7, byte[] bArr, int i10, int i11);

    private native long initCStreamWithFastDict(long j7, ZstdDictCompress zstdDictCompress);

    private static native long recommendedCOutSize();

    public static int recommendedOutputBufferSize() {
        return (int) recommendedCOutSize();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ZstdDirectBufferCompressingStreamNoFinalizer zstdDirectBufferCompressingStreamNoFinalizer;
        if (!this.closed) {
            try {
                if (this.initialized) {
                    while (true) {
                        long j7 = this.stream;
                        ByteBuffer byteBuffer = this.target;
                        zstdDirectBufferCompressingStreamNoFinalizer = this;
                        try {
                            long endStream = zstdDirectBufferCompressingStreamNoFinalizer.endStream(j7, byteBuffer, byteBuffer.position(), this.target.remaining());
                            if (!Zstd.isError(endStream)) {
                                ByteBuffer byteBuffer2 = zstdDirectBufferCompressingStreamNoFinalizer.target;
                                byteBuffer2.position(byteBuffer2.position() + zstdDirectBufferCompressingStreamNoFinalizer.produced);
                                ByteBuffer flushBuffer = zstdDirectBufferCompressingStreamNoFinalizer.flushBuffer(zstdDirectBufferCompressingStreamNoFinalizer.target);
                                zstdDirectBufferCompressingStreamNoFinalizer.target = flushBuffer;
                                if (flushBuffer.isDirect()) {
                                    if (endStream > 0 && !zstdDirectBufferCompressingStreamNoFinalizer.target.hasRemaining()) {
                                        throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                                    }
                                    this = zstdDirectBufferCompressingStreamNoFinalizer;
                                } else {
                                    throw new IllegalArgumentException("Target buffer should be a direct buffer");
                                }
                            } else {
                                throw new ZstdIOException(endStream);
                            }
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            freeCStream(zstdDirectBufferCompressingStreamNoFinalizer.stream);
                            zstdDirectBufferCompressingStreamNoFinalizer.closed = true;
                            zstdDirectBufferCompressingStreamNoFinalizer.initialized = false;
                            zstdDirectBufferCompressingStreamNoFinalizer.target = null;
                            throw th2;
                        }
                    }
                } else {
                    zstdDirectBufferCompressingStreamNoFinalizer = this;
                }
                freeCStream(zstdDirectBufferCompressingStreamNoFinalizer.stream);
                zstdDirectBufferCompressingStreamNoFinalizer.closed = true;
                zstdDirectBufferCompressingStreamNoFinalizer.initialized = false;
                zstdDirectBufferCompressingStreamNoFinalizer.target = null;
            } catch (Throwable th3) {
                th = th3;
                zstdDirectBufferCompressingStreamNoFinalizer = this;
            }
        }
    }

    public void compress(ByteBuffer byteBuffer) throws IOException {
        ZstdDirectBufferCompressingStreamNoFinalizer zstdDirectBufferCompressingStreamNoFinalizer;
        long initCStream;
        if (byteBuffer.isDirect()) {
            if (!this.closed) {
                if (!this.initialized) {
                    ZstdDictCompress zstdDictCompress = this.fastDict;
                    if (zstdDictCompress != null) {
                        zstdDictCompress.acquireSharedLock();
                        try {
                            long initCStreamWithFastDict = initCStreamWithFastDict(this.stream, zstdDictCompress);
                            zstdDictCompress.releaseSharedLock();
                            initCStream = initCStreamWithFastDict;
                            zstdDirectBufferCompressingStreamNoFinalizer = this;
                        } catch (Throwable th) {
                            zstdDictCompress.releaseSharedLock();
                            throw th;
                        }
                    } else {
                        byte[] bArr = this.dict;
                        if (bArr != null) {
                            zstdDirectBufferCompressingStreamNoFinalizer = this;
                            initCStream = zstdDirectBufferCompressingStreamNoFinalizer.initCStreamWithDict(this.stream, bArr, bArr.length, this.level);
                        } else {
                            zstdDirectBufferCompressingStreamNoFinalizer = this;
                            initCStream = zstdDirectBufferCompressingStreamNoFinalizer.initCStream(zstdDirectBufferCompressingStreamNoFinalizer.stream, zstdDirectBufferCompressingStreamNoFinalizer.level);
                        }
                    }
                    if (!Zstd.isError(initCStream)) {
                        zstdDirectBufferCompressingStreamNoFinalizer.initialized = true;
                    } else {
                        throw new ZstdIOException(initCStream);
                    }
                } else {
                    zstdDirectBufferCompressingStreamNoFinalizer = this;
                }
                while (byteBuffer.hasRemaining()) {
                    if (!zstdDirectBufferCompressingStreamNoFinalizer.target.hasRemaining()) {
                        ByteBuffer flushBuffer = zstdDirectBufferCompressingStreamNoFinalizer.flushBuffer(zstdDirectBufferCompressingStreamNoFinalizer.target);
                        zstdDirectBufferCompressingStreamNoFinalizer.target = flushBuffer;
                        if (flushBuffer.isDirect()) {
                            if (!zstdDirectBufferCompressingStreamNoFinalizer.target.hasRemaining()) {
                                throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                            }
                        } else {
                            throw new IllegalArgumentException("Target buffer should be a direct buffer");
                        }
                    }
                    long j7 = zstdDirectBufferCompressingStreamNoFinalizer.stream;
                    ByteBuffer byteBuffer2 = zstdDirectBufferCompressingStreamNoFinalizer.target;
                    ByteBuffer byteBuffer3 = byteBuffer;
                    long compressDirectByteBuffer = zstdDirectBufferCompressingStreamNoFinalizer.compressDirectByteBuffer(j7, byteBuffer2, byteBuffer2.position(), zstdDirectBufferCompressingStreamNoFinalizer.target.remaining(), byteBuffer3, byteBuffer.position(), byteBuffer.remaining());
                    if (!Zstd.isError(compressDirectByteBuffer)) {
                        ByteBuffer byteBuffer4 = zstdDirectBufferCompressingStreamNoFinalizer.target;
                        byteBuffer4.position(byteBuffer4.position() + zstdDirectBufferCompressingStreamNoFinalizer.produced);
                        byteBuffer3.position(byteBuffer3.position() + zstdDirectBufferCompressingStreamNoFinalizer.consumed);
                        byteBuffer = byteBuffer3;
                    } else {
                        throw new ZstdIOException(compressDirectByteBuffer);
                    }
                }
                return;
            }
            throw new IOException("Stream closed");
        }
        throw new IllegalArgumentException("Source buffer should be a direct buffer");
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (!this.closed) {
            if (!this.initialized) {
                return;
            }
            while (true) {
                long j7 = this.stream;
                ByteBuffer byteBuffer = this.target;
                ZstdDirectBufferCompressingStreamNoFinalizer zstdDirectBufferCompressingStreamNoFinalizer = this;
                long flushStream = zstdDirectBufferCompressingStreamNoFinalizer.flushStream(j7, byteBuffer, byteBuffer.position(), this.target.remaining());
                if (!Zstd.isError(flushStream)) {
                    ByteBuffer byteBuffer2 = zstdDirectBufferCompressingStreamNoFinalizer.target;
                    byteBuffer2.position(byteBuffer2.position() + zstdDirectBufferCompressingStreamNoFinalizer.produced);
                    ByteBuffer flushBuffer = zstdDirectBufferCompressingStreamNoFinalizer.flushBuffer(zstdDirectBufferCompressingStreamNoFinalizer.target);
                    zstdDirectBufferCompressingStreamNoFinalizer.target = flushBuffer;
                    if (flushBuffer.isDirect()) {
                        if (flushStream > 0 && !zstdDirectBufferCompressingStreamNoFinalizer.target.hasRemaining()) {
                            throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                        }
                        if (flushStream > 0) {
                            this = zstdDirectBufferCompressingStreamNoFinalizer;
                        } else {
                            return;
                        }
                    } else {
                        throw new IllegalArgumentException("Target buffer should be a direct buffer");
                    }
                } else {
                    throw new ZstdIOException(flushStream);
                }
            }
        } else {
            throw new IOException("Already closed");
        }
    }

    public ZstdDirectBufferCompressingStreamNoFinalizer setDict(byte[] bArr) {
        if (!this.initialized) {
            this.dict = bArr;
            this.fastDict = null;
            return this;
        }
        throw new IllegalStateException("Change of parameter on initialized stream");
    }

    public ZstdDirectBufferCompressingStreamNoFinalizer setDict(ZstdDictCompress zstdDictCompress) {
        if (!this.initialized) {
            this.dict = null;
            this.fastDict = zstdDictCompress;
            return this;
        }
        throw new IllegalStateException("Change of parameter on initialized stream");
    }

    public ByteBuffer flushBuffer(ByteBuffer byteBuffer) throws IOException {
        return byteBuffer;
    }
}
