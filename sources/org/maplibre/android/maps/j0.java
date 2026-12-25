package org.maplibre.android.maps;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.sources.Source;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final g0 f7388a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f7389b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f7390c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f7391d = new HashMap();
    public final p e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7392f;

    public j0(p pVar, g0 g0Var) {
        this.e = pVar;
        this.f7388a = g0Var;
    }

    public final void a(String str, Bitmap bitmap) {
        l("addImage");
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            bitmap = bitmap.copy(config2, false);
        }
        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(allocate);
        ((NativeMapView) this.f7388a).a(new Image[]{new Image(allocate.array(), bitmap.getDensity() / 160.0f, str, bitmap.getWidth(), bitmap.getHeight(), false)});
    }

    public final void b(Layer layer) {
        l("addLayer");
        ((NativeMapView) this.f7388a).b(layer);
        this.f7390c.put(layer.b(), layer);
    }

    public final void c(Layer layer, String str) {
        l("addLayerAbove");
        ((NativeMapView) this.f7388a).c(layer, str);
        this.f7390c.put(layer.b(), layer);
    }

    public final void d(Layer layer, String str) {
        l("addLayerBelow");
        ((NativeMapView) this.f7388a).d(layer, str);
        this.f7390c.put(layer.b(), layer);
    }

    public final void e(Source source) {
        l("addSource");
        ((NativeMapView) this.f7388a).f(source);
        this.f7389b.put(source.getId(), source);
    }

    public final void f() {
        this.f7392f = false;
        HashMap hashMap = this.f7390c;
        for (Layer layer : hashMap.values()) {
            if (layer != null) {
                layer.f7505a = true;
            }
        }
        HashMap hashMap2 = this.f7389b;
        for (Source source : hashMap2.values()) {
            if (source != null) {
                source.setDetached();
            }
        }
        HashMap hashMap3 = this.f7391d;
        for (Map.Entry entry : hashMap3.entrySet()) {
            ((NativeMapView) this.f7388a).H((String) entry.getKey());
            ((Bitmap) entry.getValue()).recycle();
        }
        hashMap2.clear();
        hashMap.clear();
        hashMap3.clear();
    }

    public final Bitmap g(String str) {
        l("getImage");
        return ((NativeMapView) this.f7388a).o(str);
    }

    public final Layer h(String str) {
        l("getLayer");
        Layer layer = (Layer) this.f7390c.get(str);
        if (layer == null) {
            return ((NativeMapView) this.f7388a).p(str);
        }
        return layer;
    }

    public final Source i(String str) {
        l("getSourceAs");
        HashMap hashMap = this.f7389b;
        if (hashMap.containsKey(str)) {
            return (Source) hashMap.get(str);
        }
        return ((NativeMapView) this.f7388a).u(str);
    }

    public final void j() {
        l("removeImage");
        ((NativeMapView) this.f7388a).H("mapbox-location-shadow-icon");
    }

    public final void k(String str) {
        Layer p5;
        l("removeLayer");
        this.f7390c.remove(str);
        NativeMapView nativeMapView = (NativeMapView) this.f7388a;
        if (!nativeMapView.h("removeLayer") && (p5 = nativeMapView.p(str)) != null) {
            nativeMapView.I(p5);
        }
    }

    public final void l(String str) {
        if (this.f7392f) {
        } else {
            throw new IllegalStateException(e2.a.t("Calling ", str, " when a newer style is loading/has loaded."));
        }
    }
}
