package org.maplibre.android.maps;

import android.graphics.PointF;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final float f7380a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7381b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7382c;

    /* renamed from: d, reason: collision with root package name */
    public final double f7383d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public float f7384f;

    /* renamed from: g, reason: collision with root package name */
    public double f7385g;

    /* renamed from: h, reason: collision with root package name */
    public double f7386h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n f7387i;

    public j(n nVar, double d10, float f10, float f11, float f12) {
        this.f7387i = nVar;
        this.f7380a = f10;
        this.f7381b = f11;
        this.f7382c = f12;
        this.f7383d = d10 * 0.004d;
    }

    public final PointF a(gb.q qVar) {
        n nVar = this.f7387i;
        n0 n0Var = nVar.f7406c;
        PointF pointF = nVar.f7415m;
        if (pointF != null) {
            return pointF;
        }
        if (this.e) {
            return new PointF(n0Var.f7426c.d() / 2.0f, n0Var.f7426c.b() / 2.0f);
        }
        return qVar.f3974n;
    }
}
