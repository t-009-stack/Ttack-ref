package gb;

import android.util.Pair;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends i {

    /* renamed from: y, reason: collision with root package name */
    public static final HashSet f3995y;

    /* renamed from: v, reason: collision with root package name */
    public float f3996v;

    /* renamed from: w, reason: collision with root package name */
    public float f3997w;

    /* renamed from: x, reason: collision with root package name */
    public float f3998x;

    static {
        HashSet hashSet = new HashSet();
        f3995y = hashSet;
        hashSet.add(14);
    }

    @Override // gb.f, gb.b
    public final boolean b(int i10) {
        if (Math.abs(this.f3998x) >= this.f3997w && super.b(14)) {
            return true;
        }
        return false;
    }

    @Override // gb.f
    public final boolean c() {
        MotionEvent motionEvent = this.e;
        ArrayList arrayList = this.f3972l;
        float x10 = motionEvent.getX(motionEvent.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent2 = this.e;
        float x11 = (motionEvent2.getX(motionEvent2.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + x10) / 2.0f;
        MotionEvent motionEvent3 = this.f3952d;
        float x12 = motionEvent3.getX(motionEvent3.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent4 = this.f3952d;
        float x13 = ((motionEvent4.getX(motionEvent4.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + x12) / 2.0f) - x11;
        this.f3998x += x13;
        if (this.f3982q && x13 != 0.0f) {
            throw a1.a.j(this.f3955h);
        }
        if (!b(14)) {
            return false;
        }
        throw a1.a.j(this.f3955h);
    }

    @Override // gb.f
    public final boolean e() {
        if (!super.e()) {
            ArrayList arrayList = this.f3972l;
            e eVar = (e) this.f3973m.get(new Pair((Integer) arrayList.get(0), (Integer) arrayList.get(1)));
            if (Math.abs(Math.toDegrees(Math.abs(Math.atan2(eVar.f3968d, eVar.f3967c))) - 90.0d) <= this.f3996v) {
                return false;
            }
        }
        return true;
    }

    @Override // gb.f
    public final void g() {
        this.f3998x = 0.0f;
    }

    @Override // gb.i
    public final void i() {
        super.i();
        throw a1.a.j(this.f3955h);
    }

    @Override // gb.i
    public final HashSet j() {
        return f3995y;
    }
}
