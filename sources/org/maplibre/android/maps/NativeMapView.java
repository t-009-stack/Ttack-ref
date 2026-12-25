package org.maplibre.android.maps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.maplibre.android.annotations.Marker;
import org.maplibre.android.annotations.Polygon;
import org.maplibre.android.annotations.Polyline;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.geometry.ProjectedMeters;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.renderer.MapRenderer;
import org.maplibre.android.storage.FileSource;
import org.maplibre.android.style.layers.CannotAddLayerException;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.layers.TransitionOptions;
import org.maplibre.android.style.light.Light;
import org.maplibre.android.style.sources.CannotAddSourceException;
import org.maplibre.android.style.sources.Source;
import org.maplibre.android.tile.TileOperation;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.Geometry;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class NativeMapView implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final FileSource f7307a;

    /* renamed from: b, reason: collision with root package name */
    public final MapRenderer f7308b;

    /* renamed from: c, reason: collision with root package name */
    public final Thread f7309c;

    /* renamed from: d, reason: collision with root package name */
    public final f f7310d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7311f;

    /* renamed from: g, reason: collision with root package name */
    public double[] f7312g;

    @h.a
    private long nativePtr;

    static {
        za.a.a();
    }

    public NativeMapView(Context context, w wVar, f0 f0Var, f fVar, MapRenderer mapRenderer) {
        NativeMapOptions nativeMapOptions = new NativeMapOptions(wVar);
        this.f7311f = false;
        this.nativePtr = 0L;
        this.f7308b = mapRenderer;
        FileSource b10 = FileSource.b(context);
        this.f7307a = b10;
        this.e = nativeMapOptions.pixelRatio();
        this.f7309c = Thread.currentThread();
        this.f7310d = fVar;
        nativeInitialize(this, b10, mapRenderer, nativeMapOptions);
    }

    @h.a
    private native void nativeAddAnnotationIcon(String str, int i10, int i11, float f10, byte[] bArr);

    @h.a
    private native void nativeAddImage(String str, Bitmap bitmap, float f10, boolean z3);

    @h.a
    private native void nativeAddImages(Image[] imageArr);

    @h.a
    private native void nativeAddLayer(long j7, String str) throws CannotAddLayerException;

    @h.a
    private native void nativeAddLayerAbove(long j7, String str) throws CannotAddLayerException;

    @h.a
    private native void nativeAddLayerAt(long j7, int i10) throws CannotAddLayerException;

    @h.a
    private native long[] nativeAddMarkers(Marker[] markerArr);

    @h.a
    private native long[] nativeAddPolygons(Polygon[] polygonArr);

    @h.a
    private native long[] nativeAddPolylines(Polyline[] polylineArr);

    @h.a
    private native void nativeAddSource(Source source, long j7) throws CannotAddSourceException;

    @h.a
    private native void nativeCancelTransitions();

    @h.a
    private native void nativeClearActionJournalLog();

    @h.a
    private native void nativeDestroy();

    @h.a
    private native void nativeEaseTo(double d10, double d11, double d12, long j7, double d13, double d14, double[] dArr, boolean z3);

    @h.a
    private native void nativeEnableRenderingStatsView(boolean z3);

    @h.a
    private native void nativeFlyTo(double d10, double d11, double d12, long j7, double d13, double d14, double[] dArr);

    @h.a
    private native String[] nativeGetActionJournalLog();

    @h.a
    private native String[] nativeGetActionJournalLogFiles();

    @h.a
    private native double nativeGetBearing();

    @h.a
    private native CameraPosition nativeGetCameraForGeometry(Geometry geometry, double d10, double d11, double d12, double d13, double d14, double d15);

    @h.a
    private native CameraPosition nativeGetCameraForLatLngBounds(LatLngBounds latLngBounds, double d10, double d11, double d12, double d13, double d14, double d15);

    @h.a
    private native CameraPosition nativeGetCameraPosition();

    @h.a
    private native boolean nativeGetDebug();

    @h.a
    private native JsonObject nativeGetFeatureState(String str, String str2, String str3);

    @h.a
    private native JsonObject nativeGetGlobalState();

    @h.a
    private native Bitmap nativeGetImage(String str);

    @h.a
    private native LatLng nativeGetLatLng();

    @h.a
    private native Layer nativeGetLayer(String str);

    @h.a
    private native Layer[] nativeGetLayers();

    @h.a
    private native Light nativeGetLight();

    @h.a
    private native double nativeGetMaxPitch();

    @h.a
    private native double nativeGetMaxZoom();

    @h.a
    private native double nativeGetMetersPerPixelAtLatitude(double d10, double d11);

    @h.a
    private native double nativeGetMinPitch();

    @h.a
    private native double nativeGetMinZoom();

    @h.a
    private native double nativeGetPitch();

    @h.a
    private native boolean nativeGetPrefetchTiles();

    @h.a
    private native int nativeGetPrefetchZoomDelta();

    @h.a
    private native int nativeGetRenderedFeatureCount(String str, String str2, String str3);

    @h.a
    private native Source nativeGetSource(String str);

    @h.a
    private native Source[] nativeGetSources();

    @h.a
    private native String nativeGetStyleJson();

    @h.a
    private native String nativeGetStyleUrl();

    @h.a
    private native boolean nativeGetTileCacheEnabled();

    @h.a
    private native double nativeGetTileLodMinRadius();

    @h.a
    private native double nativeGetTileLodPitchThreshold();

    @h.a
    private native double nativeGetTileLodScale();

    @h.a
    private native double nativeGetTileLodZoomShift();

    @h.a
    private native double nativeGetTopOffsetPixelsForAnnotationSymbol(String str);

    @h.a
    private native long nativeGetTransitionDelay();

    @h.a
    private native long nativeGetTransitionDuration();

    @h.a
    private native TransitionOptions nativeGetTransitionOptions();

    @h.a
    private native void nativeGetVisibleCoordinateBounds(double[] dArr);

    @h.a
    private native double nativeGetZoom();

    @h.a
    private native void nativeInitialize(NativeMapView nativeMapView, FileSource fileSource, MapRenderer mapRenderer, NativeMapOptions nativeMapOptions);

    @h.a
    private native boolean nativeIsFullyLoaded();

    @h.a
    private native boolean nativeIsRenderingStatsViewEnabled();

    @h.a
    private native void nativeJumpTo(double d10, double d11, double d12, double d13, double d14, double[] dArr);

    @h.a
    private native LatLng nativeLatLngForPixel(float f10, float f11);

    @h.a
    private native LatLng nativeLatLngForProjectedMeters(double d10, double d11);

    @h.a
    private native void nativeLatLngsForPixels(double[] dArr, double[] dArr2, float f10);

    @h.a
    private native void nativeMoveBy(double d10, double d11, long j7);

    @h.a
    private native void nativeOnLowMemory();

    @h.a
    private native PointF nativePixelForLatLng(double d10, double d11);

    @h.a
    private native void nativePixelsForLatLngs(double[] dArr, double[] dArr2, float f10);

    @h.a
    private native ProjectedMeters nativeProjectedMetersForLatLng(double d10, double d11);

    @h.a
    private native long[] nativeQueryPointAnnotations(RectF rectF);

    @h.a
    private native Feature[] nativeQueryRenderedFeaturesForBox(float f10, float f11, float f12, float f13, String[] strArr, Object[] objArr);

    @h.a
    private native Feature[] nativeQueryRenderedFeaturesForPoint(float f10, float f11, String[] strArr, Object[] objArr);

    @h.a
    private native long[] nativeQueryShapeAnnotations(RectF rectF);

    @h.a
    private native void nativeRemoveAnnotationIcon(String str);

    @h.a
    private native void nativeRemoveAnnotations(long[] jArr);

    @h.a
    private native void nativeRemoveFeatureState(String str, String str2, String str3, String str4);

    @h.a
    private native void nativeRemoveImage(String str);

    @h.a
    private native boolean nativeRemoveLayer(long j7);

    @h.a
    private native boolean nativeRemoveLayerAt(int i10);

    @h.a
    private native boolean nativeRemoveSource(Source source, long j7);

    @h.a
    private native void nativeResetNorth();

    @h.a
    private native void nativeResetPosition();

    @h.a
    private native void nativeResetZoom();

    @h.a
    private native void nativeResizeView(int i10, int i11);

    @h.a
    private native void nativeRotateBy(double d10, double d11, double d12, double d13, long j7);

    @h.a
    private native void nativeSetBearing(double d10, long j7);

    @h.a
    private native void nativeSetBearingXY(double d10, double d11, double d12, long j7);

    @h.a
    private native void nativeSetDebug(boolean z3);

    @h.a
    private native void nativeSetFeatureState(String str, String str2, String str3, JsonObject jsonObject);

    @h.a
    private native void nativeSetFrustumOffset(RectF rectF);

    @h.a
    private native void nativeSetGestureInProgress(boolean z3);

    @h.a
    private native void nativeSetGlobalStateProperty(String str, JsonElement jsonElement);

    @h.a
    private native void nativeSetLatLng(double d10, double d11, double[] dArr, long j7);

    @h.a
    private native void nativeSetLatLngBounds(LatLngBounds latLngBounds);

    @h.a
    private native void nativeSetMaxPitch(double d10);

    @h.a
    private native void nativeSetMaxZoom(double d10);

    @h.a
    private native void nativeSetMinPitch(double d10);

    @h.a
    private native void nativeSetMinZoom(double d10);

    @h.a
    private native void nativeSetPitch(double d10, long j7);

    @h.a
    private native void nativeSetPrefetchTiles(boolean z3);

    @h.a
    private native void nativeSetPrefetchZoomDelta(int i10);

    @h.a
    private native void nativeSetReachability(boolean z3);

    @h.a
    private native void nativeSetStyleJson(String str);

    @h.a
    private native void nativeSetStyleUrl(String str);

    @h.a
    private native void nativeSetTileCacheEnabled(boolean z3);

    @h.a
    private native void nativeSetTileLodMinRadius(double d10);

    @h.a
    private native void nativeSetTileLodPitchThreshold(double d10);

    @h.a
    private native void nativeSetTileLodScale(double d10);

    @h.a
    private native void nativeSetTileLodZoomShift(double d10);

    @h.a
    private native void nativeSetTransitionDelay(long j7);

    @h.a
    private native void nativeSetTransitionDuration(long j7);

    @h.a
    private native void nativeSetTransitionOptions(TransitionOptions transitionOptions);

    @h.a
    private native void nativeSetVisibleCoordinateBounds(LatLng[] latLngArr, RectF rectF, double d10, long j7);

    @h.a
    private native void nativeSetZoom(double d10, double d11, double d12, long j7);

    @h.a
    private native void nativeTakeSnapshot();

    @h.a
    private native void nativeTriggerRepaint();

    @h.a
    private native void nativeUpdateMarker(long j7, double d10, double d11, String str);

    @h.a
    private native void nativeUpdatePolygon(long j7, Polygon polygon);

    @h.a
    private native void nativeUpdatePolyline(long j7, Polyline polyline);

    @h.a
    private void onCameraDidChange(boolean z3) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7339c;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((d0) it.next()).a(z3);
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onCameraDidChange", th);
                throw th;
            }
        }
    }

    @h.a
    private void onCameraIsChanging() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7338b;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        v vVar = ((c0) it.next()).f7330b.T;
                        if (vVar != null) {
                            vVar.g();
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onCameraIsChanging", th);
                throw th;
            }
        }
    }

    @h.a
    private void onCameraWillChange(boolean z3) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7337a;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onCameraWillChange", th);
                throw th;
            }
        }
    }

    @h.a
    private boolean onCanRemoveUnusedStyleImage(String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7351p;
            if (!copyOnWriteArrayList.isEmpty()) {
                try {
                    if (!copyOnWriteArrayList.isEmpty()) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                        return true;
                    }
                    return true;
                } catch (Throwable th) {
                    Logger.e("Mbgl-MapChangeReceiver", "Exception in onCanRemoveUnusedStyleImage", th);
                    throw th;
                }
            }
            return true;
        }
        return true;
    }

    @h.a
    private void onDidBecomeIdle() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7347l;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onDidBecomeIdle", th);
                throw th;
            }
        }
    }

    @h.a
    private void onDidFailLoadingMap(String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7341f;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        v vVar = ((c0) it.next()).f7330b.T;
                        if (vVar != null) {
                            vVar.f7463i = null;
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onDidFailLoadingMap", th);
                throw th;
            }
        }
    }

    @h.a
    private void onDidFinishLoadingMap() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.e;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        v vVar = ((c0) it.next()).f7330b.T;
                        if (vVar != null) {
                            vVar.g();
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onDidFinishLoadingMap", th);
                throw th;
            }
        }
    }

    @h.a
    private void onDidFinishLoadingStyle() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7348m;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((c0) it.next()).c();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onDidFinishLoadingStyle", th);
                throw th;
            }
        }
    }

    @h.a
    private void onDidFinishRenderingFrame(boolean z3, RenderingStats renderingStats) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7344i;
            CopyOnWriteArrayList copyOnWriteArrayList2 = fVar.f7343h;
            try {
                if (!copyOnWriteArrayList2.isEmpty()) {
                    Iterator it = copyOnWriteArrayList2.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            double d10 = renderingStats.encodingTime;
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        ((e0) it2.next()).b();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onDidFinishRenderingFrame", th);
                throw th;
            }
        }
    }

    @h.a
    private void onDidFinishRenderingMap(boolean z3) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7346k;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onDidFinishRenderingMap", th);
                throw th;
            }
        }
    }

    @h.a
    private void onGlyphsError(String[] strArr, int i10, int i11) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7356u;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onGlyphsError", th);
                throw th;
            }
        }
    }

    @h.a
    private void onGlyphsLoaded(String[] strArr, int i10, int i11) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7355t;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onGlyphsLoaded", th);
                throw th;
            }
        }
    }

    @h.a
    private void onGlyphsRequested(String[] strArr, int i10, int i11) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7357v;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onGlyphsRequested", th);
                throw th;
            }
        }
    }

    @h.a
    private void onPostCompileShader(int i10, int i11, String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7353r;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onPostCompileShader", th);
                throw th;
            }
        }
    }

    @h.a
    private void onPreCompileShader(int i10, int i11, String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7352q;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onPreCompileShader", th);
                throw th;
            }
        }
    }

    @h.a
    private void onRenderError() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.A;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onRenderError", th);
                throw th;
            }
        }
    }

    @h.a
    private void onShaderCompileFailed(int i10, int i11, String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7354s;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onShaderCompileFailed", th);
                throw th;
            }
        }
    }

    @h.a
    private void onSourceChanged(String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7349n;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onSourceChanged", th);
                throw th;
            }
        }
    }

    @h.a
    private void onSpriteError(String str, String str2) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7360y;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onSpriteError", th);
                throw th;
            }
        }
    }

    @h.a
    private void onSpriteLoaded(String str, String str2) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7359x;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onSpriteLoaded", th);
                throw th;
            }
        }
    }

    @h.a
    private void onSpriteRequested(String str, String str2) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7361z;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onSpriteRequested", th);
                throw th;
            }
        }
    }

    @h.a
    private void onStyleImageMissing(String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7350o;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onStyleImageMissing", th);
                throw th;
            }
        }
    }

    @h.a
    private void onSymbolError(String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            try {
                Iterator it = fVar.B.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onSymbolError", th);
            }
        }
    }

    @h.a
    private void onTileAction(TileOperation tileOperation, int i10, int i11, int i12, int i13, int i14, String str) {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7358w;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onTileAction", th);
                throw th;
            }
        }
    }

    @h.a
    private void onWillStartLoadingMap() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7340d;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onWillStartLoadingMap", th);
                throw th;
            }
        }
    }

    @h.a
    private void onWillStartRenderingFrame() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7342g;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onWillStartRenderingFrame", th);
                throw th;
            }
        }
    }

    @h.a
    private void onWillStartRenderingMap() {
        f fVar = this.f7310d;
        if (fVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = fVar.f7345j;
            try {
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                Logger.e("Mbgl-MapChangeReceiver", "Exception in onWillStartRenderingMap", th);
                throw th;
            }
        }
    }

    public final void A(double d10, double d11, long j7) {
        if (h("moveBy")) {
            return;
        }
        try {
            double d12 = this.e;
            nativeMoveBy(d10 / d12, d11 / d12, j7);
        } catch (Error e) {
            Logger.d("Mbgl-NativeMapView", "Error when executing NativeMapView#moveBy", e);
        }
    }

    public final PointF B(LatLng latLng) {
        if (h("pixelForLatLng")) {
            return new PointF();
        }
        PointF nativePixelForLatLng = nativePixelForLatLng(latLng.b(), latLng.c());
        float f10 = nativePixelForLatLng.x;
        float f11 = this.e;
        nativePixelForLatLng.set(f10 * f11, nativePixelForLatLng.y * f11);
        return nativePixelForLatLng;
    }

    public final long[] C(RectF rectF) {
        if (h("queryPointAnnotations")) {
            return new long[0];
        }
        return nativeQueryPointAnnotations(rectF);
    }

    public final List D(PointF pointF, String[] strArr) {
        if (h("queryRenderedFeatures")) {
            return new ArrayList();
        }
        float f10 = pointF.x;
        float f11 = this.e;
        Feature[] nativeQueryRenderedFeaturesForPoint = nativeQueryRenderedFeaturesForPoint(f10 / f11, pointF.y / f11, strArr, null);
        if (nativeQueryRenderedFeaturesForPoint != null) {
            return Arrays.asList(nativeQueryRenderedFeaturesForPoint);
        }
        return new ArrayList();
    }

    public final List E(RectF rectF, String[] strArr) {
        if (h("queryRenderedFeatures")) {
            return new ArrayList();
        }
        float f10 = rectF.left;
        float f11 = this.e;
        Feature[] nativeQueryRenderedFeaturesForBox = nativeQueryRenderedFeaturesForBox(f10 / f11, rectF.top / f11, rectF.right / f11, rectF.bottom / f11, strArr, null);
        if (nativeQueryRenderedFeaturesForBox != null) {
            return Arrays.asList(nativeQueryRenderedFeaturesForBox);
        }
        return new ArrayList();
    }

    public final long[] F(RectF rectF) {
        if (h("queryShapeAnnotations")) {
            return new long[0];
        }
        return nativeQueryShapeAnnotations(rectF);
    }

    public final void G(long j7) {
        if (!h("removeAnnotation")) {
            long[] jArr = {j7};
            if (h("removeAnnotations")) {
                return;
            }
            nativeRemoveAnnotations(jArr);
        }
    }

    public final void H(String str) {
        if (h("removeImage")) {
            return;
        }
        nativeRemoveImage(str);
    }

    public final boolean I(Layer layer) {
        if (h("removeLayer")) {
            return false;
        }
        if (layer.f7505a) {
            Logger.w("Mbgl-NativeMapView", "Ignoring removeLayer() call on detached layer reference.");
            return false;
        }
        long c10 = layer.c();
        if (c10 == 0) {
            Logger.w("Mbgl-NativeMapView", "Ignoring removeLayer() call on released layer pointer.");
            return false;
        }
        return nativeRemoveLayer(c10);
    }

    public final void J(int i10, int i11) {
        if (h("resizeView")) {
            return;
        }
        float f10 = this.e;
        int ceil = (int) Math.ceil(i10 / f10);
        int ceil2 = (int) Math.ceil(i11 / f10);
        if (ceil < 0) {
            Logger.e("Mbgl-NativeMapView", "Device returned a negative width size, setting value to 0 instead of " + ceil);
            ceil = 0;
        }
        if (ceil2 < 0) {
            Logger.e("Mbgl-NativeMapView", "Device returned a negative height size, setting value to 0 instead of " + ceil2);
            ceil2 = 0;
        }
        if (ceil > 65535) {
            Logger.e("Mbgl-NativeMapView", "Device returned an out of range width size, capping value at 65535 instead of " + ceil);
            ceil = 65535;
        }
        if (ceil2 > 65535) {
            Logger.e("Mbgl-NativeMapView", "Device returned an out of range height size, capping value at 65535 instead of " + ceil2);
            ceil2 = 65535;
        }
        nativeResizeView(ceil, ceil2);
    }

    public final void K(double d10, double d11, double d12, long j7) {
        if (h("setBearing")) {
            return;
        }
        double d13 = this.e;
        nativeSetBearingXY(d10, d11 / d13, d12 / d13, j7);
    }

    public final void L(boolean z3) {
        if (h("setDebug")) {
            return;
        }
        nativeSetDebug(z3);
    }

    public final void M(boolean z3) {
        if (h("setGestureInProgress")) {
            return;
        }
        nativeSetGestureInProgress(z3);
    }

    public final void N(double d10) {
        if (h("setMaxPitch")) {
            return;
        }
        nativeSetMaxPitch(d10);
    }

    public final void O(double d10) {
        if (h("setMaxZoom")) {
            return;
        }
        nativeSetMaxZoom(d10);
    }

    public final void P(double d10) {
        if (h("setMinPitch")) {
            return;
        }
        nativeSetMinPitch(d10);
    }

    public final void Q(double d10) {
        if (h("setMinZoom")) {
            return;
        }
        nativeSetMinZoom(d10);
    }

    public final void R(double d10) {
        if (h("setPitch")) {
            return;
        }
        nativeSetPitch(d10, 0L);
    }

    public final void S(int i10) {
        if (h("nativeSetPrefetchZoomDelta")) {
            return;
        }
        nativeSetPrefetchZoomDelta(i10);
    }

    public final void T(boolean z3) {
        if (h("setReachability")) {
            return;
        }
        nativeSetReachability(z3);
    }

    public final void U(String str) {
        if (h("setStyleJson")) {
            return;
        }
        nativeSetStyleJson(str);
    }

    public final void V() {
        if (h("setStyleUri")) {
            return;
        }
        nativeSetStyleUrl(null);
    }

    public final void W(double d10, PointF pointF) {
        if (h("setZoom")) {
            return;
        }
        float f10 = pointF.x;
        float f11 = this.e;
        nativeSetZoom(d10, f10 / f11, pointF.y / f11, 0L);
    }

    public final void a(Image[] imageArr) {
        if (h("addImages")) {
            return;
        }
        nativeAddImages(imageArr);
    }

    public final void b(Layer layer) {
        if (h("addLayer")) {
            return;
        }
        nativeAddLayer(layer.c(), null);
    }

    public final void c(Layer layer, String str) {
        if (h("addLayerAbove")) {
            return;
        }
        nativeAddLayerAbove(layer.c(), str);
    }

    public final void d(Layer layer, String str) {
        if (h("addLayerBelow")) {
            return;
        }
        nativeAddLayer(layer.c(), str);
    }

    public final long e(Marker marker) {
        if (h("addMarker")) {
            return 0L;
        }
        return nativeAddMarkers(new Marker[]{marker})[0];
    }

    public final void f(Source source) {
        if (h("addSource")) {
            return;
        }
        nativeAddSource(source, source.getNativePtr());
    }

    public final void g() {
        if (h("cancelTransitions")) {
            return;
        }
        nativeCancelTransitions();
    }

    public final boolean h(String str) {
        if (this.f7309c == Thread.currentThread()) {
            if (this.f7311f && !TextUtils.isEmpty(str)) {
                String str2 = "You're calling `" + str + "` after the `MapView` was destroyed, were you invoking it after `onDestroy()`?";
                Logger.e("Mbgl-NativeMapView", str2);
                if (za.b.P) {
                    throw new c8.f(str2, 13);
                }
            }
            return this.f7311f;
        }
        throw new RuntimeException(e2.a.t("Map interactions should happen on the UI thread. Method invoked from wrong thread is ", str, "."));
    }

    public final void i() {
        this.f7311f = true;
        nativeDestroy();
    }

    public final void j(LatLng latLng, double d10, double d11, double d12, double[] dArr, long j7) {
        if (h("flyTo")) {
            return;
        }
        nativeFlyTo(d11, latLng.b(), latLng.c(), j7, d12, d10, k(dArr));
    }

    public final double[] k(double[] dArr) {
        if (dArr == null) {
            dArr = this.f7312g;
        }
        this.f7312g = null;
        if (dArr == null) {
            return null;
        }
        double d10 = dArr[1];
        float f10 = this.e;
        return new double[]{d10 / f10, dArr[0] / f10, dArr[3] / f10, dArr[2] / f10};
    }

    public final double l() {
        if (h("getBearing")) {
            return 0.0d;
        }
        return nativeGetBearing();
    }

    public final CameraPosition m(LatLngBounds latLngBounds, int[] iArr, double d10, double d11) {
        if (h("getCameraForLatLngBounds")) {
            return null;
        }
        float f10 = iArr[1];
        float f11 = this.e;
        return nativeGetCameraForLatLngBounds(latLngBounds, f10 / f11, iArr[0] / f11, iArr[3] / f11, iArr[2] / f11, d10, d11);
    }

    public final CameraPosition n() {
        LatLng latLng;
        double d10;
        double d11;
        double d12;
        if (h("getCameraValues")) {
            return new CameraPosition(null, -1.0d, -1.0d, -1.0d, null);
        }
        if (this.f7312g != null) {
            CameraPosition nativeGetCameraPosition = nativeGetCameraPosition();
            if (nativeGetCameraPosition != null) {
                double d13 = nativeGetCameraPosition.bearing;
                latLng = nativeGetCameraPosition.target;
                double d14 = nativeGetCameraPosition.tilt;
                d10 = nativeGetCameraPosition.zoom;
                d12 = d13;
                d11 = d14;
            } else {
                latLng = null;
                d10 = -1.0d;
                d11 = -1.0d;
                d12 = -1.0d;
            }
            return new CameraPosition(latLng, d10, d11, d12, this.f7312g);
        }
        return nativeGetCameraPosition();
    }

    public final Bitmap o(String str) {
        if (h("getImage")) {
            return null;
        }
        return nativeGetImage(str);
    }

    @h.a
    public void onSnapshotReady(Bitmap bitmap) {
        h("OnSnapshotReady");
    }

    public final Layer p(String str) {
        if (h("getLayer")) {
            return null;
        }
        return nativeGetLayer(str);
    }

    public final double q() {
        if (h("getMaxZoom")) {
            return 0.0d;
        }
        return nativeGetMaxZoom();
    }

    public final double r(double d10) {
        if (h("getMetersPerPixelAtLatitude")) {
            return 0.0d;
        }
        return nativeGetMetersPerPixelAtLatitude(d10, x());
    }

    public final double s() {
        if (h("getMinZoom")) {
            return 0.0d;
        }
        return nativeGetMinZoom();
    }

    public final double t() {
        if (h("getPitch")) {
            return 0.0d;
        }
        return nativeGetPitch();
    }

    public final Source u(String str) {
        if (h("getSource")) {
            return null;
        }
        return nativeGetSource(str);
    }

    public final List v() {
        if (h("getSources")) {
            return new ArrayList();
        }
        return Arrays.asList(nativeGetSources());
    }

    public final String w() {
        if (h("getStyleUri")) {
            return BuildConfig.FLAVOR;
        }
        return nativeGetStyleUrl();
    }

    public final double x() {
        if (h("getZoom")) {
            return 0.0d;
        }
        return nativeGetZoom();
    }

    public final void y(LatLng latLng, double d10, double d11, double d12, double[] dArr) {
        if (h("jumpTo")) {
            return;
        }
        nativeJumpTo(d12, latLng.b(), latLng.c(), d11, d10, k(dArr));
    }

    public final LatLng z(PointF pointF) {
        if (h("latLngForPixel")) {
            return new LatLng();
        }
        float f10 = pointF.x;
        float f11 = this.e;
        return nativeLatLngForPixel(f10 / f11, pointF.y / f11);
    }
}
