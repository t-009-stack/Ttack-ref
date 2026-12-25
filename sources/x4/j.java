package x4;

import android.content.Context;
import android.view.View;
import d3.b0;
import k2.o1;
import k2.t1;
import v3.i1;
import x3.f0;
import y3.e1;
import y3.k0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final i f9471a = new Object();

    public static final void a(r8.c cVar, y2.r rVar, r8.c cVar2, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        e6.e eVar;
        androidx.lifecycle.t tVar;
        u4.m mVar;
        u4.c cVar3;
        int i12;
        int i13;
        int i14;
        int i15;
        Object obj = b.U;
        rVar2.d0(-180024211);
        if ((i10 & 6) == 0) {
            if (rVar2.i(cVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        int i16 = i11 | 384;
        if ((i10 & 3072) == 0) {
            if (rVar2.i(obj)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i16 |= i13;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.i(cVar2)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i16 |= i12;
        }
        if ((i16 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i16 & 1, z3)) {
            int hashCode = Long.hashCode(rVar2.T);
            y2.r c10 = y2.a.c(rVar2, rVar.e(p.f9475a).e(b0.f2811a).e(u.f9483a).e(s.f9480a));
            u4.c cVar4 = (u4.c) rVar2.k(e1.f9699h);
            u4.m mVar2 = (u4.m) rVar2.k(e1.f9705n);
            o1 m10 = rVar2.m();
            androidx.lifecycle.t tVar2 = (androidx.lifecycle.t) rVar2.k(x5.e.f9490a);
            e6.e eVar2 = (e6.e) rVar2.k(f6.a.f3709a);
            rVar2.c0(1314774735);
            int i17 = i16 & 14;
            int hashCode2 = Long.hashCode(rVar2.T);
            Context context = (Context) rVar2.k(k0.f9746b);
            k2.p A = k2.s.A(rVar2);
            v2.g gVar = (v2.g) rVar2.k(v2.j.f8996a);
            View view = (View) rVar2.k(k0.f9749f);
            boolean i18 = rVar2.i(context);
            if ((((i17 & 14) ^ 6) > 4 && rVar2.g(cVar)) || (i17 & 6) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean i19 = i18 | z10 | rVar2.i(A) | rVar2.i(gVar) | rVar2.e(hashCode2) | rVar2.i(view);
            Object Q = rVar2.Q();
            if (!i19 && Q != k2.m.f5607a) {
                tVar = tVar2;
                eVar = eVar2;
                mVar = mVar2;
                cVar3 = cVar4;
            } else {
                eVar = eVar2;
                tVar = tVar2;
                mVar = mVar2;
                cVar3 = cVar4;
                Object mVar3 = new m(context, cVar, A, gVar, hashCode2, view);
                rVar2.m0(mVar3);
                Q = mVar3;
            }
            r8.a aVar = (r8.a) Q;
            rVar2.X(null, 125, null, 1);
            rVar2.f5648r = true;
            androidx.lifecycle.t tVar3 = tVar;
            if (rVar2.S) {
                rVar2.l(aVar);
            } else {
                rVar2.p0();
            }
            x3.h.O.getClass();
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.D(c10, rVar2, l.T);
            k2.s.D(cVar3, rVar2, l.U);
            k2.s.D(tVar3, rVar2, l.V);
            k2.s.D(eVar, rVar2, l.W);
            k2.s.D(mVar, rVar2, l.X);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.D(cVar2, rVar2, l.R);
            k2.s.D(obj, rVar2, l.S);
            rVar2.q(true);
            rVar2.q(false);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new i1(cVar, rVar, cVar2, i10, 1);
        }
    }

    public static final void b(r8.c cVar, y2.r rVar, r8.c cVar2, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        boolean z3;
        int i15;
        b bVar = b.U;
        rVar2.d0(-1783766393);
        if (rVar2.i(cVar)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i16 = i12 | i10;
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i16 |= i15;
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i14 = i16 | 384;
        } else {
            if (rVar2.i(cVar2)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i14 = i16 | i13;
        }
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i14 & 1, z3)) {
            if (i17 != 0) {
                cVar2 = bVar;
            }
            a(cVar, rVar, cVar2, rVar2, (i14 & 14) | 3072 | (i14 & 112) | ((i14 << 6) & 57344));
        } else {
            rVar2.W();
        }
        r8.c cVar3 = cVar2;
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new k(cVar, rVar, cVar3, i10, i11);
        }
    }

    public static final View c(y2.q qVar) {
        View view;
        w wVar = x3.l.v(qVar.P).f9295e0;
        if (wVar != null) {
            view = wVar.getInteropView();
        } else {
            view = null;
        }
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }

    public static final void d(w wVar, f0 f0Var) {
        long N = f0Var.v0.f9444c.N(0L);
        int round = Math.round(Float.intBitsToFloat((int) (N >> 32)));
        int round2 = Math.round(Float.intBitsToFloat((int) (N & 4294967295L)));
        wVar.layout(round, round2, wVar.getMeasuredWidth() + round, wVar.getMeasuredHeight() + round2);
    }

    public static final w e(f0 f0Var) {
        w wVar = f0Var.f9295e0;
        if (wVar != null) {
            return wVar;
        }
        throw e2.a.c("Required value was null.");
    }
}
