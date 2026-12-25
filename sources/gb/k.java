package gb;

import android.util.Pair;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends i {

    /* renamed from: y, reason: collision with root package name */
    public static final HashSet f3991y;

    /* renamed from: v, reason: collision with root package name */
    public float f3992v;

    /* renamed from: w, reason: collision with root package name */
    public float f3993w;

    /* renamed from: x, reason: collision with root package name */
    public float f3994x;

    static {
        HashSet hashSet = new HashSet();
        f3991y = hashSet;
        hashSet.add(3);
    }

    @Override // gb.f, gb.b
    public final boolean b(int i10) {
        if (Math.abs(this.f3994x) >= this.f3993w && super.b(3)) {
            return true;
        }
        return false;
    }

    @Override // gb.f
    public final boolean c() {
        MotionEvent motionEvent = this.e;
        ArrayList arrayList = this.f3972l;
        float y5 = motionEvent.getY(motionEvent.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent2 = this.e;
        float y10 = (motionEvent2.getY(motionEvent2.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + y5) / 2.0f;
        MotionEvent motionEvent3 = this.f3952d;
        float y11 = motionEvent3.getY(motionEvent3.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent4 = this.f3952d;
        float y12 = ((motionEvent4.getY(motionEvent4.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + y11) / 2.0f) - y10;
        this.f3994x += y12;
        if (this.f3982q && y12 != 0.0f) {
            ((org.maplibre.android.maps.k) this.f3955h).a(y12);
            return true;
        }
        if (b(3)) {
            org.maplibre.android.maps.n nVar = ((org.maplibre.android.maps.k) this.f3955h).f7393a;
            if (nVar.f7406c.f7434l) {
                if (nVar.f()) {
                    nVar.f7404a.c();
                }
                d dVar = (d) nVar.f7417o.f3948h;
                dVar.f3954g = false;
                if (dVar.f3982q) {
                    dVar.f3983r = true;
                }
                Iterator it = nVar.f7414l.iterator();
                if (!it.hasNext()) {
                    h();
                    return true;
                }
                throw a1.a.k(it);
            }
        }
        return false;
    }

    @Override // gb.f
    public final boolean e() {
        if (!super.e()) {
            ArrayList arrayList = this.f3972l;
            e eVar = (e) this.f3973m.get(new Pair((Integer) arrayList.get(0), (Integer) arrayList.get(1)));
            double degrees = Math.toDegrees(Math.abs(Math.atan2(eVar.f3968d, eVar.f3967c)));
            double d10 = this.f3992v;
            if (degrees <= d10 || 180.0d - degrees <= d10) {
                return false;
            }
        }
        return true;
    }

    @Override // gb.f
    public final void g() {
        this.f3994x = 0.0f;
    }

    @Override // gb.i
    public final void i() {
        super.i();
        org.maplibre.android.maps.n nVar = ((org.maplibre.android.maps.k) this.f3955h).f7393a;
        nVar.c();
        ((d) nVar.f7417o.f3948h).f3954g = true;
        Iterator it = nVar.f7414l.iterator();
        if (!it.hasNext()) {
        } else {
            throw a1.a.k(it);
        }
    }

    @Override // gb.i
    public final HashSet j() {
        return f3991y;
    }
}
