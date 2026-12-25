package c2;

import android.os.Trace;
import com.github.luben.zstd.BuildConfig;
import f4.a0;
import f4.z;
import i4.k0;
import i4.l0;
import i4.p0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import v3.c1;
import v3.m0;
import v3.o0;
import x3.n0;
import x3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends y2.q implements x3.w, x3.n, v1 {

    /* renamed from: d0, reason: collision with root package name */
    public i4.g f1273d0;

    /* renamed from: e0, reason: collision with root package name */
    public p0 f1274e0;

    /* renamed from: f0, reason: collision with root package name */
    public m4.o f1275f0;

    /* renamed from: g0, reason: collision with root package name */
    public r8.c f1276g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f1277h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f1278i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f1279j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f1280k0;

    /* renamed from: l0, reason: collision with root package name */
    public List f1281l0;

    /* renamed from: m0, reason: collision with root package name */
    public r8.c f1282m0;

    /* renamed from: n0, reason: collision with root package name */
    public k f1283n0;

    /* renamed from: o0, reason: collision with root package name */
    public s1.d f1284o0;

    /* renamed from: p0, reason: collision with root package name */
    public r8.c f1285p0;

    /* renamed from: q0, reason: collision with root package name */
    public Map f1286q0;

    /* renamed from: r0, reason: collision with root package name */
    public e f1287r0;

    /* renamed from: s0, reason: collision with root package name */
    public r f1288s0;

    /* renamed from: t0, reason: collision with root package name */
    public s f1289t0;

    public t(i4.g gVar, p0 p0Var, m4.o oVar, r8.c cVar, int i10, boolean z3, int i11, int i12, List list, r8.c cVar2, k kVar, s1.d dVar, r8.c cVar3) {
        this.f1273d0 = gVar;
        this.f1274e0 = p0Var;
        this.f1275f0 = oVar;
        this.f1276g0 = cVar;
        this.f1277h0 = i10;
        this.f1278i0 = z3;
        this.f1279j0 = i11;
        this.f1280k0 = i12;
        this.f1281l0 = list;
        this.f1282m0 = cVar2;
        this.f1283n0 = kVar;
        this.f1284o0 = dVar;
        this.f1285p0 = cVar3;
    }

    @Override // x3.w
    public final int C(n0 n0Var, m0 m0Var, int i10) {
        return Q0(n0Var).a(i10, n0Var.getLayoutDirection());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [c2.r] */
    @Override // x3.v1
    public final void D(a0 a0Var) {
        r rVar = this.f1288s0;
        r rVar2 = rVar;
        if (rVar == null) {
            final int i10 = 0;
            ?? r02 = new r8.c(this) { // from class: c2.r
                public final /* synthetic */ t Q;

                {
                    this.Q = this;
                }

                @Override // r8.c
                public final Object g(Object obj) {
                    l0 l0Var;
                    boolean z3;
                    boolean z10;
                    switch (i10) {
                        case 0:
                            List list = (List) obj;
                            t tVar = this.Q;
                            l0 l0Var2 = tVar.P0().f1211o;
                            if (l0Var2 != null) {
                                k0 k0Var = l0Var2.f4761a;
                                l0Var = new l0(new k0(k0Var.f4750a, p0.e(tVar.f1274e0, f3.s.f3586g, 0L, 0L, 0, 0L, 16777214), k0Var.f4752c, k0Var.f4753d, k0Var.e, k0Var.f4754f, k0Var.f4755g, k0Var.f4756h, k0Var.f4757i, k0Var.f4758j), l0Var2.f4762b, l0Var2.f4763c);
                                list.add(l0Var);
                            } else {
                                l0Var = null;
                            }
                            if (l0Var != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        case BuildConfig.VERSION_CODE /* 1 */:
                            i4.g gVar = (i4.g) obj;
                            t tVar2 = this.Q;
                            s sVar = tVar2.f1289t0;
                            d8.v vVar = d8.v.P;
                            if (sVar != null) {
                                if (!s8.j.b(gVar, sVar.f1270b)) {
                                    sVar.f1270b = gVar;
                                    e eVar = sVar.f1272d;
                                    if (eVar != null) {
                                        p0 p0Var = tVar2.f1274e0;
                                        m4.o oVar = tVar2.f1275f0;
                                        int i11 = tVar2.f1277h0;
                                        boolean z11 = tVar2.f1278i0;
                                        int i12 = tVar2.f1279j0;
                                        int i13 = tVar2.f1280k0;
                                        s1.d dVar = tVar2.f1284o0;
                                        eVar.f1198a = gVar;
                                        eVar.f(p0Var);
                                        eVar.f1199b = oVar;
                                        eVar.f1200c = i11;
                                        eVar.f1201d = z11;
                                        eVar.e = i12;
                                        eVar.f1202f = i13;
                                        eVar.f1203g = vVar;
                                        eVar.f1204h = dVar;
                                        eVar.f1215s = (eVar.f1215s << 2) | 2;
                                        eVar.f1209m = null;
                                        eVar.f1211o = null;
                                        eVar.f1213q = -1;
                                        eVar.f1212p = -1;
                                        eVar.f1214r = null;
                                    }
                                }
                            } else {
                                s sVar2 = new s(tVar2.f1273d0, gVar);
                                e eVar2 = new e(gVar, tVar2.f1274e0, tVar2.f1275f0, tVar2.f1277h0, tVar2.f1278i0, tVar2.f1279j0, tVar2.f1280k0, vVar, tVar2.f1284o0);
                                eVar2.d(tVar2.P0().f1207k);
                                sVar2.f1272d = eVar2;
                                tVar2.f1289t0 = sVar2;
                            }
                            x3.l.m(tVar2);
                            x3.l.l(tVar2);
                            x3.l.k(tVar2);
                            return Boolean.TRUE;
                        default:
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            t tVar3 = this.Q;
                            s sVar3 = tVar3.f1289t0;
                            if (sVar3 == null) {
                                z10 = false;
                            } else {
                                r8.c cVar = tVar3.f1285p0;
                                if (cVar != null) {
                                    cVar.g(sVar3);
                                }
                                s sVar4 = tVar3.f1289t0;
                                if (sVar4 != null) {
                                    sVar4.f1271c = booleanValue;
                                }
                                x3.l.m(tVar3);
                                x3.l.l(tVar3);
                                x3.l.k(tVar3);
                                z10 = true;
                            }
                            return Boolean.valueOf(z10);
                    }
                }
            };
            this.f1288s0 = r02;
            rVar2 = r02;
        }
        i4.g gVar = this.f1273d0;
        y8.d[] dVarArr = f4.x.f3704a;
        a0Var.a(f4.v.B, z.c.J(gVar));
        s sVar = this.f1289t0;
        if (sVar != null) {
            i4.g gVar2 = sVar.f1270b;
            z zVar = f4.v.C;
            y8.d[] dVarArr2 = f4.x.f3704a;
            y8.d dVar = dVarArr2[16];
            a0Var.a(zVar, gVar2);
            boolean z3 = sVar.f1271c;
            z zVar2 = f4.v.D;
            y8.d dVar2 = dVarArr2[17];
            a0Var.a(zVar2, Boolean.valueOf(z3));
        }
        final int i11 = 1;
        a0Var.a(f4.m.f3647l, new f4.a(null, new r8.c(this) { // from class: c2.r
            public final /* synthetic */ t Q;

            {
                this.Q = this;
            }

            @Override // r8.c
            public final Object g(Object obj) {
                l0 l0Var;
                boolean z32;
                boolean z10;
                switch (i11) {
                    case 0:
                        List list = (List) obj;
                        t tVar = this.Q;
                        l0 l0Var2 = tVar.P0().f1211o;
                        if (l0Var2 != null) {
                            k0 k0Var = l0Var2.f4761a;
                            l0Var = new l0(new k0(k0Var.f4750a, p0.e(tVar.f1274e0, f3.s.f3586g, 0L, 0L, 0, 0L, 16777214), k0Var.f4752c, k0Var.f4753d, k0Var.e, k0Var.f4754f, k0Var.f4755g, k0Var.f4756h, k0Var.f4757i, k0Var.f4758j), l0Var2.f4762b, l0Var2.f4763c);
                            list.add(l0Var);
                        } else {
                            l0Var = null;
                        }
                        if (l0Var != null) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        return Boolean.valueOf(z32);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        i4.g gVar3 = (i4.g) obj;
                        t tVar2 = this.Q;
                        s sVar2 = tVar2.f1289t0;
                        d8.v vVar = d8.v.P;
                        if (sVar2 != null) {
                            if (!s8.j.b(gVar3, sVar2.f1270b)) {
                                sVar2.f1270b = gVar3;
                                e eVar = sVar2.f1272d;
                                if (eVar != null) {
                                    p0 p0Var = tVar2.f1274e0;
                                    m4.o oVar = tVar2.f1275f0;
                                    int i112 = tVar2.f1277h0;
                                    boolean z11 = tVar2.f1278i0;
                                    int i12 = tVar2.f1279j0;
                                    int i13 = tVar2.f1280k0;
                                    s1.d dVar3 = tVar2.f1284o0;
                                    eVar.f1198a = gVar3;
                                    eVar.f(p0Var);
                                    eVar.f1199b = oVar;
                                    eVar.f1200c = i112;
                                    eVar.f1201d = z11;
                                    eVar.e = i12;
                                    eVar.f1202f = i13;
                                    eVar.f1203g = vVar;
                                    eVar.f1204h = dVar3;
                                    eVar.f1215s = (eVar.f1215s << 2) | 2;
                                    eVar.f1209m = null;
                                    eVar.f1211o = null;
                                    eVar.f1213q = -1;
                                    eVar.f1212p = -1;
                                    eVar.f1214r = null;
                                }
                            }
                        } else {
                            s sVar22 = new s(tVar2.f1273d0, gVar3);
                            e eVar2 = new e(gVar3, tVar2.f1274e0, tVar2.f1275f0, tVar2.f1277h0, tVar2.f1278i0, tVar2.f1279j0, tVar2.f1280k0, vVar, tVar2.f1284o0);
                            eVar2.d(tVar2.P0().f1207k);
                            sVar22.f1272d = eVar2;
                            tVar2.f1289t0 = sVar22;
                        }
                        x3.l.m(tVar2);
                        x3.l.l(tVar2);
                        x3.l.k(tVar2);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        t tVar3 = this.Q;
                        s sVar3 = tVar3.f1289t0;
                        if (sVar3 == null) {
                            z10 = false;
                        } else {
                            r8.c cVar = tVar3.f1285p0;
                            if (cVar != null) {
                                cVar.g(sVar3);
                            }
                            s sVar4 = tVar3.f1289t0;
                            if (sVar4 != null) {
                                sVar4.f1271c = booleanValue;
                            }
                            x3.l.m(tVar3);
                            x3.l.l(tVar3);
                            x3.l.k(tVar3);
                            z10 = true;
                        }
                        return Boolean.valueOf(z10);
                }
            }
        }));
        final int i12 = 2;
        a0Var.a(f4.m.f3648m, new f4.a(null, new r8.c(this) { // from class: c2.r
            public final /* synthetic */ t Q;

            {
                this.Q = this;
            }

            @Override // r8.c
            public final Object g(Object obj) {
                l0 l0Var;
                boolean z32;
                boolean z10;
                switch (i12) {
                    case 0:
                        List list = (List) obj;
                        t tVar = this.Q;
                        l0 l0Var2 = tVar.P0().f1211o;
                        if (l0Var2 != null) {
                            k0 k0Var = l0Var2.f4761a;
                            l0Var = new l0(new k0(k0Var.f4750a, p0.e(tVar.f1274e0, f3.s.f3586g, 0L, 0L, 0, 0L, 16777214), k0Var.f4752c, k0Var.f4753d, k0Var.e, k0Var.f4754f, k0Var.f4755g, k0Var.f4756h, k0Var.f4757i, k0Var.f4758j), l0Var2.f4762b, l0Var2.f4763c);
                            list.add(l0Var);
                        } else {
                            l0Var = null;
                        }
                        if (l0Var != null) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        return Boolean.valueOf(z32);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        i4.g gVar3 = (i4.g) obj;
                        t tVar2 = this.Q;
                        s sVar2 = tVar2.f1289t0;
                        d8.v vVar = d8.v.P;
                        if (sVar2 != null) {
                            if (!s8.j.b(gVar3, sVar2.f1270b)) {
                                sVar2.f1270b = gVar3;
                                e eVar = sVar2.f1272d;
                                if (eVar != null) {
                                    p0 p0Var = tVar2.f1274e0;
                                    m4.o oVar = tVar2.f1275f0;
                                    int i112 = tVar2.f1277h0;
                                    boolean z11 = tVar2.f1278i0;
                                    int i122 = tVar2.f1279j0;
                                    int i13 = tVar2.f1280k0;
                                    s1.d dVar3 = tVar2.f1284o0;
                                    eVar.f1198a = gVar3;
                                    eVar.f(p0Var);
                                    eVar.f1199b = oVar;
                                    eVar.f1200c = i112;
                                    eVar.f1201d = z11;
                                    eVar.e = i122;
                                    eVar.f1202f = i13;
                                    eVar.f1203g = vVar;
                                    eVar.f1204h = dVar3;
                                    eVar.f1215s = (eVar.f1215s << 2) | 2;
                                    eVar.f1209m = null;
                                    eVar.f1211o = null;
                                    eVar.f1213q = -1;
                                    eVar.f1212p = -1;
                                    eVar.f1214r = null;
                                }
                            }
                        } else {
                            s sVar22 = new s(tVar2.f1273d0, gVar3);
                            e eVar2 = new e(gVar3, tVar2.f1274e0, tVar2.f1275f0, tVar2.f1277h0, tVar2.f1278i0, tVar2.f1279j0, tVar2.f1280k0, vVar, tVar2.f1284o0);
                            eVar2.d(tVar2.P0().f1207k);
                            sVar22.f1272d = eVar2;
                            tVar2.f1289t0 = sVar22;
                        }
                        x3.l.m(tVar2);
                        x3.l.l(tVar2);
                        x3.l.k(tVar2);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        t tVar3 = this.Q;
                        s sVar3 = tVar3.f1289t0;
                        if (sVar3 == null) {
                            z10 = false;
                        } else {
                            r8.c cVar = tVar3.f1285p0;
                            if (cVar != null) {
                                cVar.g(sVar3);
                            }
                            s sVar4 = tVar3.f1289t0;
                            if (sVar4 != null) {
                                sVar4.f1271c = booleanValue;
                            }
                            x3.l.m(tVar3);
                            x3.l.l(tVar3);
                            x3.l.k(tVar3);
                            z10 = true;
                        }
                        return Boolean.valueOf(z10);
                }
            }
        }));
        a0Var.a(f4.m.f3649n, new f4.a(null, new a0.a(8, this)));
        f4.x.a(a0Var, rVar2);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    public final void O0(boolean z3, boolean z10, boolean z11, boolean z12) {
        if (z10 || z11 || z12) {
            e P0 = P0();
            i4.g gVar = this.f1273d0;
            p0 p0Var = this.f1274e0;
            m4.o oVar = this.f1275f0;
            int i10 = this.f1277h0;
            boolean z13 = this.f1278i0;
            int i11 = this.f1279j0;
            int i12 = this.f1280k0;
            List list = this.f1281l0;
            s1.d dVar = this.f1284o0;
            P0.f1198a = gVar;
            P0.f(p0Var);
            P0.f1199b = oVar;
            P0.f1200c = i10;
            P0.f1201d = z13;
            P0.e = i11;
            P0.f1202f = i12;
            P0.f1203g = list;
            P0.f1204h = dVar;
            P0.f1215s = (P0.f1215s << 2) | 2;
            P0.f1209m = null;
            P0.f1211o = null;
            P0.f1213q = -1;
            P0.f1212p = -1;
            P0.f1214r = null;
        }
        if (this.f9666c0) {
            if (z10 || (z3 && this.f1288s0 != null)) {
                x3.l.m(this);
            }
            if (z10 || z11 || z12) {
                x3.l.l(this);
                x3.l.k(this);
            }
            if (z3) {
                x3.l.k(this);
            }
        }
    }

    public final e P0() {
        if (this.f1287r0 == null) {
            this.f1287r0 = new e(this.f1273d0, this.f1274e0, this.f1275f0, this.f1277h0, this.f1278i0, this.f1279j0, this.f1280k0, this.f1281l0, this.f1284o0);
        }
        e eVar = this.f1287r0;
        s8.j.c(eVar);
        return eVar;
    }

    public final e Q0(u4.c cVar) {
        e eVar;
        s sVar = this.f1289t0;
        if (sVar != null && sVar.f1271c && (eVar = sVar.f1272d) != null) {
            eVar.d(cVar);
            return eVar;
        }
        e P0 = P0();
        P0.d(cVar);
        return P0;
    }

    public final boolean R0(r8.c cVar, r8.c cVar2, k kVar, r8.c cVar3) {
        boolean z3;
        if (this.f1276g0 != cVar) {
            this.f1276g0 = cVar;
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f1282m0 != cVar2) {
            this.f1282m0 = cVar2;
            z3 = true;
        }
        if (!s8.j.b(this.f1283n0, kVar)) {
            this.f1283n0 = kVar;
            z3 = true;
        }
        if (this.f1285p0 != cVar3) {
            this.f1285p0 = cVar3;
            return true;
        }
        return z3;
    }

    public final boolean S0(p0 p0Var, List list, int i10, int i11, boolean z3, m4.o oVar, int i12, s1.d dVar) {
        boolean z10 = !this.f1274e0.c(p0Var);
        this.f1274e0 = p0Var;
        if (!s8.j.b(this.f1281l0, list)) {
            this.f1281l0 = list;
            z10 = true;
        }
        if (this.f1280k0 != i10) {
            this.f1280k0 = i10;
            z10 = true;
        }
        if (this.f1279j0 != i11) {
            this.f1279j0 = i11;
            z10 = true;
        }
        if (this.f1278i0 != z3) {
            this.f1278i0 = z3;
            z10 = true;
        }
        if (!s8.j.b(this.f1275f0, oVar)) {
            this.f1275f0 = oVar;
            z10 = true;
        }
        if (this.f1277h0 != i12) {
            this.f1277h0 = i12;
            z10 = true;
        }
        if (!s8.j.b(this.f1284o0, dVar)) {
            this.f1284o0 = dVar;
            return true;
        }
        return z10;
    }

    public final boolean T0(i4.g gVar) {
        boolean z3;
        boolean b10 = s8.j.b(this.f1273d0.Q, gVar.Q);
        boolean b11 = s8.j.b(this.f1273d0.P, gVar.P);
        if (b10 && b11) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            this.f1273d0 = gVar;
        }
        if (!b10) {
            this.f1289t0 = null;
        }
        return z3;
    }

    @Override // x3.w
    public final o0 d(v3.p0 p0Var, m0 m0Var, long j7) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            e Q0 = Q0(p0Var);
            boolean c10 = Q0.c(j7, p0Var.getLayoutDirection());
            l0 l0Var = Q0.f1211o;
            if (l0Var != null) {
                long j9 = l0Var.f4763c;
                l0Var.f4762b.f4779a.b();
                if (c10) {
                    x3.l.t(this, 2).e1();
                    r8.c cVar = this.f1276g0;
                    if (cVar != null) {
                        cVar.g(l0Var);
                    }
                    k kVar = this.f1283n0;
                    if (kVar != null) {
                        kVar.c(l0Var);
                    }
                    Map map = this.f1286q0;
                    if (map == null) {
                        map = new LinkedHashMap(2);
                    }
                    map.put(v3.d.f9008a, Integer.valueOf(Math.round(l0Var.f4764d)));
                    map.put(v3.d.f9009b, Integer.valueOf(Math.round(l0Var.e)));
                    this.f1286q0 = map;
                }
                r8.c cVar2 = this.f1282m0;
                if (cVar2 != null) {
                    cVar2.g(l0Var.f4765f);
                }
                int i10 = (int) (j9 >> 32);
                int i11 = (int) (j9 & 4294967295L);
                c1 e = m0Var.e(f2.e.w(i10, i10, i11, i11));
                Map map2 = this.f1286q0;
                s8.j.c(map2);
                return p0Var.x0(i10, i11, map2, new q(e, 0));
            }
            throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + Q0);
        } finally {
            Trace.endSection();
        }
    }

    @Override // x3.w
    public final int o0(n0 n0Var, m0 m0Var, int i10) {
        return Q0(n0Var).a(i10, n0Var.getLayoutDirection());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f1  */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [f3.r] */
    /* JADX WARN: Type inference failed for: r18v6 */
    @Override // x3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(x3.h0 r27) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.t.t(x3.h0):void");
    }

    @Override // x3.w
    public final int u0(n0 n0Var, m0 m0Var, int i10) {
        return s1.m0.o(Q0(n0Var).e(n0Var.getLayoutDirection()).a());
    }

    @Override // x3.w
    public final int w(n0 n0Var, m0 m0Var, int i10) {
        return s1.m0.o(Q0(n0Var).e(n0Var.getLayoutDirection()).c());
    }
}
