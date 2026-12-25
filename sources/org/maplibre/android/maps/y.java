package org.maplibre.android.maps;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements View.OnClickListener {
    public final /* synthetic */ int P = 1;
    public final Object Q;
    public final Object R;

    public y(f0 f0Var, d dVar) {
        this.R = f0Var;
        this.Q = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.P) {
            case 0:
                f0 f0Var = (f0) this.R;
                v vVar = f0Var.T;
                if (vVar != null) {
                    m0 m0Var = vVar.f7459d;
                    if (f0Var.f7364c0 != null) {
                        PointF pointF = f0Var.f7365d0;
                        if (pointF != null) {
                            float f10 = pointF.x;
                            float f11 = pointF.y;
                            vVar.f();
                            ((NativeMapView) m0Var.f7398a).K(0.0d, f10, f11, 150L);
                        } else {
                            float d10 = vVar.f7458c.d() / 2.0f;
                            float b10 = f0Var.T.f7458c.b() / 2.0f;
                            vVar.f();
                            ((NativeMapView) m0Var.f7398a).K(0.0d, d10, b10, 150L);
                        }
                        ((d) this.Q).c(3);
                        mb.a aVar = f0Var.f7364c0;
                        aVar.T = true;
                        aVar.postDelayed(aVar, 650L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((n0) this.R).getClass();
                ((c) this.Q).onClick(view);
                return;
        }
    }

    public y(Context context, v vVar) {
        this.Q = new c(context, vVar);
        this.R = vVar.f7457b;
    }
}
