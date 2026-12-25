package org.maplibre.android.snapshotter;

import a3.d;
import android.os.Handler;
import android.os.Looper;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import h.a;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.maps.Image;
import org.maplibre.android.storage.FileSource;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.sources.Source;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class MapSnapshotter {

    @a
    private final long nativePtr;

    @a
    private final native void nativeAddImages(Image[] imageArr);

    @a
    private final native void nativeAddLayerAbove(long j7, String str);

    @a
    private final native void nativeAddLayerAt(long j7, int i10);

    @a
    private final native void nativeAddLayerBelow(long j7, String str);

    @a
    private final native void nativeAddSource(Source source, long j7);

    @a
    private final native JsonObject nativeGetGlobalState();

    @a
    private final native Layer nativeGetLayer(String str);

    @a
    private final native Source nativeGetSource(String str);

    @a
    private final native boolean nativeIsStyleLoaded();

    @a
    private final native void nativeSetGlobalStateProperty(String str, JsonElement jsonElement);

    @a
    public native void finalize() throws Throwable;

    @a
    public final native void nativeCancel();

    @a
    public final native void nativeInitialize(MapSnapshotter mapSnapshotter, FileSource fileSource, float f10, int i10, int i11, String str, String str2, LatLngBounds latLngBounds, CameraPosition cameraPosition, boolean z3, boolean z10, String str3, float f11, float f12, float f13, float f14);

    @a
    public final native void nativeStart();

    @a
    public final void onDidFailLoadingStyle(String str) {
        j.f("reason", str);
        onSnapshotFailed(str);
    }

    @a
    public final void onSnapshotFailed(String str) {
        j.f("reason", str);
        new Handler(Looper.getMainLooper()).post(new a3.a(25, this, str));
    }

    @a
    public final void onSnapshotReady(MapSnapshot mapSnapshot) {
        j.f("snapshot", mapSnapshot);
        new Handler(Looper.getMainLooper()).post(new d(19, this, mapSnapshot));
    }

    @a
    public final void onStyleImageMissing(String str) {
        j.f("imageName", str);
    }

    @a
    public final native void setCameraPosition(CameraPosition cameraPosition);

    @a
    public final native void setPadding(int i10, int i11, int i12, int i13);

    @a
    public final native void setRegion(LatLngBounds latLngBounds);

    @a
    public final native void setSize(int i10, int i11);

    @a
    public final native void setStyleJson(String str);

    @a
    public final native void setStyleUrl(String str);

    @a
    public final void onDidFinishLoadingStyle() {
    }
}
