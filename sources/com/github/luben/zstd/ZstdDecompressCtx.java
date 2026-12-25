package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdDecompressCtx extends AutoCloseBase {
    private ZstdDictDecompress decompression_dict = null;
    private long nativePtr;

    static {
        Native.load();
    }

    public ZstdDecompressCtx() {
        this.nativePtr = 0L;
        long init = init();
        this.nativePtr = init;
        if (0 != init) {
            storeFence();
            return;
        }
        throw new IllegalStateException("ZSTD_createDeCompressCtx failed");
    }

    private static native long decompressByteArray0(long j7, byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13);

    private static native long decompressByteArrayToDirectByteBuffer0(long j7, ByteBuffer byteBuffer, int i10, int i11, byte[] bArr, int i12, int i13);

    private static native long decompressDirectByteBuffer0(long j7, ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13);

    private static native long decompressDirectByteBufferStream0(long j7, ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13);

    private static native long decompressDirectByteBufferToByteArray0(long j7, byte[] bArr, int i10, int i11, ByteBuffer byteBuffer, int i12, int i13);

    private void ensureOpen() {
        if (this.nativePtr != 0) {
        } else {
            throw new IllegalStateException("Decompression context is closed");
        }
    }

    private static native void free(long j7);

    private static native long init();

    private static native long loadDDict0(long j7, byte[] bArr);

    private static native long loadDDictFast0(long j7, ZstdDictDecompress zstdDictDecompress);

    private static native long reset0(long j7);

    @Override // com.github.luben.zstd.AutoCloseBase, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    public int decompress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws ZstdException {
        int decompressDirectByteBuffer = decompressDirectByteBuffer(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position());
        byteBuffer2.position(byteBuffer2.limit());
        byteBuffer.position(byteBuffer.position() + decompressDirectByteBuffer);
        return decompressDirectByteBuffer;
    }

    public int decompressByteArray(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        Objects.checkFromIndexSize(i12, i13, bArr2.length);
        Objects.checkFromIndexSize(i10, i11, bArr.length);
        ensureOpen();
        acquireSharedLock();
        try {
            long decompressByteArray0 = decompressByteArray0(this.nativePtr, bArr, i10, i11, bArr2, i12, i13);
            if (!Zstd.isError(decompressByteArray0)) {
                if (decompressByteArray0 <= 2147483647L) {
                    int i14 = (int) decompressByteArray0;
                    releaseSharedLock();
                    return i14;
                }
                throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
            }
            throw new ZstdException(decompressByteArray0);
        } catch (Throwable th) {
            releaseSharedLock();
            throw th;
        }
    }

    public int decompressByteArrayToDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11, byte[] bArr, int i12, int i13) {
        if (byteBuffer.isDirect()) {
            Objects.checkFromIndexSize(i12, i13, bArr.length);
            Objects.checkFromIndexSize(i10, i11, byteBuffer.limit());
            ensureOpen();
            acquireSharedLock();
            try {
                long decompressByteArrayToDirectByteBuffer0 = decompressByteArrayToDirectByteBuffer0(this.nativePtr, byteBuffer, i10, i11, bArr, i12, i13);
                if (!Zstd.isError(decompressByteArrayToDirectByteBuffer0)) {
                    if (decompressByteArrayToDirectByteBuffer0 <= 2147483647L) {
                        int i14 = (int) decompressByteArrayToDirectByteBuffer0;
                        releaseSharedLock();
                        return i14;
                    }
                    throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
                }
                throw new ZstdException(decompressByteArrayToDirectByteBuffer0);
            } catch (Throwable th) {
                releaseSharedLock();
                throw th;
            }
        }
        throw new IllegalArgumentException("dstBuff must be a direct buffer");
    }

    public int decompressDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13) {
        ensureOpen();
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                Objects.checkFromIndexSize(i12, i13, byteBuffer2.limit());
                Objects.checkFromIndexSize(i10, i11, byteBuffer.limit());
                acquireSharedLock();
                try {
                    long decompressDirectByteBuffer0 = decompressDirectByteBuffer0(this.nativePtr, byteBuffer, i10, i11, byteBuffer2, i12, i13);
                    if (!Zstd.isError(decompressDirectByteBuffer0)) {
                        if (decompressDirectByteBuffer0 <= 2147483647L) {
                            int i14 = (int) decompressDirectByteBuffer0;
                            releaseSharedLock();
                            return i14;
                        }
                        throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
                    }
                    throw new ZstdException(decompressDirectByteBuffer0);
                } catch (Throwable th) {
                    releaseSharedLock();
                    throw th;
                }
            }
            throw new IllegalArgumentException("dstBuff must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuff must be a direct buffer");
    }

    public boolean decompressDirectByteBufferStream(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        boolean z3;
        ensureOpen();
        acquireSharedLock();
        try {
            long decompressDirectByteBufferStream0 = decompressDirectByteBufferStream0(this.nativePtr, byteBuffer, byteBuffer.position(), byteBuffer.limit(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit());
            if ((2147483648L & decompressDirectByteBufferStream0) == 0) {
                byteBuffer2.position((int) (2147483647L & decompressDirectByteBufferStream0));
                byteBuffer.position(((int) (decompressDirectByteBufferStream0 >>> 32)) & Integer.MAX_VALUE);
                if ((decompressDirectByteBufferStream0 >>> 63) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return z3;
            }
            long j7 = -(decompressDirectByteBufferStream0 & 255);
            throw new ZstdException(j7, Zstd.getErrorName(j7));
        } finally {
            releaseSharedLock();
        }
    }

    public int decompressDirectByteBufferToByteArray(byte[] bArr, int i10, int i11, ByteBuffer byteBuffer, int i12, int i13) {
        if (byteBuffer.isDirect()) {
            Objects.checkFromIndexSize(i12, i13, byteBuffer.limit());
            Objects.checkFromIndexSize(i10, i11, bArr.length);
            ensureOpen();
            acquireSharedLock();
            try {
                long decompressDirectByteBufferToByteArray0 = decompressDirectByteBufferToByteArray0(this.nativePtr, bArr, i10, i11, byteBuffer, i12, i13);
                if (!Zstd.isError(decompressDirectByteBufferToByteArray0)) {
                    if (decompressDirectByteBufferToByteArray0 <= 2147483647L) {
                        int i14 = (int) decompressDirectByteBufferToByteArray0;
                        releaseSharedLock();
                        return i14;
                    }
                    throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
                }
                throw new ZstdException(decompressDirectByteBufferToByteArray0);
            } catch (Throwable th) {
                releaseSharedLock();
                throw th;
            }
        }
        throw new IllegalArgumentException("srcBuff must be a direct buffer");
    }

    @Override // com.github.luben.zstd.AutoCloseBase
    public void doClose() {
        long j7 = this.nativePtr;
        if (j7 != 0) {
            free(j7);
            this.nativePtr = 0L;
        }
    }

    public ZstdDecompressCtx loadDict(ZstdDictDecompress zstdDictDecompress) {
        ensureOpen();
        acquireSharedLock();
        zstdDictDecompress.acquireSharedLock();
        try {
            long loadDDictFast0 = loadDDictFast0(this.nativePtr, zstdDictDecompress);
            if (!Zstd.isError(loadDDictFast0)) {
                this.decompression_dict = zstdDictDecompress;
                return this;
            }
            throw new ZstdException(loadDDictFast0);
        } finally {
            zstdDictDecompress.releaseSharedLock();
            releaseSharedLock();
        }
    }

    public void reset() {
        ensureOpen();
        acquireSharedLock();
        try {
            long reset0 = reset0(this.nativePtr);
            if (!Zstd.isError(reset0)) {
            } else {
                throw new ZstdException(reset0);
            }
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdDecompressCtx setMagicless(boolean z3) {
        ensureOpen();
        acquireSharedLock();
        Zstd.setDecompressionMagicless(this.nativePtr, z3);
        releaseSharedLock();
        return this;
    }

    public int decompress(ByteBuffer byteBuffer, byte[] bArr) throws ZstdException {
        int decompressByteArrayToDirectByteBuffer = decompressByteArrayToDirectByteBuffer(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), bArr, 0, bArr.length);
        byteBuffer.position(byteBuffer.position() + decompressByteArrayToDirectByteBuffer);
        return decompressByteArrayToDirectByteBuffer;
    }

    public int decompress(byte[] bArr, ByteBuffer byteBuffer) throws ZstdException {
        int decompressDirectByteBufferToByteArray = decompressDirectByteBufferToByteArray(bArr, 0, bArr.length, byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
        byteBuffer.position(byteBuffer.limit());
        return decompressDirectByteBufferToByteArray;
    }

    public ZstdDecompressCtx loadDict(byte[] bArr) {
        ensureOpen();
        acquireSharedLock();
        try {
            long loadDDict0 = loadDDict0(this.nativePtr, bArr);
            if (!Zstd.isError(loadDDict0)) {
                this.decompression_dict = null;
                return this;
            }
            throw new ZstdException(loadDDict0);
        } finally {
            releaseSharedLock();
        }
    }

    public ByteBuffer decompress(ByteBuffer byteBuffer, int i10) throws ZstdException {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i10);
        decompressDirectByteBuffer(allocateDirect, 0, i10, byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
        byteBuffer.position(byteBuffer.limit());
        return allocateDirect;
    }

    public int decompress(byte[] bArr, byte[] bArr2) {
        return decompressByteArray(bArr, 0, bArr.length, bArr2, 0, bArr2.length);
    }

    public byte[] decompress(byte[] bArr, int i10) throws ZstdException {
        return decompress(bArr, 0, bArr.length, i10);
    }

    public byte[] decompress(byte[] bArr, int i10, int i11, int i12) throws ZstdException {
        if (i12 >= 0) {
            byte[] bArr2 = new byte[i12];
            int decompressByteArray = decompressByteArray(bArr2, 0, i12, bArr, i10, i11);
            return decompressByteArray != i12 ? Arrays.copyOfRange(bArr2, 0, decompressByteArray) : bArr2;
        }
        throw new ZstdException(Zstd.errGeneric(), "Original size should not be negative");
    }
}
