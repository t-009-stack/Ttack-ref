package f1;

import android.os.Build;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.EdgeEffect;
import com.oxprobabillity.hardtack.cm;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j2 extends n0 implements p3.e, x3.v1 {
    public final w1 A0;
    public final k B0;
    public final q2 C0;
    public final e2 D0;
    public final d3.c0 E0;
    public final i F0;
    public a9.v G0;
    public h2 H0;
    public d6.a I0;

    /* renamed from: x0, reason: collision with root package name */
    public d1.i f3380x0;

    /* renamed from: y0, reason: collision with root package name */
    public t0 f3381y0;

    /* renamed from: z0, reason: collision with root package name */
    public final q3.d f3382z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [x3.j, f1.w1, y2.q] */
    /* JADX WARN: Type inference failed for: r0v5, types: [x3.j, p1.g, y2.q] */
    /* JADX WARN: Type inference failed for: r10v0, types: [f1.j2, x3.k] */
    /* JADX WARN: Type inference failed for: r1v3, types: [f1.t0] */
    public j2(d1.i iVar, d dVar, t0 t0Var, n1 n1Var, k2 k2Var, h1.k kVar, boolean z3, boolean z10) {
        super(c2.f3339a, z3, kVar, n1Var);
        k kVar2;
        this.f3380x0 = iVar;
        this.f3381y0 = t0Var;
        q3.d dVar2 = new q3.d();
        this.f3382z0 = dVar2;
        ?? qVar = new y2.q();
        qVar.f3459d0 = z3;
        O0(qVar);
        this.A0 = qVar;
        k kVar3 = new k(new b1.w(new a1.p1(c2.f3342d)));
        this.B0 = kVar3;
        d1.i iVar2 = this.f3380x0;
        ?? r12 = this.f3381y0;
        if (r12 == 0) {
            kVar2 = kVar3;
        } else {
            kVar2 = r12;
        }
        q2 q2Var = new q2(k2Var, iVar2, kVar2, n1Var, z10, dVar2, this, new f2(this, 0));
        this.C0 = q2Var;
        e2 e2Var = new e2(q2Var, z3);
        this.D0 = e2Var;
        d3.c0 c0Var = new d3.c0(2, 10, null);
        O0(c0Var);
        this.E0 = c0Var;
        i iVar3 = new i(n1Var, q2Var, z10, dVar, new f2(this, 1));
        O0(iVar3);
        this.F0 = iVar3;
        O0(new q3.i(e2Var, dVar2));
        ?? qVar2 = new y2.q();
        qVar2.f7538d0 = iVar3;
        O0(qVar2);
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        if (this.f3400h0 && (this.G0 == null || this.H0 == null)) {
            this.G0 = new a9.v(21, this);
            this.H0 = new h2(this, null);
        }
        a9.v vVar = this.G0;
        if (vVar != null) {
            y8.d[] dVarArr = f4.x.f3704a;
            a0Var.a(f4.m.f3640d, new f4.a(null, vVar));
        }
        h2 h2Var = this.H0;
        if (h2Var != null) {
            y8.d[] dVarArr2 = f4.x.f3704a;
            a0Var.a(f4.m.e, h2Var);
        }
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // y2.q
    public final void G0() {
        if (this.f9666c0) {
            u4.c cVar = x3.l.v(this).f9305o0;
            k kVar = this.B0;
            kVar.getClass();
            kVar.f3383a = new b1.w(new a1.p1(cVar));
        }
        d6.a aVar = this.I0;
        if (aVar != null) {
            aVar.T = x3.l.v(this).f9305o0;
        }
    }

    @Override // p3.e
    public final boolean T(KeyEvent keyEvent) {
        float f10;
        long floatToRawIntBits;
        int floatToRawIntBits2;
        float f11;
        if (this.f3400h0) {
            if ((p3.a.a(p3.c.b(keyEvent), p3.a.D) || p3.a.a(p3.c.a(keyEvent.getKeyCode()), p3.a.C)) && p3.c.c(keyEvent) == 2 && !keyEvent.isCtrlPressed()) {
                n1 n1Var = this.C0.f3437d;
                n1 n1Var2 = n1.P;
                i iVar = this.F0;
                if (n1Var == n1Var2) {
                    int i10 = (int) (iVar.f3374k0 & 4294967295L);
                    if (p3.a.a(p3.c.a(keyEvent.getKeyCode()), p3.a.C)) {
                        f11 = i10;
                    } else {
                        f11 = -i10;
                    }
                    floatToRawIntBits = Float.floatToRawIntBits(0.0f);
                    floatToRawIntBits2 = Float.floatToRawIntBits(f11);
                } else {
                    int i11 = (int) (iVar.f3374k0 >> 32);
                    if (p3.a.a(p3.c.a(keyEvent.getKeyCode()), p3.a.C)) {
                        f10 = i11;
                    } else {
                        f10 = -i11;
                    }
                    floatToRawIntBits = Float.floatToRawIntBits(f10);
                    floatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                }
                d9.z.r(C0(), null, null, new h2(this, (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L), null, 0), 3);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // f1.n0
    public final Object V0(m0 m0Var, m0 m0Var2) {
        d1.g1 g1Var = d1.g1.Q;
        q2 q2Var = this.C0;
        Object f10 = q2Var.f(g1Var, new a1.e0(m0Var, q2Var, (h8.c) null, 16), m0Var2);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    @Override // x3.j
    public final void a() {
        e0();
        if (this.f9666c0) {
            u4.c cVar = x3.l.v(this).f9305o0;
            k kVar = this.B0;
            kVar.getClass();
            kVar.f3383a = new b1.w(new a1.p1(cVar));
        }
        d6.a aVar = this.I0;
        if (aVar != null) {
            aVar.T = x3.l.v(this).f9305o0;
        }
    }

    @Override // f1.n0
    public final void b1(v vVar) {
        d9.z.r(this.f3382z0.c(), null, null, new b2.c(vVar, this, (h8.c) null, 23), 3);
    }

    @Override // f1.n0
    public final boolean g1() {
        float f10;
        float f11;
        float f12;
        float f13;
        q2 q2Var = this.C0;
        if (!q2Var.f3434a.b()) {
            d1.i iVar = q2Var.f3435b;
            if (iVar != null) {
                d1.k0 k0Var = iVar.f2509c;
                EdgeEffect edgeEffect = k0Var.f2532d;
                if (edgeEffect != null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        f13 = d1.l.b(edgeEffect);
                    } else {
                        f13 = 0.0f;
                    }
                    if (f13 != 0.0f) {
                        return true;
                    }
                }
                EdgeEffect edgeEffect2 = k0Var.e;
                if (edgeEffect2 != null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        f12 = d1.l.b(edgeEffect2);
                    } else {
                        f12 = 0.0f;
                    }
                    if (f12 != 0.0f) {
                        return true;
                    }
                }
                EdgeEffect edgeEffect3 = k0Var.f2533f;
                if (edgeEffect3 != null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        f11 = d1.l.b(edgeEffect3);
                    } else {
                        f11 = 0.0f;
                    }
                    if (f11 != 0.0f) {
                        return true;
                    }
                }
                EdgeEffect edgeEffect4 = k0Var.f2534g;
                if (edgeEffect4 != null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        f10 = d1.l.b(edgeEffect4);
                    } else {
                        f10 = 0.0f;
                    }
                    if (f10 == 0.0f) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // p3.e
    public final boolean h(KeyEvent keyEvent) {
        return false;
    }

    public final void j1(d1.i iVar, d dVar, t0 t0Var, n1 n1Var, k2 k2Var, h1.k kVar, boolean z3, boolean z10) {
        boolean z11;
        t0 t0Var2;
        boolean z12 = true;
        boolean z13 = false;
        if (this.f3400h0 != z3) {
            this.D0.Q = z3;
            this.A0.f3459d0 = z3;
            z11 = true;
        } else {
            z11 = false;
        }
        if (t0Var == null) {
            t0Var2 = this.B0;
        } else {
            t0Var2 = t0Var;
        }
        q2 q2Var = this.C0;
        if (!s8.j.b(q2Var.f3434a, k2Var)) {
            q2Var.f3434a = k2Var;
            z13 = true;
        }
        q2Var.f3435b = iVar;
        if (q2Var.f3437d != n1Var) {
            q2Var.f3437d = n1Var;
            z13 = true;
        }
        if (q2Var.e != z10) {
            q2Var.e = z10;
        } else {
            z12 = z13;
        }
        q2Var.f3436c = t0Var2;
        q2Var.f3438f = this.f3382z0;
        i iVar2 = this.F0;
        iVar2.f3367d0 = n1Var;
        iVar2.f3369f0 = z10;
        iVar2.f3370g0 = dVar;
        this.f3380x0 = iVar;
        this.f3381y0 = t0Var;
        cm cmVar = c2.f3339a;
        n1 n1Var2 = q2Var.f3437d;
        n1 n1Var3 = n1.P;
        if (n1Var2 != n1Var3) {
            n1Var3 = n1.Q;
        }
        i1(cmVar, z3, kVar, n1Var3, z12);
        if (z11) {
            this.G0 = null;
            this.H0 = null;
            x3.l.m(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // f1.n0, x3.r1
    public final void y(r3.l lVar, r3.m mVar, long j7) {
        ?? r02 = lVar.f7911a;
        ?? r10 = lVar.f7911a;
        int size = r02.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (((Boolean) this.f3399g0.g(new r3.d0(((r3.u) r02.get(i10)).f7940i))).booleanValue()) {
                super.y(lVar, mVar, j7);
                break;
            }
            i10++;
        }
        if (this.f3400h0) {
            if (mVar == r3.m.P && lVar.f7915f == 6) {
                if (this.I0 == null) {
                    this.I0 = new d6.a(this.C0, new a1.p1(20, ViewConfiguration.get(x3.l.x(this).getContext())), new g2(2, this, j2.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4, 0), x3.l.v(this).f9305o0);
                }
                d6.a aVar = this.I0;
                if (aVar != null) {
                    d9.x C0 = C0();
                    if (((d9.p1) aVar.V) == null) {
                        aVar.V = d9.z.r(C0, null, null, new b2.c(aVar, (h8.c) null, 21), 3);
                    }
                }
            }
            d6.a aVar2 = this.I0;
            if (aVar2 != null && lVar.f7915f == 6) {
                int size2 = r10.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    if (((r3.u) r10.get(i11)).b()) {
                        return;
                    }
                }
                if (mVar == r3.m.P && aVar2.P) {
                    aVar2.g(lVar);
                    int size3 = r10.size();
                    for (int i12 = 0; i12 < size3; i12++) {
                        ((r3.u) r10.get(i12)).a();
                    }
                }
                if (mVar == r3.m.Q && !aVar2.P && aVar2.g(lVar)) {
                    int size4 = r10.size();
                    for (int i13 = 0; i13 < size4; i13++) {
                        ((r3.u) r10.get(i13)).a();
                    }
                }
            }
        }
    }

    @Override // f1.n0
    public final void a1(long j7) {
    }
}
