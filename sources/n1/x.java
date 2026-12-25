package n1;

import android.graphics.drawable.Drawable;
import com.github.luben.zstd.BuildConfig;
import h2.k1;
import k2.u2;
import org.maplibre.android.log.Logger;
import v3.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ x(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        switch (this.P) {
            case 0:
                z zVar = (z) this.Q;
                y yVar = (y) this.R;
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    a0 a0Var = (a0) zVar.f6814b.a();
                    int i10 = yVar.f6803c;
                    Object obj3 = yVar.f6801a;
                    if ((i10 >= a0Var.a() || !a0Var.b(i10).equals(obj3)) && (i10 = a0Var.d(obj3)) != -1) {
                        yVar.f6803c = i10;
                    }
                    if (i10 != -1) {
                        rVar.c0(-1664741271);
                        m.d(a0Var, zVar.f6813a, i10, yVar.f6801a, rVar, 0);
                    } else {
                        rVar.c0(-1668376610);
                    }
                    rVar.q(false);
                    boolean i11 = rVar.i(yVar);
                    Object Q = rVar.Q();
                    if (i11 || Q == k2.m.f5607a) {
                        Q = new k1(15, yVar);
                        rVar.m0(Q);
                    }
                    k2.s.d(obj3, (r8.c) Q, rVar);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((e0) this.R).a(new f0((z) this.Q, (n1) obj), ((u4.a) obj2).f8670a);
            case Logger.VERBOSE /* 2 */:
                s2.d dVar = (s2.d) this.Q;
                z0 z0Var = (z0) this.R;
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    dVar.c(z0Var, rVar2, 0);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                s8.r rVar3 = (s8.r) this.Q;
                l1.t tVar = (l1.t) this.R;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                rVar3.P += tVar.f6079b.a(floatValue - rVar3.P);
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                z1.e eVar = (z1.e) this.Q;
                v1.g gVar = (v1.g) this.R;
                k2.r rVar4 = (k2.r) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar4.T(intValue3 & 1, z11)) {
                    boolean g5 = rVar4.g(eVar);
                    Object Q2 = rVar4.Q();
                    if (g5 || Q2 == k2.m.f5607a) {
                        Q2 = k2.s.q(new a8.c1(0, eVar, z1.e.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, 0, 13));
                        rVar4.m0(Q2);
                    }
                    x1.i.a(gVar, (v1.c) ((u2) Q2).getValue(), rVar4, 0);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
            case 5:
                ((Integer) obj2).getClass();
                x1.i.a((v1.g) this.Q, (v1.c) this.R, (k2.r) obj, k2.s.G(1));
                return c8.a0.f1343a;
            case 6:
                ((Integer) obj2).getClass();
                ((x1.m) this.Q).a((Drawable) this.R, (k2.r) obj, k2.s.G(49));
                return c8.a0.f1343a;
            default:
                ((Integer) obj2).getClass();
                f2.d.b((androidx.lifecycle.t) this.Q, (r8.c) this.R, (k2.r) obj, k2.s.G(7));
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ x(Object obj, Object obj2, int i10, int i11) {
        this.P = i11;
        this.Q = obj;
        this.R = obj2;
    }
}
