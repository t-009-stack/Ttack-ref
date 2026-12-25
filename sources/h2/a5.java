package h2;

import com.oxprobabillity.hardtack.xk;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a5 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f4073a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4074b;

    /* renamed from: c, reason: collision with root package name */
    public final z6 f4075c;

    /* renamed from: d, reason: collision with root package name */
    public final i2.c1 f4076d;
    public final j1.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public final float f4077f;

    public a5(r8.c cVar, boolean z3, z6 z6Var, i2.c1 c1Var, j1.j1 j1Var, float f10) {
        this.f4073a = cVar;
        this.f4074b = z3;
        this.f4075c = z6Var;
        this.f4076d = c1Var;
        this.e = j1Var;
        this.f4077f = f10;
    }

    public static final int j(int i10, a5 a5Var, int i11, int i12, v3.c1 c1Var, v3.c1 c1Var2) {
        int i13;
        if (a5Var.f4074b) {
            i12 = Math.round((1 + 0.0f) * ((i11 - c1Var2.Q) / 2.0f));
        }
        int i14 = i10 + i12;
        if (c1Var != null) {
            i13 = c1Var.Q;
        } else {
            i13 = 0;
        }
        return Math.max(i14, i13 / 2);
    }

    @Override // v3.n0
    public final int a(v3.p pVar, List list, int i10) {
        return e(pVar, list, i10, new z4(0));
    }

    public final int b(v3.p pVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j7, float f10) {
        int[] iArr = {i16, i12, i13, f2.e.J(f10, i15, 0)};
        for (int i18 = 0; i18 < 4; i18++) {
            i14 = Math.max(i14, iArr[i18]);
        }
        j1.j1 j1Var = this.e;
        float z3 = pVar.z(j1Var.d());
        return u4.b.f(j7, Math.max(i10, Math.max(i11, u8.b.I(f2.e.I(z3, Math.max(z3, i15 / 2.0f), f10) + i14 + pVar.z(j1Var.a())))) + i17);
    }

    @Override // v3.n0
    public final v3.o0 c(final v3.p0 p0Var, List list, long j7) {
        v3.c1 c1Var;
        Object obj;
        v3.c1 c1Var2;
        int i10;
        int i11;
        Object obj2;
        v3.c1 c1Var3;
        int i12;
        v3.c1 c1Var4;
        int i13;
        int i14;
        Object obj3;
        v3.c1 c1Var5;
        int i15;
        v3.c1 c1Var6;
        int i16;
        int i17;
        Object obj4;
        v3.c1 c1Var7;
        int i18;
        v3.c1 c1Var8;
        int i19;
        int i20;
        Object obj5;
        v3.c1 c1Var9;
        long j9;
        Object obj6;
        int i21;
        int i22;
        Object obj7;
        v3.c1 c1Var10;
        int i23;
        int i24;
        int i25;
        int i26;
        v3.c1 c1Var11;
        int i27;
        a9.l lVar;
        int i28;
        a9.l lVar2;
        v3.c1 c1Var12;
        int i29;
        long j10;
        int i30;
        v3.c1 c1Var13;
        v3.c1 c1Var14;
        int i31;
        v3.c1 c1Var15;
        v3.m0 m0Var;
        a5 a5Var;
        v3.p0 p0Var2;
        v3.c1 c1Var16;
        int i32;
        v3.c1 c1Var17;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        v3.c1 c1Var18;
        int i39;
        int i40;
        int i41;
        a9.l lVar3;
        int i42;
        a5 a5Var2;
        v3.c1 c1Var19;
        v3.c1 c1Var20;
        int i43;
        v3.c1 c1Var21;
        int i44;
        v3.p0 p0Var3;
        float f10;
        int i45;
        int i46;
        List list2 = list;
        float a10 = this.f4076d.a();
        j1.j1 j1Var = this.e;
        int P = p0Var.P(j1Var.a());
        long a11 = u4.a.a(j7, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i47 = 0;
        while (true) {
            c1Var = null;
            if (i47 < size) {
                obj = list2.get(i47);
                if (s8.j.b(v3.x.i((v3.m0) obj), "Leading")) {
                    break;
                }
                i47++;
            } else {
                obj = null;
                break;
            }
        }
        v3.m0 m0Var2 = (v3.m0) obj;
        if (m0Var2 != null) {
            c1Var2 = m0Var2.e(a11);
        } else {
            c1Var2 = null;
        }
        if (c1Var2 != null) {
            i10 = c1Var2.P;
        } else {
            i10 = 0;
        }
        if (c1Var2 != null) {
            i11 = c1Var2.Q;
        } else {
            i11 = 0;
        }
        int max = Math.max(0, i11);
        int size2 = list2.size();
        int i48 = 0;
        while (true) {
            if (i48 < size2) {
                obj2 = list2.get(i48);
                if (s8.j.b(v3.x.i((v3.m0) obj2), "Trailing")) {
                    break;
                }
                i48++;
            } else {
                obj2 = null;
                break;
            }
        }
        v3.m0 m0Var3 = (v3.m0) obj2;
        if (m0Var3 != null) {
            c1Var3 = c1Var2;
            i12 = i10;
            c1Var4 = m0Var3.e(u4.b.j(-i10, 0, 2, a11));
        } else {
            c1Var3 = c1Var2;
            i12 = i10;
            c1Var4 = null;
        }
        if (c1Var4 != null) {
            i13 = c1Var4.P;
        } else {
            i13 = 0;
        }
        int i49 = i12 + i13;
        if (c1Var4 != null) {
            i14 = c1Var4.Q;
        } else {
            i14 = 0;
        }
        int max2 = Math.max(max, i14);
        int size3 = list2.size();
        int i50 = 0;
        while (true) {
            if (i50 < size3) {
                obj3 = list2.get(i50);
                int i51 = size3;
                if (s8.j.b(v3.x.i((v3.m0) obj3), "Prefix")) {
                    break;
                }
                i50++;
                size3 = i51;
            } else {
                obj3 = null;
                break;
            }
        }
        v3.m0 m0Var4 = (v3.m0) obj3;
        if (m0Var4 != null) {
            c1Var5 = c1Var4;
            i15 = i49;
            c1Var6 = m0Var4.e(u4.b.j(-i49, 0, 2, a11));
        } else {
            c1Var5 = c1Var4;
            i15 = i49;
            c1Var6 = null;
        }
        if (c1Var6 != null) {
            i16 = c1Var6.P;
        } else {
            i16 = 0;
        }
        int i52 = i15 + i16;
        if (c1Var6 != null) {
            i17 = c1Var6.Q;
        } else {
            i17 = 0;
        }
        int max3 = Math.max(max2, i17);
        int size4 = list2.size();
        int i53 = 0;
        while (true) {
            if (i53 < size4) {
                obj4 = list2.get(i53);
                int i54 = size4;
                if (s8.j.b(v3.x.i((v3.m0) obj4), "Suffix")) {
                    break;
                }
                i53++;
                size4 = i54;
            } else {
                obj4 = null;
                break;
            }
        }
        v3.m0 m0Var5 = (v3.m0) obj4;
        if (m0Var5 != null) {
            c1Var7 = c1Var6;
            i18 = i52;
            c1Var8 = m0Var5.e(u4.b.j(-i52, 0, 2, a11));
        } else {
            c1Var7 = c1Var6;
            i18 = i52;
            c1Var8 = null;
        }
        if (c1Var8 != null) {
            i19 = c1Var8.P;
        } else {
            i19 = 0;
        }
        int i55 = i18 + i19;
        if (c1Var8 != null) {
            i20 = c1Var8.Q;
        } else {
            i20 = 0;
        }
        int max4 = Math.max(max3, i20);
        int size5 = list2.size();
        int i56 = 0;
        while (true) {
            if (i56 < size5) {
                obj5 = list2.get(i56);
                int i57 = size5;
                if (s8.j.b(v3.x.i((v3.m0) obj5), "Label")) {
                    break;
                }
                i56++;
                size5 = i57;
            } else {
                obj5 = null;
                break;
            }
        }
        v3.m0 m0Var6 = (v3.m0) obj5;
        a9.l lVar4 = new a9.l();
        int P2 = p0Var.P(j1Var.c(p0Var.getLayoutDirection())) + p0Var.P(j1Var.b(p0Var.getLayoutDirection()));
        int i58 = -f2.e.J(a10, i55 + P2, P2);
        int i59 = -P;
        long i60 = u4.b.i(a11, i58, i59);
        if (m0Var6 != null) {
            c1Var9 = m0Var6.e(i60);
        } else {
            c1Var9 = null;
        }
        lVar4.Q = c1Var9;
        if (c1Var9 != null) {
            float f11 = c1Var9.P;
            float f12 = c1Var9.Q;
            j9 = (Float.floatToRawIntBits(f12) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32);
        } else {
            j9 = 0;
        }
        this.f4073a.g(new e3.e(j9));
        int size6 = list2.size();
        int i61 = 0;
        while (true) {
            if (i61 < size6) {
                obj6 = list2.get(i61);
                if (s8.j.b(v3.x.i((v3.m0) obj6), "Supporting")) {
                    break;
                }
                i61++;
            } else {
                obj6 = null;
                break;
            }
        }
        v3.m0 m0Var7 = (v3.m0) obj6;
        if (m0Var7 != null) {
            i21 = m0Var7.a0(u4.a.j(j7));
        } else {
            i21 = 0;
        }
        v3.c1 c1Var22 = (v3.c1) lVar4.Q;
        if (c1Var22 != null) {
            i22 = c1Var22.Q;
        } else {
            i22 = 0;
        }
        int max5 = Math.max(i22 / 2, p0Var.P(j1Var.d()));
        long j11 = j7;
        long i62 = u4.b.i(j11, -i55, (i59 - max5) - i21);
        v3.m0 m0Var8 = m0Var7;
        long a12 = u4.a.a(i62, 0, 0, 0, 0, 11);
        int size7 = list2.size();
        int i63 = 0;
        while (i63 < size7) {
            v3.m0 m0Var9 = m0Var8;
            v3.m0 m0Var10 = (v3.m0) list2.get(i63);
            int i64 = max5;
            int i65 = size7;
            if (s8.j.b(v3.x.i(m0Var10), "TextField")) {
                v3.c1 e = m0Var10.e(a12);
                long a13 = u4.a.a(a12, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i66 = 0;
                while (true) {
                    if (i66 < size8) {
                        Object obj8 = list2.get(i66);
                        int i67 = size8;
                        if (s8.j.b(v3.x.i((v3.m0) obj8), "Hint")) {
                            obj7 = obj8;
                            break;
                        }
                        i66++;
                        size8 = i67;
                    } else {
                        obj7 = null;
                        break;
                    }
                }
                v3.m0 m0Var11 = (v3.m0) obj7;
                if (m0Var11 != null) {
                    c1Var10 = m0Var11.e(a13);
                } else {
                    c1Var10 = null;
                }
                int i68 = e.Q;
                if (c1Var10 != null) {
                    i23 = c1Var10.Q;
                } else {
                    i23 = 0;
                }
                int max6 = Math.max(max4, Math.max(i68, i23) + i64 + P);
                if (c1Var3 != null) {
                    i24 = c1Var3.P;
                } else {
                    i24 = 0;
                }
                v3.c1 c1Var23 = c1Var5;
                if (c1Var5 != null) {
                    i25 = c1Var23.P;
                } else {
                    i25 = 0;
                }
                v3.c1 c1Var24 = c1Var7;
                if (c1Var7 != null) {
                    i26 = c1Var24.P;
                } else {
                    i26 = 0;
                }
                int i69 = i26;
                if (c1Var8 != null) {
                    i27 = c1Var8.P;
                    c1Var11 = c1Var23;
                } else {
                    c1Var11 = c1Var23;
                    i27 = 0;
                }
                int i70 = e.P;
                v3.c1 c1Var25 = c1Var11;
                v3.c1 c1Var26 = (v3.c1) lVar4.Q;
                if (c1Var26 != null) {
                    i28 = c1Var26.P;
                    lVar = lVar4;
                } else {
                    lVar = lVar4;
                    i28 = 0;
                }
                if (c1Var10 != null) {
                    c1Var12 = e;
                    i29 = i24;
                    lVar2 = lVar;
                    j10 = j11;
                    i30 = c1Var10.P;
                    c1Var13 = c1Var10;
                    c1Var14 = c1Var8;
                    i31 = i69;
                    c1Var15 = c1Var24;
                    m0Var = m0Var9;
                    a5Var = this;
                    c1Var16 = c1Var3;
                    i32 = max6;
                    c1Var17 = c1Var25;
                    p0Var2 = p0Var;
                } else {
                    lVar2 = lVar;
                    c1Var12 = e;
                    i29 = i24;
                    j10 = j11;
                    i30 = 0;
                    c1Var13 = c1Var10;
                    c1Var14 = c1Var8;
                    i31 = i69;
                    c1Var15 = c1Var24;
                    m0Var = m0Var9;
                    a5Var = this;
                    p0Var2 = p0Var;
                    c1Var16 = c1Var3;
                    i32 = max6;
                    c1Var17 = c1Var25;
                }
                final int d10 = a5Var.d(p0Var2, i29, i25, i31, i27, i70, i28, i30, j10, a10);
                long a14 = u4.a.a(u4.b.j(0, -i32, 1, a11), 0, d10, 0, 0, 9);
                if (m0Var != null) {
                    c1Var = m0Var.e(a14);
                }
                final v3.c1 c1Var27 = c1Var;
                if (c1Var27 != null) {
                    i33 = c1Var27.Q;
                } else {
                    i33 = 0;
                }
                v3.c1 c1Var28 = c1Var16;
                if (c1Var16 != null) {
                    i34 = c1Var28.Q;
                } else {
                    i34 = 0;
                }
                final v3.c1 c1Var29 = c1Var17;
                if (c1Var17 != null) {
                    i35 = c1Var29.Q;
                } else {
                    i35 = 0;
                }
                v3.c1 c1Var30 = c1Var15;
                if (c1Var30 != null) {
                    i36 = c1Var30.Q;
                } else {
                    i36 = 0;
                }
                v3.c1 c1Var31 = c1Var14;
                if (c1Var31 != null) {
                    i37 = c1Var31.Q;
                } else {
                    i37 = 0;
                }
                v3.c1 c1Var32 = c1Var12;
                int i71 = c1Var32.Q;
                a9.l lVar5 = lVar2;
                v3.c1 c1Var33 = (v3.c1) lVar5.Q;
                if (c1Var33 != null) {
                    i38 = c1Var33.Q;
                } else {
                    i38 = 0;
                }
                int i72 = i33;
                final v3.c1 c1Var34 = c1Var13;
                if (c1Var34 != null) {
                    c1Var18 = c1Var31;
                    i39 = i37;
                    i40 = i71;
                    i41 = c1Var34.Q;
                } else {
                    c1Var18 = c1Var31;
                    i39 = i37;
                    i40 = i71;
                    i41 = 0;
                }
                if (c1Var27 != null) {
                    lVar3 = lVar5;
                    i42 = c1Var27.Q;
                    c1Var19 = c1Var30;
                    c1Var20 = c1Var32;
                    i43 = i38;
                    c1Var21 = c1Var28;
                    i44 = 0;
                    p0Var3 = p0Var;
                    f10 = a10;
                    a5Var2 = this;
                } else {
                    lVar3 = lVar5;
                    i42 = 0;
                    a5Var2 = this;
                    c1Var19 = c1Var30;
                    c1Var20 = c1Var32;
                    i43 = i38;
                    c1Var21 = c1Var28;
                    i44 = 0;
                    p0Var3 = p0Var;
                    f10 = a10;
                }
                final int b10 = a5Var2.b(p0Var3, i34, i35, i36, i39, i40, i43, i41, i42, j7, f10);
                final float f13 = f10;
                int i73 = b10 - i72;
                int size9 = list.size();
                int i74 = i44;
                while (i74 < size9) {
                    v3.m0 m0Var12 = (v3.m0) list.get(i74);
                    if (s8.j.b(v3.x.i(m0Var12), "Container")) {
                        if (d10 != Integer.MAX_VALUE) {
                            i45 = d10;
                        } else {
                            i45 = i44;
                        }
                        if (i73 != Integer.MAX_VALUE) {
                            i46 = i73;
                        } else {
                            i46 = i44;
                        }
                        final v3.c1 e10 = m0Var12.e(u4.b.a(i45, d10, i46, i73));
                        final v3.c1 c1Var35 = c1Var21;
                        final v3.c1 c1Var36 = c1Var19;
                        final v3.c1 c1Var37 = c1Var18;
                        final a9.l lVar6 = lVar3;
                        final v3.c1 c1Var38 = c1Var20;
                        return p0Var.x0(d10, b10, d8.w.P, new r8.c() { // from class: h2.y4
                            @Override // r8.c
                            public final Object g(Object obj9) {
                                int i75;
                                v3.c1 c1Var39;
                                a5 a5Var3;
                                float f14;
                                float f15;
                                int i76;
                                int i77;
                                v3.c1 c1Var40;
                                a5 a5Var4;
                                int i78;
                                int i79;
                                int i80;
                                int i81;
                                int i82;
                                float f16;
                                int i83;
                                float f17;
                                float f18;
                                float f19;
                                float f20;
                                float f21;
                                v3.b1 b1Var = (v3.b1) obj9;
                                v3.c1 c1Var41 = (v3.c1) lVar6.Q;
                                v3.p0 p0Var4 = p0Var;
                                float b11 = p0Var4.b();
                                u4.m layoutDirection = p0Var4.getLayoutDirection();
                                a5 a5Var5 = a5.this;
                                float z3 = p0Var4.z(a5Var5.f4077f);
                                z6 z6Var = a5Var5.f4075c;
                                j1.j1 j1Var2 = a5Var5.e;
                                b1Var.g(e10, 0, 0, 0.0f);
                                v3.c1 c1Var42 = c1Var27;
                                if (c1Var42 != null) {
                                    i75 = c1Var42.Q;
                                } else {
                                    i75 = 0;
                                }
                                int i84 = b10 - i75;
                                int I = u8.b.I(j1Var2.d() * b11);
                                v3.c1 c1Var43 = c1Var35;
                                if (c1Var43 != null) {
                                    v3.b1.l(b1Var, c1Var43, 0, Math.round((1 + 0.0f) * ((i84 - c1Var43.Q) / 2.0f)));
                                }
                                int i85 = d10;
                                v3.c1 c1Var44 = c1Var29;
                                if (c1Var41 != null) {
                                    if (a5Var5.f4074b) {
                                        f16 = z3;
                                        a5Var3 = a5Var5;
                                        i83 = Math.round((1 + 0.0f) * ((i84 - c1Var41.Q) / 2.0f));
                                    } else {
                                        f16 = z3;
                                        a5Var3 = a5Var5;
                                        i83 = I;
                                    }
                                    int i86 = -(c1Var41.Q / 2);
                                    float f22 = f13;
                                    int J = f2.e.J(f22, i83, i86);
                                    float m10 = j1.d.m(j1Var2, layoutDirection) * b11;
                                    float l10 = j1.d.l(j1Var2, layoutDirection) * b11;
                                    if (c1Var43 == null) {
                                        f17 = m10;
                                    } else {
                                        float f23 = c1Var43.P;
                                        float f24 = m10 - f16;
                                        if (f24 < 0.0f) {
                                            f24 = 0.0f;
                                        }
                                        f17 = f23 + f24;
                                    }
                                    if (c1Var44 == null) {
                                        f18 = m10;
                                        f19 = l10;
                                    } else {
                                        f18 = m10;
                                        float f25 = c1Var44.P;
                                        float f26 = l10 - f16;
                                        if (f26 < 0.0f) {
                                            f26 = 0.0f;
                                        }
                                        f19 = f25 + f26;
                                    }
                                    c1Var39 = c1Var44;
                                    u4.m mVar = u4.m.P;
                                    if (layoutDirection == mVar) {
                                        f20 = f18;
                                    } else {
                                        f20 = l10;
                                    }
                                    if (layoutDirection == mVar) {
                                        f21 = f17;
                                    } else {
                                        f21 = f19;
                                    }
                                    float f27 = i2.d1.f4573a;
                                    int I2 = u8.b.I(f2.e.I(z6Var.f4487b.a(c1Var41.P, i85 - u8.b.I(f17 + f19), layoutDirection) + f21, ((y2.h) i2.d1.c(z6Var)).a(c1Var41.P, i85 - u8.b.I(f18 + l10), layoutDirection) + f20, f22));
                                    f14 = 0.0f;
                                    b1Var.g(c1Var41, I2, J, 0.0f);
                                } else {
                                    c1Var39 = c1Var44;
                                    a5Var3 = a5Var5;
                                    f14 = 0.0f;
                                }
                                v3.c1 c1Var45 = c1Var36;
                                if (c1Var45 != null) {
                                    if (c1Var43 != null) {
                                        i82 = c1Var43.P;
                                    } else {
                                        i82 = 0;
                                    }
                                    f15 = f14;
                                    i76 = I;
                                    i77 = i84;
                                    c1Var40 = c1Var39;
                                    a5Var4 = a5Var3;
                                    i78 = 0;
                                    v3.b1.l(b1Var, c1Var45, i82, a5.j(0, a5Var4, i77, i76, c1Var41, c1Var45));
                                } else {
                                    f15 = f14;
                                    i76 = I;
                                    i77 = i84;
                                    c1Var40 = c1Var39;
                                    a5Var4 = a5Var3;
                                    i78 = 0;
                                }
                                if (c1Var43 != null) {
                                    i79 = c1Var43.P;
                                } else {
                                    i79 = 0;
                                }
                                if (c1Var45 != null) {
                                    i80 = c1Var45.P;
                                } else {
                                    i80 = 0;
                                }
                                int i87 = i79 + i80;
                                v3.c1 c1Var46 = c1Var38;
                                v3.b1.l(b1Var, c1Var46, i87, a5.j(i78, a5Var4, i77, i76, c1Var41, c1Var46));
                                v3.c1 c1Var47 = c1Var34;
                                if (c1Var47 != null) {
                                    v3.b1.l(b1Var, c1Var47, i87, a5.j(i78, a5Var4, i77, i76, c1Var41, c1Var47));
                                }
                                v3.c1 c1Var48 = c1Var37;
                                if (c1Var48 != null) {
                                    if (c1Var40 != null) {
                                        i81 = c1Var40.P;
                                    } else {
                                        i81 = 0;
                                    }
                                    v3.b1.l(b1Var, c1Var48, (i85 - i81) - c1Var48.P, a5.j(i78, a5Var4, i77, i76, c1Var41, c1Var48));
                                }
                                if (c1Var40 != null) {
                                    v3.b1.l(b1Var, c1Var40, i85 - c1Var40.P, Math.round((1 + f15) * ((i77 - c1Var40.Q) / 2.0f)));
                                }
                                if (c1Var42 != null) {
                                    v3.b1.l(b1Var, c1Var42, 0, i77);
                                }
                                return c8.a0.f1343a;
                            }
                        });
                    }
                    i74++;
                    b10 = b10;
                }
                w4.a.b("Collection contains no element matching the predicate.");
                throw new RuntimeException();
            }
            i63++;
            j11 = j7;
            m0Var8 = m0Var9;
            size7 = i65;
            c1Var7 = c1Var7;
            list2 = list2;
            max5 = i64;
        }
        w4.a.b("Collection contains no element matching the predicate.");
        throw new RuntimeException();
    }

    public final int d(v3.p pVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j7, float f10) {
        int i17 = i12 + i13;
        int max = Math.max(i14 + i17, Math.max(i16 + i17, f2.e.J(f10, i15, 0))) + i10 + i11;
        u4.m mVar = u4.m.P;
        j1.j1 j1Var = this.e;
        return u4.b.g(j7, Math.max(max, u8.b.I((i15 + pVar.z(j1Var.c(mVar) + j1Var.b(mVar))) * f10)));
    }

    public final int e(v3.p pVar, List list, int i10, r8.e eVar) {
        Object obj;
        int i11;
        int i12;
        Object obj2;
        int i13;
        Object obj3;
        int i14;
        Object obj4;
        int i15;
        Object obj5;
        int i16;
        Object obj6;
        int i17;
        Object obj7;
        int i18;
        a5 a5Var = this;
        float a10 = a5Var.f4076d.a();
        int size = list.size();
        int i19 = 0;
        while (true) {
            if (i19 < size) {
                obj = list.get(i19);
                if (s8.j.b(i2.h.k((v3.m0) obj), "Leading")) {
                    break;
                }
                i19++;
            } else {
                obj = null;
                break;
            }
        }
        v3.m0 m0Var = (v3.m0) obj;
        if (m0Var != null) {
            i11 = i2.h.n(i10, m0Var.Z(Integer.MAX_VALUE));
            i12 = ((Number) eVar.e(m0Var, Integer.valueOf(i10))).intValue();
        } else {
            i11 = i10;
            i12 = 0;
        }
        int size2 = list.size();
        int i20 = 0;
        while (true) {
            if (i20 < size2) {
                obj2 = list.get(i20);
                if (s8.j.b(i2.h.k((v3.m0) obj2), "Trailing")) {
                    break;
                }
                i20++;
            } else {
                obj2 = null;
                break;
            }
        }
        v3.m0 m0Var2 = (v3.m0) obj2;
        if (m0Var2 != null) {
            i11 = i2.h.n(i11, m0Var2.Z(Integer.MAX_VALUE));
            i13 = ((Number) eVar.e(m0Var2, Integer.valueOf(i10))).intValue();
        } else {
            i13 = 0;
        }
        int size3 = list.size();
        int i21 = 0;
        while (true) {
            if (i21 < size3) {
                obj3 = list.get(i21);
                if (s8.j.b(i2.h.k((v3.m0) obj3), "Label")) {
                    break;
                }
                i21++;
            } else {
                obj3 = null;
                break;
            }
        }
        Object obj8 = (v3.m0) obj3;
        if (obj8 != null) {
            i14 = ((Number) eVar.e(obj8, Integer.valueOf(f2.e.J(a10, i11, i10)))).intValue();
        } else {
            i14 = 0;
        }
        int size4 = list.size();
        int i22 = 0;
        while (true) {
            if (i22 < size4) {
                obj4 = list.get(i22);
                if (s8.j.b(i2.h.k((v3.m0) obj4), "Prefix")) {
                    break;
                }
                i22++;
            } else {
                obj4 = null;
                break;
            }
        }
        v3.m0 m0Var3 = (v3.m0) obj4;
        if (m0Var3 != null) {
            i15 = ((Number) eVar.e(m0Var3, Integer.valueOf(i11))).intValue();
            i11 = i2.h.n(i11, m0Var3.Z(Integer.MAX_VALUE));
        } else {
            i15 = 0;
        }
        int size5 = list.size();
        int i23 = 0;
        while (true) {
            if (i23 < size5) {
                obj5 = list.get(i23);
                if (s8.j.b(i2.h.k((v3.m0) obj5), "Suffix")) {
                    break;
                }
                i23++;
            } else {
                obj5 = null;
                break;
            }
        }
        v3.m0 m0Var4 = (v3.m0) obj5;
        if (m0Var4 != null) {
            i16 = ((Number) eVar.e(m0Var4, Integer.valueOf(i11))).intValue();
            i11 = i2.h.n(i11, m0Var4.Z(Integer.MAX_VALUE));
        } else {
            i16 = 0;
        }
        int size6 = list.size();
        int i24 = 0;
        while (i24 < size6) {
            Object obj9 = list.get(i24);
            if (s8.j.b(i2.h.k((v3.m0) obj9), "TextField")) {
                int intValue = ((Number) eVar.e(obj9, Integer.valueOf(i11))).intValue();
                int size7 = list.size();
                int i25 = 0;
                while (true) {
                    if (i25 < size7) {
                        obj6 = list.get(i25);
                        if (s8.j.b(i2.h.k((v3.m0) obj6), "Hint")) {
                            break;
                        }
                        i25++;
                    } else {
                        obj6 = null;
                        break;
                    }
                }
                Object obj10 = (v3.m0) obj6;
                if (obj10 != null) {
                    i17 = ((Number) eVar.e(obj10, Integer.valueOf(i11))).intValue();
                } else {
                    i17 = 0;
                }
                int size8 = list.size();
                int i26 = 0;
                while (true) {
                    if (i26 < size8) {
                        obj7 = list.get(i26);
                        if (s8.j.b(i2.h.k((v3.m0) obj7), "Supporting")) {
                            break;
                        }
                        i26++;
                    } else {
                        obj7 = null;
                        break;
                    }
                }
                Object obj11 = (v3.m0) obj7;
                if (obj11 != null) {
                    i18 = ((Number) eVar.e(obj11, Integer.valueOf(i10))).intValue();
                } else {
                    i18 = 0;
                }
                int i27 = i13;
                int i28 = i18;
                return a5Var.b(pVar, i12, i27, i15, i16, intValue, i14, i17, i28, u4.b.b(0, 0, 15), a10);
            }
            i24++;
            i16 = i16;
            a5Var = this;
            i15 = i15;
        }
        w4.a.b("Collection contains no element matching the predicate.");
        throw new RuntimeException();
    }

    public final int f(v3.p pVar, List list, int i10, r8.e eVar) {
        Object obj;
        Object obj2;
        int i11;
        Object obj3;
        int i12;
        Object obj4;
        int i13;
        Object obj5;
        int i14;
        Object obj6;
        int i15;
        int i16;
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            Object obj7 = list.get(i17);
            if (s8.j.b(i2.h.k((v3.m0) obj7), "TextField")) {
                int intValue = ((Number) eVar.e(obj7, Integer.valueOf(i10))).intValue();
                int size2 = list.size();
                int i18 = 0;
                while (true) {
                    obj = null;
                    if (i18 < size2) {
                        obj2 = list.get(i18);
                        if (s8.j.b(i2.h.k((v3.m0) obj2), "Label")) {
                            break;
                        }
                        i18++;
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                v3.m0 m0Var = (v3.m0) obj2;
                if (m0Var != null) {
                    i11 = ((Number) eVar.e(m0Var, Integer.valueOf(i10))).intValue();
                } else {
                    i11 = 0;
                }
                int size3 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 < size3) {
                        obj3 = list.get(i19);
                        if (s8.j.b(i2.h.k((v3.m0) obj3), "Trailing")) {
                            break;
                        }
                        i19++;
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                v3.m0 m0Var2 = (v3.m0) obj3;
                if (m0Var2 != null) {
                    i12 = ((Number) eVar.e(m0Var2, Integer.valueOf(i10))).intValue();
                } else {
                    i12 = 0;
                }
                int size4 = list.size();
                int i20 = 0;
                while (true) {
                    if (i20 < size4) {
                        obj4 = list.get(i20);
                        if (s8.j.b(i2.h.k((v3.m0) obj4), "Leading")) {
                            break;
                        }
                        i20++;
                    } else {
                        obj4 = null;
                        break;
                    }
                }
                v3.m0 m0Var3 = (v3.m0) obj4;
                if (m0Var3 != null) {
                    i13 = ((Number) eVar.e(m0Var3, Integer.valueOf(i10))).intValue();
                } else {
                    i13 = 0;
                }
                int size5 = list.size();
                int i21 = 0;
                while (true) {
                    if (i21 < size5) {
                        obj5 = list.get(i21);
                        if (s8.j.b(i2.h.k((v3.m0) obj5), "Prefix")) {
                            break;
                        }
                        i21++;
                    } else {
                        obj5 = null;
                        break;
                    }
                }
                v3.m0 m0Var4 = (v3.m0) obj5;
                if (m0Var4 != null) {
                    i14 = ((Number) eVar.e(m0Var4, Integer.valueOf(i10))).intValue();
                } else {
                    i14 = 0;
                }
                int size6 = list.size();
                int i22 = 0;
                while (true) {
                    if (i22 < size6) {
                        obj6 = list.get(i22);
                        if (s8.j.b(i2.h.k((v3.m0) obj6), "Suffix")) {
                            break;
                        }
                        i22++;
                    } else {
                        obj6 = null;
                        break;
                    }
                }
                v3.m0 m0Var5 = (v3.m0) obj6;
                if (m0Var5 != null) {
                    i15 = ((Number) eVar.e(m0Var5, Integer.valueOf(i10))).intValue();
                } else {
                    i15 = 0;
                }
                int size7 = list.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i23);
                    if (s8.j.b(i2.h.k((v3.m0) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i23++;
                }
                v3.m0 m0Var6 = (v3.m0) obj;
                if (m0Var6 != null) {
                    i16 = ((Number) eVar.e(m0Var6, Integer.valueOf(i10))).intValue();
                } else {
                    i16 = 0;
                }
                return d(pVar, i13, i12, i14, i15, intValue, i11, i16, u4.b.b(0, 0, 15), this.f4076d.a());
            }
        }
        w4.a.b("Collection contains no element matching the predicate.");
        throw new RuntimeException();
    }

    @Override // v3.n0
    public final int g(v3.p pVar, List list, int i10) {
        return f(pVar, list, i10, new z4(1));
    }

    @Override // v3.n0
    public final int h(v3.p pVar, List list, int i10) {
        return f(pVar, list, i10, new xk(29));
    }

    @Override // v3.n0
    public final int i(v3.p pVar, List list, int i10) {
        return e(pVar, list, i10, new xk(28));
    }
}
