package k2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y1 implements c {
    public final y0.v P = new y0.v();
    public final y0.d0 Q = new y0.d0();
    public final Object R;

    public y1(Object obj) {
        this.R = obj;
    }

    @Override // k2.c
    public final void a(Object obj, r8.e eVar) {
        this.P.a(7);
        y0.d0 d0Var = this.Q;
        d0Var.a(eVar);
        d0Var.a(obj);
    }

    @Override // k2.c
    public final void b(int i10, Object obj) {
        y0.v vVar = this.P;
        vVar.a(5);
        vVar.a(i10);
        this.Q.a(obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0017. Please report as an issue. */
    public final void c(x3.b2 b2Var, s2.j jVar) {
        Exception exc;
        y0.v vVar = this.P;
        int i10 = vVar.f9613b;
        y0.d0 d0Var = new y0.d0();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            y0.d0 d0Var2 = this.Q;
            if (i11 < i10) {
                int i13 = i11 + 1;
                try {
                    try {
                        switch (vVar.c(i11)) {
                            case 0:
                                b2Var.m();
                                i11 = i13;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                int i14 = i12 + 1;
                                b2Var.e(d0Var2.f(i12));
                                i12 = i14;
                                i11 = i13;
                            case Logger.VERBOSE /* 2 */:
                                int i15 = i11 + 2;
                                i11 += 3;
                                b2Var.k(vVar.c(i13), vVar.c(i15));
                            case Logger.DEBUG /* 3 */:
                                int i16 = i11 + 2;
                                try {
                                    int i17 = i11 + 3;
                                    try {
                                        i11 += 4;
                                        b2Var.i(vVar.c(i13), vVar.c(i16), vVar.c(i17));
                                    } catch (Exception e) {
                                        exc = e;
                                        i11 = i17;
                                        break;
                                    }
                                } catch (Exception e10) {
                                    exc = e10;
                                    i11 = i16;
                                    break;
                                }
                            case Logger.INFO /* 4 */:
                                b2Var.c();
                                i11 = i13;
                            case 5:
                                i11 += 2;
                                int i18 = i12 + 1;
                                b2Var.b(vVar.c(i13), d0Var2.f(i12));
                                i12 = i18;
                            case 6:
                                i11 += 2;
                                try {
                                    vVar.c(i13);
                                    int i19 = i12 + 1;
                                    i12 = i19;
                                } catch (Exception e11) {
                                    exc = e11;
                                    break;
                                }
                            case 7:
                                int i20 = i12 + 1;
                                Object f10 = d0Var2.f(i12);
                                s8.j.d("null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>", f10);
                                s8.w.b(2, f10);
                                i12 += 2;
                                b2Var.a(d0Var2.f(i20), (r8.e) f10);
                                i11 = i13;
                            case 8:
                                Object obj = b2Var.R;
                                if (obj instanceof i) {
                                    i iVar = (i) obj;
                                    if (((m2.e) jVar.e).j(iVar)) {
                                        iVar.g();
                                    }
                                }
                                d0Var.a(obj);
                                b2Var.f();
                                i11 = i13;
                            default:
                                i11 = i13;
                        }
                    } catch (Exception e12) {
                        exc = e12;
                        i11 = i13;
                    }
                } catch (Throwable th) {
                    b2Var.h();
                    throw th;
                }
            } else {
                if (i12 != d0Var2.f9560b) {
                    u.a("Applier operation size mismatch");
                }
                d0Var2.d();
                vVar.f9613b = 0;
                b2Var.h();
                return;
            }
            exc = e11;
            throw new k(d0Var2, d0Var, vVar, i11 - 1, exc);
        }
    }

    @Override // k2.c
    public final void e(Object obj) {
        this.P.a(1);
        this.Q.a(obj);
    }

    @Override // k2.c
    public final void f() {
        this.P.a(8);
    }

    @Override // k2.c
    public final void g(int i10, Object obj) {
        y0.v vVar = this.P;
        vVar.a(6);
        vVar.a(i10);
        this.Q.a(obj);
    }

    @Override // k2.c
    public final void i(int i10, int i11, int i12) {
        y0.v vVar = this.P;
        vVar.a(3);
        vVar.a(i10);
        vVar.a(i11);
        vVar.a(i12);
    }

    @Override // k2.c
    public final Object j() {
        return this.R;
    }

    @Override // k2.c
    public final void k(int i10, int i11) {
        y0.v vVar = this.P;
        vVar.a(2);
        vVar.a(i10);
        vVar.a(i11);
    }

    @Override // k2.c
    public final void m() {
        this.P.a(0);
    }
}
