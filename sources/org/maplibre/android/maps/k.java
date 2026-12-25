package org.maplibre.android.maps;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f7393a;

    public k(n nVar) {
        this.f7393a = nVar;
    }

    public final void a(float f10) {
        n nVar = this.f7393a;
        nVar.e.c(1);
        m0 m0Var = nVar.f7404a;
        ((NativeMapView) m0Var.f7398a).R(Math.max(0.0d, Math.min(60.0d, m0Var.f() - (f10 * 0.1f))));
        Iterator it = nVar.f7414l.iterator();
        if (!it.hasNext()) {
        } else {
            throw a1.a.k(it);
        }
    }
}
