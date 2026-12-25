package x1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import c8.a0;
import h2.k1;
import j1.q;
import j1.u1;
import k2.r;
import k2.s;
import k2.t1;
import n1.x;
import y2.o;
import y3.k0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f9250a = new Object();

    public final void a(Drawable drawable, r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(257732500);
        if (rVar.i(drawable)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            y2.r m10 = u1.m(o.f9663a, e1.e.f3029j);
            boolean i13 = rVar.i(drawable);
            Object Q = rVar.Q();
            if (i13 || Q == k2.m.f5607a) {
                Q = new k1(25, drawable);
                rVar.m0(Q);
            }
            q.a(c3.h.c(m10, (r8.c) Q), rVar, 0);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new x(this, drawable, i10, 6);
        }
    }

    public final void b(final Icon icon, r rVar, final int i10) {
        int i11;
        boolean z3;
        t1 u10;
        r8.e eVar;
        rVar.d0(2116504409);
        if (rVar.i(icon)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            Context context = (Context) rVar.k(k0.f9746b);
            boolean g5 = rVar.g(icon) | rVar.g(context);
            Object Q = rVar.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = icon.loadDrawable(context);
                rVar.m0(Q);
            }
            Drawable drawable = (Drawable) Q;
            if (drawable == null) {
                u10 = rVar.u();
                if (u10 != null) {
                    final int i13 = 0;
                    eVar = new r8.e(this, icon, i10, i13) { // from class: x1.l
                        public final /* synthetic */ int P;
                        public final /* synthetic */ m Q;
                        public final /* synthetic */ Icon R;

                        {
                            this.P = i13;
                            this.Q = this;
                        }

                        @Override // r8.e
                        public final Object e(Object obj, Object obj2) {
                            int i14 = this.P;
                            r rVar2 = (r) obj;
                            ((Integer) obj2).getClass();
                            switch (i14) {
                                case 0:
                                    this.Q.b(this.R, rVar2, s.G(49));
                                    break;
                                default:
                                    this.Q.b(this.R, rVar2, s.G(49));
                                    break;
                            }
                            return a0.f1343a;
                        }
                    };
                    u10.f5679d = eVar;
                }
                return;
            }
            a(drawable, rVar, 48);
        } else {
            rVar.W();
        }
        u10 = rVar.u();
        if (u10 != null) {
            final int i14 = 1;
            eVar = new r8.e(this, icon, i10, i14) { // from class: x1.l
                public final /* synthetic */ int P;
                public final /* synthetic */ m Q;
                public final /* synthetic */ Icon R;

                {
                    this.P = i14;
                    this.Q = this;
                }

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    int i142 = this.P;
                    r rVar2 = (r) obj;
                    ((Integer) obj2).getClass();
                    switch (i142) {
                        case 0:
                            this.Q.b(this.R, rVar2, s.G(49));
                            break;
                        default:
                            this.Q.b(this.R, rVar2, s.G(49));
                            break;
                    }
                    return a0.f1343a;
                }
            };
            u10.f5679d = eVar;
        }
    }
}
