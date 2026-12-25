package a1;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ ArrayList R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i10, ArrayList arrayList) {
        super(1);
        this.Q = i10;
        this.R = arrayList;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                v3.b1 b1Var = (v3.b1) obj;
                ArrayList arrayList = this.R;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    b1Var.g((v3.c1) arrayList.get(i10), 0, 0, 0.0f);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                v3.b1 b1Var2 = (v3.b1) obj;
                ArrayList arrayList2 = this.R;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    v3.b1.m(b1Var2, (v3.c1) arrayList2.get(i11), 0, 0);
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                v3.b1 b1Var3 = (v3.b1) obj;
                ArrayList arrayList3 = this.R;
                int size3 = arrayList3.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    v3.b1.l(b1Var3, (v3.c1) arrayList3.get(i12), 0, 0);
                }
                return c8.a0.f1343a;
            default:
                v3.b1 b1Var4 = (v3.b1) obj;
                ArrayList arrayList4 = this.R;
                int v10 = z.c.v(arrayList4);
                if (v10 >= 0) {
                    int i13 = 0;
                    while (true) {
                        v3.b1.l(b1Var4, (v3.c1) arrayList4.get(i13), 0, 0);
                        if (i13 != v10) {
                            i13++;
                        }
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
