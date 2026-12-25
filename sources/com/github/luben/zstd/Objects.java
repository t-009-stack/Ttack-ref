package com.github.luben.zstd;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class Objects {
    public static void checkFromIndexSize(int i10, int i11, int i12) {
        if ((i12 | i10 | i11) >= 0 && i11 <= i12 - i10) {
        } else {
            throw new IndexOutOfBoundsException(String.format("Range [%s, %<s + %s) out of bounds for length %s", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
    }
}
