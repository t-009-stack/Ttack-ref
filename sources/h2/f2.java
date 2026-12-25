package h2;

import android.os.Trace;
import com.oxprobabillity.hardtack.fl;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f2 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ f2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
        this.V = obj6;
        this.W = obj7;
        this.X = obj8;
        this.Y = obj9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        w2.f d0Var;
        w2.f fVar;
        w2.f fVar2;
        char c10;
        long j7;
        Object[] objArr;
        boolean z10;
        switch (this.P) {
            case 0:
                x8.d dVar = (x8.d) this.Q;
                i2.w wVar = (i2.w) this.R;
                i2.z zVar = (i2.z) this.S;
                r8.c cVar = (r8.c) this.T;
                i2.v vVar = (i2.v) this.U;
                Long l10 = (Long) this.V;
                h1 h1Var = (h1) this.W;
                j5 j5Var = (j5) this.X;
                a1 a1Var = (a1) this.Y;
                float f10 = q2.f4324a;
                ((l1.i) obj).q(((dVar.Q - dVar.P) + 1) * 12, null, l1.r.P, new s2.d(new g2(wVar, zVar, cVar, vVar, l10, h1Var, j5Var, a1Var), true, 72599078));
                return c8.a0.f1343a;
            default:
                k2.x1 x1Var = (k2.x1) this.Q;
                y0.i0 i0Var = (y0.i0) this.R;
                y0.i0 i0Var2 = (y0.i0) this.S;
                List list = (List) this.T;
                List list2 = (List) this.U;
                i0Var2 = (y0.i0) this.V;
                list = (List) this.W;
                i0Var2 = (y0.i0) this.X;
                Set set = (Set) this.Y;
                long longValue = ((Long) obj).longValue();
                synchronized (x1Var.f5696c) {
                    z3 = x1Var.z();
                }
                boolean z11 = 0;
                if (z3) {
                    Trace.beginSection("Recomposer:animation");
                    try {
                        ((cc.a) x1Var.f5694a.R).p(new fl(longValue, 1));
                        synchronized (w2.l.f9156c) {
                            y0.i0 i0Var3 = w2.l.f9162j.f9128h;
                            if (i0Var3 != null) {
                                if (i0Var3.h()) {
                                    z10 = true;
                                }
                            }
                            z10 = false;
                        }
                        if (z10) {
                            w2.l.a();
                        }
                    } finally {
                    }
                }
                Trace.beginSection("Recomposer:recompose");
                try {
                    x1Var.K();
                    synchronized (x1Var.f5696c) {
                        try {
                            m2.e eVar = x1Var.f5701i;
                            Object[] objArr2 = eVar.P;
                            int i10 = eVar.R;
                            for (int i11 = 0; i11 < i10; i11++) {
                                list.add((k2.z) objArr2[i11]);
                            }
                            x1Var.f5701i.g();
                        } finally {
                        }
                    }
                    i0Var.b();
                    while (true) {
                        if (list.isEmpty() && list2.isEmpty()) {
                            w2.f j9 = w2.l.j();
                            if (j9 instanceof w2.b) {
                                d0Var = new w2.c0((w2.b) j9, null, null, true, false);
                            } else {
                                d0Var = new w2.d0(j9, null, true, z11);
                            }
                            try {
                                try {
                                    w2.f j10 = d0Var.j();
                                    try {
                                        if (!list.isEmpty()) {
                                            try {
                                                int size = list.size();
                                                for (int i12 = z11; i12 < size; i12++) {
                                                    i0Var2.a((k2.z) list.get(i12));
                                                }
                                                int size2 = list.size();
                                                for (int i13 = z11; i13 < size2; i13++) {
                                                    ((k2.z) list.get(i13)).d();
                                                }
                                            } catch (Throwable th) {
                                                try {
                                                    x1Var.J(th, null);
                                                    k2.w1.r(x1Var, list, list2, list, i0Var2, i0Var2, i0Var, i0Var2);
                                                    w2.f.q(j10);
                                                    d0Var.c();
                                                } finally {
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fVar2 = j10;
                                        w2.f.q(fVar2);
                                        throw th;
                                    }
                                    try {
                                        if (i0Var2.h()) {
                                            try {
                                                i0Var2.k(i0Var2);
                                                Object[] objArr3 = i0Var2.f9577b;
                                                c10 = 7;
                                                long[] jArr = i0Var2.f9576a;
                                                j7 = 128;
                                                int length = jArr.length - 2;
                                                if (length >= 0) {
                                                    fVar = d0Var;
                                                    int i14 = 0;
                                                    while (true) {
                                                        try {
                                                            long j11 = jArr[i14];
                                                            fVar2 = j10;
                                                            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i15 = 8 - ((~(i14 - length)) >>> 31);
                                                                for (int i16 = 0; i16 < i15; i16++) {
                                                                    if ((j11 & 255) < 128) {
                                                                        try {
                                                                            ((k2.z) objArr3[(i14 << 3) + i16]).f();
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            try {
                                                                                x1Var.J(th, null);
                                                                                k2.w1.r(x1Var, list, list2, list, i0Var2, i0Var2, i0Var, i0Var2);
                                                                                w2.f.q(fVar2);
                                                                                fVar.c();
                                                                                return c8.a0.f1343a;
                                                                            } finally {
                                                                            }
                                                                        }
                                                                    }
                                                                    j11 >>= 8;
                                                                }
                                                                if (i15 != 8) {
                                                                }
                                                            }
                                                            if (i14 != length) {
                                                                i14++;
                                                                j10 = fVar2;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            fVar2 = j10;
                                                        }
                                                    }
                                                } else {
                                                    fVar2 = j10;
                                                    fVar = d0Var;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                fVar2 = j10;
                                                fVar = d0Var;
                                            }
                                        } else {
                                            fVar2 = j10;
                                            fVar = d0Var;
                                            c10 = 7;
                                            j7 = 128;
                                        }
                                        if (i0Var2.h()) {
                                            try {
                                                Object[] objArr4 = i0Var2.f9577b;
                                                long[] jArr2 = i0Var2.f9576a;
                                                int length2 = jArr2.length - 2;
                                                if (length2 >= 0) {
                                                    int i17 = 0;
                                                    while (true) {
                                                        long j12 = jArr2[i17];
                                                        if ((((~j12) << c10) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                                            int i19 = 0;
                                                            while (i19 < i18) {
                                                                if ((j12 & 255) < j7) {
                                                                    ((k2.z) objArr4[(i17 << 3) + i19]).g();
                                                                }
                                                                j12 >>= 8;
                                                                i19++;
                                                                objArr4 = objArr4;
                                                            }
                                                            objArr = objArr4;
                                                            if (i18 != 8) {
                                                            }
                                                        } else {
                                                            objArr = objArr4;
                                                        }
                                                        if (i17 != length2) {
                                                            i17++;
                                                            objArr4 = objArr;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                try {
                                                    x1Var.J(th6, null);
                                                    k2.w1.r(x1Var, list, list2, list, i0Var2, i0Var2, i0Var, i0Var2);
                                                    i0Var2.b();
                                                    w2.f.q(fVar2);
                                                    fVar.c();
                                                    return c8.a0.f1343a;
                                                } finally {
                                                }
                                            }
                                        }
                                        w2.f.q(fVar2);
                                        fVar.c();
                                        synchronized (x1Var.f5696c) {
                                            x1Var.y();
                                        }
                                        w2.l.j().m();
                                        i0Var2.b();
                                        i0Var.b();
                                        x1Var.f5709q = null;
                                        return c8.a0.f1343a;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        w2.f.q(fVar2);
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    fVar = d0Var;
                                    fVar.c();
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                fVar.c();
                                throw th;
                            }
                        }
                        try {
                            int size3 = list.size();
                            for (int i20 = 0; i20 < size3; i20++) {
                                k2.z zVar2 = (k2.z) list.get(i20);
                                k2.z I = x1Var.I(zVar2, i0Var);
                                if (I != null) {
                                    list.add(I);
                                }
                                i0Var2.a(zVar2);
                            }
                            list.clear();
                            if (i0Var.h() || x1Var.f5701i.R != 0) {
                                synchronized (x1Var.f5696c) {
                                    try {
                                        List D = x1Var.D();
                                        int size4 = D.size();
                                        for (int i21 = 0; i21 < size4; i21++) {
                                            k2.z zVar3 = (k2.z) D.get(i21);
                                            if (!i0Var2.c(zVar3) && zVar3.w(set)) {
                                                list.add(zVar3);
                                            }
                                        }
                                        m2.e eVar2 = x1Var.f5701i;
                                        int i22 = eVar2.R;
                                        int i23 = 0;
                                        for (int i24 = 0; i24 < i22; i24++) {
                                            k2.z zVar4 = (k2.z) eVar2.P[i24];
                                            if (!i0Var2.c(zVar4) && !list.contains(zVar4)) {
                                                list.add(zVar4);
                                                i23++;
                                            } else if (i23 > 0) {
                                                Object[] objArr5 = eVar2.P;
                                                objArr5[i24 - i23] = objArr5[i24];
                                            }
                                        }
                                        int i25 = i22 - i23;
                                        d8.l.b0(eVar2.P, i25, i22);
                                        eVar2.R = i25;
                                    } finally {
                                    }
                                }
                            }
                            if (list.isEmpty()) {
                                try {
                                    k2.w1.s(list2, x1Var);
                                    while (!list2.isEmpty()) {
                                        List H = x1Var.H(list2, i0Var);
                                        i0Var2.getClass();
                                        Iterator it = H.iterator();
                                        while (it.hasNext()) {
                                            i0Var2.j(it.next());
                                        }
                                        k2.w1.s(list2, x1Var);
                                    }
                                } catch (Throwable th10) {
                                    x1Var.J(th10, null);
                                    k2.w1.r(x1Var, list, list2, list, i0Var2, i0Var2, i0Var, i0Var2);
                                }
                            }
                            z11 = 0;
                        } catch (Throwable th11) {
                            try {
                                x1Var.J(th11, null);
                                k2.w1.r(x1Var, list, list2, list, i0Var2, i0Var2, i0Var, i0Var2);
                            } finally {
                            }
                        }
                    }
                } finally {
                }
                break;
        }
    }
}
