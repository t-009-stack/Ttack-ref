package androidx.graphics.path;

import android.graphics.Path;
import dalvik.annotation.optimization.FastNative;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class PathIteratorPreApi34Impl {
    static {
        System.loadLibrary("androidx.graphics.path");
    }

    private final native long createInternalPathIterator(Path path, int i10, float f10);

    private final native void destroyInternalPathIterator(long j7);

    @FastNative
    private final native boolean internalPathIteratorHasNext(long j7);

    @FastNative
    private final native int internalPathIteratorNext(long j7, float[] fArr, int i10);

    @FastNative
    private final native int internalPathIteratorPeek(long j7);

    @FastNative
    private final native int internalPathIteratorRawSize(long j7);

    @FastNative
    private final native int internalPathIteratorSize(long j7);

    public final void finalize() {
        destroyInternalPathIterator(0L);
    }
}
