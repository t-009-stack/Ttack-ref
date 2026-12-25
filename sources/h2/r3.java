package h2;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r3 extends y2.q implements x3.i, x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public LinkedHashMap f4337d0;

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        boolean z3;
        int i10;
        int i11;
        int i12;
        float f10 = ((u4.f) x3.l.h(this, g3.f4148c)).P;
        int i13 = 0;
        float f11 = 0;
        if (f10 < f11) {
            f10 = f11;
        }
        v3.c1 e = m0Var.e(j7);
        if (this.f9666c0 && !Float.isNaN(f10) && u4.f.a(f10, f11) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!Float.isNaN(f10)) {
            i10 = p0Var.P(f10);
        } else {
            i10 = 0;
        }
        if (z3) {
            i11 = Math.max(e.P, i10);
        } else {
            i11 = e.P;
        }
        if (z3) {
            i12 = Math.max(e.Q, i10);
        } else {
            i12 = e.Q;
        }
        if (z3) {
            LinkedHashMap linkedHashMap = this.f4337d0;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.f4337d0 = linkedHashMap;
            }
            v3.q1 q1Var = g3.f4147b;
            int round = Math.round((i10 - e.P) / 2.0f);
            if (round < 0) {
                round = 0;
            }
            linkedHashMap.put(q1Var, Integer.valueOf(round));
            v3.k kVar = g3.f4146a;
            int round2 = Math.round((i10 - e.Q) / 2.0f);
            if (round2 >= 0) {
                i13 = round2;
            }
            linkedHashMap.put(kVar, Integer.valueOf(i13));
        }
        Map map = this.f4337d0;
        if (map == null) {
            map = d8.w.P;
        }
        return p0Var.x0(i11, i12, map, new q3(i11, i12, e));
    }
}
