package x3;

import android.os.SystemClock;
import android.view.MotionEvent;
import b1.e2;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends y2.q implements w, n, v1, r1, w3.c, p1, v, o, d3.g, d3.u, d3.x, n1, c3.a {

    /* renamed from: d0, reason: collision with root package name */
    public y2.p f9260d0;

    @Override // x3.n1
    public final boolean A() {
        return this.f9666c0;
    }

    @Override // x3.w
    public final int C(n0 n0Var, v3.m0 m0Var, int i10) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", pVar);
        return ((v3.z) pVar).d(new v3.t(n0Var, n0Var.getLayoutDirection()), new v3.i(m0Var, v3.q0.Q, v3.r0.Q, 1), u4.b.b(i10, 0, 13)).a();
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier", pVar);
        f4.n f10 = ((f4.o) pVar).f();
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration", a0Var);
        f4.n nVar = (f4.n) a0Var;
        y0.h0 h0Var = nVar.P;
        if (f10.R) {
            nVar.R = true;
        }
        if (f10.S) {
            nVar.S = true;
        }
        y0.h0 h0Var2 = f10.P;
        Object[] objArr = h0Var2.f9571b;
        Object[] objArr2 = h0Var2.f9572c;
        long[] jArr = h0Var2.f9570a;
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
                            f4.z zVar = (f4.z) obj;
                            if (!h0Var.b(zVar)) {
                                h0Var.m(zVar, obj2);
                            } else if (obj2 instanceof f4.a) {
                                Object g5 = h0Var.g(zVar);
                                s8.j.d("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", g5);
                                f4.a aVar = (f4.a) g5;
                                String str = aVar.f3604a;
                                if (str == null) {
                                    str = ((f4.a) obj2).f3604a;
                                }
                                c8.e eVar = aVar.f3605b;
                                if (eVar == null) {
                                    eVar = ((f4.a) obj2).f3605b;
                                }
                                h0Var.m(zVar, new f4.a(str, eVar));
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // y2.q
    public final void G0() {
        O0(true);
    }

    @Override // y2.q
    public final void H0() {
        if (!this.f9666c0) {
            u3.a.b("unInitializeModifier called on unattached node");
        }
        if ((this.R & 8) != 0) {
            ((y3.t) l.w(this)).y();
        }
    }

    @Override // x3.o
    public final void O(c1 c1Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier", this.f9260d0);
        throw new ClassCastException();
    }

    public final void O0(boolean z3) {
        if (!this.f9666c0) {
            u3.a.b("initializeModifier called on unattached node");
        }
        y2.p pVar = this.f9260d0;
        if ((this.R & 4) != 0 && !z3) {
            l.t(this, 2).e1();
        }
        if ((this.R & 2) != 0) {
            x1 x1Var = l.v(this).v0.e;
            s8.j.d("null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode", x1Var);
            if (x1Var.f9439d0) {
                c1 c1Var = this.W;
                s8.j.c(c1Var);
                ((y) c1Var).y1(this);
                l1 l1Var = c1Var.A0;
                if (l1Var != null) {
                    ((y3.l1) l1Var).invalidate();
                }
            }
            if (!z3) {
                l.t(this, 2).e1();
                l.v(this).E();
            }
        }
        if (pVar instanceof l1.u) {
            l1.u uVar = (l1.u) pVar;
            f0 v10 = l.v(this);
            switch (uVar.f6081a) {
                case 0:
                    ((l1.w) uVar.f6082b).f6093k = v10;
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    ((m1.v) uVar.f6082b).f6550j = v10;
                    break;
                default:
                    ((o1.a0) uVar.f6082b).f6967y.setValue(v10);
                    break;
            }
        }
        int i10 = this.R;
        if ((i10 & 16) != 0 && (pVar instanceof r3.a0)) {
            ((r3.a0) pVar).f7874d.P = this.W;
        }
        if ((i10 & 8) != 0) {
            ((y3.t) l.w(this)).y();
        }
    }

    @Override // d3.u
    public final void R(d3.r rVar) {
        y2.p pVar = this.f9260d0;
        u3.a.b("applyFocusProperties called on wrong node");
        pVar.getClass();
        throw new ClassCastException();
    }

    @Override // x3.r1
    public final boolean W() {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", pVar);
        ((r3.a0) pVar).f7874d.getClass();
        return true;
    }

    @Override // x3.j
    public final void a() {
        if (this.f9260d0 instanceof r3.a0) {
            e0();
        }
    }

    @Override // c3.a
    public final u4.c b() {
        return l.v(this).f9305o0;
    }

    @Override // c3.a
    public final long c() {
        return f2.b.G(l.t(this, 128).R);
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", pVar);
        return ((v3.z) pVar).d(p0Var, m0Var, j7);
    }

    @Override // d3.g
    public final void d0(d3.a0 a0Var) {
        y2.p pVar = this.f9260d0;
        u3.a.b("onFocusEvent called on wrong node");
        pVar.getClass();
        throw new ClassCastException();
    }

    @Override // x3.r1
    public final void e0() {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", pVar);
        e2 e2Var = ((r3.a0) pVar).f7874d;
        r3.z zVar = (r3.z) e2Var.Q;
        r3.a0 a0Var = (r3.a0) e2Var.S;
        if (zVar == r3.z.Q) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            obtain.setSource(0);
            ((r3.b0) a0Var.g()).g(obtain);
            obtain.recycle();
            e2Var.Q = r3.z.P;
            a0Var.f7873c = false;
            e2Var.R = null;
        }
    }

    @Override // w3.c
    public final w3.a f() {
        return w3.a.f9192a;
    }

    @Override // c3.a
    public final u4.m getLayoutDirection() {
        return l.v(this).f9306p0;
    }

    @Override // x3.w
    public final int o0(n0 n0Var, v3.m0 m0Var, int i10) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", pVar);
        return ((v3.z) pVar).d(new v3.t(n0Var, n0Var.getLayoutDirection()), new v3.i(m0Var, v3.q0.P, v3.r0.Q, 1), u4.b.b(i10, 0, 13)).a();
    }

    @Override // x3.n
    public final void q0() {
        l.k(this);
    }

    @Override // x3.r1
    public final void r0() {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", pVar);
        ((r3.a0) pVar).f7874d.getClass();
    }

    @Override // x3.p1
    public final Object s0(u4.c cVar, Object obj) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier", pVar);
        return ((v3.y0) pVar).c();
    }

    @Override // x3.n
    public final void t(h0 h0Var) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier", pVar);
        h0Var.a();
    }

    public final String toString() {
        return this.f9260d0.toString();
    }

    @Override // x3.w
    public final int u0(n0 n0Var, v3.m0 m0Var, int i10) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", pVar);
        return ((v3.z) pVar).d(new v3.t(n0Var, n0Var.getLayoutDirection()), new v3.i(m0Var, v3.q0.P, v3.r0.P, 1), u4.b.b(0, i10, 7)).b();
    }

    @Override // x3.w
    public final int w(n0 n0Var, v3.m0 m0Var, int i10) {
        y2.p pVar = this.f9260d0;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", pVar);
        return ((v3.z) pVar).d(new v3.t(n0Var, n0Var.getLayoutDirection()), new v3.i(m0Var, v3.q0.Q, v3.r0.P, 1), u4.b.b(0, i10, 7)).b();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0130 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // x3.r1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(r3.l r9, r3.m r10, long r11) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.b.y(r3.l, r3.m, long):void");
    }

    @Override // x3.v
    public final void n(long j7) {
    }

    @Override // x3.v
    public final void w0(v3.u uVar) {
    }
}
