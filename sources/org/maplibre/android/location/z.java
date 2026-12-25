package org.maplibre.android.location;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.HashSet;
import java.util.Iterator;
import k2.t0;
import org.maplibre.android.maps.j0;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.layers.SymbolLayer;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.Point;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public int f7294a;

    /* renamed from: b, reason: collision with root package name */
    public final org.maplibre.android.maps.v f7295b;

    /* renamed from: c, reason: collision with root package name */
    public final m4.b f7296c;

    /* renamed from: d, reason: collision with root package name */
    public x f7297d;
    public final t e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7299g;

    /* renamed from: h, reason: collision with root package name */
    public t0 f7300h;

    /* renamed from: i, reason: collision with root package name */
    public final cc.a f7301i;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7298f = true;

    /* renamed from: j, reason: collision with root package name */
    public final y f7302j = new y(this, 0);

    /* renamed from: k, reason: collision with root package name */
    public final y f7303k = new y(this, 1);

    /* renamed from: l, reason: collision with root package name */
    public final y f7304l = new y(this, 2);

    /* renamed from: m, reason: collision with root package name */
    public final y f7305m = new y(this, 3);

    /* renamed from: n, reason: collision with root package name */
    public final y f7306n = new y(this, 4);

    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, cc.a] */
    public z(org.maplibre.android.maps.v vVar, j0 j0Var, e0.g gVar, e0.g gVar2, m4.b bVar, x xVar, t tVar) {
        this.f7295b = vVar;
        this.f7296c = bVar;
        this.e = tVar;
        boolean z3 = xVar.f7276j0;
        this.f7299g = z3;
        ?? obj = new Object();
        obj.f1401b = gVar;
        obj.f1402c = new HashSet();
        Feature feature = (Feature) obj.f1403d;
        Float valueOf = Float.valueOf(0.0f);
        if (feature == null) {
            feature = Feature.fromGeometry(Point.fromLngLat(0.0d, 0.0d), null, "maplibre:location-component", null);
            feature.addNumberProperty("mapbox-property-gps-bearing", valueOf);
            feature.addNumberProperty("mapbox-property-compass-bearing", valueOf);
            feature.addBooleanProperty("mapbox-property-location-stale", Boolean.valueOf(z3));
        }
        obj.f1403d = feature;
        this.f7301i = obj;
        c(j0Var, xVar);
    }

    public final void a(x xVar) {
        String str;
        boolean z3;
        t0 t0Var = this.f7300h;
        Object obj = xVar.f7285s0;
        Object obj2 = xVar.f7286t0;
        boolean z10 = xVar.f7287u0;
        String str2 = (String) t0Var.f5674c;
        if ((str2 != obj && (str2 == null || !str2.equals(obj))) || (((str = (String) t0Var.f5675d) != obj2 && (str == null || !str.equals(obj2))) || t0Var.f5672a != z10)) {
            z3 = true;
        } else {
            z3 = false;
        }
        t0Var.f5674c = obj;
        t0Var.f5675d = obj2;
        t0Var.f5672a = z10;
        cc.a aVar = this.f7301i;
        if (z3) {
            HashSet hashSet = (HashSet) aVar.f1402c;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((j0) aVar.f1400a).k((String) it.next());
            }
            hashSet.clear();
            aVar.f(this.f7300h);
            if (this.f7298f) {
                this.f7298f = true;
                aVar.w();
            }
        }
        this.f7297d = xVar;
        e(xVar);
        float f10 = xVar.P;
        int i10 = xVar.Q;
        ((Feature) aVar.f1403d).addNumberProperty("mapbox-property-accuracy-alpha", Float.valueOf(f10));
        ((Feature) aVar.f1403d).addStringProperty("mapbox-property-accuracy-color", f2.c.n(i10));
        aVar.z();
        sb.e eVar = new sb.e("linear", new sb.e[0]);
        sb.e eVar2 = new sb.e("zoom", new sb.e[0]);
        org.maplibre.android.maps.v vVar = this.f7295b;
        sb.e eVar3 = new sb.e("interpolate", sb.e.b(new sb.e[]{eVar, eVar2}, l0.a.G(sb.e.e(Double.valueOf(vVar.d()), Float.valueOf(xVar.f7280n0)), sb.e.e(Double.valueOf(vVar.c()), Float.valueOf(xVar.f7279m0)))));
        Iterator it2 = ((HashSet) aVar.f1402c).iterator();
        while (it2.hasNext()) {
            Layer h6 = ((j0) aVar.f1400a).h((String) it2.next());
            if (h6 instanceof SymbolLayer) {
                h6.d(new tb.c("icon-size", eVar3));
            }
        }
        if (((j0) aVar.f1400a).h("mapbox-location-pulsing-circle-layer") != null) {
            aVar.D("mapbox-location-pulsing-circle-layer", true);
            ((j0) aVar.f1400a).h("mapbox-location-pulsing-circle-layer").d(new tb.c("circle-radius", sb.e.a("mapbox-property-pulsing-circle-radius")), new tb.c("circle-color", f2.c.n(xVar.A0.intValue())), new tb.c("circle-stroke-color", f2.c.n(xVar.A0.intValue())), new tb.c("circle-opacity", sb.e.a("mapbox-property-pulsing-circle-opacity")));
        }
        b(xVar);
        if (!this.f7298f) {
            d();
        }
    }

    public final void b(x xVar) {
        String str;
        if (this.f7294a == 8) {
            str = xVar.W;
        } else {
            str = xVar.Y;
        }
        if (str == null) {
            str = "mapbox-location-icon";
        }
        String str2 = xVar.U;
        if (str2 == null) {
            str2 = "mapbox-location-stale-icon";
        }
        String str3 = xVar.f7267a0;
        if (str3 == null) {
            str3 = "mapbox-location-stroke-icon";
        }
        String str4 = xVar.S;
        if (str4 == null) {
            str4 = "mapbox-location-background-stale-icon";
        }
        String str5 = xVar.f7269c0;
        if (str5 == null) {
            str5 = "mapbox-location-bearing-icon";
        }
        cc.a aVar = this.f7301i;
        ((Feature) aVar.f1403d).addStringProperty("mapbox-property-foreground-icon", str);
        ((Feature) aVar.f1403d).addStringProperty("mapbox-property-background-icon", str3);
        ((Feature) aVar.f1403d).addStringProperty("mapbox-property-foreground-stale-icon", str2);
        ((Feature) aVar.f1403d).addStringProperty("mapbox-property-background-stale-icon", str4);
        ((Feature) aVar.f1403d).addStringProperty("mapbox-property-shadow-icon", str5);
        aVar.z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [org.maplibre.android.style.sources.GeoJsonSource, org.maplibre.android.style.sources.Source, java.lang.Object] */
    public final void c(j0 j0Var, x xVar) {
        this.f7300h = new t0(j0Var, xVar.f7285s0, xVar.f7286t0, Boolean.valueOf(xVar.f7287u0));
        cc.a aVar = this.f7301i;
        aVar.f1400a = j0Var;
        e0.g gVar = (e0.g) aVar.f1401b;
        Feature feature = (Feature) aVar.f1403d;
        Boolean bool = Boolean.TRUE;
        gVar.getClass();
        n0.n nVar = new n0.n(2);
        nVar.put("maxzoom", 16);
        nVar.put("synchronousUpdate", bool);
        ?? obj = new Object();
        obj.checkThread();
        obj.initialize("mapbox-location-source", nVar);
        obj.b(feature);
        aVar.e = obj;
        ((j0) aVar.f1400a).e(obj);
        aVar.f(this.f7300h);
        a(xVar);
        if (this.f7298f) {
            this.f7298f = true;
            aVar.w();
        } else {
            d();
        }
    }

    public final void d() {
        this.f7298f = false;
        int i10 = this.f7294a;
        boolean z3 = this.f7299g;
        cc.a aVar = this.f7301i;
        if (i10 != 4) {
            if (i10 != 8) {
                if (i10 != 18) {
                    aVar.getClass();
                    return;
                }
                aVar.D("mapbox-location-shadow-layer", true);
                aVar.D("mapbox-location-foreground-layer", true);
                aVar.D("mapbox-location-background-layer", true);
                aVar.D("mapbox-location-accuracy-layer", !z3);
                aVar.D("mapbox-location-bearing-layer", false);
                return;
            }
            aVar.D("mapbox-location-shadow-layer", false);
            aVar.D("mapbox-location-foreground-layer", true);
            aVar.D("mapbox-location-background-layer", true);
            aVar.D("mapbox-location-accuracy-layer", false);
            aVar.D("mapbox-location-bearing-layer", false);
            return;
        }
        aVar.D("mapbox-location-shadow-layer", true);
        aVar.D("mapbox-location-foreground-layer", true);
        aVar.D("mapbox-location-background-layer", true);
        aVar.D("mapbox-location-accuracy-layer", !z3);
        aVar.D("mapbox-location-bearing-layer", true);
    }

    public final void e(x xVar) {
        float f10 = xVar.f7275i0;
        int i10 = xVar.V;
        Integer num = xVar.f7273g0;
        Integer num2 = xVar.f7271e0;
        m4.b bVar = this.f7296c;
        Bitmap bitmap = null;
        if (f10 > 0.0f) {
            Drawable i11 = f2.b.i(bVar.f6571a, 2131165302, null);
            float f11 = xVar.f7275i0;
            int intrinsicWidth = i11.getIntrinsicWidth();
            int intrinsicHeight = i11.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            i11.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            try {
                i11.draw(canvas);
                int i12 = (int) (intrinsicWidth + f11 + 0.5f);
                if (i12 % 2 == 1) {
                    i12--;
                }
                int i13 = (int) (intrinsicHeight + f11 + 0.5f);
                if (i13 % 2 == 1) {
                    i13--;
                }
                bitmap = Bitmap.createScaledBitmap(createBitmap, i12, i13, false);
            } catch (IllegalArgumentException e) {
                e.getMessage().equals("radius must be > 0");
                throw e;
            }
        }
        Bitmap c10 = bVar.c(xVar.Z, xVar.f7272f0);
        Bitmap c11 = bVar.c(xVar.R, xVar.f7274h0);
        Bitmap c12 = bVar.c(xVar.f7268b0, xVar.f7270d0);
        Bitmap c13 = bVar.c(xVar.X, num2);
        Bitmap c14 = bVar.c(xVar.T, num);
        if (this.f7294a == 8) {
            c13 = bVar.c(i10, num2);
            c14 = bVar.c(i10, num);
        }
        cc.a aVar = this.f7301i;
        if (bitmap != null) {
            ((j0) aVar.f1400a).a("mapbox-location-shadow-icon", bitmap);
        } else {
            ((j0) aVar.f1400a).j();
        }
        ((j0) aVar.f1400a).a("mapbox-location-stroke-icon", c10);
        ((j0) aVar.f1400a).a("mapbox-location-background-stale-icon", c11);
        ((j0) aVar.f1400a).a("mapbox-location-bearing-icon", c12);
        ((j0) aVar.f1400a).a("mapbox-location-icon", c13);
        ((j0) aVar.f1400a).a("mapbox-location-stale-icon", c14);
    }
}
