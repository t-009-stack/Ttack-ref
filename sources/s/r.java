package s;

import com.github.luben.zstd.BuildConfig;
import f0.g2;
import f0.s2;
import f0.u2;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ b0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ g2 S;
    public final /* synthetic */ u2 T;
    public final /* synthetic */ f0.l U;
    public final /* synthetic */ List V;

    public /* synthetic */ r(b0 b0Var, String str, g2 g2Var, u2 u2Var, f0.l lVar, List list, int i10) {
        this.P = i10;
        this.Q = b0Var;
        this.R = str;
        this.S = g2Var;
        this.T = u2Var;
        this.U = lVar;
        this.V = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                b0 b0Var = this.Q;
                String str = this.R;
                g2 g2Var = this.S;
                u2 u2Var = this.T;
                f0.l lVar = this.U;
                List list = this.V;
                b0Var.getClass();
                b0Var.w("Use case " + str + " UPDATED", null);
                b0Var.P.I(str, g2Var, u2Var, lVar, list);
                b0Var.M();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                b0 b0Var2 = this.Q;
                String str2 = this.R;
                g2 g2Var2 = this.S;
                u2 u2Var2 = this.T;
                f0.l lVar2 = this.U;
                List list2 = this.V;
                b0Var2.w("Use case " + str2 + " ACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) b0Var2.P.R;
                s2 s2Var = (s2) linkedHashMap.get(str2);
                if (s2Var == null) {
                    s2Var = new s2(g2Var2, u2Var2, lVar2, list2);
                    linkedHashMap.put(str2, s2Var);
                }
                s2Var.f3283f = true;
                b0Var2.P.I(str2, g2Var2, u2Var2, lVar2, list2);
                b0Var2.M();
                return;
            default:
                b0 b0Var3 = this.Q;
                String str3 = this.R;
                g2 g2Var3 = this.S;
                u2 u2Var3 = this.T;
                f0.l lVar3 = this.U;
                List list3 = this.V;
                b0Var3.w("Use case " + str3 + " RESET", null);
                b0Var3.P.I(str3, g2Var3, u2Var3, lVar3, list3);
                b0Var3.s();
                b0Var3.F();
                b0Var3.M();
                if (b0Var3.A0 == 10) {
                    b0Var3.E();
                    return;
                }
                return;
        }
    }
}
