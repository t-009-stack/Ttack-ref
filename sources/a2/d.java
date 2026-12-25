package a2;

import a8.b1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import b1.g;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.n2;
import d1.e0;
import d1.f0;
import d1.h;
import d1.i;
import d2.f1;
import d2.v1;
import d9.z;
import f1.a3;
import f1.b3;
import f1.p0;
import h2.d6;
import h2.h0;
import h2.m6;
import org.maplibre.android.log.Logger;
import r3.l0;
import r3.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f109b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f108a = i10;
        this.f109b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(y yVar, h8.c cVar) {
        r8.c cVar2;
        int i10 = this.f108a;
        final int i11 = 1;
        final int i12 = 0;
        h8.c cVar3 = null;
        Object obj = this.f109b;
        a0 a0Var = a0.f1343a;
        switch (i10) {
            case 0:
                Object f10 = b3.f(yVar, new c((e) obj, cVar3, i12), cVar);
                if (f10 == i8.a.P) {
                    return f10;
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                Object f11 = b3.f(yVar, new h((i) obj, cVar3, i12), cVar);
                if (f11 == i8.a.P) {
                    return f11;
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                final f0 f0Var = (f0) obj;
                Object obj2 = null;
                if (f0Var.f2487k0 && f0Var.B0 != null) {
                    cVar2 = new r8.c() { // from class: d1.d0
                        @Override // r8.c
                        public final Object g(Object obj3) {
                            switch (i12) {
                                case 0:
                                    f0 f0Var2 = f0Var;
                                    r8.a aVar = f0Var2.B0;
                                    if (aVar != null) {
                                        aVar.a();
                                    }
                                    if (f0Var2.C0) {
                                        ((m3.a) x3.l.h(f0Var2, y3.e1.f9703l)).a(0);
                                    }
                                    return c8.a0.f1343a;
                                default:
                                    f0 f0Var3 = f0Var;
                                    if (f0Var3.f2487k0) {
                                        f0Var3.f2488l0.a();
                                    }
                                    return c8.a0.f1343a;
                            }
                        }
                    };
                } else {
                    cVar2 = null;
                }
                e0 e0Var = new e0(f0Var, null);
                r8.c cVar4 = new r8.c() { // from class: d1.d0
                    @Override // r8.c
                    public final Object g(Object obj3) {
                        switch (i11) {
                            case 0:
                                f0 f0Var2 = f0Var;
                                r8.a aVar = f0Var2.B0;
                                if (aVar != null) {
                                    aVar.a();
                                }
                                if (f0Var2.C0) {
                                    ((m3.a) x3.l.h(f0Var2, y3.e1.f9703l)).a(0);
                                }
                                return c8.a0.f1343a;
                            default:
                                f0 f0Var3 = f0Var;
                                if (f0Var3.f2487k0) {
                                    f0Var3.f2488l0.a();
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                p0 p0Var = a3.f3321a;
                Object f12 = z.f(new g(yVar, e0Var, cVar2, obj2, cVar4, (h8.c) null, 4), cVar);
                i8.a aVar = i8.a.P;
                if (f12 != aVar) {
                    f12 = a0Var;
                }
                if (f12 == aVar) {
                    return f12;
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                Object O0 = ((l0) yVar).O0(new d2.p0(i12, cVar3, (r8.c) obj), cVar);
                if (O0 == i8.a.P) {
                    return O0;
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                Object e = a3.e(yVar, null, null, new n2(6, (r8.a) obj), cVar, 7);
                if (e == i8.a.P) {
                    return e;
                }
                return a0Var;
            case 5:
                m6 m6Var = (m6) obj;
                Object e10 = a3.e(yVar, null, new h0(m6Var, cVar3, i11), new d6(m6Var, 2), cVar, 3);
                if (e10 == i8.a.P) {
                    return e10;
                }
                return a0Var;
            case 6:
                Object f13 = z.f(new h9.e(yVar, (o1.b) obj, cVar3, 4), cVar);
                if (f13 == i8.a.P) {
                    return f13;
                }
                return a0Var;
            case 7:
                v1 v1Var = (v1) obj;
                Object n9 = f1.n(yVar, v1Var.f2787z, v1Var.f2786y, cVar);
                if (n9 == i8.a.P) {
                    return n9;
                }
                return a0Var;
            default:
                Object f14 = b3.f(yVar, new d2.p0(i11, cVar3, new b1(1, (y1.g) obj, y1.g.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, 0, 6)), cVar);
                i8.a aVar2 = i8.a.P;
                if (f14 != aVar2) {
                    f14 = a0Var;
                }
                if (f14 == aVar2) {
                    return f14;
                }
                return a0Var;
        }
    }
}
