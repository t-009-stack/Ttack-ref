package org.maplibre.android.maps;

import a8.u0;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.oxprobabillity.hardtack.dd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.maplibre.android.MapLibre;
import org.maplibre.android.annotations.Marker;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ z(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double d10;
        switch (this.P) {
            case 0:
                f0 f0Var = (f0) this.Q;
                if (!f0Var.f7363b0 && f0Var.T == null) {
                    Context context = f0Var.getContext();
                    a0 a0Var = f0Var.f7366e0;
                    a0Var.f7317a.add(new x(f0Var));
                    h0 h0Var = new h0(f0Var.S, f0Var);
                    n0 n0Var = new n0(h0Var, a0Var, f0Var.getPixelRatio(), f0Var);
                    y0.q qVar = new y0.q((Object) null);
                    a aVar = new a(f0Var.S);
                    g0 g0Var = f0Var.S;
                    b bVar = new b(f0Var, qVar, aVar, new a(qVar), new u0(g0Var, qVar, aVar, 18), new h0(g0Var, qVar));
                    m0 m0Var = new m0(f0Var, f0Var.S, f0Var.f7368g0);
                    ArrayList arrayList = new ArrayList();
                    v vVar = new v(f0Var.S, m0Var, n0Var, h0Var, f0Var.f7367f0, f0Var.f7368g0, arrayList);
                    f0Var.T = vVar;
                    bVar.f7323f = vVar;
                    vVar.f7465k = bVar;
                    n nVar = new n(context, m0Var, h0Var, n0Var, bVar, f0Var.f7368g0);
                    f0Var.f7369h0 = nVar;
                    f0Var.f7370i0 = new p(m0Var, n0Var, nVar);
                    v vVar2 = f0Var.T;
                    vVar2.f7464j = new org.maplibre.android.location.u(vVar2, m0Var, arrayList);
                    f0Var.setClickable(true);
                    f0Var.setLongClickable(true);
                    f0Var.setFocusable(true);
                    f0Var.setFocusableInTouchMode(true);
                    f0Var.requestDisallowInterceptTouchEvent(true);
                    ((NativeMapView) f0Var.S).T(MapLibre.isConnected().booleanValue());
                    v vVar3 = f0Var.T;
                    w wVar = f0Var.W;
                    g0 g0Var2 = vVar3.f7456a;
                    g0 g0Var3 = vVar3.f7456a;
                    m0 m0Var2 = vVar3.f7459d;
                    g0 g0Var4 = m0Var2.f7398a;
                    CameraPosition cameraPosition = wVar.P;
                    if (cameraPosition != null && !cameraPosition.equals(CameraPosition.P)) {
                        m0Var2.i(vVar3, ca.k.A(cameraPosition), null);
                    }
                    m0Var2.k(wVar.f7470d0);
                    m0Var2.j(wVar.f7471e0);
                    double d11 = wVar.f7472f0;
                    if (d11 >= 0.0d && d11 <= 60.0d) {
                        ((NativeMapView) g0Var4).P(d11);
                        d10 = 0.0d;
                    } else {
                        d10 = 0.0d;
                        Logger.e("Mbgl-Transform", "Not setting minPitchPreference, value is in unsupported range: " + d11);
                    }
                    double d12 = wVar.f7473g0;
                    if (d12 >= d10 && d12 <= 60.0d) {
                        ((NativeMapView) g0Var4).N(d12);
                    } else {
                        Logger.e("Mbgl-Transform", "Not setting maxPitchPreference, value is in unsupported range: " + d12);
                    }
                    n0 n0Var2 = vVar3.f7457b;
                    n0Var2.getClass();
                    Resources resources = context.getResources();
                    n0Var2.f7435m = wVar.f7478l0;
                    n0Var2.f7436n = wVar.f7475i0;
                    n0Var2.f7437o = wVar.f7476j0;
                    n0Var2.f7433k = wVar.f7474h0;
                    n0Var2.f7434l = wVar.f7477k0;
                    n0Var2.f7438p = wVar.f7479m0;
                    n0Var2.f7439q = wVar.f7480n0;
                    if (wVar.R) {
                        n0Var2.b(wVar, resources);
                    }
                    if (wVar.W) {
                        n0Var2.c(wVar, resources);
                    }
                    if (wVar.f7467a0) {
                        n0Var2.a(context, wVar);
                    }
                    NativeMapView nativeMapView = (NativeMapView) g0Var2;
                    nativeMapView.L(wVar.Q);
                    String str = wVar.f7487u0;
                    if (!TextUtils.isEmpty(str) && !nativeMapView.h("setApiBaseUrl")) {
                        nativeMapView.f7307a.setApiBaseUrl(str);
                    }
                    int i10 = 0;
                    if (!wVar.f7481o0) {
                        ((NativeMapView) g0Var3).S(0);
                    } else {
                        ((NativeMapView) g0Var3).S(wVar.f7482p0);
                    }
                    c0 c0Var = f0Var.Q;
                    f0 f0Var2 = c0Var.f7330b;
                    v vVar4 = f0Var2.T;
                    vVar4.f7459d.g();
                    u0 u0Var = vVar4.f7465k.f7326i;
                    g0 g0Var5 = (g0) u0Var.R;
                    y0.q qVar2 = (y0.q) u0Var.Q;
                    Iterator it = ((HashMap) ((a) u0Var.S).f7316a).keySet().iterator();
                    if (!it.hasNext()) {
                        int e = qVar2.e();
                        for (int i11 = 0; i11 < e; i11++) {
                            ab.a aVar2 = (ab.a) qVar2.a(i11);
                            if (aVar2 instanceof Marker) {
                                Marker marker = (Marker) aVar2;
                                long j7 = aVar2.P;
                                NativeMapView nativeMapView2 = (NativeMapView) g0Var5;
                                nativeMapView2.G(j7);
                                marker.P = nativeMapView2.e(marker);
                            }
                        }
                        b bVar2 = vVar4.f7465k;
                        y0.q qVar3 = bVar2.f7322d;
                        int e10 = qVar3.e();
                        for (int i12 = 0; i12 < e10; i12++) {
                            if (((ab.a) qVar3.a(i12)) instanceof Marker) {
                                bVar2.f7320b.getClass();
                                throw null;
                            }
                        }
                        ArrayList arrayList2 = bVar2.e;
                        int size = arrayList2.size();
                        while (i10 < size) {
                            Object obj = arrayList2.get(i10);
                            i10++;
                            if (((Marker) obj).Q) {
                                throw null;
                            }
                        }
                        ArrayList arrayList3 = c0Var.f7329a;
                        if (!arrayList3.isEmpty()) {
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                dd ddVar = (dd) it2.next();
                                if (ddVar != null) {
                                    ddVar.a(f0Var2.T);
                                }
                                it2.remove();
                            }
                        }
                        f0Var2.T.f7459d.g();
                        org.maplibre.android.location.u uVar = f0Var.T.f7464j;
                        uVar.f7217o = true;
                        uVar.c();
                        return;
                    }
                    throw a1.a.k(it);
                }
                return;
            default:
                ((n) this.Q).a();
                return;
        }
    }
}
