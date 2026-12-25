package org.maplibre.android.offline;

import h.a;
import org.maplibre.android.storage.FileSource;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class OfflineManager {

    @a
    private final long nativePtr;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface CreateOfflineRegionCallback {
        void onCreate(OfflineRegion offlineRegion);

        void onError(String str);
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface FileSourceCallback {
        void onError(String str);

        void onSuccess();
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface GetOfflineRegionCallback {
        void onError(String str);

        void onRegion(OfflineRegion offlineRegion);

        void onRegionNotFound();
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface ListOfflineRegionsCallback {
        void onError(String str);

        void onList(OfflineRegion[] offlineRegionArr);
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface MergeOfflineRegionsCallback {
        void onError(String str);

        void onMerge(OfflineRegion[] offlineRegionArr);
    }

    static {
        za.a.a();
    }

    @a
    private final native void createOfflineRegion(FileSource fileSource, OfflineRegionDefinition offlineRegionDefinition, byte[] bArr, CreateOfflineRegionCallback createOfflineRegionCallback);

    @a
    private final native void getOfflineRegion(FileSource fileSource, long j7, GetOfflineRegionCallback getOfflineRegionCallback);

    @a
    private final native void initialize(FileSource fileSource);

    @a
    private final native void listOfflineRegions(FileSource fileSource, ListOfflineRegionsCallback listOfflineRegionsCallback);

    @a
    private final native void mergeOfflineRegions(FileSource fileSource, String str, MergeOfflineRegionsCallback mergeOfflineRegionsCallback);

    @a
    private final native void nativeClearAmbientCache(FileSourceCallback fileSourceCallback);

    @a
    private final native void nativeInvalidateAmbientCache(FileSourceCallback fileSourceCallback);

    @a
    private final native void nativePackDatabase(FileSourceCallback fileSourceCallback);

    @a
    private final native void nativeResetDatabase(FileSourceCallback fileSourceCallback);

    @a
    private final native void nativeSetMaximumAmbientCacheSize(long j7, FileSourceCallback fileSourceCallback);

    @a
    public final native void finalize() throws Throwable;

    @a
    public final native void putResourceWithUrl(String str, byte[] bArr, long j7, long j9, String str2, boolean z3);

    @a
    public final native void runPackDatabaseAutomatically(boolean z3);

    @a
    public final native void setOfflineMapboxTileCountLimit(long j7);
}
