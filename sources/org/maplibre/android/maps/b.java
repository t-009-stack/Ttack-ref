package org.maplibre.android.maps;

import a8.u0;
import java.util.ArrayList;
import org.maplibre.android.annotations.Marker;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f7319a;

    /* renamed from: b, reason: collision with root package name */
    public final a f7320b;

    /* renamed from: d, reason: collision with root package name */
    public final y0.q f7322d;

    /* renamed from: f, reason: collision with root package name */
    public v f7323f;

    /* renamed from: g, reason: collision with root package name */
    public final a f7324g;

    /* renamed from: h, reason: collision with root package name */
    public final h0 f7325h;

    /* renamed from: i, reason: collision with root package name */
    public final u0 f7326i;

    /* renamed from: c, reason: collision with root package name */
    public final a f7321c = new a();
    public final ArrayList e = new ArrayList();

    public b(f0 f0Var, y0.q qVar, a aVar, a aVar2, u0 u0Var, h0 h0Var) {
        this.f7319a = f0Var;
        this.f7322d = qVar;
        this.f7320b = aVar;
        this.f7324g = aVar2;
        this.f7326i = u0Var;
        this.f7325h = h0Var;
    }

    public final void a() {
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Marker marker = (Marker) obj;
            if (marker != null && marker.Q) {
                throw null;
            }
        }
        arrayList.clear();
    }
}
