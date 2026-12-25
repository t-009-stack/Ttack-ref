package f0;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e2 implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3164b;

    public /* synthetic */ e2(int i10, Object obj) {
        this.f3163a = i10;
        this.f3164b = obj;
    }

    @Override // f0.d2
    public final void a(g2 g2Var) {
        int i10 = this.f3163a;
        Object obj = this.f3164b;
        switch (i10) {
            case 0:
                ArrayList arrayList = ((f2) obj).f3181n;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    ((d2) obj2).a(g2Var);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                s.b1 b1Var = (s.b1) obj;
                b1Var.f8084c = b1Var.c();
                s.o oVar = (s.o) b1Var.f8086f;
                if (oVar != null) {
                    s.b0 b0Var = oVar.Q;
                    try {
                        if (((Boolean) f2.a.o(new s.o(b0Var, 3)).Q.get()).booleanValue()) {
                            s.b1 b1Var2 = b0Var.f8072p0;
                            g2 g2Var2 = (g2) b1Var2.f8084c;
                            s.a1 a1Var = (s.a1) b1Var2.f8085d;
                            l lVar = null;
                            b0Var.R.execute(new s.r(b0Var, s.b0.z(b1Var2), g2Var2, a1Var, lVar, Collections.singletonList(w2.U), 2));
                            return;
                        }
                        return;
                    } catch (InterruptedException | ExecutionException e) {
                        throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e);
                    }
                }
                return;
            case Logger.VERBOSE /* 2 */:
                z.r0 r0Var = (z.r0) obj;
                if (r0Var.c() != null) {
                    e0.j jVar = r0Var.f10541v;
                    jVar.getClass();
                    f2.a.e();
                    jVar.S = true;
                    r0Var.C(true);
                    String e10 = r0Var.e();
                    c1 c1Var = (c1) r0Var.f10525g;
                    l lVar2 = r0Var.f10526h;
                    lVar2.getClass();
                    b2 D = r0Var.D(e10, c1Var, lVar2);
                    r0Var.f10539t = D;
                    Object[] objArr = {D.c()};
                    ArrayList arrayList2 = new ArrayList(1);
                    Object obj3 = objArr[0];
                    Objects.requireNonNull(obj3);
                    arrayList2.add(obj3);
                    r0Var.B(Collections.unmodifiableList(arrayList2));
                    r0Var.o();
                    e0.j jVar2 = r0Var.f10541v;
                    jVar2.getClass();
                    f2.a.e();
                    jVar2.S = false;
                    jVar2.b();
                    return;
                }
                return;
            default:
                z.e1 e1Var = (z.e1) obj;
                if (e1Var.c() != null) {
                    e1Var.E((u1) e1Var.f10525g, e1Var.f10526h);
                    e1Var.o();
                    return;
                }
                return;
        }
    }
}
