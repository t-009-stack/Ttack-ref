package gb;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends i {
    public static final HashSet H;
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public boolean F;
    public float G;

    /* renamed from: v, reason: collision with root package name */
    public final GestureDetector f4003v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4004w;

    /* renamed from: x, reason: collision with root package name */
    public PointF f4005x;

    /* renamed from: y, reason: collision with root package name */
    public float f4006y;

    /* renamed from: z, reason: collision with root package name */
    public float f4007z;

    static {
        HashSet hashSet = new HashSet();
        H = hashSet;
        hashSet.add(1);
        hashSet.add(15);
    }

    public q(Context context, a aVar) {
        super(context, aVar);
        this.f4003v = new GestureDetector(context, new p(0, this));
    }

    @Override // gb.i, gb.f, gb.b
    public final boolean a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4004w) {
            if (actionMasked != 5 && actionMasked != 3) {
                if (!this.f3982q && actionMasked == 1) {
                    this.f4004w = false;
                }
            } else {
                boolean z3 = this.f3982q;
                if (z3) {
                    if (z3) {
                        this.f3983r = true;
                    }
                } else {
                    this.f4004w = false;
                }
            }
        }
        return this.f4003v.onTouchEvent(motionEvent) | super.a(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025d  */
    @Override // gb.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c() {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.q.c():boolean");
    }

    @Override // gb.f
    public final int d() {
        if (this.f3982q && !this.f4004w) {
            return 2;
        }
        return 1;
    }

    @Override // gb.f
    public final boolean e() {
        if (!super.e()) {
            if (this.f4004w || this.f3972l.size() >= 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // gb.f
    public final void g() {
        this.f4006y = 0.0f;
        this.D = 0.0f;
        this.f4007z = 0.0f;
        this.C = 0.0f;
        this.G = 1.0f;
    }

    @Override // gb.i
    public final void i() {
        super.i();
        org.maplibre.android.maps.j jVar = (org.maplibre.android.maps.j) this.f3955h;
        float f10 = this.f3985t;
        float f11 = this.f3986u;
        org.maplibre.android.maps.n nVar = jVar.f7387i;
        if (jVar.e) {
            ((d) nVar.f7417o.f3948h).f3954g = true;
        } else {
            ((j) nVar.f7417o.e).f3954g = true;
        }
        Iterator it = nVar.f7413k.iterator();
        if (!it.hasNext()) {
            float abs = Math.abs(f11) + Math.abs(f10);
            if (nVar.f7406c.f7440r && abs >= jVar.f7382c && jVar.f7384f / abs >= jVar.f7383d) {
                boolean z3 = this.F;
                double max = Math.max(0.0d, Math.min(2.5d, abs * 2.5d * 1.0E-4d));
                if (z3) {
                    max = -max;
                }
                double d10 = max;
                double e = nVar.f7404a.e();
                PointF a10 = jVar.a(this);
                long log = (long) ((Math.log((1.0d / Math.pow(2.718281828459045d, 2.0d)) + Math.abs(d10)) + 2.0d) * 150.0d);
                org.maplibre.android.maps.n nVar2 = jVar.f7387i;
                nVar2.f7418p = nVar2.b(e, d10, a10, log);
                nVar.g(nVar.f7418p);
            } else {
                nVar.c();
            }
            this.f4004w = false;
            return;
        }
        throw a1.a.k(it);
    }

    @Override // gb.i
    public final HashSet j() {
        return H;
    }
}
