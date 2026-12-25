package org.maplibre.android.maps;

import android.graphics.PointF;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements Runnable {
    public boolean P = false;
    public final /* synthetic */ p Q;

    public o(p pVar) {
        this.Q = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.P) {
            p pVar = this.Q;
            ((n) pVar.f7451c).h(false, new PointF(((n0) pVar.f7450b).f7426c.d() / 2.0f, ((n0) pVar.f7450b).f7426c.b() / 2.0f), true);
            pVar.f7452d = null;
        }
    }
}
