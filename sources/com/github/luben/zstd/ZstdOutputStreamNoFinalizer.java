package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdOutputStreamNoFinalizer extends FilterOutputStream {
    private static final int dstSize;
    private final BufferPool bufferPool;
    private boolean closeFrameOnFlush;
    private final byte[] dst;
    private final ByteBuffer dstByteBuffer;
    private long dstPos;
    private boolean frameClosed;
    private boolean frameStarted;
    private boolean isClosed;
    private long srcPos;
    private final long stream;

    static {
        Native.load();
        dstSize = (int) recommendedCOutSize();
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream, int i10) throws IOException {
        this(outputStream, NoPool.INSTANCE);
        Zstd.setCompressionLevel(this.stream, i10);
    }

    private native int compressStream(long j7, byte[] bArr, int i10, byte[] bArr2, int i11);

    private static native long createCStream();

    private native int endStream(long j7, byte[] bArr, int i10);

    private native int flushStream(long j7, byte[] bArr, int i10);

    private static native int freeCStream(long j7);

    public static native long recommendedCOutSize();

    private native int resetCStream(long j7);

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        close(true);
    }

    public synchronized void closeWithoutClosingParentStream() throws IOException {
        close(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (com.github.luben.zstd.Zstd.isError(r2) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r6.dst, 0, (int) r6.dstPos);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r0 > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r6.frameClosed = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        ((java.io.FilterOutputStream) r6).out.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        throw new com.github.luben.zstd.ZstdIOException(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
    
        r0 = flushStream(r6.stream, r6.dst, com.github.luben.zstd.ZstdOutputStreamNoFinalizer.dstSize);
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (com.github.luben.zstd.Zstd.isError(r2) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r6.dst, 0, (int) r6.dstPos);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r0 > 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
    
        throw new com.github.luben.zstd.ZstdIOException(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
    
        if (r6.closeFrameOnFlush != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
    
        r0 = endStream(r6.stream, r6.dst, com.github.luben.zstd.ZstdOutputStreamNoFinalizer.dstSize);
        r2 = r0;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void flush() throws java.io.IOException {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.isClosed     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L62
            boolean r0 = r6.frameClosed     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L60
            boolean r0 = r6.closeFrameOnFlush     // Catch: java.lang.Throwable -> L2f
            r1 = 0
            if (r0 == 0) goto L37
        Le:
            long r2 = r6.stream     // Catch: java.lang.Throwable -> L2f
            byte[] r0 = r6.dst     // Catch: java.lang.Throwable -> L2f
            int r4 = com.github.luben.zstd.ZstdOutputStreamNoFinalizer.dstSize     // Catch: java.lang.Throwable -> L2f
            int r0 = r6.endStream(r2, r0, r4)     // Catch: java.lang.Throwable -> L2f
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L2f
            boolean r4 = com.github.luben.zstd.Zstd.isError(r2)     // Catch: java.lang.Throwable -> L2f
            if (r4 != 0) goto L31
            java.io.OutputStream r2 = r6.out     // Catch: java.lang.Throwable -> L2f
            byte[] r3 = r6.dst     // Catch: java.lang.Throwable -> L2f
            long r4 = r6.dstPos     // Catch: java.lang.Throwable -> L2f
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L2f
            r2.write(r3, r1, r4)     // Catch: java.lang.Throwable -> L2f
            if (r0 > 0) goto Le
            r0 = 1
            r6.frameClosed = r0     // Catch: java.lang.Throwable -> L2f
            goto L54
        L2f:
            r0 = move-exception
            goto L6a
        L31:
            com.github.luben.zstd.ZstdIOException r0 = new com.github.luben.zstd.ZstdIOException     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L2f
            throw r0     // Catch: java.lang.Throwable -> L2f
        L37:
            long r2 = r6.stream     // Catch: java.lang.Throwable -> L2f
            byte[] r0 = r6.dst     // Catch: java.lang.Throwable -> L2f
            int r4 = com.github.luben.zstd.ZstdOutputStreamNoFinalizer.dstSize     // Catch: java.lang.Throwable -> L2f
            int r0 = r6.flushStream(r2, r0, r4)     // Catch: java.lang.Throwable -> L2f
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L2f
            boolean r4 = com.github.luben.zstd.Zstd.isError(r2)     // Catch: java.lang.Throwable -> L2f
            if (r4 != 0) goto L5a
            java.io.OutputStream r2 = r6.out     // Catch: java.lang.Throwable -> L2f
            byte[] r3 = r6.dst     // Catch: java.lang.Throwable -> L2f
            long r4 = r6.dstPos     // Catch: java.lang.Throwable -> L2f
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L2f
            r2.write(r3, r1, r4)     // Catch: java.lang.Throwable -> L2f
            if (r0 > 0) goto L37
        L54:
            java.io.OutputStream r0 = r6.out     // Catch: java.lang.Throwable -> L2f
            r0.flush()     // Catch: java.lang.Throwable -> L2f
            goto L60
        L5a:
            com.github.luben.zstd.ZstdIOException r0 = new com.github.luben.zstd.ZstdIOException     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L2f
            throw r0     // Catch: java.lang.Throwable -> L2f
        L60:
            monitor-exit(r6)
            return
        L62:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = "StreamClosed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2f
            throw r0     // Catch: java.lang.Throwable -> L2f
        L6a:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.luben.zstd.ZstdOutputStreamNoFinalizer.flush():void");
    }

    public synchronized ZstdOutputStreamNoFinalizer setChainLog(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionChainLog = Zstd.setCompressionChainLog(this.stream, i10);
                if (Zstd.isError(compressionChainLog)) {
                    throw new ZstdIOException(compressionChainLog);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setChecksum(boolean z3) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionChecksums = Zstd.setCompressionChecksums(this.stream, z3);
                if (Zstd.isError(compressionChecksums)) {
                    throw new ZstdIOException(compressionChecksums);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setCloseFrameOnFlush(boolean z3) {
        if (this.frameClosed) {
            this.closeFrameOnFlush = z3;
        } else {
            throw new IllegalStateException("Change of parameter on initialized stream");
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setDict(byte[] bArr) throws IOException {
        try {
            if (this.frameClosed) {
                long loadDictCompress = Zstd.loadDictCompress(this.stream, bArr, bArr.length);
                if (Zstd.isError(loadDictCompress)) {
                    throw new ZstdIOException(loadDictCompress);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setHashLog(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionHashLog = Zstd.setCompressionHashLog(this.stream, i10);
                if (Zstd.isError(compressionHashLog)) {
                    throw new ZstdIOException(compressionHashLog);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setJobSize(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionJobSize = Zstd.setCompressionJobSize(this.stream, i10);
                if (Zstd.isError(compressionJobSize)) {
                    throw new ZstdIOException(compressionJobSize);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setLevel(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionLevel = Zstd.setCompressionLevel(this.stream, i10);
                if (Zstd.isError(compressionLevel)) {
                    throw new ZstdIOException(compressionLevel);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setLong(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionLong = Zstd.setCompressionLong(this.stream, i10);
                if (Zstd.isError(compressionLong)) {
                    throw new ZstdIOException(compressionLong);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setMinMatch(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionMinMatch = Zstd.setCompressionMinMatch(this.stream, i10);
                if (Zstd.isError(compressionMinMatch)) {
                    throw new ZstdIOException(compressionMinMatch);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setOverlapLog(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionOverlapLog = Zstd.setCompressionOverlapLog(this.stream, i10);
                if (Zstd.isError(compressionOverlapLog)) {
                    throw new ZstdIOException(compressionOverlapLog);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setSearchLog(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionSearchLog = Zstd.setCompressionSearchLog(this.stream, i10);
                if (Zstd.isError(compressionSearchLog)) {
                    throw new ZstdIOException(compressionSearchLog);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setStrategy(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionStrategy = Zstd.setCompressionStrategy(this.stream, i10);
                if (Zstd.isError(compressionStrategy)) {
                    throw new ZstdIOException(compressionStrategy);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setTargetLength(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionTargetLength = Zstd.setCompressionTargetLength(this.stream, i10);
                if (Zstd.isError(compressionTargetLength)) {
                    throw new ZstdIOException(compressionTargetLength);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setWindowLog(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionWindowLog = Zstd.setCompressionWindowLog(this.stream, i10);
                if (Zstd.isError(compressionWindowLog)) {
                    throw new ZstdIOException(compressionWindowLog);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setWorkers(int i10) throws IOException {
        try {
            if (this.frameClosed) {
                long compressionWorkers = Zstd.setCompressionWorkers(this.stream, i10);
                if (Zstd.isError(compressionWorkers)) {
                    throw new ZstdIOException(compressionWorkers);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i10, int i11) throws IOException {
        Throwable th;
        ZstdOutputStreamNoFinalizer zstdOutputStreamNoFinalizer;
        try {
            try {
                if (!this.isClosed) {
                    if (this.frameClosed) {
                        try {
                            long resetCStream = resetCStream(this.stream);
                            if (!Zstd.isError(resetCStream)) {
                                this.frameClosed = false;
                                this.frameStarted = true;
                            } else {
                                throw new ZstdIOException(resetCStream);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            zstdOutputStreamNoFinalizer = this;
                            throw th;
                        }
                    }
                    int i12 = i10 + i11;
                    this.srcPos = i10;
                    while (this.srcPos < i12) {
                        ZstdOutputStreamNoFinalizer zstdOutputStreamNoFinalizer2 = this;
                        byte[] bArr2 = bArr;
                        long compressStream = zstdOutputStreamNoFinalizer2.compressStream(this.stream, this.dst, dstSize, bArr2, i12);
                        if (!Zstd.isError(compressStream)) {
                            long j7 = zstdOutputStreamNoFinalizer2.dstPos;
                            if (j7 > 0) {
                                ((FilterOutputStream) zstdOutputStreamNoFinalizer2).out.write(zstdOutputStreamNoFinalizer2.dst, 0, (int) j7);
                            }
                            this = zstdOutputStreamNoFinalizer2;
                            bArr = bArr2;
                        } else {
                            throw new ZstdIOException(compressStream);
                        }
                    }
                    return;
                }
                throw new IOException("StreamClosed");
            } catch (Throwable th3) {
                th = th3;
                zstdOutputStreamNoFinalizer = this;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream) throws IOException {
        this(outputStream, NoPool.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        if (r7.frameClosed == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        r1 = endStream(r7.stream, r7.dst, com.github.luben.zstd.ZstdOutputStreamNoFinalizer.dstSize);
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (com.github.luben.zstd.Zstd.isError(r3) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        ((java.io.FilterOutputStream) r7).out.write(r7.dst, 0, (int) r7.dstPos);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r1 > 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
    
        throw new com.github.luben.zstd.ZstdIOException(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        if (r8 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
    
        ((java.io.FilterOutputStream) r7).out.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r7.isClosed = true;
        r7.bufferPool.release(r7.dstByteBuffer);
        freeCStream(r7.stream);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void close(boolean r8) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.isClosed
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            boolean r1 = r7.frameStarted     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            if (r1 != 0) goto L23
            long r3 = r7.stream     // Catch: java.lang.Throwable -> L1b
            int r1 = r7.resetCStream(r3)     // Catch: java.lang.Throwable -> L1b
            long r3 = (long) r1     // Catch: java.lang.Throwable -> L1b
            boolean r1 = com.github.luben.zstd.Zstd.isError(r3)     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            r7.frameClosed = r2     // Catch: java.lang.Throwable -> L1b
            goto L23
        L1b:
            r8 = move-exception
            goto L61
        L1d:
            com.github.luben.zstd.ZstdIOException r8 = new com.github.luben.zstd.ZstdIOException     // Catch: java.lang.Throwable -> L1b
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L1b
            throw r8     // Catch: java.lang.Throwable -> L1b
        L23:
            boolean r1 = r7.frameClosed     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L4b
        L27:
            long r3 = r7.stream     // Catch: java.lang.Throwable -> L1b
            byte[] r1 = r7.dst     // Catch: java.lang.Throwable -> L1b
            int r5 = com.github.luben.zstd.ZstdOutputStreamNoFinalizer.dstSize     // Catch: java.lang.Throwable -> L1b
            int r1 = r7.endStream(r3, r1, r5)     // Catch: java.lang.Throwable -> L1b
            long r3 = (long) r1     // Catch: java.lang.Throwable -> L1b
            boolean r5 = com.github.luben.zstd.Zstd.isError(r3)     // Catch: java.lang.Throwable -> L1b
            if (r5 != 0) goto L45
            java.io.OutputStream r3 = r7.out     // Catch: java.lang.Throwable -> L1b
            byte[] r4 = r7.dst     // Catch: java.lang.Throwable -> L1b
            long r5 = r7.dstPos     // Catch: java.lang.Throwable -> L1b
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L1b
            r3.write(r4, r2, r5)     // Catch: java.lang.Throwable -> L1b
            if (r1 > 0) goto L27
            goto L4b
        L45:
            com.github.luben.zstd.ZstdIOException r8 = new com.github.luben.zstd.ZstdIOException     // Catch: java.lang.Throwable -> L1b
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L1b
            throw r8     // Catch: java.lang.Throwable -> L1b
        L4b:
            if (r8 == 0) goto L52
            java.io.OutputStream r8 = r7.out     // Catch: java.lang.Throwable -> L1b
            r8.close()     // Catch: java.lang.Throwable -> L1b
        L52:
            r7.isClosed = r0
            com.github.luben.zstd.BufferPool r8 = r7.bufferPool
            java.nio.ByteBuffer r0 = r7.dstByteBuffer
            r8.release(r0)
            long r7 = r7.stream
            freeCStream(r7)
            return
        L61:
            r7.isClosed = r0
            com.github.luben.zstd.BufferPool r0 = r7.bufferPool
            java.nio.ByteBuffer r1 = r7.dstByteBuffer
            r0.release(r1)
            long r0 = r7.stream
            freeCStream(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.luben.zstd.ZstdOutputStreamNoFinalizer.close(boolean):void");
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream, BufferPool bufferPool, int i10) throws IOException {
        this(outputStream, bufferPool);
        Zstd.setCompressionLevel(this.stream, i10);
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream, BufferPool bufferPool) throws IOException {
        super(outputStream);
        this.srcPos = 0L;
        this.dstPos = 0L;
        this.isClosed = false;
        this.closeFrameOnFlush = false;
        this.frameClosed = true;
        this.frameStarted = false;
        this.stream = createCStream();
        this.bufferPool = bufferPool;
        ByteBuffer arrayBackedBuffer = Zstd.getArrayBackedBuffer(bufferPool, dstSize);
        this.dstByteBuffer = arrayBackedBuffer;
        this.dst = arrayBackedBuffer.array();
    }

    public synchronized ZstdOutputStreamNoFinalizer setDict(ZstdDictCompress zstdDictCompress) throws IOException {
        try {
            if (this.frameClosed) {
                long loadFastDictCompress = Zstd.loadFastDictCompress(this.stream, zstdDictCompress);
                if (Zstd.isError(loadFastDictCompress)) {
                    throw new ZstdIOException(loadFastDictCompress);
                }
            } else {
                throw new IllegalStateException("Change of parameter on initialized stream");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }
}
