package org.maplibre.android.location;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7164a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f7165b;

    public /* synthetic */ f(l lVar, int i10) {
        this.f7164a = i10;
        this.f7165b = lVar;
    }

    @Override // org.maplibre.android.location.a0
    public final void a(Object obj) {
        switch (this.f7164a) {
            case 0:
                LatLng latLng = (LatLng) obj;
                l lVar = this.f7165b;
                if (!lVar.f7187j) {
                    lVar.f7188k = latLng;
                    m0 m0Var = lVar.f7181c;
                    org.maplibre.android.maps.v vVar = lVar.f7180b;
                    s8.j.f("latLng", latLng);
                    m0Var.i(vVar, new cb.d(latLng, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, null), null);
                    lVar.f7184g.f7201a.f7228z.a();
                    return;
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                Float f10 = (Float) obj;
                l lVar2 = this.f7165b;
                org.maplibre.android.maps.v vVar2 = lVar2.f7180b;
                if (lVar2.f7179a != 36 || vVar2.b().bearing != 0.0d) {
                    float floatValue = f10.floatValue();
                    if (!lVar2.f7187j) {
                        lVar2.f7181c.i(vVar2, new cb.d(null, floatValue, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, null), null);
                        lVar2.f7184g.f7201a.f7228z.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                Float f11 = (Float) obj;
                l lVar3 = this.f7165b;
                int i10 = lVar3.f7179a;
                if (i10 == 32 || i10 == 16) {
                    float floatValue2 = f11.floatValue();
                    if (!lVar3.f7187j) {
                        lVar3.f7181c.i(lVar3.f7180b, new cb.d(null, floatValue2, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, null), null);
                        lVar3.f7184g.f7201a.f7228z.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
