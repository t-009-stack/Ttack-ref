package h2;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v7 implements v3.n0 {

    /* renamed from: b, reason: collision with root package name */
    public static final v7 f4412b = new v7(0);

    /* renamed from: c, reason: collision with root package name */
    public static final v7 f4413c = new v7(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4414a;

    public /* synthetic */ v7(int i10) {
        this.f4414a = i10;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        switch (this.f4414a) {
            case 0:
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    v3.m0 m0Var = (v3.m0) list.get(i10);
                    if (s8.j.b(v3.x.i(m0Var), "Spacer")) {
                        final v3.c1 e = m0Var.e(u4.a.a(j7, 0, p0Var.P(j2.a0.f5110o), 0, 0, 12));
                        ArrayList arrayList = new ArrayList(list.size());
                        int size2 = list.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            Object obj = list.get(i11);
                            if (!s8.j.b(v3.x.i((v3.m0) obj), "Spacer")) {
                                arrayList.add(obj);
                            }
                        }
                        final ArrayList arrayList2 = new ArrayList(arrayList.size());
                        int size3 = arrayList.size();
                        for (int i12 = 0; i12 < size3; i12++) {
                            arrayList2.add(((v3.m0) arrayList.get(i12)).e(u4.a.a(j7, 0, u4.a.h(j7) / 2, 0, 0, 12)));
                        }
                        final int i13 = 0;
                        return p0Var.x0(u4.a.h(j7), u4.a.g(j7), d8.w.P, new r8.c() { // from class: h2.u7
                            @Override // r8.c
                            public final Object g(Object obj2) {
                                v3.b1 b1Var = (v3.b1) obj2;
                                switch (i13) {
                                    case 0:
                                        ArrayList arrayList3 = arrayList2;
                                        b1Var.g((v3.c1) arrayList3.get(0), 0, 0, 0.0f);
                                        b1Var.g((v3.c1) arrayList3.get(1), ((v3.c1) arrayList3.get(0)).P, 0, 0.0f);
                                        int i14 = ((v3.c1) arrayList3.get(0)).P;
                                        v3.c1 c1Var = e;
                                        b1Var.g(c1Var, i14 - (c1Var.P / 2), 0, 0.0f);
                                        break;
                                    default:
                                        ArrayList arrayList4 = arrayList2;
                                        b1Var.g((v3.c1) arrayList4.get(0), 0, 0, 0.0f);
                                        b1Var.g((v3.c1) arrayList4.get(1), 0, ((v3.c1) arrayList4.get(0)).Q, 0.0f);
                                        int i15 = ((v3.c1) arrayList4.get(0)).Q;
                                        v3.c1 c1Var2 = e;
                                        b1Var.g(c1Var2, 0, i15 - (c1Var2.Q / 2), 0.0f);
                                        break;
                                }
                                return c8.a0.f1343a;
                            }
                        });
                    }
                }
                w4.a.b("Collection contains no element matching the predicate.");
                throw new RuntimeException();
            default:
                int size4 = list.size();
                for (int i14 = 0; i14 < size4; i14++) {
                    v3.m0 m0Var2 = (v3.m0) list.get(i14);
                    if (s8.j.b(v3.x.i(m0Var2), "Spacer")) {
                        final v3.c1 e10 = m0Var2.e(u4.a.a(j7, 0, 0, 0, p0Var.P(j2.a0.f5110o), 3));
                        ArrayList arrayList3 = new ArrayList(list.size());
                        int size5 = list.size();
                        for (int i15 = 0; i15 < size5; i15++) {
                            Object obj2 = list.get(i15);
                            if (!s8.j.b(v3.x.i((v3.m0) obj2), "Spacer")) {
                                arrayList3.add(obj2);
                            }
                        }
                        final ArrayList arrayList4 = new ArrayList(arrayList3.size());
                        int size6 = arrayList3.size();
                        for (int i16 = 0; i16 < size6; i16++) {
                            arrayList4.add(((v3.m0) arrayList3.get(i16)).e(u4.a.a(j7, 0, 0, 0, u4.a.g(j7) / 2, 3)));
                        }
                        final int i17 = 1;
                        return p0Var.x0(u4.a.h(j7), u4.a.g(j7), d8.w.P, new r8.c() { // from class: h2.u7
                            @Override // r8.c
                            public final Object g(Object obj22) {
                                v3.b1 b1Var = (v3.b1) obj22;
                                switch (i17) {
                                    case 0:
                                        ArrayList arrayList32 = arrayList4;
                                        b1Var.g((v3.c1) arrayList32.get(0), 0, 0, 0.0f);
                                        b1Var.g((v3.c1) arrayList32.get(1), ((v3.c1) arrayList32.get(0)).P, 0, 0.0f);
                                        int i142 = ((v3.c1) arrayList32.get(0)).P;
                                        v3.c1 c1Var = e10;
                                        b1Var.g(c1Var, i142 - (c1Var.P / 2), 0, 0.0f);
                                        break;
                                    default:
                                        ArrayList arrayList42 = arrayList4;
                                        b1Var.g((v3.c1) arrayList42.get(0), 0, 0, 0.0f);
                                        b1Var.g((v3.c1) arrayList42.get(1), 0, ((v3.c1) arrayList42.get(0)).Q, 0.0f);
                                        int i152 = ((v3.c1) arrayList42.get(0)).Q;
                                        v3.c1 c1Var2 = e10;
                                        b1Var.g(c1Var2, 0, i152 - (c1Var2.Q / 2), 0.0f);
                                        break;
                                }
                                return c8.a0.f1343a;
                            }
                        });
                    }
                }
                w4.a.b("Collection contains no element matching the predicate.");
                throw new RuntimeException();
        }
    }
}
