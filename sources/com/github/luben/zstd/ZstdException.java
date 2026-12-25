package com.github.luben.zstd;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ZstdException extends RuntimeException {
    private long code;

    public ZstdException(long j7) {
        this(Zstd.getErrorCode(j7), Zstd.getErrorName(j7));
    }

    public long getErrorCode() {
        return this.code;
    }

    public ZstdException(long j7, String str) {
        super(str);
        this.code = j7;
    }
}
