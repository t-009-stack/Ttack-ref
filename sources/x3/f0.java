package x3;

import com.oxprobabillity.hardtack.q3;
import com.oxprobabillity.hardtack.zl;
import java.util.List;
import k2.v2;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 implements k2.i, n1, h {
    public static final a0 H0 = new c0("Undefined intrinsics block and it is required");
    public static final z I0 = new Object();
    public static final q3 J0 = new q3(8);
    public y2.r A0;
    public y2.r B0;
    public x4.c C0;
    public r3.b0 D0;
    public boolean E0;
    public int F0;
    public boolean G0;
    public final boolean P;
    public int Q;
    public boolean R;
    public long S;
    public long T;
    public long U;
    public boolean V;
    public boolean W;
    public f0 X;
    public int Y;
    public final l0.a Z;

    /* renamed from: a0, reason: collision with root package name */
    public m2.e f9291a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f9292b0;

    /* renamed from: c0, reason: collision with root package name */
    public f0 f9293c0;

    /* renamed from: d0, reason: collision with root package name */
    public m1 f9294d0;

    /* renamed from: e0, reason: collision with root package name */
    public x4.w f9295e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f9296f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f9297g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f9298h0;

    /* renamed from: i0, reason: collision with root package name */
    public f4.n f9299i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f9300j0;

    /* renamed from: k0, reason: collision with root package name */
    public final m2.e f9301k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f9302l0;

    /* renamed from: m0, reason: collision with root package name */
    public v3.n0 f9303m0;

    /* renamed from: n0, reason: collision with root package name */
    public l0.a f9304n0;

    /* renamed from: o0, reason: collision with root package name */
    public u4.c f9305o0;

    /* renamed from: p0, reason: collision with root package name */
    public u4.m f9306p0;

    /* renamed from: q0, reason: collision with root package name */
    public l2 f9307q0;

    /* renamed from: r0, reason: collision with root package name */
    public k2.b0 f9308r0;

    /* renamed from: s0, reason: collision with root package name */
    public d0 f9309s0;

    /* renamed from: t0, reason: collision with root package name */
    public d0 f9310t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f9311u0;
    public final z0 v0;

    /* renamed from: w0, reason: collision with root package name */
    public final j0 f9312w0;

    /* renamed from: x0, reason: collision with root package name */
    public v3.j0 f9313x0;

    /* renamed from: y0, reason: collision with root package name */
    public c1 f9314y0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f9315z0;

    public f0(int i10) {
        this(f4.p.f3662a.addAndGet(1), (i10 & 1) == 0);
    }

    public static boolean Q(f0 f0Var) {
        u4.a aVar;
        v0 v0Var = f0Var.f9312w0.f9347p;
        if (v0Var.Y) {
            aVar = new u4.a(v0Var.S);
        } else {
            aVar = null;
        }
        return f0Var.P(aVar);
    }

    public static void V(f0 f0Var, boolean z3, int i10) {
        boolean z10;
        f0 u10;
        boolean z11 = false;
        if ((i10 & 1) != 0) {
            z3 = false;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if (f0Var.X == null) {
            u3.a.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        m1 m1Var = f0Var.f9294d0;
        if (m1Var != null && !f0Var.f9297g0 && !f0Var.P) {
            ((y3.t) m1Var).w(f0Var, true, z3, z10);
            if (z11) {
                r0 r0Var = f0Var.f9312w0.f9348q;
                s8.j.c(r0Var);
                j0 j0Var = r0Var.U;
                f0 u11 = j0Var.f9333a.u();
                d0 d0Var = j0Var.f9333a.f9309s0;
                if (u11 != null && d0Var != d0.R) {
                    while (u11.f9309s0 == d0Var && (u10 = u11.u()) != null) {
                        u11 = u10;
                    }
                    int ordinal = d0Var.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            if (u11.X != null) {
                                u11.U(z3);
                                return;
                            } else {
                                u11.W(z3);
                                return;
                            }
                        }
                        throw new IllegalStateException("Intrinsics isn't used by the parent");
                    }
                    if (u11.X != null) {
                        V(u11, z3, 6);
                    } else {
                        X(u11, z3, 6);
                    }
                }
            }
        }
    }

    public static void X(f0 f0Var, boolean z3, int i10) {
        boolean z10;
        boolean z11;
        m1 m1Var;
        f0 u10;
        if ((i10 & 1) != 0) {
            z3 = false;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!f0Var.f9297g0 && !f0Var.P && (m1Var = f0Var.f9294d0) != null) {
            ((y3.t) m1Var).w(f0Var, false, z3, z10);
            if (z11) {
                j0 j0Var = f0Var.f9312w0.f9347p.U;
                f0 u11 = j0Var.f9333a.u();
                d0 d0Var = j0Var.f9333a.f9309s0;
                if (u11 != null && d0Var != d0.R) {
                    while (u11.f9309s0 == d0Var && (u10 = u11.u()) != null) {
                        u11 = u10;
                    }
                    int ordinal = d0Var.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            u11.W(z3);
                            return;
                        }
                        throw new IllegalStateException("Intrinsics isn't used by the parent");
                    }
                    X(u11, z3, 6);
                }
            }
        }
    }

    public static void Y(f0 f0Var) {
        j0 j0Var = f0Var.f9312w0;
        if (e0.f9290a[j0Var.f9336d.ordinal()] == 1) {
            if (j0Var.e) {
                V(f0Var, true, 6);
                return;
            }
            if (j0Var.f9337f) {
                f0Var.U(true);
            }
            if (f0Var.q()) {
                X(f0Var, true, 6);
                return;
            } else {
                if (f0Var.p()) {
                    f0Var.W(true);
                    return;
                }
                return;
            }
        }
        throw new IllegalStateException("Unexpected state " + j0Var.f9336d);
    }

    private final String j(f0 f0Var) {
        String str;
        StringBuilder sb2 = new StringBuilder("Cannot insert ");
        sb2.append(f0Var);
        sb2.append(" because it already has a parent or an owner. This tree: ");
        sb2.append(e(0));
        sb2.append(" Other tree: ");
        f0 f0Var2 = f0Var.f9293c0;
        if (f0Var2 != null) {
            str = f0Var2.e(0);
        } else {
            str = null;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // x3.n1
    public final boolean A() {
        return H();
    }

    public final void B(int i10, f0 f0Var) {
        if (f0Var.f9293c0 != null && f0Var.f9294d0 != null) {
            u3.a.b(j(f0Var));
        }
        f0Var.f9293c0 = this;
        l0.a aVar = this.Z;
        ((m2.e) aVar.Q).a(i10, f0Var);
        ((a1.c0) aVar.R).a();
        O();
        if (f0Var.P) {
            this.Y++;
        }
        G();
        m1 m1Var = this.f9294d0;
        if (m1Var != null) {
            f0Var.b(m1Var);
        }
        if (f0Var.f9312w0.f9343l > 0) {
            j0 j0Var = this.f9312w0;
            j0Var.d(j0Var.f9343l + 1);
        }
        if (f0Var.F0 > 0) {
            c0(this.F0 + 1);
        }
    }

    public final void C() {
        l1 l1Var;
        if (this.f9315z0) {
            z0 z0Var = this.v0;
            c1 c1Var = z0Var.f9444c;
            c1 c1Var2 = z0Var.f9445d.f9266f0;
            this.f9314y0 = null;
            while (true) {
                if (s8.j.b(c1Var, c1Var2)) {
                    break;
                }
                if (c1Var != null) {
                    l1Var = c1Var.A0;
                } else {
                    l1Var = null;
                }
                if (l1Var != null) {
                    this.f9314y0 = c1Var;
                    break;
                } else if (c1Var != null) {
                    c1Var = c1Var.f9266f0;
                } else {
                    c1Var = null;
                }
            }
        }
        c1 c1Var3 = this.f9314y0;
        if (c1Var3 != null && c1Var3.A0 == null) {
            throw e2.a.c("layer was not set");
        }
        if (c1Var3 != null) {
            c1Var3.e1();
            return;
        }
        f0 u10 = u();
        if (u10 != null) {
            u10.C();
        }
    }

    public final void D() {
        z0 z0Var = this.v0;
        c1 c1Var = z0Var.f9445d;
        s sVar = z0Var.f9444c;
        while (c1Var != sVar) {
            s8.j.d("null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator", c1Var);
            y yVar = (y) c1Var;
            l1 l1Var = yVar.A0;
            if (l1Var != null) {
                l1Var.invalidate();
            }
            c1Var = yVar.f9265e0;
        }
        l1 l1Var2 = z0Var.f9444c.A0;
        if (l1Var2 != null) {
            l1Var2.invalidate();
        }
    }

    public final void E() {
        if (this.P) {
            f0 u10 = u();
            if (u10 != null) {
                u10.E();
                return;
            }
            return;
        }
        if (this.X != null) {
            V(this, false, 7);
        } else {
            X(this, false, 7);
        }
    }

    public final void F() {
        if (this.f9300j0) {
            return;
        }
        if (this.v0.f9443b.U != null || this.B0 != null) {
            this.f9298h0 = true;
            return;
        }
        f4.n nVar = this.f9299i0;
        this.f9300j0 = true;
        a9.l lVar = new a9.l();
        lVar.Q = new f4.n();
        o1 snapshotObserver = ((y3.t) i0.a(this)).getSnapshotObserver();
        c3.b bVar = new c3.b(4, this, lVar);
        snapshotObserver.f9372a.c(this, snapshotObserver.f9375d, bVar);
        this.f9300j0 = false;
        this.f9299i0 = (f4.n) lVar.Q;
        this.f9298h0 = false;
        y3.t tVar = (y3.t) i0.a(this);
        tVar.getSemanticsOwner().b(this, nVar);
        tVar.y();
    }

    public final void G() {
        f0 f0Var;
        if (this.Y > 0) {
            this.f9292b0 = true;
        }
        if (this.P && (f0Var = this.f9293c0) != null) {
            f0Var.G();
        }
    }

    public final boolean H() {
        if (this.f9294d0 != null) {
            return true;
        }
        return false;
    }

    public final boolean I() {
        return this.f9312w0.f9347p.f9420h0;
    }

    public final Boolean J() {
        boolean z3;
        r0 r0Var = this.f9312w0.f9348q;
        if (r0Var != null) {
            if (r0Var.f9384f0 != p0.R) {
                z3 = true;
            } else {
                z3 = false;
            }
            return Boolean.valueOf(z3);
        }
        return null;
    }

    public final void K() {
        f0 u10;
        if (this.f9309s0 == d0.R) {
            d();
        }
        r0 r0Var = this.f9312w0.f9348q;
        s8.j.c(r0Var);
        boolean z3 = true;
        try {
            r0Var.V = true;
            if (!r0Var.f9379a0) {
                u3.a.b("replace() called on item that was not placed");
            }
            r0Var.f9395q0 = false;
            if (r0Var.f9384f0 == p0.R) {
                z3 = false;
            }
            r0Var.D0(r0Var.f9382d0, r0Var.f9383e0);
            if (z3 && !r0Var.f9395q0 && (u10 = r0Var.U.f9333a.u()) != null) {
                u10.U(false);
            }
            r0Var.V = false;
        } catch (Throwable th) {
            r0Var.V = false;
            throw th;
        }
    }

    public final void L(int i10, int i11, int i12) {
        int i13;
        if (i10 == i11) {
            return;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            if (i10 > i11) {
                i13 = i10 + i14;
            } else {
                i13 = i10;
            }
            int i15 = i10 > i11 ? i11 + i14 : (i11 + i12) - 2;
            l0.a aVar = this.Z;
            m2.e eVar = (m2.e) aVar.Q;
            a1.c0 c0Var = (a1.c0) aVar.R;
            Object k10 = eVar.k(i13);
            c0Var.a();
            ((m2.e) aVar.Q).a(i15, (f0) k10);
            c0Var.a();
        }
        O();
        G();
        E();
    }

    public final void M(f0 f0Var) {
        if (f0Var.f9312w0.f9343l > 0) {
            this.f9312w0.d(r0.f9343l - 1);
        }
        if (this.f9294d0 != null) {
            f0Var.h();
        }
        f0Var.f9293c0 = null;
        if (f0Var.F0 > 0) {
            c0(this.F0 - 1);
        }
        f0Var.v0.f9445d.f9266f0 = null;
        if (f0Var.P) {
            this.Y--;
            m2.e eVar = (m2.e) f0Var.Z.Q;
            Object[] objArr = eVar.P;
            int i10 = eVar.R;
            for (int i11 = 0; i11 < i10; i11++) {
                ((f0) objArr[i11]).v0.f9445d.f9266f0 = null;
            }
        }
        G();
        O();
    }

    public final void N() {
        g4.b rectManager;
        this.V = true;
        m1 m1Var = this.f9294d0;
        if (m1Var != null && (rectManager = ((y3.t) m1Var).getRectManager()) != null) {
            rectManager.d(this);
        }
    }

    public final void O() {
        if (this.P) {
            f0 u10 = u();
            if (u10 != null) {
                u10.O();
                return;
            }
            return;
        }
        this.f9302l0 = true;
    }

    public final boolean P(u4.a aVar) {
        if (aVar != null) {
            if (this.f9309s0 == d0.R) {
                c();
            }
            return this.f9312w0.f9347p.E0(aVar.f8670a);
        }
        return false;
    }

    public final void R() {
        l0.a aVar = this.Z;
        m2.e eVar = (m2.e) aVar.Q;
        m2.e eVar2 = (m2.e) aVar.Q;
        int i10 = eVar.R;
        while (true) {
            i10--;
            if (-1 < i10) {
                M((f0) eVar2.P[i10]);
            } else {
                eVar2.g();
                ((a1.c0) aVar.R).a();
                return;
            }
        }
    }

    public final void S(int i10, int i11) {
        if (i11 < 0) {
            u3.a.a("count (" + i11 + ") must be greater than 0");
        }
        int i12 = (i11 + i10) - 1;
        if (i10 > i12) {
            return;
        }
        while (true) {
            l0.a aVar = this.Z;
            M((f0) ((m2.e) aVar.Q).P[i12]);
            Object k10 = ((m2.e) aVar.Q).k(i12);
            ((a1.c0) aVar.R).a();
            if (i12 != i10) {
                i12--;
            } else {
                return;
            }
        }
    }

    public final void T() {
        f0 u10;
        if (this.f9309s0 == d0.R) {
            d();
        }
        v0 v0Var = this.f9312w0.f9347p;
        j0 j0Var = v0Var.U;
        try {
            v0Var.V = true;
            if (!v0Var.Z) {
                u3.a.b("replace called on unplaced item");
            }
            boolean z3 = v0Var.f9420h0;
            v0Var.D0(v0Var.f9415c0, v0Var.f9417e0, v0Var.f9416d0);
            if (z3 && !v0Var.f9433u0 && (u10 = j0Var.f9333a.u()) != null) {
                u10.W(false);
            }
        } finally {
        }
    }

    public final void U(boolean z3) {
        m1 m1Var;
        if (!this.P && (m1Var = this.f9294d0) != null) {
            ((y3.t) m1Var).x(this, true, z3);
        }
    }

    public final void W(boolean z3) {
        m1 m1Var;
        if (!this.P && (m1Var = this.f9294d0) != null) {
            ((y3.t) m1Var).x(this, false, z3);
        }
    }

    public final void Z() {
        m2.e y5 = y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var = (f0) objArr[i11];
            d0 d0Var = f0Var.f9310t0;
            f0Var.f9309s0 = d0Var;
            if (d0Var != d0.R) {
                f0Var.Z();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v3, types: [x3.c1, y2.q] */
    public final void a(y2.r rVar) {
        int i10;
        ?? r72;
        boolean z3;
        z0 z0Var;
        y0 y0Var;
        m2.e eVar;
        boolean z10;
        s sVar;
        boolean z11;
        boolean z12;
        m2.e eVar2;
        boolean z13;
        boolean z14;
        a1.h hVar;
        z0 z0Var2 = this.v0;
        boolean d10 = z0Var2.d(16);
        y2.q qVar = z0Var2.e;
        boolean d11 = z0Var2.d(1024);
        this.A0 = rVar;
        s sVar2 = z0Var2.f9444c;
        f0 f0Var = z0Var2.f9442a;
        y2.q qVar2 = z0Var2.f9446f;
        y0 y0Var2 = z0Var2.f9443b;
        if (qVar2 == y0Var2) {
            u3.a.b("padChain called on already padded chain");
        }
        y2.q qVar3 = z0Var2.f9446f;
        qVar3.T = y0Var2;
        y0Var2.U = qVar3;
        m2.e eVar3 = z0Var2.f9447g;
        if (eVar3 != null) {
            i10 = eVar3.R;
        } else {
            i10 = 0;
        }
        m2.e eVar4 = z0Var2.f9448h;
        if (eVar4 == null) {
            eVar4 = new m2.e(new y2.p[16]);
        }
        m2.e eVar5 = z0Var2.f9449i;
        eVar5.b(rVar);
        a1.h hVar2 = null;
        while (true) {
            int i11 = eVar5.R;
            if (i11 == 0) {
                break;
            }
            y2.r rVar2 = (y2.r) eVar5.k(i11 - 1);
            if (rVar2 instanceof y2.l) {
                y2.l lVar = (y2.l) rVar2;
                eVar5.b(lVar.f9661b);
                eVar5.b(lVar.f9660a);
            } else if (rVar2 instanceof y2.p) {
                eVar4.b(rVar2);
            } else {
                if (hVar2 == null) {
                    hVar = new a1.h(17, eVar4);
                    hVar2 = hVar;
                } else {
                    hVar = hVar2;
                }
                rVar2.b(hVar);
            }
        }
        int i12 = eVar4.R;
        if (i12 == i10) {
            y2.q qVar4 = y0Var2.U;
            int i13 = 0;
            while (qVar4 != null && i13 < i10) {
                if (eVar3 != null) {
                    y2.p pVar = (y2.p) eVar3.P[i13];
                    y2.p pVar2 = (y2.p) eVar4.P[i13];
                    if (s8.j.b(pVar, pVar2)) {
                        eVar2 = eVar3;
                        z14 = 2;
                    } else {
                        eVar2 = eVar3;
                        if (pVar.getClass() == pVar2.getClass()) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    if (z14) {
                        if (z14) {
                            z0.h(pVar, pVar2, qVar4);
                        }
                        qVar4 = qVar4.U;
                        i13++;
                        eVar3 = eVar2;
                    } else {
                        qVar4 = qVar4.T;
                        break;
                    }
                } else {
                    throw e2.a.c("expected prior modifier list to be non-empty");
                }
            }
            eVar2 = eVar3;
            if (i13 < i10) {
                if (eVar2 != null) {
                    if (qVar4 != null) {
                        if (f0Var.B0 != null) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        y2.q qVar5 = qVar4;
                        z0Var = z0Var2;
                        eVar = eVar4;
                        eVar3 = eVar2;
                        z12 = false;
                        z0Var.f(i13, eVar3, eVar, qVar5, !z13);
                        y0Var = y0Var2;
                        z10 = true;
                        r72 = z12;
                    } else {
                        throw e2.a.c("structuralUpdate requires a non-null tail");
                    }
                } else {
                    throw e2.a.c("expected prior modifier list to be non-empty");
                }
            } else {
                z0Var2 = z0Var2;
                eVar3 = eVar2;
                z11 = false;
                z0Var = z0Var2;
                y0Var = y0Var2;
                eVar = eVar4;
                z10 = false;
                r72 = z11;
            }
        } else {
            r72 = 0;
            z12 = false;
            z11 = false;
            y2.r rVar3 = f0Var.B0;
            if (rVar3 != null && i10 == 0) {
                y2.q qVar6 = y0Var2;
                for (int i14 = 0; i14 < eVar4.R; i14++) {
                    qVar6 = z0.b((y2.p) eVar4.P[i14], qVar6);
                }
                int i15 = 0;
                for (y2.q qVar7 = qVar.T; qVar7 != null && qVar7 != y0Var2; qVar7 = qVar7.T) {
                    i15 |= qVar7.R;
                    qVar7.S = i15;
                }
                z0Var = z0Var2;
                y0Var = y0Var2;
                eVar = eVar4;
                z10 = true;
                r72 = z12;
            } else if (i12 == 0) {
                if (eVar3 != null) {
                    y2.q qVar8 = y0Var2.U;
                    for (int i16 = 0; qVar8 != null && i16 < eVar3.R; i16++) {
                        qVar8 = z0.c(qVar8).U;
                    }
                    f0 u10 = f0Var.u();
                    if (u10 != null) {
                        sVar = u10.v0.f9444c;
                    } else {
                        sVar = null;
                    }
                    sVar2.f9266f0 = sVar;
                    z0Var2.f9445d = sVar2;
                    z0Var = z0Var2;
                    y0Var = y0Var2;
                    eVar = eVar4;
                    z10 = false;
                    r72 = z11;
                } else {
                    throw e2.a.c("expected prior modifier list to be non-empty");
                }
            } else {
                if (eVar3 == null) {
                    eVar3 = new m2.e(new y2.p[16]);
                }
                if (rVar3 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z0Var = z0Var2;
                y0Var = y0Var2;
                eVar = eVar4;
                z0Var.f(0, eVar3, eVar, y0Var, !z3);
                z10 = true;
            }
        }
        z0Var.f9447g = eVar;
        if (eVar3 != null) {
            eVar3.g();
        } else {
            eVar3 = r72;
        }
        z0Var.f9448h = eVar3;
        y2.q qVar9 = y0Var.U;
        if (qVar9 != null) {
            qVar = qVar9;
        }
        qVar.T = r72;
        y0Var.U = r72;
        y0Var.S = -1;
        y0Var.W = r72;
        if (qVar == y0Var) {
            u3.a.b("trimChain did not update the head");
        }
        z0Var.f9446f = qVar;
        if (z10) {
            z0Var.g();
        }
        boolean d12 = z0Var.d(16);
        boolean d13 = z0Var.d(1024);
        this.f9312w0.j();
        if (this.X == null && z0Var.d(512)) {
            d0(this);
        }
        if (d10 != d12 || d11 != d13) {
            g4.b rectManager = ((y3.t) i0.a(this)).getRectManager();
            rectManager.getClass();
            if (H()) {
                d2.h hVar3 = rectManager.f3878a;
                int i17 = this.Q & 33554431;
                long[] jArr = (long[]) hVar3.f2681c;
                int i18 = hVar3.f2680b;
                for (int i19 = 0; i19 < jArr.length - 2 && i19 < i18; i19 += 3) {
                    int i20 = i19 + 2;
                    long j7 = jArr[i20];
                    if ((((int) j7) & 33554431) == i17) {
                        jArr[i20] = ((-6917529027641081857L) & j7) | ((d13 ? 1L : 0L) * 2305843009213693952L) | ((d12 ? 1L : 0L) * 4611686018427387904L);
                        return;
                    }
                }
            }
        }
    }

    public final void a0(Throwable th) {
        k2.b0 b0Var = this.f9308r0;
        v2 v2Var = x2.e.f9255a;
        s2.h hVar = (s2.h) b0Var;
        hVar.getClass();
        x2.d dVar = (x2.d) k2.s.y(hVar, v2Var);
        if (dVar != null) {
            f2.b.H(th, new zl(28, dVar, this));
            throw th;
        }
        throw th;
    }

    public final void b(m1 m1Var) {
        s sVar;
        int i10;
        f0 f0Var;
        f4.n w10;
        m1 m1Var2;
        String str;
        if (this.f9294d0 != null) {
            u3.a.b("Cannot attach " + this + " as it already is attached.  Tree: " + e(0));
        }
        f0 f0Var2 = this.f9293c0;
        if (f0Var2 != null && !s8.j.b(f0Var2.f9294d0, m1Var)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(m1Var);
            sb2.append(") than the parent's owner(");
            f0 u10 = u();
            if (u10 != null) {
                m1Var2 = u10.f9294d0;
            } else {
                m1Var2 = null;
            }
            sb2.append(m1Var2);
            sb2.append("). This tree: ");
            sb2.append(e(0));
            sb2.append(" Parent tree: ");
            f0 f0Var3 = this.f9293c0;
            if (f0Var3 != null) {
                str = f0Var3.e(0);
            } else {
                str = null;
            }
            sb2.append(str);
            u3.a.b(sb2.toString());
        }
        f0 u11 = u();
        j0 j0Var = this.f9312w0;
        if (u11 == null) {
            j0Var.f9347p.f9420h0 = true;
            ((y3.t) m1Var).getRectManager().e(this, false);
            r0 r0Var = j0Var.f9348q;
            if (r0Var != null) {
                r0Var.f9384f0 = p0.P;
            }
        }
        z0 z0Var = this.v0;
        c1 c1Var = z0Var.f9445d;
        if (u11 != null) {
            sVar = u11.v0.f9444c;
        } else {
            sVar = null;
        }
        c1Var.f9266f0 = sVar;
        this.f9294d0 = m1Var;
        if (u11 != null) {
            i10 = u11.f9296f0;
        } else {
            i10 = -1;
        }
        this.f9296f0 = i10 + 1;
        y2.r rVar = this.B0;
        if (rVar != null) {
            a(rVar);
        }
        this.B0 = null;
        y3.t tVar = (y3.t) m1Var;
        tVar.getLayoutNodes().i(this.Q, this);
        f0 f0Var4 = this.f9293c0;
        if (f0Var4 == null || (f0Var = f0Var4.X) == null) {
            f0Var = this.X;
        }
        d0(f0Var);
        if (this.X == null && z0Var.d(512)) {
            d0(this);
        }
        if (!this.G0) {
            for (y2.q qVar = z0Var.f9446f; qVar != null; qVar = qVar.U) {
                qVar.E0();
            }
        }
        m2.e eVar = (m2.e) this.Z.Q;
        Object[] objArr = eVar.P;
        int i11 = eVar.R;
        for (int i12 = 0; i12 < i11; i12++) {
            ((f0) objArr[i12]).b(m1Var);
        }
        if (!this.G0) {
            z0Var.e();
        }
        E();
        if (u11 != null) {
            u11.E();
        }
        x4.c cVar = this.C0;
        if (cVar != null) {
            cVar.g(m1Var);
        }
        j0Var.j();
        if (!this.G0 && z0Var.d(8)) {
            F();
        }
        z2.c cVar2 = tVar.D0;
        if (cVar2 != null && (w10 = w()) != null && w10.P.b(f4.v.f3692q)) {
            cVar2.W.a(this.Q);
            cVar2.P.a(cVar2.R, this.Q, true);
        }
    }

    public final void b0(u4.c cVar) {
        if (!s8.j.b(this.f9305o0, cVar)) {
            this.f9305o0 = cVar;
            E();
            f0 u10 = u();
            if (u10 != null) {
                u10.C();
            }
            D();
            for (y2.q qVar = this.v0.f9446f; qVar != null; qVar = qVar.U) {
                qVar.a();
            }
        }
    }

    public final void c() {
        this.f9310t0 = this.f9309s0;
        this.f9309s0 = d0.R;
        m2.e y5 = y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var = (f0) objArr[i11];
            if (f0Var.f9309s0 != d0.R) {
                f0Var.c();
            }
        }
    }

    public final void c0(int i10) {
        f0 u10;
        f0 u11;
        int i11 = this.F0;
        if (i11 != i10) {
            if (i10 > 0 && i11 == 0 && (u11 = u()) != null) {
                u11.c0(u11.F0 + 1);
            }
            if (i10 == 0 && this.F0 > 0 && (u10 = u()) != null) {
                u10.c0(u10.F0 - 1);
            }
            this.F0 = i10;
        }
    }

    public final void d() {
        this.f9310t0 = this.f9309s0;
        this.f9309s0 = d0.R;
        m2.e y5 = y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var = (f0) objArr[i11];
            if (f0Var.f9309s0 == d0.Q) {
                f0Var.d();
            }
        }
    }

    public final void d0(f0 f0Var) {
        if (!s8.j.b(f0Var, this.X)) {
            this.X = f0Var;
            j0 j0Var = this.f9312w0;
            if (f0Var != null) {
                if (j0Var.f9348q == null) {
                    j0Var.f9348q = new r0(j0Var);
                }
                z0 z0Var = this.v0;
                c1 c1Var = z0Var.f9444c.f9265e0;
                for (c1 c1Var2 = z0Var.f9445d; !s8.j.b(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.f9265e0) {
                    c1Var2.S0();
                }
            } else {
                j0Var.f9348q = null;
                j0Var.f9337f = false;
                j0Var.e = false;
            }
            E();
        }
    }

    public final String e(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        m2.e y5 = y();
        Object[] objArr = y5.P;
        int i12 = y5.R;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(((f0) objArr[i13]).e(i10 + 1));
        }
        String sb3 = sb2.toString();
        if (i10 == 0) {
            String substring = sb3.substring(0, sb3.length() - 1);
            s8.j.e("substring(...)", substring);
            return substring;
        }
        return sb3;
    }

    public final void e0(v3.n0 n0Var) {
        if (!s8.j.b(this.f9303m0, n0Var)) {
            this.f9303m0 = n0Var;
            l0.a aVar = this.f9304n0;
            if (aVar != null) {
                ((k2.j1) aVar.R).setValue(n0Var);
            }
            E();
        }
    }

    @Override // k2.i
    public final void f() {
        x4.w wVar = this.f9295e0;
        if (wVar != null) {
            wVar.f();
        }
        v3.j0 j0Var = this.f9313x0;
        if (j0Var != null) {
            j0Var.f();
        }
        z0 z0Var = this.v0;
        c1 c1Var = z0Var.f9444c.f9265e0;
        for (c1 c1Var2 = z0Var.f9445d; !s8.j.b(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.f9265e0) {
            c1Var2.j1();
        }
    }

    public final void f0(y2.r rVar) {
        if (this.P && this.A0 != y2.o.f9663a) {
            u3.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.G0) {
            u3.a.a("modifier is updated when deactivated");
        }
        if (H()) {
            a(rVar);
            if (this.f9298h0) {
                F();
                return;
            }
            return;
        }
        this.B0 = rVar;
    }

    @Override // k2.i
    public final void g() {
        z2.c cVar;
        x4.w wVar = this.f9295e0;
        if (wVar != null) {
            wVar.g();
        }
        v3.j0 j0Var = this.f9313x0;
        if (j0Var != null) {
            j0Var.h(true);
        }
        this.G0 = true;
        y2.q qVar = this.v0.e;
        for (y2.q qVar2 = qVar; qVar2 != null; qVar2 = qVar2.T) {
            if (qVar2.f9666c0) {
                qVar2.J0();
            }
        }
        for (y2.q qVar3 = qVar; qVar3 != null; qVar3 = qVar3.T) {
            if (qVar3.f9666c0) {
                qVar3.L0();
            }
        }
        while (qVar != null) {
            if (qVar.f9666c0) {
                qVar.F0();
            }
            qVar = qVar.T;
        }
        if (H()) {
            this.f9299i0 = null;
            this.f9298h0 = false;
        }
        m1 m1Var = this.f9294d0;
        if (m1Var != null && (cVar = ((y3.t) m1Var).D0) != null && cVar.W.e(this.Q)) {
            cVar.P.a(cVar.R, this.Q, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void g0(l2 l2Var) {
        if (!s8.j.b(this.f9307q0, l2Var)) {
            this.f9307q0 = l2Var;
            y2.q qVar = this.v0.f9446f;
            if ((qVar.S & 16) != 0) {
                while (qVar != null) {
                    if ((qVar.R & 16) != 0) {
                        k kVar = qVar;
                        ?? r22 = 0;
                        while (kVar != 0) {
                            if (kVar instanceof r1) {
                                ((r1) kVar).a0();
                            } else if ((kVar.R & 16) != 0 && (kVar instanceof k)) {
                                y2.q qVar2 = kVar.f9352e0;
                                int i10 = 0;
                                kVar = kVar;
                                r22 = r22;
                                while (qVar2 != null) {
                                    if ((qVar2.R & 16) != 0) {
                                        i10++;
                                        r22 = r22;
                                        if (i10 == 1) {
                                            kVar = qVar2;
                                        } else {
                                            if (r22 == 0) {
                                                r22 = new m2.e(new y2.q[16]);
                                            }
                                            if (kVar != 0) {
                                                r22.b(kVar);
                                                kVar = 0;
                                            }
                                            r22.b(qVar2);
                                        }
                                    }
                                    qVar2 = qVar2.U;
                                    kVar = kVar;
                                    r22 = r22;
                                }
                                if (i10 == 1) {
                                }
                            }
                            kVar = l.e(r22);
                        }
                    }
                    if ((qVar.S & 16) != 0) {
                        qVar = qVar.U;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void h() {
        g0 g0Var;
        m1 m1Var = this.f9294d0;
        String str = null;
        if (m1Var == null) {
            StringBuilder sb2 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            f0 u10 = u();
            if (u10 != null) {
                str = u10.e(0);
            }
            sb2.append(str);
            u3.a.c(sb2.toString());
            throw new RuntimeException();
        }
        f0 u11 = u();
        j0 j0Var = this.f9312w0;
        if (u11 != null) {
            u11.C();
            u11.E();
            v0 v0Var = j0Var.f9347p;
            d0 d0Var = d0.R;
            v0Var.f9413a0 = d0Var;
            r0 r0Var = j0Var.f9348q;
            if (r0Var != null) {
                r0Var.Y = d0Var;
            }
        }
        g0 g0Var2 = j0Var.f9347p.f9425m0;
        g0Var2.f9324b = true;
        g0Var2.f9325c = false;
        g0Var2.e = false;
        g0Var2.f9326d = false;
        g0Var2.f9327f = false;
        g0Var2.f9328g = false;
        g0Var2.f9329h = null;
        r0 r0Var2 = j0Var.f9348q;
        if (r0Var2 != null && (g0Var = r0Var2.f9385g0) != null) {
            g0Var.f9324b = true;
            g0Var.f9325c = false;
            g0Var.e = false;
            g0Var.f9326d = false;
            g0Var.f9327f = false;
            g0Var.f9328g = false;
            g0Var.f9329h = null;
        }
        z0 z0Var = this.v0;
        y2.q qVar = z0Var.e;
        c1 c1Var = z0Var.f9444c.f9265e0;
        for (c1 c1Var2 = z0Var.f9445d; !s8.j.b(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.f9265e0) {
            c1Var2.p1();
            if (c1Var2.f9264d0.I()) {
                c1Var2.k1();
            }
        }
        r3.b0 b0Var = this.D0;
        if (b0Var != null) {
            b0Var.g(m1Var);
        }
        for (y2.q qVar2 = qVar; qVar2 != null; qVar2 = qVar2.T) {
            if (qVar2.f9666c0) {
                qVar2.L0();
            }
        }
        this.f9297g0 = true;
        m2.e eVar = (m2.e) this.Z.Q;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            ((f0) objArr[i11]).h();
        }
        this.f9297g0 = false;
        while (qVar != null) {
            if (qVar.f9666c0) {
                qVar.F0();
            }
            qVar = qVar.T;
        }
        y3.t tVar = (y3.t) m1Var;
        tVar.getLayoutNodes().g(this.Q);
        t0 t0Var = tVar.M0;
        v2.h hVar = t0Var.f9401b;
        ((s.r0) hVar.Q).H(this);
        ((s.r0) hVar.R).H(this);
        ((s.r0) hVar.S).H(this);
        ((m2.e) t0Var.e.f9349a).j(this);
        tVar.E0 = true;
        z2.c cVar = tVar.D0;
        if (cVar != null && cVar.W.e(this.Q)) {
            cVar.P.a(cVar.R, this.Q, false);
        }
        tVar.getRectManager().g(this);
        this.f9294d0 = null;
        d0(null);
        this.f9296f0 = 0;
        v0 v0Var2 = j0Var.f9347p;
        v0Var2.X = Integer.MAX_VALUE;
        v0Var2.W = Integer.MAX_VALUE;
        v0Var2.f9420h0 = false;
        r0 r0Var3 = j0Var.f9348q;
        if (r0Var3 != null) {
            r0Var3.X = Integer.MAX_VALUE;
            r0Var3.W = Integer.MAX_VALUE;
            r0Var3.f9384f0 = p0.R;
        }
        if (z0Var.d(8)) {
            f4.n nVar = this.f9299i0;
            this.f9299i0 = null;
            this.f9298h0 = false;
            tVar.getSemanticsOwner().b(this, nVar);
            tVar.y();
        }
    }

    public final void h0() {
        if (this.Y > 0 && this.f9292b0) {
            this.f9292b0 = false;
            m2.e eVar = this.f9291a0;
            if (eVar == null) {
                eVar = new m2.e(new f0[16]);
                this.f9291a0 = eVar;
            }
            eVar.g();
            m2.e eVar2 = (m2.e) this.Z.Q;
            Object[] objArr = eVar2.P;
            int i10 = eVar2.R;
            for (int i11 = 0; i11 < i10; i11++) {
                f0 f0Var = (f0) objArr[i11];
                if (f0Var.P) {
                    eVar.c(eVar.R, f0Var.y());
                } else {
                    eVar.b(f0Var);
                }
            }
            j0 j0Var = this.f9312w0;
            j0Var.f9347p.f9427o0 = true;
            r0 r0Var = j0Var.f9348q;
            if (r0Var != null) {
                r0Var.f9387i0 = true;
            }
        }
    }

    public final void i(f3.r rVar, i3.b bVar) {
        try {
            this.v0.f9445d.Q0(rVar, bVar);
        } catch (Throwable th) {
            a0(th);
            throw null;
        }
    }

    public final void k() {
        u4.a aVar;
        if (this.X != null) {
            V(this, false, 5);
        } else {
            X(this, false, 5);
        }
        v0 v0Var = this.f9312w0.f9347p;
        if (v0Var.Y) {
            aVar = new u4.a(v0Var.S);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            m1 m1Var = this.f9294d0;
            if (m1Var != null) {
                ((y3.t) m1Var).r(this, aVar.f8670a);
                return;
            }
            return;
        }
        m1 m1Var2 = this.f9294d0;
        if (m1Var2 != null) {
            ((y3.t) m1Var2).q(true);
        }
    }

    public final List l() {
        r0 r0Var = this.f9312w0.f9348q;
        s8.j.c(r0Var);
        m2.e eVar = r0Var.f9386h0;
        j0 j0Var = r0Var.U;
        j0Var.f9333a.n();
        if (!r0Var.f9387i0) {
            return eVar.f();
        }
        f0 f0Var = j0Var.f9333a;
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            if (eVar.R <= i11) {
                r0 r0Var2 = f0Var2.f9312w0.f9348q;
                s8.j.c(r0Var2);
                eVar.b(r0Var2);
            } else {
                r0 r0Var3 = f0Var2.f9312w0.f9348q;
                s8.j.c(r0Var3);
                Object[] objArr2 = eVar.P;
                Object obj = objArr2[i11];
                objArr2[i11] = r0Var3;
            }
        }
        eVar.l(((m2.e) ((m2.b) f0Var.n()).Q).R, eVar.R);
        r0Var.f9387i0 = false;
        return eVar.f();
    }

    public final List m() {
        return this.f9312w0.f9347p.s0();
    }

    public final List n() {
        return y().f();
    }

    public final List o() {
        return ((m2.e) this.Z.Q).f();
    }

    public final boolean p() {
        return this.f9312w0.f9347p.f9423k0;
    }

    public final boolean q() {
        return this.f9312w0.f9347p.f9422j0;
    }

    public final d0 r() {
        return this.f9312w0.f9347p.f9413a0;
    }

    public final d0 s() {
        d0 d0Var;
        r0 r0Var = this.f9312w0.f9348q;
        if (r0Var != null && (d0Var = r0Var.Y) != null) {
            return d0Var;
        }
        return d0.R;
    }

    public final l0.a t() {
        l0.a aVar = this.f9304n0;
        if (aVar == null) {
            l0.a aVar2 = new l0.a(this, this.f9303m0);
            this.f9304n0 = aVar2;
            return aVar2;
        }
        return aVar;
    }

    public final String toString() {
        return y3.f0.p(this) + " children: " + ((m2.e) ((m2.b) n()).Q).R + " measurePolicy: " + this.f9303m0 + " deactivated: " + this.G0;
    }

    public final f0 u() {
        f0 f0Var = this.f9293c0;
        while (f0Var != null && f0Var.P) {
            f0Var = f0Var.f9293c0;
        }
        return f0Var;
    }

    public final int v() {
        return this.f9312w0.f9347p.X;
    }

    public final f4.n w() {
        if (H() && !this.G0 && this.v0.d(8)) {
            return this.f9299i0;
        }
        return null;
    }

    public final m2.e x() {
        boolean z3 = this.f9302l0;
        m2.e eVar = this.f9301k0;
        if (z3) {
            eVar.g();
            eVar.c(eVar.R, y());
            d8.l.o0(eVar.P, J0, 0, eVar.R);
            this.f9302l0 = false;
        }
        return eVar;
    }

    public final m2.e y() {
        h0();
        if (this.Y == 0) {
            return (m2.e) this.Z.Q;
        }
        m2.e eVar = this.f9291a0;
        s8.j.c(eVar);
        return eVar;
    }

    public final void z(long j7, q qVar, int i10, boolean z3) {
        z0 z0Var = this.v0;
        c1 c1Var = z0Var.f9445d;
        f3.l0 l0Var = c1.B0;
        z0Var.f9445d.c1(c1.E0, c1Var.U0(j7), qVar, i10, z3);
    }

    public f0(int i10, boolean z3) {
        this.P = z3;
        this.Q = i10;
        this.S = 9223372034707292159L;
        this.T = 0L;
        this.U = 9223372034707292159L;
        this.V = true;
        this.Z = new l0.a(29, new m2.e(new f0[16]), new a1.c0(12, this));
        this.f9301k0 = new m2.e(new f0[16]);
        this.f9302l0 = true;
        this.f9303m0 = H0;
        this.f9305o0 = i0.f9332a;
        this.f9306p0 = u4.m.P;
        this.f9307q0 = I0;
        k2.b0.N.getClass();
        this.f9308r0 = k2.a0.f5537b;
        d0 d0Var = d0.R;
        this.f9309s0 = d0Var;
        this.f9310t0 = d0Var;
        this.v0 = new z0(this);
        this.f9312w0 = new j0(this);
        this.f9315z0 = true;
        this.A0 = y2.o.f9663a;
    }
}
