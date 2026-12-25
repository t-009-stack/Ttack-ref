package d2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p1 extends j8.i implements r8.c {
    public final /* synthetic */ int T;
    public final /* synthetic */ v1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(v1 v1Var, h8.c cVar, int i10) {
        super(1, cVar);
        this.T = i10;
        this.U = v1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        h8.c cVar = (h8.c) obj;
        switch (this.T) {
            case 0:
                p1 p1Var = new p1(this.U, cVar, 0);
                c8.a0 a0Var = c8.a0.f1343a;
                p1Var.o(a0Var);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                p1 p1Var2 = new p1(this.U, cVar, 1);
                c8.a0 a0Var2 = c8.a0.f1343a;
                p1Var2.o(a0Var2);
                return a0Var2;
            case Logger.VERBOSE /* 2 */:
                p1 p1Var3 = new p1(this.U, cVar, 2);
                c8.a0 a0Var3 = c8.a0.f1343a;
                p1Var3.o(a0Var3);
                return a0Var3;
            default:
                p1 p1Var4 = new p1(this.U, cVar, 3);
                c8.a0 a0Var4 = c8.a0.f1343a;
                p1Var4.o(a0Var4);
                return a0Var4;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        v1 v1Var = this.U;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                v1Var.A = false;
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                v1Var.f();
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                i8.a aVar3 = i8.a.P;
                za.b.H(obj);
                v1Var.d(v1Var.A);
                return a0Var;
            default:
                i8.a aVar4 = i8.a.P;
                za.b.H(obj);
                v1Var.p();
                return a0Var;
        }
    }
}
