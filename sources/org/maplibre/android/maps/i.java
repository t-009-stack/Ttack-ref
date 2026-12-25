package org.maplibre.android.maps;

import android.graphics.PointF;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final float f7375a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7376b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7377c;

    /* renamed from: d, reason: collision with root package name */
    public final double f7378d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f7379f;

    public i(n nVar, float f10, double d10, float f11, float f12, float f13) {
        this.f7379f = nVar;
        this.f7375a = f10;
        this.f7376b = f11;
        this.f7377c = f12;
        this.f7378d = d10 * 2.2000000000000003E-4d;
        this.e = f13;
    }

    public final void a(gb.j jVar, float f10) {
        n nVar = this.f7379f;
        nVar.e.c(1);
        m0 m0Var = nVar.f7404a;
        double d10 = m0Var.d() + f10;
        PointF pointF = nVar.f7415m;
        if (pointF == null) {
            pointF = jVar.f3974n;
        }
        ((NativeMapView) m0Var.f7398a).K(d10, pointF.x, pointF.y, 0L);
        Iterator it = nVar.f7412j.iterator();
        while (it.hasNext()) {
            ((org.maplibre.android.location.i) it.next()).getClass();
        }
    }
}
