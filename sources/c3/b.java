package c3;

import android.view.KeyEvent;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import d3.c0;
import f3.l0;
import f3.o0;
import f4.r;
import f4.s;
import org.maplibre.android.log.Logger;
import v3.a1;
import x3.c1;
import x3.f0;
import x3.v1;
import x3.z0;
import x4.t;
import y2.q;
import y3.c2;
import y3.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends s8.k implements r8.a {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        super(0);
        this.Q = i10;
        this.R = obj;
        this.S = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [m2.e] */
    @Override // r8.a
    public final Object a() {
        e3.c cVar;
        boolean z3;
        boolean dispatchKeyEvent;
        float f10;
        float f11;
        r rVar;
        f0 f0Var;
        switch (this.Q) {
            case 0:
                ((c) this.R).f1313f0.g((d) this.S);
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                r8.a aVar = (r8.a) this.R;
                if (aVar == null || (cVar = (e3.c) aVar.a()) == null) {
                    c1 c1Var = (c1) this.S;
                    if (!c1Var.X0().f9666c0) {
                        c1Var = null;
                    }
                    if (c1Var == null) {
                        return null;
                    }
                    return g0.d.a(0L, f2.b.G(c1Var.R));
                }
                return cVar;
            case Logger.VERBOSE /* 2 */:
                ((a9.l) this.R).Q = ((c0) this.S).Q0();
                return a0.f1343a;
            case Logger.DEBUG /* 3 */:
                ((r3.d) this.R).d((q) this.S);
                return a0.f1343a;
            case Logger.INFO /* 4 */:
                z0 z0Var = ((f0) this.R).v0;
                a9.l lVar = (a9.l) this.S;
                if ((z0Var.f9446f.S & 8) != 0) {
                    for (q qVar = z0Var.e; qVar != null; qVar = qVar.T) {
                        if ((qVar.R & 8) != 0) {
                            x3.k kVar = qVar;
                            ?? r32 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof v1) {
                                    v1 v1Var = (v1) kVar;
                                    if (v1Var.h0()) {
                                        f4.n nVar = new f4.n();
                                        lVar.Q = nVar;
                                        nVar.S = true;
                                    }
                                    if (v1Var.j0()) {
                                        ((f4.n) lVar.Q).R = true;
                                    }
                                    v1Var.D((f4.a0) lVar.Q);
                                } else if ((kVar.R & 8) != 0 && (kVar instanceof x3.k)) {
                                    q qVar2 = kVar.f9352e0;
                                    int i10 = 0;
                                    kVar = kVar;
                                    r32 = r32;
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 8) != 0) {
                                            i10++;
                                            r32 = r32;
                                            if (i10 == 1) {
                                                kVar = qVar2;
                                            } else {
                                                if (r32 == 0) {
                                                    r32 = new m2.e(new q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r32.b(kVar);
                                                    kVar = 0;
                                                }
                                                r32.b(qVar2);
                                            }
                                        }
                                        qVar2 = qVar2.U;
                                        kVar = kVar;
                                        r32 = r32;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                kVar = x3.l.e(r32);
                            }
                        }
                    }
                }
                return a0.f1343a;
            case 5:
                r8.c cVar2 = (r8.c) this.R;
                l0 l0Var = c1.B0;
                cVar2.g(l0Var);
                c1 c1Var2 = (c1) this.S;
                o0 o0Var = c1Var2.f9279s0;
                o0 o0Var2 = l0Var.f3545a0;
                boolean z10 = false;
                if (o0Var != o0Var2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z11 = c1Var2.f9280t0;
                boolean z12 = l0Var.f3546b0;
                if (z11 != z12) {
                    z10 = true;
                }
                if (z3 || z10) {
                    c1Var2.f9279s0 = o0Var2;
                    c1Var2.f9280t0 = z12;
                    if (c1Var2.f9281u0 && (z10 || (z12 && z3))) {
                        c1Var2.f9264d0.F();
                    }
                }
                c1Var2.f9281u0 = true;
                l0Var.f3552h0 = l0Var.f3545a0.a(l0Var.f3548d0, l0Var.f3550f0, l0Var.f3549e0);
                return a0.f1343a;
            case 6:
                ((a9.l) this.R).Q = x3.l.h((t) this.S, a1.f9000a);
                return a0.f1343a;
            case 7:
                dispatchKeyEvent = super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.S);
                return Boolean.valueOf(dispatchKeyEvent);
            default:
                z zVar = (z) this.S;
                c2 c2Var = (c2) this.R;
                f4.k kVar2 = c2Var.T;
                f4.k kVar3 = c2Var.U;
                Float f12 = c2Var.R;
                Float f13 = c2Var.S;
                if (kVar2 != null && f12 != null) {
                    f10 = ((Number) kVar2.f3622a.a()).floatValue() - f12.floatValue();
                } else {
                    f10 = 0.0f;
                }
                if (kVar3 != null && f13 != null) {
                    f11 = ((Number) kVar3.f3622a.a()).floatValue() - f13.floatValue();
                } else {
                    f11 = 0.0f;
                }
                if (f10 != 0.0f || f11 != 0.0f) {
                    int v10 = zVar.v(c2Var.P);
                    s sVar = (s) zVar.n().b(zVar.f9856a0);
                    if (sVar != null) {
                        try {
                            m5.d dVar = zVar.f9858c0;
                            if (dVar != null) {
                                dVar.f6608a.setBoundsInScreen(zVar.f(sVar));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    s sVar2 = (s) zVar.n().b(zVar.f9857b0);
                    if (sVar2 != null) {
                        try {
                            m5.d dVar2 = zVar.f9859d0;
                            if (dVar2 != null) {
                                dVar2.f6608a.setBoundsInScreen(zVar.f(sVar2));
                            }
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    zVar.S.invalidate();
                    s sVar3 = (s) zVar.n().b(v10);
                    if (sVar3 != null && (rVar = sVar3.f3670a) != null && (f0Var = rVar.f3666c) != null) {
                        if (kVar2 != null) {
                            zVar.f9861f0.i(v10, kVar2);
                        }
                        if (kVar3 != null) {
                            zVar.f9862g0.i(v10, kVar3);
                        }
                        zVar.r(f0Var);
                    }
                }
                if (kVar2 != null) {
                    c2Var.R = (Float) kVar2.f3622a.a();
                }
                if (kVar3 != null) {
                    c2Var.S = (Float) kVar3.f3622a.a();
                }
                return a0.f1343a;
        }
    }
}
