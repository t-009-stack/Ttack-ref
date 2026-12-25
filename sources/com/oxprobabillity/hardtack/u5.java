package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u5 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f2230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2231b;

    public u5(float f10, int i10) {
        this.f2230a = f10;
        this.f2231b = i10;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        boolean z3;
        s8.j.f("$this$Layout", p0Var);
        s8.j.f("items", list);
        final int P = p0Var.P(this.f2230a);
        int h6 = u4.a.h(j7);
        int i10 = this.f2231b;
        final int max = Math.max(0, (h6 - ((i10 - 1) * P)) / i10);
        ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((v3.m0) it.next()).f(max)));
        }
        ArrayList b02 = d8.o.b0(arrayList, i10);
        final ArrayList arrayList2 = new ArrayList(d8.p.T(b02, 10));
        int size = b02.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = b02.get(i11);
            i11++;
            arrayList2.add(Integer.valueOf(((Number) d8.o.r0((List) obj)).intValue()));
        }
        final ArrayList arrayList3 = new ArrayList(d8.p.T(list, 10));
        Iterator it2 = list.iterator();
        int i12 = 0;
        while (true) {
            boolean z10 = true;
            if (it2.hasNext()) {
                Object next = it2.next();
                int i13 = i12 + 1;
                if (i12 >= 0) {
                    v3.m0 m0Var = (v3.m0) next;
                    int intValue = ((Number) arrayList2.get(i12 / i10)).intValue();
                    if (max >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (intValue < 0) {
                        z10 = false;
                    }
                    if (!(z10 & z3)) {
                        u4.i.a("width and height must be >= 0");
                    }
                    arrayList3.add(m0Var.e(u4.b.h(max, max, intValue, intValue)));
                    i12 = i13;
                } else {
                    z.c.P();
                    throw null;
                }
            } else {
                int h10 = u4.a.h(j7);
                int size2 = arrayList2.size();
                int i14 = 0;
                int i15 = 0;
                while (i15 < size2) {
                    Object obj2 = arrayList2.get(i15);
                    i15++;
                    i14 += ((Number) obj2).intValue();
                }
                int max2 = (Math.max(0, arrayList2.size() - 1) * P) + i14;
                final int i16 = this.f2231b;
                return p0Var.x0(h10, max2, d8.w.P, new r8.c() { // from class: com.oxprobabillity.hardtack.t5
                    @Override // r8.c
                    public final Object g(Object obj3) {
                        int i17;
                        v3.b1 b1Var = (v3.b1) obj3;
                        s8.j.f("$this$layout", b1Var);
                        ArrayList arrayList4 = arrayList2;
                        int size3 = arrayList4.size();
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i20 < size3) {
                            Object obj4 = arrayList4.get(i20);
                            i20++;
                            int i21 = i18 + 1;
                            if (i18 >= 0) {
                                int intValue2 = ((Number) obj4).intValue();
                                int i22 = 0;
                                while (true) {
                                    int i23 = i16;
                                    i17 = P;
                                    if (i22 < i23) {
                                        v3.c1 c1Var = (v3.c1) d8.o.k0(arrayList3, (i23 * i18) + i22);
                                        if (c1Var != null) {
                                            v3.b1.l(b1Var, c1Var, (max + i17) * i22, i19);
                                        }
                                        i22++;
                                    }
                                }
                                i19 += intValue2 + i17;
                                i18 = i21;
                            } else {
                                z.c.P();
                                throw null;
                            }
                        }
                        return c8.a0.f1343a;
                    }
                });
            }
        }
    }
}
