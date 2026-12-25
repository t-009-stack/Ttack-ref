package f4;

import a1.p1;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import java.util.List;
import x3.c1;
import x3.f0;
import x3.v1;
import y0.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final e3.c f3676a = new e3.c(0.0f, 0.0f, 10.0f, 10.0f);

    public static final r a(f0 f0Var, boolean z3) {
        y2.q qVar = f0Var.v0.f9446f;
        x3.j jVar = null;
        if ((qVar.S & 8) != 0) {
            loop0: while (true) {
                if (qVar == null) {
                    break;
                }
                if ((qVar.R & 8) != 0) {
                    y2.q qVar2 = qVar;
                    m2.e eVar = null;
                    while (qVar2 != null) {
                        if (qVar2 instanceof v1) {
                            jVar = qVar2;
                            break loop0;
                        }
                        if ((qVar2.R & 8) != 0 && (qVar2 instanceof x3.k)) {
                            int i10 = 0;
                            for (y2.q qVar3 = ((x3.k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                if ((qVar3.R & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        qVar2 = qVar3;
                                    } else {
                                        if (eVar == null) {
                                            eVar = new m2.e(new y2.q[16]);
                                        }
                                        if (qVar2 != null) {
                                            eVar.b(qVar2);
                                            qVar2 = null;
                                        }
                                        eVar.b(qVar3);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        qVar2 = x3.l.e(eVar);
                    }
                }
                if ((qVar.S & 8) == 0) {
                    break;
                }
                qVar = qVar.U;
            }
        }
        s8.j.c(jVar);
        y2.q qVar4 = ((y2.q) ((v1) jVar)).P;
        n w10 = f0Var.w();
        if (w10 == null) {
            w10 = new n();
        }
        return new r(qVar4, z3, f0Var, w10);
    }

    public static final y0.w b(t tVar, r8.c cVar) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            r a10 = tVar.a();
            f0 f0Var = a10.f3666c;
            if (f0Var.I() && f0Var.H()) {
                y0.w wVar = new y0.w(48);
                p1 p1Var = new p1(23);
                u4.k H = f2.a.H(a10.g());
                ((Region) p1Var.Q).set(H.f8674a, H.f8675b, H.f8676c, H.f8677d);
                c(p1Var, a10, wVar, cVar, a10, new p1(23));
                return wVar;
            }
            y0.w wVar2 = y0.l.f9588a;
            s8.j.d("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>", wVar2);
            return wVar2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void c(p1 p1Var, r rVar, y0.w wVar, r8.c cVar, r rVar2, p1 p1Var2) {
        boolean z3;
        e3.c s12;
        e3.c cVar2;
        f0 f0Var;
        r rVar3 = rVar;
        int i10 = rVar3.f3669g;
        p1 p1Var3 = p1Var2;
        Region region = (Region) p1Var3.Q;
        f0 f0Var2 = rVar2.f3666c;
        int i11 = rVar2.f3669g;
        boolean z10 = false;
        if (f0Var2.I() && f0Var2.H()) {
            z3 = false;
        } else {
            z3 = true;
        }
        p1 p1Var4 = p1Var;
        Region region2 = (Region) p1Var4.Q;
        if (!region2.isEmpty() || i11 == i10) {
            if (!z3 || rVar2.e) {
                x3.j f10 = rVar2.f();
                if (f10 == null) {
                    s12 = f0Var2.v0.f9444c.s1();
                } else {
                    y2.q qVar = ((y2.q) f10).P;
                    Object g5 = rVar2.f3667d.P.g(m.f3638b);
                    if (g5 == null) {
                        g5 = null;
                    }
                    if (g5 != null) {
                        z10 = true;
                    }
                    if (!qVar.P.f9666c0) {
                        s12 = e3.c.e;
                    } else if (!z10) {
                        c1 t3 = x3.l.t(qVar, 8);
                        s12 = v3.x.h(t3).K(t3, true);
                    } else {
                        s12 = x3.l.t(qVar, 8).s1();
                    }
                }
                u4.k H = f2.a.H(s12);
                region.set(H.f8674a, H.f8675b, H.f8676c, H.f8677d);
                if (i11 == i10) {
                    i11 = -1;
                }
                if (region.op(region2, Region.Op.INTERSECT)) {
                    Rect bounds = region.getBounds();
                    wVar.i(i11, new s(rVar2, new u4.k(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                    List j7 = r.j(4, rVar2);
                    int size = j7.size() - 1;
                    while (-1 < size) {
                        if (!((Boolean) cVar.g(j7.get(size))).booleanValue()) {
                            c(p1Var4, rVar3, wVar, cVar, (r) j7.get(size), p1Var3);
                        }
                        size--;
                        p1Var4 = p1Var;
                        rVar3 = rVar;
                        p1Var3 = p1Var2;
                    }
                    if (f(rVar2)) {
                        region2.op(H.f8674a, H.f8675b, H.f8676c, H.f8677d, Region.Op.DIFFERENCE);
                        return;
                    }
                    return;
                }
                if (rVar2.e) {
                    r l10 = rVar2.l();
                    if (l10 != null && (f0Var = l10.f3666c) != null && f0Var.I()) {
                        cVar2 = l10.g();
                    } else {
                        cVar2 = f3676a;
                    }
                    wVar.i(i11, new s(rVar2, f2.a.H(cVar2)));
                    return;
                }
                if (i11 == -1) {
                    Rect bounds2 = region.getBounds();
                    wVar.i(i11, new s(rVar2, new u4.k(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                }
            }
        }
    }

    public static final Object d(n nVar, z zVar) {
        Object g5 = nVar.P.g(zVar);
        if (g5 == null) {
            return null;
        }
        return g5;
    }

    public static final boolean e(r rVar) {
        boolean z3;
        c1 d10 = rVar.d();
        n nVar = rVar.f3667d;
        if (d10 != null) {
            z3 = d10.f1();
        } else {
            z3 = false;
        }
        if (!z3) {
            z zVar = v.f3677a;
            if (!nVar.P.c(v.f3691p)) {
                if (!nVar.P.c(v.f3690o)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static final boolean f(r rVar) {
        if (!e(rVar)) {
            n nVar = rVar.f3667d;
            if (!nVar.R) {
                h0 h0Var = nVar.P;
                Object[] objArr = h0Var.f9571b;
                Object[] objArr2 = h0Var.f9572c;
                long[] jArr = h0Var.f9570a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j7 = jArr[i10];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j7) < 128) {
                                    int i13 = (i10 << 3) + i12;
                                    Object obj = objArr[i13];
                                    Object obj2 = objArr2[i13];
                                    if (((z) obj).f3708c) {
                                        return true;
                                    }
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
            } else {
                return true;
            }
        }
        return false;
    }
}
