package gb;

import android.graphics.PointF;
import android.view.MotionEvent;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends f {

    /* renamed from: p, reason: collision with root package name */
    public long f3976p;

    /* renamed from: q, reason: collision with root package name */
    public float f3977q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3978r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3979s;

    /* renamed from: t, reason: collision with root package name */
    public int f3980t;

    @Override // gb.f, gb.b
    public final boolean a(MotionEvent motionEvent) {
        boolean z3;
        super.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        boolean z10 = false;
        boolean z11 = true;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        this.f3979s = true;
                        return false;
                    }
                } else {
                    if (this.f3979s) {
                        this.f3978r = true;
                    }
                    this.f3980t = this.f3972l.size();
                    return false;
                }
            } else if (!this.f3978r) {
                Iterator it = this.f3973m.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        e eVar = (e) it.next();
                        float abs = Math.abs(eVar.f3967c - eVar.f3965a);
                        float abs2 = Math.abs(eVar.f3968d - eVar.f3966b);
                        float f10 = this.f3977q;
                        if (abs <= f10 && abs2 <= f10) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        this.f3978r = z3;
                        if (z3) {
                            break;
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                }
                this.f3978r = z11;
                return false;
            }
            return false;
        }
        if (b(4)) {
            org.maplibre.android.maps.m mVar = (org.maplibre.android.maps.m) this.f3955h;
            int i10 = this.f3980t;
            org.maplibre.android.maps.n nVar = mVar.f7397a;
            if (nVar.f7406c.f7435m && i10 == 2) {
                nVar.f7404a.c();
                nVar.e.c(1);
                PointF pointF = nVar.f7415m;
                if (pointF == null) {
                    pointF = this.f3974n;
                }
                nVar.h(false, pointF, false);
                z10 = true;
            }
        }
        g();
        return z10;
    }

    @Override // gb.f, gb.b
    public final boolean b(int i10) {
        if (this.f3980t > 1 && !this.f3978r && this.f3953f < this.f3976p && super.b(4)) {
            return true;
        }
        return false;
    }

    @Override // gb.f
    public final void g() {
        this.f3980t = 0;
        this.f3978r = false;
        this.f3979s = false;
    }
}
