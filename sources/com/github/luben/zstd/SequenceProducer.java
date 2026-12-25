package com.github.luben.zstd;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface SequenceProducer {
    long createState();

    void freeState(long j7);

    long getFunctionPointer();
}
