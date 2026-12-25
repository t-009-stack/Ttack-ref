package com.oxprobabillity.hardtack;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Build;
import android.view.Window;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class xc extends s8.h implements r8.e {
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc(int i10, Object obj, Class cls, String str, String str2, int i11, int i12, int i13) {
        super(i10, obj, cls, str, str2, i11, i12);
        this.W = i13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [h1.j, java.lang.Object, h1.d] */
    /* JADX WARN: Type inference failed for: r5v0, types: [h8.c] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, y2.q, d1.m0, x3.v1] */
    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        f2.g z0Var;
        boolean b10;
        boolean b11;
        int i10 = this.W;
        int i11 = 0;
        r1 = false;
        boolean z3 = false;
        int i12 = 6;
        c8.a0 a0Var = c8.a0.f1343a;
        ?? r52 = 0;
        n1.k0 k0Var = null;
        Object obj3 = this.Q;
        switch (i10) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                MainActivity mainActivity = (MainActivity) obj3;
                MainActivity mainActivity2 = MainActivity.f1420k0;
                Window window = mainActivity.getWindow();
                h3.c cVar = new h3.c(mainActivity.getWindow().getDecorView());
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 35) {
                    z0Var = new l5.a1(window, cVar);
                } else if (i13 >= 30) {
                    z0Var = new l5.a1(window, cVar);
                } else {
                    z0Var = new l5.z0(window, cVar);
                }
                boolean z10 = !booleanValue;
                z0Var.S(z10);
                z0Var.R(z10);
                if (booleanValue2) {
                    Paint paint = new Paint();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setScale(1.0f, 0.22f, 0.16f, 1.0f);
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    r52 = paint;
                }
                ?? decorView = mainActivity.getWindow().getDecorView();
                if (booleanValue2) {
                    i11 = 2;
                }
                decorView.setLayerType(i11, r52);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                d3.z zVar = (d3.z) obj;
                d3.z zVar2 = (d3.z) obj2;
                ?? r82 = (d1.m0) obj3;
                if (r82.f9666c0 && (b10 = ((d3.a0) zVar2).b()) != ((d3.a0) zVar).b()) {
                    r8.c cVar2 = r82.f2550g0;
                    if (cVar2 != null) {
                        cVar2.g(Boolean.valueOf(b10));
                    }
                    if (b10) {
                        d9.z.r(r82.C0(), null, null, new xa(r82, r52, 9), 3);
                        a9.l lVar = new a9.l();
                        x3.l.r(r82, new zl(i12, lVar, (Object) r82));
                        n1.k0 k0Var2 = (n1.k0) lVar.Q;
                        if (k0Var2 != null) {
                            k0Var2.a();
                        } else {
                            k0Var2 = null;
                        }
                        r82.f2552i0 = k0Var2;
                        x3.c1 c1Var = r82.f2553j0;
                        if (c1Var != null && c1Var.X0().f9666c0) {
                            r82.S0();
                        }
                    } else {
                        n1.k0 k0Var3 = r82.f2552i0;
                        if (k0Var3 != null) {
                            k0Var3.b();
                        }
                        r82.f2552i0 = null;
                        r82.S0();
                    }
                    x3.l.m(r82);
                    h1.k kVar = r82.f2549f0;
                    if (kVar != null) {
                        if (b10) {
                            h1.d dVar = r82.f2551h0;
                            if (dVar != null) {
                                r82.R0(kVar, new h1.e(dVar));
                                r82.f2551h0 = null;
                            }
                            ?? obj4 = new Object();
                            r82.R0(kVar, obj4);
                            r82.f2551h0 = obj4;
                        } else {
                            h1.d dVar2 = r82.f2551h0;
                            if (dVar2 != null) {
                                r82.R0(kVar, new h1.e(dVar2));
                                r82.f2551h0 = null;
                            }
                        }
                    }
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                o9.e eVar = (o9.e) obj;
                int intValue = ((Number) obj2).intValue();
                s8.j.f("p0", eVar);
                s9.h hVar = (s9.h) obj3;
                hVar.getClass();
                if (!eVar.k(intValue) && eVar.j(intValue).h()) {
                    z3 = true;
                }
                hVar.f8516b = z3;
                return Boolean.valueOf(z3);
            default:
                d3.z zVar3 = (d3.z) obj;
                d3.z zVar4 = (d3.z) obj2;
                x4.t tVar = (x4.t) obj3;
                if (tVar.f9666c0 && (b11 = ((d3.a0) zVar4).b()) != ((d3.a0) zVar3).b()) {
                    if (b11) {
                        a9.l lVar2 = new a9.l();
                        x3.l.r(tVar, new c3.b(i12, lVar2, tVar));
                        n1.k0 k0Var4 = (n1.k0) lVar2.Q;
                        if (k0Var4 != null) {
                            k0Var4.a();
                            k0Var = k0Var4;
                        }
                        tVar.f9482g0 = k0Var;
                    } else {
                        n1.k0 k0Var5 = tVar.f9482g0;
                        if (k0Var5 != null) {
                            k0Var5.b();
                        }
                        tVar.f9482g0 = null;
                    }
                }
                return a0Var;
        }
    }
}
