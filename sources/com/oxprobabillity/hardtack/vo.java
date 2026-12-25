package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class vo {

    /* renamed from: a, reason: collision with root package name */
    public static final List f2319a = z.c.K(new c8.j(5, "cross.fill"), new c8.j(15, "drop.fill"), new c8.j(33, "house.fill"));

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f2320b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f2321c;

    static {
        ArrayList arrayList = new ArrayList(49);
        for (int i10 = 0; i10 < 49; i10++) {
            arrayList.add(new ArrayList());
        }
        f2321c = arrayList;
        k7 k7Var = new k7(11L);
        for (int i11 = 0; i11 < 7; i11++) {
            for (int i12 = 0; i12 < 7; i12++) {
                double a10 = (((k7Var.a() - 0.5d) * 0.42d) + (i12 + 0.5d)) / 7;
                double a11 = (k7Var.a() - 0.5d) * 0.42d;
                f2320b.add(new e3.b((Float.floatToRawIntBits((float) ((a11 + (i11 + 0.5d)) / r6)) & 4294967295L) | (Float.floatToRawIntBits((float) a10) << 32)));
            }
        }
        for (int i13 = 0; i13 < 7; i13++) {
            int i14 = 0;
            while (i14 < 7) {
                int i15 = (i13 * 7) + i14;
                int i16 = i14 + 1;
                if (i16 < 7 && k7Var.a() > 0.1d) {
                    ArrayList arrayList2 = f2321c;
                    int i17 = i15 + 1;
                    ((Collection) arrayList2.get(i15)).add(Integer.valueOf(i17));
                    ((Collection) arrayList2.get(i17)).add(Integer.valueOf(i15));
                }
                if (i13 + 1 < 7) {
                    if (i13 == 2) {
                        if (i14 != 1 && i14 != 5) {
                        }
                        ArrayList arrayList3 = f2321c;
                        int i18 = i15 + 7;
                        ((Collection) arrayList3.get(i15)).add(Integer.valueOf(i18));
                        ((Collection) arrayList3.get(i18)).add(Integer.valueOf(i15));
                    } else {
                        if (k7Var.a() <= 0.16d) {
                        }
                        ArrayList arrayList32 = f2321c;
                        int i182 = i15 + 7;
                        ((Collection) arrayList32.get(i15)).add(Integer.valueOf(i182));
                        ((Collection) arrayList32.get(i182)).add(Integer.valueOf(i15));
                    }
                }
                i14 = i16;
            }
        }
    }

    public static double a(int i10, int i11) {
        ArrayList arrayList = f2320b;
        Object obj = arrayList.get(i10);
        s8.j.e("get(...)", obj);
        float intBitsToFloat = Float.intBitsToFloat((int) (((e3.b) obj).f3041a >> 32));
        Object obj2 = arrayList.get(i11);
        s8.j.e("get(...)", obj2);
        double intBitsToFloat2 = intBitsToFloat - Float.intBitsToFloat((int) (((e3.b) obj2).f3041a >> 32));
        Object obj3 = arrayList.get(i10);
        s8.j.e("get(...)", obj3);
        float intBitsToFloat3 = Float.intBitsToFloat((int) (((e3.b) obj3).f3041a & 4294967295L));
        s8.j.e("get(...)", arrayList.get(i11));
        return Math.hypot(intBitsToFloat2, intBitsToFloat3 - Float.intBitsToFloat((int) (((e3.b) r10).f3041a & 4294967295L)));
    }
}
