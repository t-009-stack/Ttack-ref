package org.maplibre.android.offline;

import android.os.Handler;
import android.os.Looper;
import h.a;
import org.maplibre.android.MapLibre;
import org.maplibre.android.storage.FileSource;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class OfflineRegion {

    /* renamed from: a, reason: collision with root package name */
    public final FileSource f7497a;

    /* renamed from: b, reason: collision with root package name */
    public final OfflineRegionDefinition f7498b;

    @a
    private final long nativePtr;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface OfflineRegionDeleteCallback {
        void onDelete();

        void onError(String str);
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface OfflineRegionInvalidateCallback {
        void onError(String str);

        void onInvalidate();
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface OfflineRegionObserver {
        void mapboxTileCountLimitExceeded(long j7);

        void onError(OfflineRegionError offlineRegionError);

        void onStatusChanged(OfflineRegionStatus offlineRegionStatus);
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface OfflineRegionStatusCallback {
        void onError(String str);

        void onStatus(OfflineRegionStatus offlineRegionStatus);
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    @a
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public interface OfflineRegionUpdateMetadataCallback {
        void onError(String str);

        void onUpdate(byte[] bArr);
    }

    static {
        za.a.a();
    }

    @a
    private OfflineRegion(long j7, FileSource fileSource, long j9, OfflineRegionDefinition offlineRegionDefinition, byte[] bArr) {
        new Handler(Looper.getMainLooper());
        j.e("getApplicationContext(...)", MapLibre.getApplicationContext());
        this.f7497a = fileSource;
        this.f7498b = offlineRegionDefinition;
        initialize(j7, fileSource);
    }

    @a
    private final native void deleteOfflineRegion(OfflineRegionDeleteCallback offlineRegionDeleteCallback);

    @a
    private final native void getOfflineRegionStatus(OfflineRegionStatusCallback offlineRegionStatusCallback);

    @a
    private final native void initialize(long j7, FileSource fileSource);

    @a
    private final native void invalidateOfflineRegion(OfflineRegionInvalidateCallback offlineRegionInvalidateCallback);

    @a
    private final native void setOfflineRegionDownloadState(int i10);

    @a
    private final native void setOfflineRegionObserver(OfflineRegionObserver offlineRegionObserver);

    @a
    private final native void updateOfflineRegionMetadata(byte[] bArr, OfflineRegionUpdateMetadataCallback offlineRegionUpdateMetadataCallback);

    @a
    public final native void finalize();
}
