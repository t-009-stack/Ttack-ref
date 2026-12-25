package org.maplibre.android.maps;

import android.graphics.PointF;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7317a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f7318b;

    public a0(f0 f0Var) {
        this.f7318b = f0Var;
    }

    @Override // org.maplibre.android.maps.e
    public final void a(PointF pointF) {
        PointF pointF2;
        n nVar = this.f7318b.f7369h0;
        if (pointF != null || (pointF2 = nVar.f7406c.f7447y) == null) {
            pointF2 = pointF;
        }
        nVar.f7415m = pointF2;
        ArrayList arrayList = this.f7317a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((e) obj).a(pointF);
        }
    }
}
