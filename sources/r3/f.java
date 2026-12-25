package r3;

import x3.a1;
import x3.a2;
import x3.r1;
import x3.y1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f extends y2.q implements a2, r1, x3.i {

    /* renamed from: d0, reason: collision with root package name */
    public x3.m f7888d0;

    /* renamed from: e0, reason: collision with root package name */
    public a f7889e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f7890f0;

    public f(a aVar, x3.m mVar) {
        this.f7888d0 = mVar;
        this.f7889e0 = aVar;
    }

    @Override // y2.q
    public final void H0() {
        S0();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [s8.k, r8.c] */
    public final void O0() {
        a aVar;
        a9.l lVar = new a9.l();
        x3.l.z(this, new s8.k(1));
        f fVar = (f) lVar.Q;
        if (fVar == null || (aVar = fVar.f7889e0) == null) {
            aVar = this.f7889e0;
        }
        P0(aVar);
    }

    public abstract void P0(r rVar);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, s8.q] */
    public final void Q0() {
        ?? obj = new Object();
        obj.P = true;
        x3.l.B(this, new b3.e(obj));
        if (obj.P) {
            O0();
        }
    }

    public abstract boolean R0(int i10);

    public final void S0() {
        if (this.f7890f0) {
            this.f7890f0 = false;
            if (this.f9666c0) {
                a9.l lVar = new a9.l();
                x3.l.z(this, new q3.j(lVar, 1));
                f fVar = (f) lVar.Q;
                if (fVar != null) {
                    fVar.O0();
                } else {
                    P0(null);
                }
            }
        }
    }

    @Override // x3.r1
    public final void e0() {
        S0();
    }

    @Override // x3.r1
    public final long m() {
        x3.m mVar = this.f7888d0;
        if (mVar != null) {
            u4.c cVar = x3.l.v(this).f9305o0;
            int i10 = y1.f9441b;
            return a1.c(cVar.P(mVar.f9354a), cVar.P(mVar.f9355b), cVar.P(mVar.f9356c), cVar.P(mVar.f9357d));
        }
        return y1.f9440a;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // x3.r1
    public final void y(l lVar, m mVar, long j7) {
        if (mVar == m.Q) {
            ?? r32 = lVar.f7911a;
            int size = r32.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (R0(((u) r32.get(i10)).f7940i)) {
                    int i11 = lVar.f7915f;
                    if (i11 == 4) {
                        this.f7890f0 = true;
                        Q0();
                        return;
                    } else {
                        if (i11 == 5) {
                            S0();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
