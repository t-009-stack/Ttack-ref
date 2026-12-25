package z1;

import c8.a0;
import com.oxprobabillity.hardtack.p6;
import d1.g1;
import d1.k1;
import d9.z;
import i2.k;
import j8.i;
import k2.j1;
import k2.r;
import k2.s;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final s2.d f10577a;

    /* renamed from: b, reason: collision with root package name */
    public final k1 f10578b = new k1();

    /* renamed from: c, reason: collision with root package name */
    public final j1 f10579c = s.x(null);

    public c(s2.d dVar) {
        this.f10577a = dVar;
    }

    @Override // z1.f
    public final Object a(e eVar, i iVar) {
        k kVar = new k(this, new b(eVar), null, 3);
        g1 g1Var = g1.P;
        k1 k1Var = this.f10578b;
        k1Var.getClass();
        Object f10 = z.f(new p6(g1Var, k1Var, kVar, (h8.c) null), iVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return a0.f1343a;
    }

    public final void b(final r8.a aVar, r rVar, final int i10) {
        int i11;
        boolean z3;
        final r8.a aVar2;
        r rVar2;
        rVar.d0(723898654);
        if (rVar.g(this)) {
            i11 = 32;
        } else {
            i11 = 16;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            b bVar = (b) this.f10579c.getValue();
            if (bVar == null) {
                t1 u10 = rVar.u();
                if (u10 != null) {
                    final int i13 = 0;
                    u10.f5679d = new r8.e(this, aVar, i10, i13) { // from class: z1.a
                        public final /* synthetic */ int P;
                        public final /* synthetic */ c Q;
                        public final /* synthetic */ r8.a R;

                        {
                            this.P = i13;
                            this.Q = this;
                        }

                        @Override // r8.e
                        public final Object e(Object obj, Object obj2) {
                            int i14 = this.P;
                            r rVar3 = (r) obj;
                            ((Integer) obj2).getClass();
                            switch (i14) {
                                case 0:
                                    this.Q.b(this.R, rVar3, s.G(7));
                                    break;
                                default:
                                    this.Q.b(this.R, rVar3, s.G(7));
                                    break;
                            }
                            return a0.f1343a;
                        }
                    };
                    return;
                }
                return;
            }
            aVar2 = aVar;
            rVar2 = rVar;
            this.f10577a.i(bVar, bVar.f10575a, aVar2, rVar2, 384);
        } else {
            aVar2 = aVar;
            rVar2 = rVar;
            rVar2.W();
        }
        t1 u11 = rVar2.u();
        if (u11 != null) {
            final int i14 = 1;
            u11.f5679d = new r8.e(this, aVar2, i10, i14) { // from class: z1.a
                public final /* synthetic */ int P;
                public final /* synthetic */ c Q;
                public final /* synthetic */ r8.a R;

                {
                    this.P = i14;
                    this.Q = this;
                }

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    int i142 = this.P;
                    r rVar3 = (r) obj;
                    ((Integer) obj2).getClass();
                    switch (i142) {
                        case 0:
                            this.Q.b(this.R, rVar3, s.G(7));
                            break;
                        default:
                            this.Q.b(this.R, rVar3, s.G(7));
                            break;
                    }
                    return a0.f1343a;
                }
            };
        }
    }
}
