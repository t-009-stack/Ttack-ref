package x1;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.zl;
import v3.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class b implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ f Q;
    public final /* synthetic */ z1.e R;

    public /* synthetic */ b(f fVar, z1.e eVar, int i10) {
        this.P = i10;
        this.Q = fVar;
        this.R = eVar;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                f fVar = this.Q;
                a aVar = fVar.f9241f;
                jp jpVar = new jp(24, this.R);
                a9.l lVar = new a9.l();
                fVar.e.c("dataBuilder", aVar, new zl(24, lVar, jpVar));
                Object obj = lVar.Q;
                if (obj != null) {
                    return (v1.c) obj;
                }
                s8.j.k("result");
                throw null;
            case BuildConfig.VERSION_CODE /* 1 */:
                f fVar2 = this.Q;
                a aVar2 = fVar2.f9242g;
                b bVar = new b(fVar2, this.R, 2);
                a9.l lVar2 = new a9.l();
                fVar2.e.c("positioner", aVar2, new zl(24, lVar2, bVar));
                Object obj2 = lVar2.Q;
                if (obj2 != null) {
                    return (e3.c) obj2;
                }
                s8.j.k("result");
                throw null;
            default:
                Object a10 = this.Q.f9239c.a();
                if (!((u) a10).F()) {
                    a10 = null;
                }
                u uVar = (u) a10;
                if (uVar == null) {
                    return e3.c.e;
                }
                return this.R.N(uVar).j(uVar.N(0L));
        }
    }
}
