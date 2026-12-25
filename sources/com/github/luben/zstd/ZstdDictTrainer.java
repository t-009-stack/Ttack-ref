package com.github.luben.zstd;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdDictTrainer {
    private final int allocatedSize;
    private final int dictSize;
    private long filledSize;
    private int level;
    private final List<Integer> sampleSizes;
    private final ByteBuffer trainingSamples;

    public ZstdDictTrainer(int i10, int i11) {
        this(i10, i11, Zstd.defaultCompressionLevel());
    }

    private int[] copyToIntArray(List<Integer> list) {
        int[] iArr = new int[list.size()];
        Iterator<Integer> it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        return iArr;
    }

    public synchronized boolean addSample(byte[] bArr) {
        if (this.filledSize + bArr.length > this.allocatedSize) {
            return false;
        }
        this.trainingSamples.put(bArr);
        this.sampleSizes.add(Integer.valueOf(bArr.length));
        this.filledSize += bArr.length;
        return true;
    }

    public byte[] trainSamples() throws ZstdException {
        return trainSamples(false);
    }

    public ByteBuffer trainSamplesDirect() throws ZstdException {
        return trainSamplesDirect(false);
    }

    public ZstdDictTrainer(int i10, int i11, int i12) {
        this.trainingSamples = ByteBuffer.allocateDirect(i10);
        this.sampleSizes = new ArrayList();
        this.allocatedSize = i10;
        this.dictSize = i11;
        this.level = i12;
    }

    public byte[] trainSamples(boolean z3) throws ZstdException {
        ByteBuffer trainSamplesDirect = trainSamplesDirect(z3);
        byte[] bArr = new byte[trainSamplesDirect.remaining()];
        trainSamplesDirect.get(bArr);
        return bArr;
    }

    public synchronized ByteBuffer trainSamplesDirect(boolean z3) throws ZstdException {
        ByteBuffer allocateDirect;
        allocateDirect = ByteBuffer.allocateDirect(this.dictSize);
        long trainFromBufferDirect = Zstd.trainFromBufferDirect(this.trainingSamples, copyToIntArray(this.sampleSizes), allocateDirect, z3, this.level);
        if (!Zstd.isError(trainFromBufferDirect)) {
            allocateDirect.limit(Long.valueOf(trainFromBufferDirect).intValue());
        } else {
            allocateDirect.limit(0);
            throw new ZstdException(trainFromBufferDirect);
        }
        return allocateDirect;
    }
}
