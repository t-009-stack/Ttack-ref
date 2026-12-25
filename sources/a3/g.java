package a3;

import c8.a0;
import com.github.luben.zstd.BuildConfig;
import f3.l0;
import f4.r;
import k2.f2;
import k2.s;
import k2.u;
import org.maplibre.android.log.Logger;
import s8.k;
import v3.c0;
import x3.b1;
import x3.c1;
import x3.f0;
import x3.i0;
import x3.o1;
import y3.d2;
import y3.k0;
import y3.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        super(2);
        this.Q = i10;
        this.R = obj;
        this.S = obj2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        int i10 = this.Q;
        a0 a0Var = a0.f1343a;
        Object obj3 = this.S;
        Object obj4 = this.R;
        switch (i10) {
            case 0:
                int intValue = ((Number) obj).intValue();
                r rVar = (r) obj2;
                h hVar = (h) obj3;
                if (!((d2) obj4).f9690b.b(rVar.f3669g)) {
                    hVar.h(intValue, rVar);
                    hVar.W.r(a0Var);
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue2 & 1, z3)) {
                    Boolean bool = (Boolean) ((c0) obj4).f9006g.getValue();
                    boolean booleanValue = bool.booleanValue();
                    r8.e eVar = (r8.e) obj3;
                    rVar2.e0(bool);
                    boolean h6 = rVar2.h(booleanValue);
                    if (booleanValue) {
                        eVar.e(rVar2, 0);
                    } else {
                        if (rVar2.f5642l != 0) {
                            u.a("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!rVar2.S) {
                            if (!h6) {
                                rVar2.V();
                            } else {
                                f2 f2Var = rVar2.G;
                                int i11 = f2Var.f5559g;
                                int i12 = f2Var.f5560h;
                                l2.b bVar = rVar2.M;
                                bVar.getClass();
                                bVar.d(false);
                                bVar.f6110b.f6107h.Z(l2.i.f6134c);
                                s.j(rVar2.f5649s, i11, i12);
                                rVar2.G.t();
                            }
                        }
                    }
                    if (rVar2.f5655y && rVar2.G.f5561i == rVar2.f5656z) {
                        rVar2.f5656z = -1;
                        rVar2.f5655y = false;
                    }
                    rVar2.q(false);
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                f3.r rVar3 = (f3.r) obj;
                i3.b bVar2 = (i3.b) obj2;
                c1 c1Var = (c1) obj4;
                f0 f0Var = c1Var.f9264d0;
                if (f0Var.I()) {
                    c1Var.f9282w0 = rVar3;
                    c1Var.v0 = bVar2;
                    o1 snapshotObserver = ((t) i0.a(f0Var)).getSnapshotObserver();
                    l0 l0Var = c1.B0;
                    snapshotObserver.f9372a.c(c1Var, x3.d.T, (b1) obj3);
                    c1Var.f9285z0 = false;
                } else {
                    c1Var.f9285z0 = true;
                }
                return a0Var;
            default:
                ((Number) obj2).intValue();
                k0.a((t) obj4, (r8.e) obj3, (k2.r) obj, s.G(1));
                return a0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(t tVar, r8.e eVar, int i10) {
        super(2);
        this.Q = 3;
        this.R = tVar;
        this.S = eVar;
    }
}
