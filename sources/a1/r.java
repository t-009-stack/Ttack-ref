package a1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final y f73a;

    public r(y yVar) {
        this.f73a = yVar;
    }

    @Override // v3.n0
    public final int a(v3.p pVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((v3.m0) list.get(0)).f(i10));
            int v10 = z.c.v(list);
            int i11 = 1;
            if (1 <= v10) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((v3.m0) list.get(i11)).f(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == v10) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf == null) {
            return 0;
        }
        return valueOf.intValue();
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        v3.c1 c1Var;
        int i10;
        v3.c1 c1Var2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int size = list.size();
        v3.c1[] c1VarArr = new v3.c1[size];
        int size2 = list.size();
        long j9 = 0;
        int i17 = 0;
        while (true) {
            c1Var = null;
            t tVar = null;
            i10 = 1;
            if (i17 >= size2) {
                break;
            }
            v3.m0 m0Var = (v3.m0) list.get(i17);
            Object i18 = m0Var.i();
            if (i18 instanceof t) {
                tVar = (t) i18;
            }
            if (tVar != null && ((Boolean) tVar.f79a.getValue()).booleanValue()) {
                c1VarArr[i17] = m0Var.e(j7);
                j9 = (r7.Q & 4294967295L) | (r7.P << 32);
            }
            i17++;
        }
        int size3 = list.size();
        for (int i19 = 0; i19 < size3; i19++) {
            v3.m0 m0Var2 = (v3.m0) list.get(i19);
            if (c1VarArr[i19] == null) {
                c1VarArr[i19] = m0Var2.e(j7);
            }
        }
        if (p0Var.o()) {
            i13 = (int) (j9 >> 32);
        } else {
            if (size == 0) {
                c1Var2 = null;
            } else {
                c1Var2 = c1VarArr[0];
                int i20 = size - 1;
                if (i20 != 0) {
                    if (c1Var2 != null) {
                        i11 = c1Var2.P;
                    } else {
                        i11 = 0;
                    }
                    if (1 <= i20) {
                        int i21 = 1;
                        while (true) {
                            v3.c1 c1Var3 = c1VarArr[i21];
                            if (c1Var3 != null) {
                                i12 = c1Var3.P;
                            } else {
                                i12 = 0;
                            }
                            if (i11 < i12) {
                                c1Var2 = c1Var3;
                                i11 = i12;
                            }
                            if (i21 == i20) {
                                break;
                            }
                            i21++;
                        }
                    }
                }
            }
            if (c1Var2 != null) {
                i13 = c1Var2.P;
            } else {
                i13 = 0;
            }
        }
        if (p0Var.o()) {
            i14 = (int) (j9 & 4294967295L);
        } else {
            if (size != 0) {
                c1Var = c1VarArr[0];
                int i22 = size - 1;
                if (i22 != 0) {
                    if (c1Var != null) {
                        i15 = c1Var.Q;
                    } else {
                        i15 = 0;
                    }
                    if (1 <= i22) {
                        while (true) {
                            v3.c1 c1Var4 = c1VarArr[i10];
                            if (c1Var4 != null) {
                                i16 = c1Var4.Q;
                            } else {
                                i16 = 0;
                            }
                            if (i15 < i16) {
                                c1Var = c1Var4;
                                i15 = i16;
                            }
                            if (i10 == i22) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
            if (c1Var != null) {
                i14 = c1Var.Q;
            } else {
                i14 = 0;
            }
        }
        if (!p0Var.o()) {
            this.f73a.f100b.setValue(new u4.l((i13 << 32) | (i14 & 4294967295L)));
        }
        return p0Var.x0(i13, i14, d8.w.P, new q(c1VarArr, this, i13, i14));
    }

    @Override // v3.n0
    public final int g(v3.p pVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((v3.m0) list.get(0)).O(i10));
            int v10 = z.c.v(list);
            int i11 = 1;
            if (1 <= v10) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((v3.m0) list.get(i11)).O(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == v10) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf == null) {
            return 0;
        }
        return valueOf.intValue();
    }

    @Override // v3.n0
    public final int h(v3.p pVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((v3.m0) list.get(0)).Z(i10));
            int v10 = z.c.v(list);
            int i11 = 1;
            if (1 <= v10) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((v3.m0) list.get(i11)).Z(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == v10) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf == null) {
            return 0;
        }
        return valueOf.intValue();
    }

    @Override // v3.n0
    public final int i(v3.p pVar, List list, int i10) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((v3.m0) list.get(0)).a0(i10));
            int v10 = z.c.v(list);
            int i11 = 1;
            if (1 <= v10) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((v3.m0) list.get(i11)).a0(i10));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i11 == v10) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (valueOf == null) {
            return 0;
        }
        return valueOf.intValue();
    }
}
