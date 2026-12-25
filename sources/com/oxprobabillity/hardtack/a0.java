package com.oxprobabillity.hardtack;

import android.view.Choreographer;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 extends j8.i implements r8.e {
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0() {
        super(2, null);
        this.T = 5;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                a0 a0Var = (a0) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var2 = c8.a0.f1343a;
                a0Var.o(a0Var2);
                return a0Var2;
            case BuildConfig.VERSION_CODE /* 1 */:
                a0 a0Var3 = (a0) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var4 = c8.a0.f1343a;
                a0Var3.o(a0Var4);
                return a0Var4;
            case Logger.VERBOSE /* 2 */:
                a0 a0Var5 = (a0) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var6 = c8.a0.f1343a;
                a0Var5.o(a0Var6);
                return a0Var6;
            case Logger.DEBUG /* 3 */:
                a0 a0Var7 = (a0) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var8 = c8.a0.f1343a;
                a0Var7.o(a0Var8);
                return a0Var8;
            case Logger.INFO /* 4 */:
                return ((a0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 5:
                a0 a0Var9 = (a0) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var10 = c8.a0.f1343a;
                a0Var9.o(a0Var10);
                return a0Var10;
            case 6:
                a0 a0Var11 = (a0) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var12 = c8.a0.f1343a;
                a0Var11.o(a0Var12);
                return a0Var12;
            case 7:
                a0 a0Var13 = (a0) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var14 = c8.a0.f1343a;
                a0Var13.o(a0Var14);
                return a0Var14;
            case 8:
                a0 a0Var15 = (a0) m((h8.c) obj2, (f1.v1) obj);
                c8.a0 a0Var16 = c8.a0.f1343a;
                a0Var15.o(a0Var16);
                return a0Var16;
            default:
                return ((a0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        int i10 = 2;
        switch (this.T) {
            case 0:
                r rVar = r.f2083a;
                return new a0(0, cVar);
            case BuildConfig.VERSION_CODE /* 1 */:
                wc wcVar = wc.f2330a;
                return new a0(1, cVar);
            case Logger.VERBOSE /* 2 */:
                return new a0(i10, cVar, i10);
            case Logger.DEBUG /* 3 */:
                return new a0(i10, cVar, 3);
            case Logger.INFO /* 4 */:
                return new a0(i10, cVar, 4);
            case 5:
                return new a0(i10, cVar, 5);
            case 6:
                wc wcVar2 = wc.f2330a;
                return new a0(6, cVar);
            case 7:
                return new a0(i10, cVar, 7);
            case 8:
                return new a0(i10, cVar, 8);
            default:
                return new a0(i10, cVar, 9);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                k2.j1 j1Var = rk.f2146d;
                String str = (String) j1Var.getValue();
                if (str != null) {
                    r rVar = r.f2083a;
                    j1Var.setValue(null);
                    r.b(str);
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                wc wcVar = wc.f2330a;
                if (!wc.d() && !wc.e()) {
                    wc.a();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                i8.a aVar3 = i8.a.P;
                za.b.H(obj);
                wc wcVar2 = wc.f2330a;
                if (!wc.d() && !wc.e()) {
                    wc.a();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                i8.a aVar4 = i8.a.P;
                za.b.H(obj);
                ui.p(null);
                return a0Var;
            case Logger.INFO /* 4 */:
                i8.a aVar5 = i8.a.P;
                za.b.H(obj);
                k2.j1 j1Var2 = ui.f2238a;
                uk.f2252a.getClass();
                return Boolean.valueOf(o8.j.U(ui.a(uk.f())));
            case 5:
                i8.a aVar6 = i8.a.P;
                za.b.H(obj);
                uk.f2252a.getClass();
                if (!xi.b().contains("readingLanguage")) {
                    p1 p1Var = p1.f2026a;
                    if (!p1.e().isEmpty()) {
                        List list = jb.f1817a;
                        uk.q(jb.a());
                    }
                }
                return a0Var;
            case 6:
                i8.a aVar7 = i8.a.P;
                za.b.H(obj);
                wc wcVar3 = wc.f2330a;
                if (!wc.d() && !wc.e()) {
                    wc.a();
                }
                return a0Var;
            case 7:
                i8.a aVar8 = i8.a.P;
                za.b.H(obj);
                zo.c().delete();
                return a0Var;
            case 8:
                i8.a aVar9 = i8.a.P;
                za.b.H(obj);
                return a0Var;
            default:
                i8.a aVar10 = i8.a.P;
                za.b.H(obj);
                return Choreographer.getInstance();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(int i10, h8.c cVar) {
        super(2, cVar);
        this.T = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                wc wcVar = wc.f2330a;
                super(2, cVar);
                return;
            case 6:
                wc wcVar2 = wc.f2330a;
                super(2, cVar);
                return;
            default:
                r rVar = r.f2083a;
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(int i10, h8.c cVar, int i11) {
        super(i10, cVar);
        this.T = i11;
    }
}
