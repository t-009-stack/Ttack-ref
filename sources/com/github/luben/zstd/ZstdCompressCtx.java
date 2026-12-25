package com.github.luben.zstd;

import com.github.luben.zstd.Zstd;
import com.github.luben.zstd.util.Native;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdCompressCtx extends AutoCloseBase {
    private long nativePtr;
    private ZstdDictCompress compression_dict = null;
    private SequenceProducer seqprod = null;
    private long seqprod_state = 0;

    static {
        Native.load();
    }

    public ZstdCompressCtx() {
        this.nativePtr = 0L;
        long init = init();
        this.nativePtr = init;
        if (0 != init) {
            storeFence();
            return;
        }
        throw new IllegalStateException("ZSTD_createCompressCtx failed");
    }

    private static native long compressByteArray0(long j7, byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13);

    private static native long compressDirectByteBuffer0(long j7, ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13);

    private static native long compressDirectByteBufferStream0(long j7, ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13, int i14);

    private void ensureOpen() {
        if (this.nativePtr != 0) {
        } else {
            throw new IllegalStateException("Compression context is closed");
        }
    }

    private static native void free(long j7);

    private static native ZstdFrameProgression getFrameProgression0(long j7);

    private static native long init();

    private native long loadCDict0(long j7, byte[] bArr);

    private native long loadCDictFast0(long j7, ZstdDictCompress zstdDictCompress);

    private static native long reset0(long j7);

    private static native void setChecksum0(long j7, boolean z3);

    private static native void setContentSize0(long j7, boolean z3);

    private static native void setDictID0(long j7, boolean z3);

    private static native void setLevel0(long j7, int i10);

    private static native long setPledgedSrcSize0(long j7, long j9);

    @Override // com.github.luben.zstd.AutoCloseBase, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    public int compress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int compressDirectByteBuffer = compressDirectByteBuffer(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position());
        byteBuffer2.position(byteBuffer2.limit());
        byteBuffer.position(byteBuffer.position() + compressDirectByteBuffer);
        return compressDirectByteBuffer;
    }

    public int compressByteArray(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        Objects.checkFromIndexSize(i12, i13, bArr2.length);
        Objects.checkFromIndexSize(i10, i11, bArr.length);
        ensureOpen();
        acquireSharedLock();
        try {
            long compressByteArray0 = compressByteArray0(this.nativePtr, bArr, i10, i11, bArr2, i12, i13);
            if (!Zstd.isError(compressByteArray0)) {
                if (compressByteArray0 <= 2147483647L) {
                    int i14 = (int) compressByteArray0;
                    releaseSharedLock();
                    return i14;
                }
                throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
            }
            throw new ZstdException(compressByteArray0);
        } catch (Throwable th) {
            releaseSharedLock();
            throw th;
        }
    }

    public int compressDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11, ByteBuffer byteBuffer2, int i12, int i13) {
        ensureOpen();
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                Objects.checkFromIndexSize(i12, i13, byteBuffer2.limit());
                Objects.checkFromIndexSize(i10, i11, byteBuffer.limit());
                acquireSharedLock();
                try {
                    long compressDirectByteBuffer0 = compressDirectByteBuffer0(this.nativePtr, byteBuffer, i10, i11, byteBuffer2, i12, i13);
                    if (!Zstd.isError(compressDirectByteBuffer0)) {
                        if (compressDirectByteBuffer0 <= 2147483647L) {
                            int i14 = (int) compressDirectByteBuffer0;
                            releaseSharedLock();
                            return i14;
                        }
                        throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
                    }
                    throw new ZstdException(compressDirectByteBuffer0);
                } catch (Throwable th) {
                    releaseSharedLock();
                    throw th;
                }
            }
            throw new IllegalArgumentException("dstBuff must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuff must be a direct buffer");
    }

    public boolean compressDirectByteBufferStream(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, EndDirective endDirective) {
        boolean z3;
        ensureOpen();
        acquireSharedLock();
        try {
            long compressDirectByteBufferStream0 = compressDirectByteBufferStream0(this.nativePtr, byteBuffer, byteBuffer.position(), byteBuffer.limit(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit(), endDirective.value());
            if ((2147483648L & compressDirectByteBufferStream0) == 0) {
                byteBuffer2.position((int) (2147483647L & compressDirectByteBufferStream0));
                byteBuffer.position(((int) (compressDirectByteBufferStream0 >>> 32)) & Integer.MAX_VALUE);
                if ((compressDirectByteBufferStream0 >>> 63) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return z3;
            }
            long j7 = -(compressDirectByteBufferStream0 & 255);
            throw new ZstdException(j7, Zstd.getErrorName(j7));
        } finally {
            releaseSharedLock();
        }
    }

    @Override // com.github.luben.zstd.AutoCloseBase
    public void doClose() {
        long j7 = this.nativePtr;
        if (j7 != 0) {
            free(j7);
            this.nativePtr = 0L;
            SequenceProducer sequenceProducer = this.seqprod;
            if (sequenceProducer != null) {
                sequenceProducer.freeState(this.seqprod_state);
                this.seqprod = null;
            }
        }
    }

    public ZstdFrameProgression getFrameProgression() {
        ensureOpen();
        acquireSharedLock();
        try {
            return getFrameProgression0(this.nativePtr);
        } finally {
            releaseSharedLock();
        }
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    public ZstdCompressCtx loadDict(ZstdDictCompress zstdDictCompress) {
        ensureOpen();
        acquireSharedLock();
        zstdDictCompress.acquireSharedLock();
        try {
            long loadCDictFast0 = loadCDictFast0(this.nativePtr, zstdDictCompress);
            if (!Zstd.isError(loadCDictFast0)) {
                this.compression_dict = zstdDictCompress;
                return this;
            }
            throw new ZstdException(loadCDictFast0);
        } finally {
            zstdDictCompress.releaseSharedLock();
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx registerSequenceProducer(SequenceProducer sequenceProducer) {
        ensureOpen();
        acquireSharedLock();
        try {
            try {
                SequenceProducer sequenceProducer2 = this.seqprod;
                if (sequenceProducer2 != null) {
                    sequenceProducer2.freeState(this.seqprod_state);
                    this.seqprod = null;
                }
                if (sequenceProducer == null) {
                    Zstd.registerSequenceProducer(this.nativePtr, 0L, 0L);
                } else {
                    long createState = sequenceProducer.createState();
                    this.seqprod_state = createState;
                    Zstd.registerSequenceProducer(this.nativePtr, createState, sequenceProducer.getFunctionPointer());
                    this.seqprod = sequenceProducer;
                }
                releaseSharedLock();
                return this;
            } catch (Exception e) {
                this.seqprod = null;
                Zstd.registerSequenceProducer(this.nativePtr, 0L, 0L);
                throw e;
            }
        } catch (Throwable th) {
            releaseSharedLock();
            throw th;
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

    public ZstdCompressCtx setChainLog(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionChainLog = Zstd.setCompressionChainLog(this.nativePtr, i10);
            if (!Zstd.isError(compressionChainLog)) {
                return this;
            }
            throw new ZstdException(compressionChainLog);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setChecksum(boolean z3) {
        ensureOpen();
        acquireSharedLock();
        setChecksum0(this.nativePtr, z3);
        releaseSharedLock();
        return this;
    }

    public ZstdCompressCtx setContentSize(boolean z3) {
        ensureOpen();
        acquireSharedLock();
        setContentSize0(this.nativePtr, z3);
        releaseSharedLock();
        return this;
    }

    public ZstdCompressCtx setDictID(boolean z3) {
        ensureOpen();
        acquireSharedLock();
        setDictID0(this.nativePtr, z3);
        releaseSharedLock();
        return this;
    }

    public ZstdCompressCtx setEnableLongDistanceMatching(Zstd.ParamSwitch paramSwitch) {
        ensureOpen();
        acquireSharedLock();
        try {
            long enableLongDistanceMatching = Zstd.setEnableLongDistanceMatching(this.nativePtr, paramSwitch.getValue());
            if (!Zstd.isError(enableLongDistanceMatching)) {
                return this;
            }
            throw new ZstdException(enableLongDistanceMatching);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setHashLog(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionHashLog = Zstd.setCompressionHashLog(this.nativePtr, i10);
            if (!Zstd.isError(compressionHashLog)) {
                return this;
            }
            throw new ZstdException(compressionHashLog);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setJobSize(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionJobSize = Zstd.setCompressionJobSize(this.nativePtr, i10);
            if (!Zstd.isError(compressionJobSize)) {
                return this;
            }
            throw new ZstdException(compressionJobSize);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setLevel(int i10) {
        ensureOpen();
        acquireSharedLock();
        setLevel0(this.nativePtr, i10);
        releaseSharedLock();
        return this;
    }

    public ZstdCompressCtx setLong(int i10) {
        ensureOpen();
        acquireSharedLock();
        Zstd.setCompressionLong(this.nativePtr, i10);
        releaseSharedLock();
        return this;
    }

    public ZstdCompressCtx setMagicless(boolean z3) {
        ensureOpen();
        acquireSharedLock();
        Zstd.setCompressionMagicless(this.nativePtr, z3);
        releaseSharedLock();
        return this;
    }

    public ZstdCompressCtx setMinMatch(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionMinMatch = Zstd.setCompressionMinMatch(this.nativePtr, i10);
            if (!Zstd.isError(compressionMinMatch)) {
                return this;
            }
            throw new ZstdException(compressionMinMatch);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setOverlapLog(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionOverlapLog = Zstd.setCompressionOverlapLog(this.nativePtr, i10);
            if (!Zstd.isError(compressionOverlapLog)) {
                return this;
            }
            throw new ZstdException(compressionOverlapLog);
        } finally {
            releaseSharedLock();
        }
    }

    public void setPledgedSrcSize(long j7) {
        ensureOpen();
        acquireSharedLock();
        try {
            long pledgedSrcSize0 = setPledgedSrcSize0(this.nativePtr, j7);
            if (!Zstd.isError(pledgedSrcSize0)) {
            } else {
                throw new ZstdException(pledgedSrcSize0);
            }
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setSearchForExternalRepcodes(Zstd.ParamSwitch paramSwitch) {
        ensureOpen();
        acquireSharedLock();
        try {
            long searchForExternalRepcodes = Zstd.setSearchForExternalRepcodes(this.nativePtr, paramSwitch.getValue());
            if (!Zstd.isError(searchForExternalRepcodes)) {
                return this;
            }
            throw new ZstdException(searchForExternalRepcodes);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setSearchLog(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionSearchLog = Zstd.setCompressionSearchLog(this.nativePtr, i10);
            if (!Zstd.isError(compressionSearchLog)) {
                return this;
            }
            throw new ZstdException(compressionSearchLog);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setSequenceProducerFallback(boolean z3) {
        ensureOpen();
        acquireSharedLock();
        try {
            long sequenceProducerFallback = Zstd.setSequenceProducerFallback(this.nativePtr, z3);
            if (!Zstd.isError(sequenceProducerFallback)) {
                return this;
            }
            throw new ZstdException(sequenceProducerFallback);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setStrategy(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionStrategy = Zstd.setCompressionStrategy(this.nativePtr, i10);
            if (!Zstd.isError(compressionStrategy)) {
                return this;
            }
            throw new ZstdException(compressionStrategy);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setTargetLength(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionTargetLength = Zstd.setCompressionTargetLength(this.nativePtr, i10);
            if (!Zstd.isError(compressionTargetLength)) {
                return this;
            }
            throw new ZstdException(compressionTargetLength);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setValidateSequences(Zstd.ParamSwitch paramSwitch) {
        ensureOpen();
        acquireSharedLock();
        try {
            long validateSequences = Zstd.setValidateSequences(this.nativePtr, paramSwitch.getValue());
            if (!Zstd.isError(validateSequences)) {
                return this;
            }
            throw new ZstdException(validateSequences);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setWindowLog(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionWindowLog = Zstd.setCompressionWindowLog(this.nativePtr, i10);
            if (!Zstd.isError(compressionWindowLog)) {
                return this;
            }
            throw new ZstdException(compressionWindowLog);
        } finally {
            releaseSharedLock();
        }
    }

    public ZstdCompressCtx setWorkers(int i10) {
        ensureOpen();
        acquireSharedLock();
        try {
            long compressionWorkers = Zstd.setCompressionWorkers(this.nativePtr, i10);
            if (!Zstd.isError(compressionWorkers)) {
                return this;
            }
            throw new ZstdException(compressionWorkers);
        } finally {
            releaseSharedLock();
        }
    }

    public ByteBuffer compress(ByteBuffer byteBuffer) throws ZstdException {
        long compressBound = Zstd.compressBound(byteBuffer.limit() - byteBuffer.position());
        if (compressBound <= 2147483647L) {
            int i10 = (int) compressBound;
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i10);
            int compressDirectByteBuffer = compressDirectByteBuffer(allocateDirect, 0, i10, byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
            byteBuffer.position(byteBuffer.limit());
            allocateDirect.limit(compressDirectByteBuffer);
            return allocateDirect;
        }
        throw new ZstdException(Zstd.errGeneric(), "Max output size is greater than MAX_INT");
    }

    public ZstdCompressCtx loadDict(byte[] bArr) {
        ensureOpen();
        acquireSharedLock();
        try {
            long loadCDict0 = loadCDict0(this.nativePtr, bArr);
            if (!Zstd.isError(loadCDict0)) {
                this.compression_dict = null;
                return this;
            }
            throw new ZstdException(loadCDict0);
        } finally {
            releaseSharedLock();
        }
    }

    public int compress(byte[] bArr, byte[] bArr2) {
        return compressByteArray(bArr, 0, bArr.length, bArr2, 0, bArr2.length);
    }

    public byte[] compress(byte[] bArr) {
        long compressBound = Zstd.compressBound(bArr.length);
        if (compressBound <= 2147483647L) {
            int i10 = (int) compressBound;
            byte[] bArr2 = new byte[i10];
            return Arrays.copyOfRange(bArr2, 0, compressByteArray(bArr2, 0, i10, bArr, 0, bArr.length));
        }
        throw new ZstdException(Zstd.errGeneric(), "Max output size is greater than MAX_INT");
    }
}
