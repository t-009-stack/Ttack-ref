package a8;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.ae;
import com.oxprobabillity.hardtack.fe;
import com.oxprobabillity.hardtack.h2;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.jn;
import com.oxprobabillity.hardtack.ka;
import com.oxprobabillity.hardtack.om;
import com.oxprobabillity.hardtack.r9;
import com.oxprobabillity.hardtack.rd;
import com.oxprobabillity.hardtack.rk;
import com.oxprobabillity.hardtack.v9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ v(Object obj, boolean z3, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = z3;
    }

    @Override // r8.a
    public final Object a() {
        r9 r9Var;
        g9.o i10;
        int i11 = 0;
        h8.c cVar = null;
        switch (this.P) {
            case 0:
                boolean z3 = this.Q;
                j0 j0Var = (j0) this.R;
                if (z3) {
                    j0Var.r();
                }
                j0Var.e = null;
                Iterator it = d8.o.H0(j0Var.f228q).iterator();
                while (it.hasNext()) {
                    ((h0) it.next()).f204a.c();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                boolean z10 = this.Q;
                jn jnVar = (jn) this.R;
                if (z10) {
                    rd rdVar = rd.f2111a;
                    rd.v(false);
                    Object obj = rk.f2144b.get(jnVar);
                    s8.j.c(obj);
                    ((om) obj).c();
                } else {
                    ka.a(2);
                    rk.d(jnVar);
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                h2 h2Var = h2.f1698a;
                h2.c((String) this.R, !this.Q);
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                cc.a aVar = (cc.a) this.R;
                boolean z11 = this.Q;
                ArrayList arrayList = (ArrayList) aVar.f1401b;
                ArrayList arrayList2 = new ArrayList(d8.p.T(arrayList, 10));
                int size = arrayList.size();
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    r9 r9Var2 = (r9) obj2;
                    if (z11) {
                        r9Var = (r9) ((LinkedHashMap) aVar.f1403d).get(r9Var2.f2096a);
                    } else {
                        r9Var = null;
                    }
                    arrayList2.add(new v9(r9Var2, r9Var));
                }
                return arrayList2;
            case Logger.INFO /* 4 */:
                boolean z12 = this.Q;
                fe feVar = fe.f1630a;
                y7.g gVar = (y7.g) this.R;
                if (z12) {
                    fe.q();
                    d9.z.r(h7.f1718b, null, null, new ae(fe.j(), cVar, i11), 3);
                } else {
                    s8.j.f("r", gVar);
                    fe.z(gVar, null, true);
                }
                return c8.a0.f1343a;
            case 5:
                boolean z13 = this.Q;
                r8.a aVar2 = (r8.a) this.R;
                if (z13) {
                    aVar2.a();
                }
                return c8.a0.f1343a;
            case 6:
                boolean z14 = this.Q;
                b2.f fVar = (b2.f) this.R;
                c8.a0 a0Var = c8.a0.f1343a;
                if (z14 && (i10 = fVar.i()) != null) {
                    ((g9.t) i10).p(a0Var);
                }
                return a0Var;
            default:
                z7.s sVar = (z7.s) this.R;
                boolean z15 = this.Q;
                if (sVar.f10682k != z15) {
                    sVar.f10682k = z15;
                    if (sVar.f10681j) {
                        sVar.a();
                        sVar.e(true);
                    }
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ v(String str, boolean z3) {
        this.P = 2;
        h2 h2Var = h2.f1698a;
        this.R = str;
        this.Q = z3;
    }

    public /* synthetic */ v(y7.g gVar, boolean z3) {
        this.P = 4;
        fe feVar = fe.f1630a;
        this.Q = z3;
        this.R = gVar;
    }

    public /* synthetic */ v(boolean z3, Object obj, int i10) {
        this.P = i10;
        this.Q = z3;
        this.R = obj;
    }
}
