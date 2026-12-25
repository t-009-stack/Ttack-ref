package ba;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.ab;
import com.oxprobabillity.hardtack.ag;
import com.oxprobabillity.hardtack.id;
import com.oxprobabillity.hardtack.mg;
import com.oxprobabillity.hardtack.ni;
import com.oxprobabillity.hardtack.rd;
import com.oxprobabillity.hardtack.s1;
import java.io.IOException;
import java.util.List;
import k2.z0;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements r8.a {
    public final /* synthetic */ int P;
    public final Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ k(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj = this.R;
        Object obj2 = this.Q;
        switch (i10) {
            case 0:
                p pVar = (p) obj;
                t tVar = (t) obj2;
                try {
                    if (!tVar.c(true, this)) {
                        throw new IOException("Required SETTINGS preface not received");
                    }
                    do {
                    } while (tVar.c(false, this));
                    pVar.c(1, 9, null);
                } catch (IOException e) {
                    pVar.c(2, 2, e);
                } catch (Throwable th) {
                    pVar.c(3, 3, null);
                    v9.b.d(tVar);
                    throw th;
                }
                v9.b.d(tVar);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((ag) obj2).f1449a.g(new mg(((s1) ((List) obj).get(0)).f2160b));
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                ((ag) obj2).f1449a.g(((ab) obj).b());
                return a0Var;
            case Logger.DEBUG /* 3 */:
                ((z0) obj).setValue((ab) obj2);
                return a0Var;
            case Logger.INFO /* 4 */:
                ((r8.a) obj2).a();
                rd rdVar = rd.f2111a;
                ni niVar = (ni) obj;
                rd.s(niVar);
                id idVar = rd.f2112b;
                if (idVar != null) {
                    id.e(idVar, niVar.f1958d);
                }
                return a0Var;
            default:
                ((r8.a) obj2).a();
                rd rdVar2 = rd.f2111a;
                rd.o(BuildConfig.FLAVOR);
                rd.t((y7.f) obj);
                return a0Var;
        }
    }

    public k(r8.a aVar, ni niVar) {
        this.P = 4;
        rd rdVar = rd.f2111a;
        this.Q = aVar;
        this.R = niVar;
    }

    public k(r8.a aVar, y7.f fVar) {
        this.P = 5;
        rd rdVar = rd.f2111a;
        this.Q = aVar;
        this.R = fVar;
    }

    public k(p pVar, t tVar) {
        this.P = 0;
        this.R = pVar;
        this.Q = tVar;
    }
}
