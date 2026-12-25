package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e7 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    public /* synthetic */ e7(int i10, boolean z3) {
        this.P = i10;
        this.Q = z3;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        boolean z3 = this.Q;
        switch (i10) {
            case 0:
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                uk.f2252a.getClass();
                uk.f2271u.E(uk.f2253b[18], Boolean.valueOf(!z3));
                return a0Var;
            default:
                int i11 = 0;
                if (z3) {
                    b8 b8Var = b8.f1465a;
                    List k10 = b8.k();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : k10) {
                        if (((o7) obj).f1980b == n7.Q) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    while (i11 < size) {
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        b8 b8Var2 = b8.f1465a;
                        String str = ((o7) obj2).f1979a.f1994a;
                        s8.j.f("id", str);
                        b8.y(str);
                        b8.f(str, new s4(19));
                        b8.v();
                        b8.r();
                    }
                } else {
                    b8 b8Var3 = b8.f1465a;
                    List k11 = b8.k();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : k11) {
                        n7 n7Var = ((o7) obj3).f1980b;
                        if (n7Var == n7.R || n7Var == n7.T) {
                            arrayList2.add(obj3);
                        }
                    }
                    int size2 = arrayList2.size();
                    while (i11 < size2) {
                        Object obj4 = arrayList2.get(i11);
                        i11++;
                        b8 b8Var4 = b8.f1465a;
                        b8.u(((o7) obj4).f1979a.f1994a);
                    }
                }
                return a0Var;
        }
    }
}
