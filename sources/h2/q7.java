package h2;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q7 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f4330a;

    public q7(float f10) {
        this.f4330a = f10;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, final long j7) {
        v3.c1 c1Var;
        Object obj;
        Object obj2;
        v3.c1 c1Var2;
        final float g5 = u4.a.g(j7) * this.f4330a;
        int i10 = 0;
        long a10 = u4.a.a(j7, 0, 0, 0, 0, 10);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj3 = list.get(i11);
            v3.m0 m0Var = (v3.m0) obj3;
            if (v3.x.i(m0Var) != h3.P && v3.x.i(m0Var) != h3.Q) {
                arrayList.add(obj3);
            }
        }
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            arrayList2.add(((v3.m0) arrayList.get(i12)).e(a10));
        }
        int size3 = list.size();
        int i13 = 0;
        while (true) {
            c1Var = null;
            if (i13 < size3) {
                obj = list.get(i13);
                if (v3.x.i((v3.m0) obj) == h3.P) {
                    break;
                }
                i13++;
            } else {
                obj = null;
                break;
            }
        }
        v3.m0 m0Var2 = (v3.m0) obj;
        int size4 = list.size();
        while (true) {
            if (i10 < size4) {
                obj2 = list.get(i10);
                if (v3.x.i((v3.m0) obj2) == h3.Q) {
                    break;
                }
                i10++;
            } else {
                obj2 = null;
                break;
            }
        }
        v3.m0 m0Var3 = (v3.m0) obj2;
        final float size5 = 6.2831855f / arrayList2.size();
        if (m0Var2 != null) {
            c1Var2 = m0Var2.e(a10);
        } else {
            c1Var2 = null;
        }
        if (m0Var3 != null) {
            c1Var = m0Var3.e(a10);
        }
        final v3.c1 c1Var3 = c1Var;
        final v3.c1 c1Var4 = c1Var2;
        return p0Var.x0(u4.a.j(j7), u4.a.i(j7), d8.w.P, new r8.c() { // from class: h2.p7
            @Override // r8.c
            public final Object g(Object obj4) {
                long j9;
                v3.b1 b1Var = (v3.b1) obj4;
                int i14 = 0;
                v3.c1 c1Var5 = v3.c1.this;
                if (c1Var5 != null) {
                    b1Var.g(c1Var5, 0, 0, 0.0f);
                }
                ArrayList arrayList3 = arrayList2;
                int size6 = arrayList3.size();
                while (true) {
                    j9 = j7;
                    if (i14 >= size6) {
                        break;
                    }
                    v3.c1 c1Var6 = (v3.c1) arrayList3.get(i14);
                    int h6 = (u4.a.h(j9) / 2) - (c1Var6.P / 2);
                    int g10 = (u4.a.g(j9) / 2) - (c1Var6.Q / 2);
                    double d10 = g5;
                    double d11 = (size5 * i14) - 1.5707963267948966d;
                    b1Var.g(c1Var6, u8.b.H((Math.cos(d11) * d10) + h6), u8.b.H((Math.sin(d11) * d10) + g10), 0.0f);
                    i14++;
                    arrayList3 = arrayList3;
                }
                v3.c1 c1Var7 = c1Var3;
                if (c1Var7 != null) {
                    b1Var.g(c1Var7, (u4.a.j(j9) - c1Var7.P) / 2, (u4.a.i(j9) - c1Var7.Q) / 2, 0.0f);
                }
                return c8.a0.f1343a;
            }
        });
    }
}
