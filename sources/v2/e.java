package v2;

import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.q2;
import h2.k1;
import i4.a0;
import java.util.Map;
import k2.r;
import k2.s;
import k2.s1;
import k2.t1;
import k2.v2;
import y0.h0;
import y0.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements c {
    public static final l0.a T = new l0.a(25, new a0(25), new d(0));
    public final Map P;
    public final h0 Q;
    public g R;
    public final k1 S;

    public e(Map map) {
        this.P = map;
        long[] jArr = o0.f9596a;
        this.Q = new h0();
        this.S = new k1(23, this);
    }

    @Override // v2.c
    public final void a(Object obj, s2.d dVar, r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar.d0(533563200);
        if ((i10 & 6) == 0) {
            if (rVar.i(obj)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(dVar)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(this)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            rVar.e0(obj);
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                k1 k1Var = this.S;
                if (((Boolean) k1Var.g(obj)).booleanValue()) {
                    Map map = (Map) this.P.get(obj);
                    v2 v2Var = j.f8996a;
                    k kVar = new k(new i(map, k1Var));
                    rVar.m0(kVar);
                    Q = kVar;
                } else {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
            }
            k kVar2 = (k) Q;
            s.b(new s1[]{j.f8996a.a(kVar2), f6.a.f3709a.a(kVar2)}, dVar, rVar, (i11 & 112) | 8);
            boolean i15 = rVar.i(this) | rVar.i(obj) | rVar.i(kVar2);
            Object Q2 = rVar.Q();
            if (i15 || Q2 == fVar) {
                Q2 = new q2(this, obj, kVar2, 22);
                rVar.m0(Q2);
            }
            s.d(c8.a0.f1343a, (r8.c) Q2, rVar);
            if (rVar.f5655y && rVar.G.f5561i == rVar.f5656z) {
                rVar.f5656z = -1;
                rVar.f5655y = false;
            }
            rVar.q(false);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(this, obj, dVar, i10, 11);
        }
    }

    @Override // v2.c
    public final void b(Object obj) {
        if (this.Q.k(obj) == null) {
            this.P.remove(obj);
        }
    }
}
