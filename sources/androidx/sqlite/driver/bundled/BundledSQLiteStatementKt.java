package androidx.sqlite.driver.bundled;

import dalvik.annotation.optimization.FastNative;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class BundledSQLiteStatementKt {
    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindBlob(long j7, int i10, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindDouble(long j7, int i10, double d10);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindLong(long j7, int i10, long j9);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindNull(long j7, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindText(long j7, int i10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClearBindings(long j7);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClose(long j7);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native byte[] nativeGetBlob(long j7, int i10);

    @FastNative
    private static final native int nativeGetColumnCount(long j7);

    @FastNative
    private static final native String nativeGetColumnName(long j7, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native int nativeGetColumnType(long j7, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native double nativeGetDouble(long j7, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native long nativeGetLong(long j7, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native String nativeGetText(long j7, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeReset(long j7);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean nativeStep(long j7);
}
