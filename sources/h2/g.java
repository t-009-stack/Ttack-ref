package h2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.e Q;
    public final /* synthetic */ s2.d R;

    public /* synthetic */ g(r8.e eVar, s2.d dVar, int i10) {
        this.P = i10;
        this.Q = eVar;
        this.R = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        float f10;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    r8.e eVar = this.Q;
                    if (eVar == null) {
                        rVar.c0(-1102039173);
                    } else {
                        rVar.c0(795734342);
                        eVar.e(rVar, 0);
                    }
                    rVar.q(false);
                    this.R.e(rVar, 0);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    i.b(i.f4171c, i.f4172d, s2.i.c(-459506658, new g(this.Q, this.R, 0), rVar2), rVar2, 438);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Number) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar3.T(intValue3 & 1, z11)) {
                    r8.e eVar2 = this.Q;
                    if (eVar2 == null) {
                        rVar3.c0(322524505);
                    } else {
                        rVar3.c0(-266690648);
                        eVar2.e(rVar3, 0);
                    }
                    rVar3.q(false);
                    this.R.e(rVar3, 0);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                k2.r rVar4 = (k2.r) obj;
                int intValue4 = ((Number) obj2).intValue();
                if ((intValue4 & 3) != 2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar4.T(intValue4 & 1, z12)) {
                    i.b(g1.f4144b, g1.f4145c, s2.i.c(-1980163584, new g(this.Q, this.R, 2), rVar4), rVar4, 438);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar5 = (k2.r) obj;
                int intValue5 = ((Number) obj2).intValue();
                if ((intValue5 & 3) != 2) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (rVar5.T(intValue5 & 1, z13)) {
                    y2.r a10 = j1.q1.a();
                    if (this.Q != null) {
                        f10 = o3.f4311c;
                    } else {
                        f10 = 0;
                    }
                    y2.r D = j1.d.D(a10, f10, 0.0f, 0, 0.0f, 10);
                    v3.n0 d10 = j1.q.d(y2.c.P, false);
                    int hashCode = Long.hashCode(rVar5.T);
                    k2.o1 m10 = rVar5.m();
                    y2.r c10 = y2.a.c(rVar5, D);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar5.f0();
                    if (rVar5.S) {
                        rVar5.l(fVar);
                    } else {
                        rVar5.p0();
                    }
                    k2.s.D(d10, rVar5, x3.g.f9320f);
                    k2.s.D(m10, rVar5, x3.g.e);
                    x3.e eVar3 = x3.g.f9321g;
                    if (rVar5.S || !s8.j.b(rVar5.Q(), Integer.valueOf(hashCode))) {
                        e2.a.s(hashCode, rVar5, hashCode, eVar3);
                    }
                    k2.s.D(c10, rVar5, x3.g.f9319d);
                    this.R.e(rVar5, 0);
                    rVar5.q(true);
                } else {
                    rVar5.W();
                }
                return c8.a0.f1343a;
        }
    }
}
