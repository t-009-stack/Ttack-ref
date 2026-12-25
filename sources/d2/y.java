package d2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2801a;

    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, s8.q] */
    public final x a(t0 t0Var) {
        boolean z3;
        w k10;
        w wVar;
        boolean z10;
        w wVar2;
        boolean z11;
        boolean z12;
        int r4;
        switch (this.f2801a) {
            case 0:
                w a10 = t0Var.f().a(t0Var.f().f2750c);
                w a11 = t0Var.j().a(t0Var.j().f2751d);
                if (t0Var.k() == i.P) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return new x(a10, a11, z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                return f1.h(t0Var, z.f2803c);
            case Logger.VERBOSE /* 2 */:
                return f1.h(t0Var, z.f2802b);
            default:
                x c10 = t0Var.c();
                if (c10 == null) {
                    return f1.h(t0Var, z.f2803c);
                }
                w wVar3 = c10.f2794b;
                w wVar4 = c10.f2793a;
                if (t0Var.a()) {
                    wVar = f1.k(t0Var, t0Var.f(), wVar4);
                    k10 = wVar3;
                    wVar3 = wVar4;
                    wVar4 = wVar;
                } else {
                    k10 = f1.k(t0Var, t0Var.j(), wVar3);
                    wVar = k10;
                }
                if (!s8.j.b(wVar, wVar3)) {
                    if (t0Var.k() != i.P && (t0Var.k() != i.R || wVar4.f2789b <= k10.f2789b)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    x xVar = new x(wVar4, k10, z10);
                    boolean z13 = false;
                    w wVar5 = xVar.f2793a;
                    long j7 = wVar5.f2790c;
                    w wVar6 = xVar.f2794b;
                    if (j7 == wVar6.f2790c) {
                        if (wVar5.f2789b == wVar6.f2789b) {
                            z11 = true;
                        }
                        z11 = false;
                    } else {
                        boolean z14 = xVar.f2795c;
                        if (z14) {
                            wVar2 = wVar5;
                        } else {
                            wVar2 = wVar6;
                        }
                        if (wVar2.f2789b == 0) {
                            if (z14) {
                                wVar5 = wVar6;
                            }
                            if (t0Var.d().f2752f.f4761a.f4750a.Q.length() == wVar5.f2789b) {
                                ?? obj = new Object();
                                obj.P = true;
                                t0Var.l(new d1.w(obj, 1));
                                z11 = obj.P;
                            }
                        }
                        z11 = false;
                    }
                    if (z11) {
                        String str = t0Var.b().f2752f.f4761a.f4750a.Q;
                        if (t0Var.m() <= 1 && t0Var.c() != null) {
                            if (str.length() == 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (!z12) {
                                u b10 = t0Var.b();
                                String str2 = b10.f2752f.f4761a.f4750a.Q;
                                int i10 = b10.f2750c;
                                int length = str2.length();
                                if (i10 == 0) {
                                    int r10 = s1.m0.r(0, str2);
                                    if (t0Var.a()) {
                                        return x.a(xVar, f1.o(xVar.f2793a, b10, r10), null, true, 2);
                                    }
                                    return x.a(xVar, null, f1.o(xVar.f2794b, b10, r10), false, 1);
                                }
                                if (i10 == length) {
                                    int u10 = s1.m0.u(length, str2);
                                    if (t0Var.a()) {
                                        return x.a(xVar, f1.o(xVar.f2793a, b10, u10), null, false, 2);
                                    }
                                    return x.a(xVar, null, f1.o(xVar.f2794b, b10, u10), true, 1);
                                }
                                x c11 = t0Var.c();
                                if (c11 != null && c11.f2795c) {
                                    z13 = true;
                                }
                                if (t0Var.a() ^ z13) {
                                    r4 = s1.m0.u(i10, str2);
                                } else {
                                    r4 = s1.m0.r(i10, str2);
                                }
                                if (t0Var.a()) {
                                    return x.a(xVar, f1.o(xVar.f2793a, b10, r4), null, z13, 2);
                                }
                                return x.a(xVar, null, f1.o(xVar.f2794b, b10, r4), z13, 1);
                            }
                        }
                    }
                    return xVar;
                }
                return c10;
        }
    }
}
