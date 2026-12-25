package f1;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final m2.e f3319a;

    public a(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f3319a = new m2.e(new n1.k[16]);
                return;
            default:
                this.f3319a = new m2.e(new g[16]);
                return;
        }
    }

    public void a(CancellationException cancellationException) {
        m2.e eVar = this.f3319a;
        int i10 = eVar.R;
        d9.j[] jVarArr = new d9.j[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jVarArr[i11] = ((g) eVar.P[i11]).f3363b;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            jVarArr[i12].t(cancellationException);
        }
        if (eVar.R == 0) {
            return;
        }
        i1.b.c("uncancelled requests present");
    }

    public void b() {
        m2.e eVar = this.f3319a;
        x8.d T = f2.e.T(0, eVar.R);
        int i10 = T.P;
        int i11 = T.Q;
        if (i10 <= i11) {
            while (true) {
                ((g) eVar.P[i10]).f3363b.q(c8.a0.f1343a);
                if (i10 == i11) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        eVar.g();
    }
}
