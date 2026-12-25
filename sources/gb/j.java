package gb;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.Pair;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.maplibre.android.maps.n0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends i {

    /* renamed from: y, reason: collision with root package name */
    public static final HashSet f3987y;

    /* renamed from: v, reason: collision with root package name */
    public float f3988v;

    /* renamed from: w, reason: collision with root package name */
    public float f3989w;

    /* renamed from: x, reason: collision with root package name */
    public float f3990x;

    static {
        HashSet hashSet = new HashSet();
        f3987y = hashSet;
        hashSet.add(2);
    }

    @Override // gb.f, gb.b
    public final boolean b(int i10) {
        if (Math.abs(this.f3989w) >= this.f3988v && super.b(2)) {
            return true;
        }
        return false;
    }

    @Override // gb.f
    public final boolean c() {
        ArrayList arrayList = this.f3972l;
        e eVar = (e) this.f3973m.get(new Pair((Integer) arrayList.get(0), (Integer) arrayList.get(1)));
        float degrees = (float) Math.toDegrees(Math.atan2(eVar.f3966b, eVar.f3965a) - Math.atan2(eVar.f3968d, eVar.f3967c));
        this.f3990x = degrees;
        this.f3989w += degrees;
        if (this.f3982q && degrees != 0.0f) {
            ((org.maplibre.android.maps.i) this.f3955h).a(this, degrees);
            return true;
        }
        if (b(2)) {
            org.maplibre.android.maps.i iVar = (org.maplibre.android.maps.i) this.f3955h;
            org.maplibre.android.maps.n nVar = iVar.f7379f;
            n0 n0Var = nVar.f7406c;
            if (n0Var.f7433k) {
                float abs = Math.abs(this.f3990x);
                double eventTime = this.f3952d.getEventTime();
                double eventTime2 = this.e.getEventTime();
                if (eventTime != eventTime2) {
                    double d10 = abs / (eventTime - eventTime2);
                    float abs2 = Math.abs(this.f3989w);
                    if (d10 >= 0.04d && ((d10 <= 0.07d || abs2 >= 5.0f) && ((d10 <= 0.15d || abs2 >= 7.0f) && (d10 <= 0.5d || abs2 >= 15.0f)))) {
                        if (n0Var.f7444v) {
                            q qVar = (q) nVar.f7417o.f3945d;
                            qVar.E = iVar.f7375a;
                            if (qVar.f3982q) {
                                qVar.f3983r = true;
                            }
                        }
                        if (nVar.f()) {
                            nVar.f7404a.c();
                        }
                        Iterator it = nVar.f7412j.iterator();
                        while (it.hasNext()) {
                            org.maplibre.android.location.l lVar = ((org.maplibre.android.location.i) it.next()).f7176a;
                            if (org.maplibre.android.location.l.a(lVar)) {
                                lVar.e(8, null, 750L, null, null, null);
                            }
                        }
                        h();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // gb.f
    public final void g() {
        this.f3989w = 0.0f;
    }

    @Override // gb.i
    public final void i() {
        super.i();
        if (this.f3990x == 0.0f) {
            this.f3985t = 0.0f;
            this.f3986u = 0.0f;
        }
        float f10 = this.f3985t;
        float f11 = this.f3986u;
        float abs = Math.abs((float) (((r3.y * f10) + (f11 * r4)) / (Math.pow(this.f3974n.y, 2.0d) + Math.pow(this.f3974n.x, 2.0d))));
        if (this.f3990x < 0.0f) {
            abs = -abs;
        }
        org.maplibre.android.maps.i iVar = (org.maplibre.android.maps.i) this.f3955h;
        float f12 = this.f3985t;
        float f13 = this.f3986u;
        org.maplibre.android.maps.n nVar = iVar.f7379f;
        n0 n0Var = nVar.f7406c;
        if (n0Var.f7444v) {
            ((q) nVar.f7417o.f3945d).E = iVar.e;
        }
        Iterator it = nVar.f7412j.iterator();
        while (it.hasNext()) {
            ((org.maplibre.android.location.i) it.next()).getClass();
        }
        float max = Math.max(-30.0f, Math.min(30.0f, abs * iVar.f7376b));
        double abs2 = Math.abs(this.f3990x) / (Math.abs(f13) + Math.abs(f12));
        if (n0Var.f7441s && Math.abs(max) >= iVar.f7377c && (!((q) nVar.f7417o.f3945d).f3982q || abs2 >= iVar.f7378d)) {
            long log = (long) ((Math.log((1.0d / Math.pow(2.718281828459045d, 2.0d)) + Math.abs(max)) + 2.0d) * 150.0d);
            PointF pointF = iVar.f7379f.f7415m;
            if (pointF == null) {
                pointF = this.f3974n;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(max, 0.0f);
            ofFloat.setDuration(log);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.addUpdateListener(new org.maplibre.android.maps.h(iVar, pointF, 0));
            ofFloat.addListener(new m.b(3, iVar));
            nVar.f7419q = ofFloat;
            nVar.g(ofFloat);
            return;
        }
        nVar.c();
    }

    @Override // gb.i
    public final HashSet j() {
        return f3987y;
    }
}
