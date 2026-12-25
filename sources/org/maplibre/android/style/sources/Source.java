package org.maplibre.android.style.sources;

import com.google.gson.JsonObject;
import f2.d;
import h.a;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class Source {
    private static final String TAG = "Mbgl-Source";
    protected boolean detached;

    @a
    private long nativePtr;

    static {
        za.a.a();
    }

    @a
    public Source(long j7) {
        checkThread();
        this.nativePtr = j7;
    }

    public void checkThread() {
        d.i(TAG);
    }

    public String getAttribution() {
        checkThread();
        return nativeGetAttribution();
    }

    public String getId() {
        checkThread();
        return nativeGetId();
    }

    public Integer getMaxOverscaleFactorForParentTiles() {
        return nativeGetMaxOverscaleFactorForParentTiles();
    }

    public Long getMinimumTileUpdateInterval() {
        return nativeGetMinimumTileUpdateInterval();
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    public Integer getPrefetchZoomDelta() {
        return nativeGetPrefetchZoomDelta();
    }

    public Boolean isVolatile() {
        return nativeIsVolatile();
    }

    @a
    public native String nativeGetAttribution();

    @a
    public native JsonObject nativeGetFeatureState(String str, String str2);

    @a
    public native String nativeGetId();

    @a
    public native Integer nativeGetMaxOverscaleFactorForParentTiles();

    @a
    public native Long nativeGetMinimumTileUpdateInterval();

    @a
    public native Integer nativeGetPrefetchZoomDelta();

    @a
    public native Boolean nativeIsVolatile();

    @a
    public native boolean nativeRemoveFeatureState(String str, String str2, String str3);

    @a
    public native boolean nativeSetFeatureState(String str, String str2, JsonObject jsonObject);

    @a
    public native void nativeSetMaxOverscaleFactorForParentTiles(Integer num);

    @a
    public native void nativeSetMinimumTileUpdateInterval(Long l10);

    @a
    public native void nativeSetPrefetchZoomDelta(Integer num);

    @a
    public native void nativeSetVolatile(Boolean bool);

    public void setDetached() {
        this.detached = true;
    }

    public void setMaxOverscaleFactorForParentTiles(Integer num) {
        nativeSetMaxOverscaleFactorForParentTiles(num);
    }

    public void setMinimumTileUpdateInterval(Long l10) {
        nativeSetMinimumTileUpdateInterval(l10);
    }

    public void setPrefetchZoomDelta(Integer num) {
        nativeSetPrefetchZoomDelta(num);
    }

    public void setVolatile(Boolean bool) {
        nativeSetVolatile(bool);
    }
}
