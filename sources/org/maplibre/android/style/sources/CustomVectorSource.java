package org.maplibre.android.style.sources;

import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class CustomVectorSource extends Source {
    @a
    private final void cancelTile(int i10, int i11, int i12) {
        throw null;
    }

    @a
    private final void fetchTile(int i10, int i11, int i12) {
        throw null;
    }

    @a
    private final native void initialize(String str, int i10, int i11);

    @a
    private final native void nativeInvalidateTile(int i10, int i11, int i12);

    @a
    private final native void nativeSetTileData(int i10, int i11, int i12, byte[] bArr, int i13);

    @a
    private final native void nativeSetTileError(int i10, int i11, int i12, String str);

    @a
    private final void onRemovedFromMap() {
        throw null;
    }

    @a
    public final native void finalize() throws Throwable;

    @a
    private final void onAddedToMap() {
    }
}
