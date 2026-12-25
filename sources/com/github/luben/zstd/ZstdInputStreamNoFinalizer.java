package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdInputStreamNoFinalizer extends FilterInputStream {
    private static final int srcBuffSize;
    private final BufferPool bufferPool;
    private long dstPos;
    private boolean frameFinished;
    private boolean isClosed;
    private boolean isContinuous;
    private boolean needRead;
    private final byte[] src;
    private final ByteBuffer srcByteBuffer;
    private long srcPos;
    private long srcSize;
    private final long stream;

    static {
        Native.load();
        srcBuffSize = (int) recommendedDInSize();
    }

    public ZstdInputStreamNoFinalizer(InputStream inputStream) throws IOException {
        this(inputStream, NoPool.INSTANCE);
    }

    private static native long createDStream();

    private native int decompressStream(long j7, byte[] bArr, int i10, byte[] bArr2, int i11);

    private static native int freeDStream(long j7);

    private native int initDStream(long j7);

    public static native long recommendedDInSize();

    public static native long recommendedDOutSize();

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        if (!this.isClosed) {
            if (!this.needRead) {
                return 1;
            }
            return ((FilterInputStream) this).in.available();
        }
        throw new IOException("Stream closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.bufferPool.release(this.srcByteBuffer);
        freeDStream(this.stream);
        ((FilterInputStream) this).in.close();
    }

    public synchronized boolean getContinuous() {
        return this.isContinuous;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i10 >= 0) {
            if (i11 <= bArr.length - i10) {
                int i12 = 0;
                if (i11 == 0) {
                    return 0;
                }
                while (i12 == 0) {
                    i12 = readInternal(bArr, i10, i11);
                }
                return i12;
            }
        }
        throw new IndexOutOfBoundsException("Requested length " + i11 + " from offset " + i10 + " in buffer of size " + bArr.length);
    }

    public int readInternal(byte[] bArr, int i10, int i11) throws IOException {
        long j7;
        if (!this.isClosed) {
            if (i10 >= 0 && i11 <= bArr.length - i10) {
                int i12 = i10 + i11;
                long j9 = i10;
                this.dstPos = j9;
                long j10 = -1;
                while (true) {
                    j7 = this.dstPos;
                    long j11 = i12;
                    if (j7 >= j11 || j10 >= j7) {
                        break;
                    }
                    boolean z3 = false;
                    if (this.needRead && (((FilterInputStream) this).in.available() > 0 || this.dstPos == j9)) {
                        long read = ((FilterInputStream) this).in.read(this.src, 0, srcBuffSize);
                        this.srcSize = read;
                        this.srcPos = 0L;
                        if (read < 0) {
                            this.srcSize = 0L;
                            if (this.frameFinished) {
                                return -1;
                            }
                            if (this.isContinuous) {
                                long j12 = (int) (this.dstPos - j9);
                                this.srcSize = j12;
                                if (j12 <= 0) {
                                    return -1;
                                }
                                return (int) j12;
                            }
                            throw new ZstdIOException(Zstd.errCorruptionDetected(), "Truncated source");
                        }
                        this.frameFinished = false;
                    }
                    long j13 = this.dstPos;
                    int decompressStream = decompressStream(this.stream, bArr, i12, this.src, (int) this.srcSize);
                    long j14 = decompressStream;
                    if (!Zstd.isError(j14)) {
                        if (decompressStream == 0) {
                            this.frameFinished = true;
                            if (this.srcPos == this.srcSize) {
                                z3 = true;
                            }
                            this.needRead = z3;
                            return (int) (this.dstPos - j9);
                        }
                        if (this.dstPos < j11) {
                            z3 = true;
                        }
                        this.needRead = z3;
                        j10 = j13;
                    } else {
                        throw new ZstdIOException(j14);
                    }
                }
                return (int) (j7 - j9);
            }
            throw new IndexOutOfBoundsException("Requested length " + i11 + " from offset " + i10 + " in buffer of size " + bArr.length);
        }
        throw new IOException("Stream closed");
    }

    public synchronized ZstdInputStreamNoFinalizer setContinuous(boolean z3) {
        this.isContinuous = z3;
        return this;
    }

    public synchronized ZstdInputStreamNoFinalizer setDict(byte[] bArr) throws IOException {
        long loadDictDecompress = Zstd.loadDictDecompress(this.stream, bArr, bArr.length);
        if (Zstd.isError(loadDictDecompress)) {
            throw new ZstdIOException(loadDictDecompress);
        }
        return this;
    }

    public synchronized ZstdInputStreamNoFinalizer setLongMax(int i10) throws IOException {
        long decompressionLongMax = Zstd.setDecompressionLongMax(this.stream, i10);
        if (Zstd.isError(decompressionLongMax)) {
            throw new ZstdIOException(decompressionLongMax);
        }
        return this;
    }

    public synchronized ZstdInputStreamNoFinalizer setRefMultipleDDicts(boolean z3) throws IOException {
        long refMultipleDDicts = Zstd.setRefMultipleDDicts(this.stream, z3);
        if (Zstd.isError(refMultipleDDicts)) {
            throw new ZstdIOException(refMultipleDDicts);
        }
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j7) throws IOException {
        if (!this.isClosed) {
            if (j7 <= 0) {
                return 0L;
            }
            int recommendedDOutSize = (int) recommendedDOutSize();
            if (recommendedDOutSize > j7) {
                recommendedDOutSize = (int) j7;
            }
            ByteBuffer arrayBackedBuffer = Zstd.getArrayBackedBuffer(this.bufferPool, recommendedDOutSize);
            try {
                byte[] array = arrayBackedBuffer.array();
                long j9 = j7;
                while (j9 > 0) {
                    int read = read(array, 0, (int) Math.min(recommendedDOutSize, j9));
                    if (read < 0) {
                        break;
                    }
                    j9 -= read;
                }
                return j7 - j9;
            } finally {
                this.bufferPool.release(arrayBackedBuffer);
            }
        }
        throw new IOException("Stream closed");
    }

    public ZstdInputStreamNoFinalizer(InputStream inputStream, BufferPool bufferPool) throws IOException {
        super(inputStream);
        this.dstPos = 0L;
        this.srcPos = 0L;
        this.srcSize = 0L;
        this.needRead = true;
        this.isContinuous = false;
        this.frameFinished = true;
        this.isClosed = false;
        this.bufferPool = bufferPool;
        ByteBuffer arrayBackedBuffer = Zstd.getArrayBackedBuffer(bufferPool, srcBuffSize);
        this.srcByteBuffer = arrayBackedBuffer;
        this.src = arrayBackedBuffer.array();
        synchronized (this) {
            long createDStream = createDStream();
            this.stream = createDStream;
            initDStream(createDStream);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        try {
            byte[] bArr = new byte[1];
            int i10 = 0;
            while (i10 == 0) {
                i10 = readInternal(bArr, 0, 1);
            }
            if (i10 != 1) {
                return -1;
            }
            return bArr[0] & 255;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized ZstdInputStreamNoFinalizer setDict(ZstdDictDecompress zstdDictDecompress) throws IOException {
        zstdDictDecompress.acquireSharedLock();
        try {
            long loadFastDictDecompress = Zstd.loadFastDictDecompress(this.stream, zstdDictDecompress);
            if (Zstd.isError(loadFastDictDecompress)) {
                throw new ZstdIOException(loadFastDictDecompress);
            }
        } finally {
            zstdDictDecompress.releaseSharedLock();
        }
        return this;
    }
}
