package org.maplibre.android.maps;

import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final g0 f7398a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f7399b;

    /* renamed from: d, reason: collision with root package name */
    public CameraPosition f7401d;
    public l0.a e;

    /* renamed from: f, reason: collision with root package name */
    public final d f7402f;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f7400c = new Handler(Looper.getMainLooper());

    /* renamed from: g, reason: collision with root package name */
    public final k0 f7403g = new k0(this);

    public m0(f0 f0Var, g0 g0Var, d dVar) {
        this.f7399b = f0Var;
        this.f7398a = g0Var;
        this.f7402f = dVar;
    }

    @Override // org.maplibre.android.maps.d0
    public final void a(boolean z3) {
        if (z3) {
            g();
            l0.a aVar = this.e;
            if (aVar != null) {
                this.e = null;
                this.f7400c.post(new l0(aVar, 0));
            }
            this.f7402f.b();
            this.f7399b.P.f7339c.remove(this);
        }
    }

    public final void b(v vVar, cb.b bVar, int i10, l0.a aVar) {
        CameraPosition a10 = bVar.a(vVar);
        if (a10 != null && !a10.equals(this.f7401d)) {
            c();
            this.f7402f.c(3);
            if (aVar != null) {
                this.e = aVar;
            }
            this.f7399b.P.f7339c.add(this);
            ((NativeMapView) this.f7398a).j(a10.target, a10.zoom, a10.bearing, a10.tilt, a10.padding, i10);
            return;
        }
        if (aVar != null) {
            aVar.E();
        }
    }

    public final void c() {
        d dVar = this.f7402f;
        dVar.f7331a.a(2);
        l0.a aVar = this.e;
        if (aVar != null) {
            dVar.b();
            this.e = null;
            this.f7400c.post(new l0(aVar, 2));
        }
        ((NativeMapView) this.f7398a).g();
        dVar.b();
    }

    public final double d() {
        return ((NativeMapView) this.f7398a).l();
    }

    public final double e() {
        return ((NativeMapView) this.f7398a).x();
    }

    public final double f() {
        return ((NativeMapView) this.f7398a).t();
    }

    public final CameraPosition g() {
        g0 g0Var = this.f7398a;
        if (g0Var != null) {
            CameraPosition n9 = ((NativeMapView) g0Var).n();
            CameraPosition cameraPosition = this.f7401d;
            if (cameraPosition != null && !cameraPosition.equals(n9)) {
                this.f7402f.a();
            }
            this.f7401d = n9;
        }
        return this.f7401d;
    }

    public final void h(double d10, double d11, long j7) {
        if (j7 > 0) {
            this.f7399b.P.f7339c.add(this.f7403g);
        }
        ((NativeMapView) this.f7398a).A(d10, d11, j7);
    }

    public final void i(v vVar, cb.b bVar, l0.a aVar) {
        CameraPosition a10 = bVar.a(vVar);
        if (a10 != null && !a10.equals(this.f7401d)) {
            c();
            d dVar = this.f7402f;
            dVar.c(3);
            ((NativeMapView) this.f7398a).y(a10.target, a10.zoom, a10.tilt, a10.bearing, a10.padding);
            g();
            dVar.b();
            this.f7400c.post(new l0(aVar, 1));
            return;
        }
        if (aVar != null) {
            aVar.E();
        }
    }

    public final void j(double d10) {
        if (d10 >= 0.0d && d10 <= 25.5d) {
            ((NativeMapView) this.f7398a).O(d10);
            return;
        }
        Logger.e("Mbgl-Transform", "Not setting maxZoomPreference, value is in unsupported range: " + d10);
    }

    public final void k(double d10) {
        if (d10 >= 0.0d && d10 <= 25.5d) {
            ((NativeMapView) this.f7398a).Q(d10);
            return;
        }
        Logger.e("Mbgl-Transform", "Not setting minZoomPreference, value is in unsupported range: " + d10);
    }

    public final void l(double d10, PointF pointF) {
        ((NativeMapView) this.f7398a).W(d10, pointF);
    }

    public final void m(double d10, PointF pointF) {
        l(((NativeMapView) this.f7398a).x() + d10, pointF);
    }
}
