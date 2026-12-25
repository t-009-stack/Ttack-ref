package f1;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u2 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ q1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u2(q1 q1Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = q1Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                u2 u2Var = (u2) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                u2Var.o(a0Var);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                u2 u2Var2 = (u2) m(cVar, xVar);
                c8.a0 a0Var2 = c8.a0.f1343a;
                u2Var2.o(a0Var2);
                return a0Var2;
            case Logger.VERBOSE /* 2 */:
                u2 u2Var3 = (u2) m(cVar, xVar);
                c8.a0 a0Var3 = c8.a0.f1343a;
                u2Var3.o(a0Var3);
                return a0Var3;
            case Logger.DEBUG /* 3 */:
                u2 u2Var4 = (u2) m(cVar, xVar);
                c8.a0 a0Var4 = c8.a0.f1343a;
                u2Var4.o(a0Var4);
                return a0Var4;
            case Logger.INFO /* 4 */:
                u2 u2Var5 = (u2) m(cVar, xVar);
                c8.a0 a0Var5 = c8.a0.f1343a;
                u2Var5.o(a0Var5);
                return a0Var5;
            case 5:
                u2 u2Var6 = (u2) m(cVar, xVar);
                c8.a0 a0Var6 = c8.a0.f1343a;
                u2Var6.o(a0Var6);
                return a0Var6;
            case 6:
                u2 u2Var7 = (u2) m(cVar, xVar);
                c8.a0 a0Var7 = c8.a0.f1343a;
                u2Var7.o(a0Var7);
                return a0Var7;
            default:
                u2 u2Var8 = (u2) m(cVar, xVar);
                c8.a0 a0Var8 = c8.a0.f1343a;
                u2Var8.o(a0Var8);
                return a0Var8;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new u2(this.U, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new u2(this.U, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new u2(this.U, cVar, 2);
            case Logger.DEBUG /* 3 */:
                return new u2(this.U, cVar, 3);
            case Logger.INFO /* 4 */:
                return new u2(this.U, cVar, 4);
            case 5:
                return new u2(this.U, cVar, 5);
            case 6:
                return new u2(this.U, cVar, 6);
            default:
                return new u2(this.U, cVar, 7);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        q1 q1Var = this.U;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                q1Var.a();
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                q1Var.d();
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                i8.a aVar3 = i8.a.P;
                za.b.H(obj);
                q1Var.d();
                return a0Var;
            case Logger.DEBUG /* 3 */:
                i8.a aVar4 = i8.a.P;
                za.b.H(obj);
                q1Var.a();
                return a0Var;
            case Logger.INFO /* 4 */:
                i8.a aVar5 = i8.a.P;
                za.b.H(obj);
                q1Var.d();
                return a0Var;
            case 5:
                i8.a aVar6 = i8.a.P;
                za.b.H(obj);
                q1Var.d();
                return a0Var;
            case 6:
                i8.a aVar7 = i8.a.P;
                za.b.H(obj);
                q1Var.a();
                return a0Var;
            default:
                i8.a aVar8 = i8.a.P;
                za.b.H(obj);
                q1Var.d();
                return a0Var;
        }
    }
}
