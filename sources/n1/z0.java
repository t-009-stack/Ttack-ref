package n1;

import com.oxprobabillity.hardtack.j2;
import h2.k1;
import java.util.Map;
import k2.t1;
import k2.v2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 implements v2.g, v2.c {
    public final v2.i P;
    public final v2.c Q;
    public final y0.i0 R;

    public z0(v2.g gVar, Map map, v2.c cVar) {
        k1 k1Var = new k1(17, gVar);
        v2 v2Var = v2.j.f8996a;
        this.P = new v2.i(map, k1Var);
        this.Q = cVar;
        y0.i0 i0Var = y0.p0.f9598a;
        this.R = new y0.i0();
    }

    @Override // v2.c
    public final void a(Object obj, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar.d0(-858296452);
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
            this.Q.a(obj, dVar, rVar, i11 & 126);
            boolean i15 = rVar.i(this) | rVar.i(obj);
            Object Q = rVar.Q();
            if (i15 || Q == k2.m.f5607a) {
                Q = new d2.d0(27, this, obj);
                rVar.m0(Q);
            }
            k2.s.d(obj, (r8.c) Q, rVar);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(this, obj, dVar, i10, 8);
        }
    }

    @Override // v2.c
    public final void b(Object obj) {
        this.Q.b(obj);
    }

    @Override // v2.g
    public final boolean c(Object obj) {
        return this.P.c(obj);
    }

    @Override // v2.g
    public final Map d() {
        y0.i0 i0Var = this.R;
        Object[] objArr = i0Var.f9577b;
        long[] jArr = i0Var.f9576a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            this.Q.b(objArr[(i10 << 3) + i12]);
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return this.P.d();
    }

    @Override // v2.g
    public final Object e(String str) {
        return this.P.e(str);
    }

    @Override // v2.g
    public final v2.f f(String str, r8.a aVar) {
        return this.P.f(str, aVar);
    }
}
