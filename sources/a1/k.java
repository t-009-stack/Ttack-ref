package a1;

import android.graphics.Canvas;
import com.github.luben.zstd.BuildConfig;
import k2.u2;
import org.maplibre.android.log.Logger;
import x3.a2;
import x3.z1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k(d3.c0 c0Var, d3.p pVar, r8.c cVar) {
        super(1);
        this.Q = 4;
        this.R = c0Var;
        this.S = pVar;
        this.T = (s8.k) cVar;
    }

    /* JADX WARN: Type inference failed for: r4v31, types: [s8.k, r8.c] */
    @Override // r8.c
    public final Object g(Object obj) {
        float f10;
        float f11;
        long j7;
        long j9;
        boolean booleanValue;
        y3.t tVar;
        switch (this.Q) {
            case 0:
                return new j((w2.p) this.R, this.S, (y) this.T, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                f3.l0 l0Var = (f3.l0) obj;
                u2 u2Var = (u2) this.S;
                u2 u2Var2 = (u2) this.R;
                float f12 = 1.0f;
                if (u2Var2 != null) {
                    f10 = ((Number) u2Var2.getValue()).floatValue();
                } else {
                    f10 = 1.0f;
                }
                l0Var.d(f10);
                if (u2Var != null) {
                    f11 = ((Number) u2Var.getValue()).floatValue();
                } else {
                    f11 = 1.0f;
                }
                l0Var.g(f11);
                if (u2Var != null) {
                    f12 = ((Number) u2Var.getValue()).floatValue();
                }
                l0Var.h(f12);
                u2 u2Var3 = (u2) this.T;
                if (u2Var3 != null) {
                    j7 = ((f3.r0) u2Var3.getValue()).f3581a;
                } else {
                    j7 = f3.r0.f3579b;
                }
                l0Var.n(j7);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                e1 e1Var = (e1) this.S;
                f1 f1Var = (f1) this.T;
                int ordinal = ((s0) obj).ordinal();
                f3.r0 r0Var = null;
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            l1 l1Var = f1Var.f43a.f77d;
                            if (l1Var != null) {
                                r0Var = new f3.r0(l1Var.f56b);
                            } else {
                                l1 l1Var2 = e1Var.f40a.f77d;
                                if (l1Var2 != null) {
                                    r0Var = new f3.r0(l1Var2.f56b);
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        r0Var = (f3.r0) this.R;
                    }
                } else {
                    l1 l1Var3 = e1Var.f40a.f77d;
                    if (l1Var3 != null) {
                        r0Var = new f3.r0(l1Var3.f56b);
                    } else {
                        l1 l1Var4 = f1Var.f43a.f77d;
                        if (l1Var4 != null) {
                            r0Var = new f3.r0(l1Var4.f56b);
                        }
                    }
                }
                if (r0Var != null) {
                    j9 = r0Var.f3581a;
                } else {
                    j9 = f3.r0.f3579b;
                }
                return new f3.r0(j9);
            case Logger.DEBUG /* 3 */:
                a2 a2Var = (a2) obj;
                b3.f fVar = (b3.f) a2Var;
                if (((b3.b) ((y3.t) x3.l.w((b3.f) this.S)).m9getDragAndDropManager()).f791b.contains(fVar) && ca.k.a(fVar, g0.d.y((p1) this.T))) {
                    ((a9.l) this.R).Q = a2Var;
                    return z1.R;
                }
                return z1.P;
            case Logger.INFO /* 4 */:
                d3.c0 c0Var = (d3.c0) obj;
                if (s8.j.b(c0Var, (d3.c0) this.R)) {
                    booleanValue = false;
                } else if (!s8.j.b(c0Var, ((d3.p) this.S).f2830c)) {
                    booleanValue = ((Boolean) ((s8.k) this.T).g(c0Var)).booleanValue();
                } else {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                return Boolean.valueOf(booleanValue);
            default:
                x4.w wVar = (x4.w) this.R;
                x3.f0 f0Var = (x3.f0) this.S;
                x4.w wVar2 = (x4.w) this.T;
                f3.r n9 = ((h3.e) obj).G().n();
                if (wVar.getView().getVisibility() != 8) {
                    wVar.f9469q0 = true;
                    x3.m1 m1Var = f0Var.f9294d0;
                    if (m1Var instanceof y3.t) {
                        tVar = (y3.t) m1Var;
                    } else {
                        tVar = null;
                    }
                    if (tVar != null) {
                        Canvas a10 = f3.b.a(n9);
                        tVar.getAndroidViewsHandler$ui().getClass();
                        wVar2.draw(a10);
                    }
                    wVar.f9469q0 = false;
                }
                return c8.a0.f1343a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i10) {
        super(1);
        this.Q = i10;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
    }
}
