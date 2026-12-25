package cb;

import java.util.Arrays;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.maps.m0;
import org.maplibre.android.maps.v;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final LatLngBounds f1390a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f1391b;

    public c(LatLngBounds latLngBounds, int i10, int i11, int i12, int i13) {
        this.f1390a = latLngBounds;
        this.f1391b = new int[]{i10, i11, i12, i13};
    }

    @Override // cb.b
    public final CameraPosition a(v vVar) {
        j.f("maplibreMap", vVar);
        m0 m0Var = vVar.f7459d;
        return vVar.a(this.f1390a, this.f1391b, m0Var.d(), m0Var.f());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !c.class.equals(obj.getClass())) {
            return false;
        }
        c cVar = (c) obj;
        if (!j.b(this.f1390a, cVar.f1390a)) {
            return false;
        }
        return Arrays.equals(this.f1391b, cVar.f1391b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1391b) + (this.f1390a.hashCode() * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f1391b);
        j.e("toString(...)", arrays);
        StringBuilder sb2 = new StringBuilder("CameraBoundsUpdate{bounds=");
        sb2.append(this.f1390a);
        sb2.append(", padding=");
        return a1.a.p(sb2, arrays, "}");
    }
}
