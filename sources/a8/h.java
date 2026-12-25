package a8;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ ArrayList Q;

    public /* synthetic */ h(int i10, ArrayList arrayList) {
        this.P = i10;
        this.Q = arrayList;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        switch (this.P) {
            case 0:
                if (((Integer) obj).intValue() <= this.Q.size()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                return (b) this.Q.get(((Integer) obj).intValue() - 1);
            case Logger.VERBOSE /* 2 */:
                v3.b1 b1Var = (v3.b1) obj;
                ArrayList arrayList = this.Q;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    b1Var.g((v3.c1) arrayList.get(i10), 0, 0, 0.0f);
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                v3.b1 b1Var2 = (v3.b1) obj;
                ArrayList arrayList2 = this.Q;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    o1.f fVar = (o1.f) arrayList2.get(i11);
                    List list = fVar.f6978b;
                    boolean z10 = fVar.f6982g;
                    if (fVar.f6986k == Integer.MIN_VALUE) {
                        i1.b.a("position() should be called first");
                    }
                    int size3 = list.size();
                    for (int i12 = 0; i12 < size3; i12++) {
                        v3.c1 c1Var = (v3.c1) list.get(i12);
                        int[] iArr = fVar.f6984i;
                        int i13 = i12 * 2;
                        long c10 = u4.j.c((iArr[i13] << 32) | (iArr[i13 + 1] & 4294967295L), fVar.f6979c);
                        if (z10) {
                            v3.b1.t(b1Var2, c1Var, c10);
                        } else {
                            v3.b1.n(b1Var2, c1Var, c10);
                        }
                    }
                }
                return c8.a0.f1343a;
            default:
                v3.b1 b1Var3 = (v3.b1) obj;
                ArrayList arrayList3 = this.Q;
                int size4 = arrayList3.size();
                for (int i14 = 0; i14 < size4; i14++) {
                    v3.b1.l(b1Var3, (v3.c1) arrayList3.get(i14), 0, 0);
                }
                return c8.a0.f1343a;
        }
    }
}
