package org.maplibre.android.maps;

import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.ImageView;
import com.oxprobabillity.hardtack.zc;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLngBounds;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final g0 f7456a;

    /* renamed from: b, reason: collision with root package name */
    public final n0 f7457b;

    /* renamed from: c, reason: collision with root package name */
    public final h0 f7458c;

    /* renamed from: d, reason: collision with root package name */
    public final m0 f7459d;
    public final d e;

    /* renamed from: f, reason: collision with root package name */
    public final a f7460f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f7461g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f7462h;

    /* renamed from: i, reason: collision with root package name */
    public zc f7463i;

    /* renamed from: j, reason: collision with root package name */
    public org.maplibre.android.location.u f7464j;

    /* renamed from: k, reason: collision with root package name */
    public b f7465k;

    /* renamed from: l, reason: collision with root package name */
    public j0 f7466l;

    public v(g0 g0Var, m0 m0Var, n0 n0Var, h0 h0Var, a aVar, d dVar, ArrayList arrayList) {
        this.f7456a = g0Var;
        this.f7457b = n0Var;
        this.f7458c = h0Var;
        this.f7459d = m0Var;
        this.f7460f = aVar;
        this.e = dVar;
        this.f7462h = arrayList;
    }

    public final CameraPosition a(LatLngBounds latLngBounds, int[] iArr, double d10, double d11) {
        return ((NativeMapView) this.f7456a).m(latLngBounds, iArr, d10, d11);
    }

    public final CameraPosition b() {
        m0 m0Var = this.f7459d;
        if (m0Var.f7401d == null) {
            m0Var.f7401d = m0Var.g();
        }
        return m0Var.f7401d;
    }

    public final double c() {
        return ((NativeMapView) this.f7459d.f7398a).q();
    }

    public final double d() {
        return ((NativeMapView) this.f7459d.f7398a).s();
    }

    public final j0 e() {
        j0 j0Var = this.f7466l;
        if (j0Var != null && j0Var.f7392f) {
            return j0Var;
        }
        return null;
    }

    public final void f() {
        ArrayList arrayList = this.f7462h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            org.maplibre.android.location.u uVar = ((org.maplibre.android.location.m) obj).f7196a;
            if (uVar.f7215m && uVar.f7216n) {
                uVar.b();
                uVar.f7211i.e(8, uVar.f7213k, 750L, null, null, new org.maplibre.android.location.r(uVar));
                uVar.i(true);
            }
        }
    }

    public final void g() {
        ArrayList arrayList = (ArrayList) this.f7465k.f7321c.f7316a;
        if (!arrayList.isEmpty() && arrayList.size() > 0) {
            throw null;
        }
    }

    public final List h(PointF pointF, String... strArr) {
        return ((NativeMapView) this.f7456a).D(pointF, strArr);
    }

    public final List i(RectF rectF, String... strArr) {
        return ((NativeMapView) this.f7456a).E(rectF, strArr);
    }

    public final void j(int i10, int i11, int i12, int i13) {
        boolean z3;
        int[] iArr = {i10, i11, i12, i13};
        h0 h0Var = this.f7458c;
        h0Var.getClass();
        double[] dArr = new double[4];
        for (int i14 = 0; i14 < 4; i14++) {
            dArr[i14] = iArr[i14];
        }
        NativeMapView nativeMapView = (NativeMapView) ((g0) h0Var.f7374b);
        if (!nativeMapView.h("setContentPadding")) {
            nativeMapView.f7312g = dArr;
        }
        n0 n0Var = this.f7457b;
        int[] iArr2 = n0Var.f7431i;
        int i15 = iArr2[0];
        int i16 = iArr2[1];
        int i17 = iArr2[2];
        int i18 = iArr2[3];
        ImageView imageView = n0Var.f7430h;
        if (imageView != null) {
            n0.e(i15, i16, i17, i18, imageView, iArr2);
        }
        mb.a aVar = n0Var.f7427d;
        if (aVar != null) {
            z3 = aVar.isEnabled();
        } else {
            z3 = false;
        }
        n0Var.d(z3);
        int[] iArr3 = n0Var.e;
        int i19 = iArr3[0];
        int i20 = iArr3[1];
        int i21 = iArr3[2];
        int i22 = iArr3[3];
        mb.a aVar2 = n0Var.f7427d;
        if (aVar2 != null) {
            n0.e(i19, i20, i21, i22, aVar2, iArr3);
        }
        int[] iArr4 = n0Var.f7429g;
        int i23 = iArr4[0];
        int i24 = iArr4[1];
        int i25 = iArr4[2];
        int i26 = iArr4[3];
        ImageView imageView2 = n0Var.f7428f;
        if (imageView2 != null) {
            n0.e(i23, i24, i25, i26, imageView2, iArr4);
        }
    }

    public final void k(p pVar, zc zcVar) {
        this.f7463i = zcVar;
        this.f7464j.d();
        j0 j0Var = this.f7466l;
        if (j0Var != null) {
            j0Var.f();
        }
        g0 g0Var = this.f7456a;
        this.f7466l = new j0(pVar, g0Var);
        if (!TextUtils.isEmpty(null)) {
            ((NativeMapView) g0Var).V();
        } else if (!TextUtils.isEmpty((String) pVar.f7452d)) {
            ((NativeMapView) g0Var).U((String) pVar.f7452d);
        } else {
            ((NativeMapView) g0Var).U("{\"version\": 8,\"sources\": {},\"layers\": []}");
        }
    }
}
