package androidx.sqlite.driver.bundled;

import dalvik.annotation.optimization.FastNative;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class BundledSQLiteConnectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClose(long j7);

    @FastNative
    private static final native boolean nativeInTransaction(long j7);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeLoadExtension(long j7, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativePrepare(long j7, String str);
}
