package com.github.luben.zstd;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class BaseZstdBufferDecompressingStreamNoFinalizer implements Closeable {
    private int consumed;
    private int produced;
    protected ByteBuffer source;
    protected long stream;
    protected boolean closed = false;
    private boolean finishedFrame = false;
    private boolean streamEnd = false;

    public BaseZstdBufferDecompressingStreamNoFinalizer(ByteBuffer byteBuffer) {
        this.source = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.closed) {
            try {
                freeDStream(this.stream);
            } finally {
                this.closed = true;
                this.source = null;
            }
        }
    }

    public abstract long createDStream();

    public abstract long decompressStream(long j7, ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13);

    public abstract long freeDStream(long j7);

    public boolean hasRemaining() {
        if (!this.streamEnd) {
            if (this.source.hasRemaining() || !this.finishedFrame) {
                return true;
            }
            return false;
        }
        return false;
    }

    public abstract long initDStream(long j7);

    public abstract int read(ByteBuffer byteBuffer) throws IOException;

    public int readInternal(ByteBuffer byteBuffer, boolean z3) throws IOException {
        if (!this.closed) {
            boolean z10 = false;
            if (this.streamEnd) {
                return 0;
            }
            long j7 = this.stream;
            int position = byteBuffer.position();
            int remaining = byteBuffer.remaining();
            ByteBuffer byteBuffer2 = this.source;
            long decompressStream = decompressStream(j7, byteBuffer, position, remaining, byteBuffer2, byteBuffer2.position(), this.source.remaining());
            if (!Zstd.isError(decompressStream)) {
                ByteBuffer byteBuffer3 = this.source;
                byteBuffer3.position(byteBuffer3.position() + this.consumed);
                byteBuffer.position(byteBuffer.position() + this.produced);
                if (!this.source.hasRemaining()) {
                    ByteBuffer refill = refill(this.source);
                    this.source = refill;
                    if (!z3 && refill.isDirect()) {
                        throw new IllegalArgumentException("Source buffer should be a non-direct buffer");
                    }
                    if (z3 && !this.source.isDirect()) {
                        throw new IllegalArgumentException("Source buffer should be a direct buffer");
                    }
                }
                if (decompressStream == 0) {
                    z10 = true;
                }
                this.finishedFrame = z10;
                if (z10) {
                    this.streamEnd = !this.source.hasRemaining();
                }
                return this.produced;
            }
            throw new ZstdIOException(decompressStream);
        }
        throw new IOException("Stream closed");
    }

    public BaseZstdBufferDecompressingStreamNoFinalizer setDict(byte[] bArr) throws IOException {
        long loadDictDecompress = Zstd.loadDictDecompress(this.stream, bArr, bArr.length);
        if (Zstd.isError(loadDictDecompress)) {
            throw new ZstdIOException(loadDictDecompress);
        }
        return this;
    }

    public BaseZstdBufferDecompressingStreamNoFinalizer setLongMax(int i10) throws IOException {
        long decompressionLongMax = Zstd.setDecompressionLongMax(this.stream, i10);
        if (!Zstd.isError(decompressionLongMax)) {
            return this;
        }
        throw new ZstdIOException(decompressionLongMax);
    }

    public BaseZstdBufferDecompressingStreamNoFinalizer setDict(ZstdDictDecompress zstdDictDecompress) throws IOException {
        zstdDictDecompress.acquireSharedLock();
        try {
            long loadFastDictDecompress = Zstd.loadFastDictDecompress(this.stream, zstdDictDecompress);
            if (Zstd.isError(loadFastDictDecompress)) {
                throw new ZstdIOException(loadFastDictDecompress);
            }
            return this;
        } finally {
            zstdDictDecompress.releaseSharedLock();
        }
    }

    public ByteBuffer refill(ByteBuffer byteBuffer) {
        return byteBuffer;
    }
}
