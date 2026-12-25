package org.maplibre.android.location;

import android.graphics.PointF;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.n0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements org.maplibre.android.maps.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7168a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7169b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f7168a = i10;
        this.f7169b = obj;
    }

    @Override // org.maplibre.android.maps.r
    public final void a() {
        LatLng latLng;
        switch (this.f7168a) {
            case 0:
                l lVar = (l) this.f7169b;
                org.maplibre.android.maps.v vVar = lVar.f7180b;
                if (lVar.d() && (latLng = lVar.f7188k) != null && lVar.e.f7281o0) {
                    PointF e = vVar.f7458c.e(latLng);
                    n0 n0Var = vVar.f7457b;
                    n0Var.f7447y = e;
                    n0Var.f7424a.a(e);
                    return;
                }
                return;
            default:
                ((u) this.f7169b).j(false);
                return;
        }
    }
}
