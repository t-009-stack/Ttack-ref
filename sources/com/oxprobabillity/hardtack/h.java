package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    public /* synthetic */ h(int i10, boolean z3) {
        this.P = i10;
        this.Q = z3;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String F1;
        int i10 = this.P;
        int i11 = 4;
        c8.a0 a0Var = c8.a0.f1343a;
        boolean z3 = this.Q;
        switch (i10) {
            case 0:
                f4.a0 a0Var2 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var2);
                f4.x.g(a0Var2, z3);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.f("$this$AnimatedContent", (a1.y) obj);
                int i12 = 6;
                if (z3) {
                    b1.y1 p5 = b1.e.p(260, 6, null);
                    b9.f fVar = new b9.f(i12);
                    b1.z1 z1Var = a1.z0.f102a;
                    a1.e1 a10 = new a1.e1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(fVar, 2), p5), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.a(b1.e.p(200, 6, null), 2));
                    a1.f1 b10 = a1.z0.b(b1.e.p(160, 6, null), 2);
                    int i13 = a1.p.f71b;
                    return new a1.o0(a10, b10);
                }
                a1.e1 a11 = a1.z0.a(b1.e.p(160, 6, null), 2);
                a1.f1 a12 = new a1.f1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(new b9.f(7), 4), b1.e.p(220, 6, null)), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.b(b1.e.p(180, 6, null), 2));
                int i14 = a1.p.f71b;
                return new a1.o0(a11, a12);
            case Logger.VERBOSE /* 2 */:
                f4.a0 a0Var3 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var3);
                f4.x.g(a0Var3, z3);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                f4.a0 a0Var4 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var4);
                if (z3) {
                    F1 = e9.F1("Done", new Object[0], null, null, 28);
                } else {
                    F1 = e9.F1("Not done", new Object[0], null, null, 28);
                }
                f4.x.i(a0Var4, F1);
                return a0Var;
            case Logger.INFO /* 4 */:
                s8.j.f("$this$DisposableEffect", (k2.i0) obj);
                wc.f2330a.b(z3);
                return new tc(z3);
            case 5:
                org.maplibre.android.maps.f0 f0Var = (org.maplibre.android.maps.f0) obj;
                s8.j.f("it", f0Var);
                if (z3) {
                    i11 = 0;
                }
                f0Var.setVisibility(i11);
                return a0Var;
            case 6:
                f4.a0 a0Var5 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var5);
                f4.x.g(a0Var5, z3);
                return a0Var;
            case 7:
                f4.a0 a0Var6 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var6);
                f4.x.g(a0Var6, z3);
                return a0Var;
            case 8:
                f4.a0 a0Var7 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var7);
                f4.x.g(a0Var7, z3);
                return a0Var;
            default:
                f4.x.g((f4.a0) obj, z3);
                return a0Var;
        }
    }
}
