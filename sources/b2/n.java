package b2;

import a8.e0;
import a8.j0;
import android.hardware.Sensor;
import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.hl;
import com.oxprobabillity.hardtack.il;
import com.oxprobabillity.hardtack.np;
import com.oxprobabillity.hardtack.ok;
import com.oxprobabillity.hardtack.pl;
import com.oxprobabillity.hardtack.rc;
import com.oxprobabillity.hardtack.t3;
import com.oxprobabillity.hardtack.tk;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;
import y7.o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Object obj, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                n nVar = (n) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                nVar.o(a0Var);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                n nVar2 = (n) m(cVar, xVar);
                c8.a0 a0Var2 = c8.a0.f1343a;
                nVar2.o(a0Var2);
                return a0Var2;
            case Logger.DEBUG /* 3 */:
                n nVar3 = (n) m(cVar, xVar);
                c8.a0 a0Var3 = c8.a0.f1343a;
                nVar3.o(a0Var3);
                return a0Var3;
            case Logger.INFO /* 4 */:
                n nVar4 = (n) m(cVar, xVar);
                c8.a0 a0Var4 = c8.a0.f1343a;
                nVar4.o(a0Var4);
                return a0Var4;
            case 5:
                n nVar5 = (n) m(cVar, xVar);
                c8.a0 a0Var5 = c8.a0.f1343a;
                nVar5.o(a0Var5);
                return a0Var5;
            case 6:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case 7:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case 8:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case j1.d.f4947d /* 9 */:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case j1.d.f4948f /* 10 */:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case 11:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case 12:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case 13:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case 14:
                return ((n) m(cVar, xVar)).o(c8.a0.f1343a);
            case j1.d.f4950h /* 15 */:
                n nVar6 = (n) m(cVar, xVar);
                c8.a0 a0Var6 = c8.a0.f1343a;
                nVar6.o(a0Var6);
                return a0Var6;
            default:
                n nVar7 = (n) m(cVar, xVar);
                c8.a0 a0Var7 = c8.a0.f1343a;
                nVar7.o(a0Var7);
                return a0Var7;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                n nVar = new n((o) this.V, cVar, 0);
                nVar.U = obj;
                return nVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                return new n((j0) this.U, (String) this.V, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new n((j0) this.U, (e0) this.V, cVar, 2);
            case Logger.DEBUG /* 3 */:
                return new n((j0) this.U, (z7.o) this.V, cVar, 3);
            case Logger.INFO /* 4 */:
                return new n((tk) this.U, (d3.v) this.V, cVar, 4);
            case 5:
                n nVar2 = new n((Uri) this.V, cVar, 5);
                nVar2.U = obj;
                return nVar2;
            case 6:
                return new n((String) this.U, (String) this.V, cVar, 6);
            case 7:
                n nVar3 = new n((File) this.V, cVar, 7);
                nVar3.U = obj;
                return nVar3;
            case 8:
                return new n((rc) this.U, (ArrayList) this.V, cVar, 8);
            case j1.d.f4947d /* 9 */:
                n nVar4 = new n((y7.r) this.V, cVar, 9);
                nVar4.U = obj;
                return nVar4;
            case j1.d.f4948f /* 10 */:
                return new n((List) this.U, (o1) this.V, cVar, 10);
            case 11:
                n nVar5 = new n((String) this.V, cVar, 11);
                nVar5.U = obj;
                return nVar5;
            case 12:
                return new n((t3) this.U, (np) this.V, cVar, 12);
            case 13:
                n nVar6 = new n((ok) this.V, cVar, 13);
                nVar6.U = obj;
                return nVar6;
            case 14:
                return new n((pl) this.U, (il) this.V, cVar, 14);
            case j1.d.f4950h /* 15 */:
                return new n((Sensor) this.U, (hl) this.V, cVar, 15);
            default:
                return new n((hl) this.U, (y7.u) this.V, cVar, 16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x039f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0755  */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.util.Map, java.lang.Object] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 2560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.n.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Object obj, Object obj2, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = obj;
        this.V = obj2;
    }
}
