package o1;

import android.os.Trace;
import com.oxprobabillity.hardtack.cm;
import f1.n1;
import j1.j1;
import java.util.ArrayList;
import java.util.List;
import k2.f1;
import k2.g1;
import k2.z0;
import n1.j0;
import v3.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements n1.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7004a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j1 f7005b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f7006c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f7007d;
    public final /* synthetic */ r8.a e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r8.a f7008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y2.i f7009g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g1.m f7010h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d9.x f7011i;

    public q(b bVar, j1 j1Var, float f10, g gVar, y8.c cVar, r8.a aVar, y2.i iVar, g1.m mVar, d9.x xVar) {
        n1 n1Var = n1.P;
        this.f7004a = bVar;
        this.f7005b = j1Var;
        this.f7006c = f10;
        this.f7007d = gVar;
        this.e = cVar;
        this.f7008f = aVar;
        this.f7009g = iVar;
        this.f7010h = mVar;
        this.f7011i = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v24, types: [d8.v] */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v9 */
    @Override // n1.e0
    public final o0 a(n1.f0 f0Var, long j7) {
        int i10;
        r8.c cVar;
        int i11;
        int i12;
        int i13;
        y2.i iVar;
        int i14;
        int i15;
        long j9;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        d8.k kVar;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        f fVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i36;
        ArrayList arrayList3;
        int i37;
        int i38;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i39;
        int i40;
        int i41;
        f fVar2;
        int i42;
        v3.n1 n1Var;
        int i43;
        ArrayList arrayList6;
        d8.k kVar2;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        Object obj;
        ArrayList arrayList10;
        int i44;
        g1.m mVar;
        int i45;
        int i46;
        ArrayList arrayList11;
        int i47;
        int i48;
        float k10;
        boolean z3;
        r rVar;
        b bVar;
        n1.f0 f0Var2;
        y2.i iVar2;
        int i49;
        int i50;
        int i51;
        long j10;
        int i52;
        List list;
        int i53;
        int i54;
        int max;
        q qVar = this;
        b bVar2 = qVar.f7004a;
        bVar2.D.getValue();
        n1 n1Var2 = n1.Q;
        n1 n1Var3 = n1.P;
        d1.n.i(j7, n1Var2);
        v3.n1 n1Var4 = f0Var.Q;
        u4.m layoutDirection = n1Var4.getLayoutDirection();
        j1 j1Var = qVar.f7005b;
        int P = n1Var4.P(j1.d.m(j1Var, layoutDirection));
        int P2 = n1Var4.P(j1.d.l(j1Var, n1Var4.getLayoutDirection()));
        int P3 = n1Var4.P(j1Var.d());
        int P4 = n1Var4.P(j1Var.a()) + P3;
        int i55 = P2 + P;
        int i56 = i55 - P;
        long i57 = u4.b.i(j7, -i55, -P4);
        bVar2.f6959q = f0Var;
        int P5 = n1Var4.P(qVar.f7006c);
        int h6 = u4.a.h(j7) - i55;
        int i58 = P4;
        int i59 = i55;
        long j11 = (P << 32) | (P3 & 4294967295L);
        qVar.f7007d.getClass();
        if (h6 < 0) {
            i10 = 0;
        } else {
            i10 = h6;
        }
        long j12 = i57;
        bVar2.A = u4.b.b(i10, u4.a.g(i57), 5);
        p pVar = (p) qVar.e.a();
        int i60 = h6 + P + i56;
        g1.m mVar2 = qVar.f7010h;
        w2.f e = w2.q.e();
        if (e != null) {
            cVar = e.e();
        } else {
            cVar = null;
        }
        w2.f h10 = w2.q.h(e);
        try {
            t tVar = bVar2.f6947d;
            int h11 = ((g1) tVar.f7035c).h();
            v3.n1 n1Var5 = n1Var4;
            int i61 = n1.m.i(pVar, tVar.e, h11);
            if (h11 != i61) {
                ((g1) tVar.f7035c).i(i61);
                ((j0) tVar.f7037f).a(h11);
            }
            ((g1) tVar.f7035c).h();
            float h12 = ((f1) tVar.f7036d).h();
            bVar2.m();
            int i62 = i10 + P5;
            int I = u8.b.I(mVar2.a(i60, i10, P, i56) - (h12 * i62));
            w2.q.k(e, h10, cVar);
            List g5 = n1.m.g(pVar, bVar2.B, bVar2.f6965w);
            y0.w wVar = y0.l.f9588a;
            y0.w wVar2 = new y0.w();
            int intValue = ((Number) qVar.f7008f.a()).intValue();
            z0 z0Var = bVar2.C;
            if (P < 0) {
                i1.b.a("negative beforeContentPadding");
            }
            if (i56 < 0) {
                i1.b.a("negative afterContentPadding");
            }
            if (i62 < 0) {
                i11 = 0;
            } else {
                i11 = i62;
            }
            int i63 = i60;
            if (intValue < 0) {
                i12 = intValue;
            } else {
                i12 = 0;
            }
            p pVar2 = pVar;
            long b10 = u4.b.b(i10, u4.a.g(j12), 5);
            d8.w wVar3 = d8.w.P;
            g1.m mVar3 = qVar.f7010h;
            int i64 = i11;
            d9.x xVar = qVar.f7011i;
            if (intValue <= 0) {
                rVar = new r(i10, P5, i56, -P, h6 + i56, i12, mVar3, n1Var5.x0(u4.b.g(j7, u4.a.j(j12) + i59), u4.b.f(j7, u4.a.i(j12) + i58), wVar3, new cm(16)), xVar, f0Var, b10);
                f0Var2 = f0Var;
                bVar = bVar2;
            } else {
                long j13 = j11;
                int i65 = i56;
                int i66 = 0;
                int i67 = i10;
                int i68 = i61;
                while (i68 > 0 && I > 0) {
                    i68--;
                    I -= i64;
                }
                int i69 = I * (-1);
                if (i68 >= intValue) {
                    i68 = intValue - 1;
                    i69 = 0;
                }
                d8.k kVar3 = new d8.k();
                int i70 = -P;
                if (P5 < 0) {
                    i13 = P5;
                } else {
                    i13 = 0;
                }
                int i71 = i70 + i13;
                int i72 = i69 + i71;
                int i73 = 0;
                while (true) {
                    iVar = qVar.f7009g;
                    if (i72 >= 0 || i68 <= 0) {
                        break;
                    }
                    int i74 = i68 - 1;
                    int i75 = i63;
                    y0.w wVar4 = wVar2;
                    int i76 = i67;
                    z0 z0Var2 = z0Var;
                    int i77 = i12;
                    int i78 = intValue;
                    int i79 = i66;
                    p pVar3 = pVar2;
                    long j14 = j13;
                    f N = f2.h.N(f0Var, i74, b10, pVar3, j14, iVar, n1Var5.getLayoutDirection(), i76, wVar4);
                    i67 = i76;
                    wVar2 = wVar4;
                    kVar3.add(i79, N);
                    i73 = Math.max(i73, N.f6983h);
                    i72 += i64;
                    qVar = this;
                    i68 = i74;
                    pVar2 = pVar3;
                    j13 = j14;
                    g5 = g5;
                    i58 = i58;
                    i59 = i59;
                    P = P;
                    i65 = i65;
                    j12 = j12;
                    i63 = i75;
                    z0Var = z0Var2;
                    i12 = i77;
                    wVar3 = wVar3;
                    i66 = i79;
                    intValue = i78;
                }
                d8.w wVar5 = wVar3;
                z0 z0Var3 = z0Var;
                int i80 = i12;
                int i81 = i73;
                y2.i iVar3 = iVar;
                int i82 = i63;
                int i83 = intValue;
                int i84 = i66;
                long j15 = j12;
                long j16 = j13;
                int i85 = P;
                int i86 = i65;
                int i87 = i59;
                p pVar4 = pVar2;
                int i88 = i58;
                List list2 = g5;
                d8.k kVar4 = kVar3;
                if (i72 < i71) {
                    i72 = i71;
                }
                int i89 = i72 - i71;
                int i90 = h6 + i86;
                if (i90 < 0) {
                    i14 = i84;
                } else {
                    i14 = i90;
                }
                int i91 = -i89;
                int i92 = i68;
                int i93 = i84;
                int i94 = i93;
                while (i93 < kVar4.R) {
                    if (i91 >= i14) {
                        kVar4.b(i93);
                        i94 = 1;
                    } else {
                        i92++;
                        i91 += i64;
                        i93++;
                    }
                }
                int i95 = i94;
                List list3 = list2;
                ?? r16 = i95;
                int i96 = i91;
                int i97 = i83;
                int i98 = i89;
                int i99 = i68;
                int i100 = i92;
                while (true) {
                    if (i100 < i97) {
                        if (i96 >= i14 && i96 > 0 && !kVar4.isEmpty()) {
                            int i101 = i99;
                            i15 = i97;
                            j9 = b10;
                            i16 = i101;
                            i17 = i90;
                            i20 = h6;
                            i18 = i81;
                            i19 = i100;
                            break;
                        }
                        int i102 = i90;
                        int i103 = i81;
                        long j17 = b10;
                        int i104 = i14;
                        int i105 = i99;
                        int i106 = i97;
                        f N2 = f2.h.N(f0Var, i100, j17, pVar4, j16, iVar3, n1Var5.getLayoutDirection(), i67, wVar2);
                        int i107 = i100;
                        int i108 = i106 - 1;
                        if (i107 == i108) {
                            i54 = i67;
                        } else {
                            i54 = i64;
                        }
                        i96 += i54;
                        if (i96 <= i71 && i107 != i108) {
                            i98 -= i64;
                            i105 = i107 + 1;
                            max = i103;
                            r16 = 1;
                        } else {
                            max = Math.max(i103, N2.f6983h);
                            kVar4.addLast(N2);
                        }
                        int i109 = max;
                        i100 = i107 + 1;
                        i81 = i109;
                        i90 = i102;
                        i97 = i106;
                        i99 = i105;
                        i14 = i104;
                        b10 = j17;
                        r16 = r16;
                    } else {
                        int i110 = i99;
                        i15 = i97;
                        j9 = b10;
                        i16 = i110;
                        i17 = i90;
                        i18 = i81;
                        i19 = i100;
                        i20 = h6;
                        break;
                    }
                }
                if (i96 < i20) {
                    int i111 = i20 - i96;
                    int i112 = i96 + i111;
                    int i113 = i85;
                    int i114 = i98 - i111;
                    while (i114 < i113 && i16 > 0) {
                        i16--;
                        int i115 = i113;
                        f N3 = f2.h.N(f0Var, i16, j9, pVar4, j16, iVar3, n1Var5.getLayoutDirection(), i67, wVar2);
                        kVar4.add(0, N3);
                        i18 = Math.max(i18, N3.f6983h);
                        i113 = i115;
                        i112 = i112;
                        i114 += i64;
                        i19 = i19;
                    }
                    i21 = i19;
                    int i116 = i114;
                    i23 = i112;
                    i22 = i113;
                    if (i116 < 0) {
                        i23 += i116;
                        i24 = 0;
                    } else {
                        i24 = i116;
                    }
                } else {
                    i21 = i19;
                    int i117 = i96;
                    i22 = i85;
                    int i118 = i98;
                    i23 = i117;
                    i24 = i118;
                }
                if (i24 < 0) {
                    i1.b.a("invalid currentFirstPageScrollOffset");
                }
                int i119 = -i24;
                f fVar3 = (f) kVar4.first();
                if (i22 > 0 || P5 < 0) {
                    int i120 = i24;
                    int a10 = kVar4.a();
                    f fVar4 = fVar3;
                    int i121 = i120;
                    i25 = i119;
                    int i122 = 0;
                    while (i122 < a10 && i121 != 0) {
                        i26 = i18;
                        i27 = i64;
                        if (i27 > i121) {
                            break;
                        }
                        int i123 = a10;
                        if (i122 == z.c.v(kVar4)) {
                            break;
                        }
                        i121 -= i27;
                        i122++;
                        fVar4 = (f) kVar4.get(i122);
                        a10 = i123;
                        i64 = i27;
                        i18 = i26;
                    }
                    i26 = i18;
                    i27 = i64;
                    f fVar5 = fVar4;
                    i28 = i121;
                    fVar3 = fVar5;
                } else {
                    i28 = i24;
                    i25 = i119;
                    i26 = i18;
                    i27 = i64;
                }
                n1 n1Var6 = n1.P;
                int max2 = Math.max(0, i16 - i80);
                int i124 = 1;
                int i125 = i16 - 1;
                if (max2 <= i125) {
                    ArrayList arrayList12 = null;
                    while (true) {
                        if (arrayList12 == null) {
                            arrayList12 = new ArrayList();
                        }
                        i29 = i27;
                        arrayList = arrayList12;
                        n1 n1Var7 = n1.P;
                        int i126 = i23;
                        i34 = i20;
                        i35 = i124;
                        fVar = fVar3;
                        i31 = i126;
                        kVar = kVar4;
                        i30 = i22;
                        i32 = i80;
                        i33 = max2;
                        arrayList.add(f2.h.N(f0Var, i125, j9, pVar4, j16, iVar3, n1Var5.getLayoutDirection(), i67, wVar2));
                        if (i125 == i33) {
                            break;
                        }
                        i125--;
                        i80 = i32;
                        max2 = i33;
                        fVar3 = fVar;
                        i22 = i30;
                        kVar4 = kVar;
                        i124 = i35;
                        i20 = i34;
                        i23 = i31;
                        arrayList12 = arrayList;
                        i27 = i29;
                    }
                } else {
                    i29 = i27;
                    kVar = kVar4;
                    i30 = i22;
                    i31 = i23;
                    i32 = i80;
                    i33 = max2;
                    i34 = i20;
                    i35 = 1;
                    fVar = fVar3;
                    arrayList = null;
                }
                int size = list3.size();
                ArrayList arrayList13 = arrayList;
                int i127 = 0;
                while (i127 < size) {
                    List list4 = list3;
                    int i128 = i35;
                    int intValue2 = ((Number) list4.get(i127)).intValue();
                    if (intValue2 < i33) {
                        if (arrayList13 == null) {
                            arrayList13 = new ArrayList();
                        }
                        n1 n1Var8 = n1.P;
                        i53 = i127;
                        ArrayList arrayList14 = arrayList13;
                        list = list4;
                        i52 = size;
                        arrayList14.add(f2.h.N(f0Var, intValue2, j9, pVar4, j16, iVar3, n1Var5.getLayoutDirection(), i67, wVar2));
                        arrayList13 = arrayList14;
                    } else {
                        i52 = size;
                        list = list4;
                        i53 = i127;
                    }
                    i127 = i53 + 1;
                    size = i52;
                    list3 = list;
                    i35 = i128;
                }
                int i129 = i35;
                List list5 = list3;
                ?? r11 = d8.v.P;
                if (arrayList13 == null) {
                    arrayList2 = r11;
                } else {
                    arrayList2 = arrayList13;
                }
                int i130 = i26;
                int i131 = 0;
                for (int size2 = arrayList2.size(); i131 < size2; size2 = size2) {
                    i130 = Math.max(i130, ((f) arrayList2.get(i131)).f6983h);
                    i131++;
                }
                int i132 = ((f) kVar.last()).f6977a;
                n1 n1Var9 = n1.P;
                int min = Math.min(i32, (i15 - i132) - 1) + i132;
                int i133 = i132 + 1;
                if (i133 <= min) {
                    ArrayList arrayList15 = null;
                    while (true) {
                        if (arrayList15 == null) {
                            arrayList15 = new ArrayList();
                        }
                        arrayList3 = r11;
                        arrayList4 = arrayList15;
                        n1 n1Var10 = n1.P;
                        i36 = i130;
                        i37 = i32;
                        i38 = min;
                        int i134 = i133;
                        arrayList4.add(f2.h.N(f0Var, i134, j9, pVar4, j16, iVar3, n1Var5.getLayoutDirection(), i67, wVar2));
                        if (i134 == i38) {
                            break;
                        }
                        i133 = i134 + 1;
                        min = i38;
                        i130 = i36;
                        i32 = i37;
                        arrayList15 = arrayList4;
                        r11 = arrayList3;
                    }
                } else {
                    i36 = i130;
                    arrayList3 = r11;
                    i37 = i32;
                    i38 = min;
                    arrayList4 = null;
                }
                int size3 = list5.size();
                ArrayList arrayList16 = arrayList4;
                int i135 = 0;
                while (i135 < size3) {
                    int intValue3 = ((Number) list5.get(i135)).intValue();
                    int i136 = size3;
                    if (i38 + 1 <= intValue3 && intValue3 < i15) {
                        if (arrayList16 == null) {
                            arrayList16 = new ArrayList();
                        }
                        n1 n1Var11 = n1.P;
                        ArrayList arrayList17 = arrayList16;
                        i49 = i135;
                        f N4 = f2.h.N(f0Var, intValue3, j9, pVar4, j16, iVar3, n1Var5.getLayoutDirection(), i67, wVar2);
                        iVar2 = iVar3;
                        i50 = i25;
                        i51 = i86;
                        j10 = j9;
                        arrayList17.add(N4);
                        arrayList16 = arrayList17;
                    } else {
                        iVar2 = iVar3;
                        i49 = i135;
                        i50 = i25;
                        i51 = i86;
                        j10 = j9;
                    }
                    i135 = i49 + 1;
                    j9 = j10;
                    i25 = i50;
                    i86 = i51;
                    iVar3 = iVar2;
                    size3 = i136;
                }
                int i137 = i25;
                int i138 = i86;
                long j18 = j9;
                if (arrayList16 == null) {
                    arrayList5 = arrayList3;
                } else {
                    arrayList5 = arrayList16;
                }
                int size4 = arrayList5.size();
                int i139 = i36;
                for (int i140 = 0; i140 < size4; i140++) {
                    i139 = Math.max(i139, ((f) arrayList5.get(i140)).f6983h);
                }
                f fVar6 = fVar;
                if (s8.j.b(fVar6, kVar.first()) && arrayList2.isEmpty() && arrayList5.isEmpty()) {
                    i39 = i129;
                } else {
                    i39 = 0;
                }
                n1 n1Var12 = n1.P;
                int i141 = i31;
                int g10 = u4.b.g(j15, i141);
                int f10 = u4.b.f(j15, i139);
                int i142 = i34;
                if (i141 < Math.min(g10, i142)) {
                    i40 = i129;
                } else {
                    i40 = 0;
                }
                if (i40 != 0 && i137 != 0) {
                    i1.b.c("non-zero pagesScrollOffset=" + i137);
                }
                ArrayList arrayList18 = new ArrayList(arrayList5.size() + arrayList2.size() + kVar.a());
                if (i40 != 0) {
                    if (!arrayList2.isEmpty() || !arrayList5.isEmpty()) {
                        i1.b.a("No extra pages");
                    }
                    int a11 = kVar.a();
                    int[] iArr = new int[a11];
                    for (int i143 = 0; i143 < a11; i143++) {
                        iArr[i143] = i67;
                    }
                    int[] iArr2 = new int[a11];
                    i43 = i138;
                    j1.h hVar = new j1.h(n1Var5.t0(P5), false, null);
                    n1 n1Var13 = n1.P;
                    fVar2 = fVar6;
                    arrayList6 = arrayList18;
                    n1Var = n1Var5;
                    i42 = P5;
                    i41 = g10;
                    hVar.b(f0Var, i41, iArr, u4.m.P, iArr2);
                    x8.d h02 = d8.l.h0(iArr2);
                    int i144 = h02.P;
                    int i145 = h02.Q;
                    int i146 = h02.R;
                    if ((i146 > 0 && i144 <= i145) || (i146 < 0 && i145 <= i144)) {
                        while (true) {
                            int i147 = iArr2[i144];
                            int i148 = i146;
                            kVar2 = kVar;
                            int[] iArr3 = iArr2;
                            f fVar7 = (f) kVar2.get(i144);
                            fVar7.b(i147, i41, f10);
                            arrayList6.add(fVar7);
                            if (i144 == i145) {
                                break;
                            }
                            i144 += i148;
                            kVar = kVar2;
                            i146 = i148;
                            iArr2 = iArr3;
                        }
                    } else {
                        kVar2 = kVar;
                    }
                } else {
                    i41 = g10;
                    fVar2 = fVar6;
                    i42 = P5;
                    n1Var = n1Var5;
                    i43 = i138;
                    arrayList6 = arrayList18;
                    int i149 = i137;
                    kVar2 = kVar;
                    int size5 = arrayList2.size();
                    int i150 = i149;
                    int i151 = 0;
                    while (i151 < size5) {
                        int i152 = i149;
                        f fVar8 = (f) arrayList2.get(i151);
                        i150 -= i62;
                        fVar8.b(i150, i41, f10);
                        arrayList6.add(fVar8);
                        i151++;
                        i149 = i152;
                    }
                    int i153 = i149;
                    int a12 = kVar2.a();
                    int i154 = i153;
                    for (int i155 = 0; i155 < a12; i155++) {
                        f fVar9 = (f) kVar2.get(i155);
                        fVar9.b(i154, i41, f10);
                        arrayList6.add(fVar9);
                        i154 += i62;
                    }
                    int size6 = arrayList5.size();
                    for (int i156 = 0; i156 < size6; i156++) {
                        f fVar10 = (f) arrayList5.get(i156);
                        fVar10.b(i154, i41, f10);
                        arrayList6.add(fVar10);
                        i154 += i62;
                    }
                }
                if (i39 != 0) {
                    arrayList7 = arrayList6;
                } else {
                    arrayList7 = new ArrayList(arrayList6.size());
                    int size7 = arrayList6.size();
                    int i157 = 0;
                    while (i157 < size7) {
                        Object obj2 = arrayList6.get(i157);
                        f fVar11 = (f) obj2;
                        d8.k kVar5 = kVar2;
                        int i158 = i41;
                        if (fVar11.f6977a >= ((f) kVar5.first()).f6977a && fVar11.f6977a <= ((f) kVar5.last()).f6977a) {
                            arrayList7.add(obj2);
                        }
                        i157++;
                        i41 = i158;
                        kVar2 = kVar5;
                    }
                }
                d8.k kVar6 = kVar2;
                int i159 = i41;
                if (arrayList2.isEmpty()) {
                    arrayList8 = arrayList3;
                } else {
                    arrayList8 = new ArrayList(arrayList6.size());
                    int size8 = arrayList6.size();
                    for (int i160 = 0; i160 < size8; i160++) {
                        Object obj3 = arrayList6.get(i160);
                        if (((f) obj3).f6977a < ((f) kVar6.first()).f6977a) {
                            arrayList8.add(obj3);
                        }
                    }
                }
                if (arrayList5.isEmpty()) {
                    arrayList9 = arrayList3;
                } else {
                    arrayList9 = new ArrayList(arrayList6.size());
                    int size9 = arrayList6.size();
                    for (int i161 = 0; i161 < size9; i161++) {
                        Object obj4 = arrayList6.get(i161);
                        if (((f) obj4).f6977a > ((f) kVar6.last()).f6977a) {
                            arrayList9.add(obj4);
                        }
                    }
                }
                if (arrayList7.isEmpty()) {
                    arrayList10 = arrayList8;
                    arrayList11 = arrayList7;
                    i47 = f10;
                    i44 = i43;
                    mVar = mVar3;
                    i45 = i30;
                    i46 = i82;
                    obj = null;
                } else {
                    obj = arrayList7.get(0);
                    arrayList10 = arrayList8;
                    i44 = i43;
                    mVar = mVar3;
                    i45 = i30;
                    i46 = i82;
                    float f11 = -Math.abs(((f) obj).f6985j - mVar.a(i46, i67, i45, i44));
                    int v10 = z.c.v(arrayList7);
                    int i162 = i129;
                    if (i162 <= v10) {
                        Object obj5 = obj;
                        float f12 = f11;
                        while (true) {
                            Object obj6 = arrayList7.get(i162);
                            arrayList11 = arrayList7;
                            i47 = f10;
                            float f13 = -Math.abs(((f) obj6).f6985j - mVar.a(i46, i67, i45, i44));
                            if (Float.compare(f12, f13) < 0) {
                                f12 = f13;
                                obj5 = obj6;
                            }
                            if (i162 == v10) {
                                break;
                            }
                            i162++;
                            arrayList7 = arrayList11;
                            f10 = i47;
                        }
                        obj = obj5;
                    } else {
                        arrayList11 = arrayList7;
                        i47 = f10;
                    }
                }
                f fVar12 = (f) obj;
                int a13 = mVar.a(i46, i67, i45, i44);
                if (fVar12 != null) {
                    i48 = fVar12.f6985j;
                } else {
                    i48 = 0;
                }
                if (i29 == 0) {
                    k10 = 0.0f;
                } else {
                    k10 = f2.e.k((a13 - i48) / i29, -0.5f, 0.5f);
                }
                o0 x02 = n1Var.x0(u4.b.g(j7, i159 + i87), u4.b.f(j7, i47 + i88), wVar5, new d2.d0(29, z0Var3, arrayList6));
                if (i21 >= i15 && i141 <= i142) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                n1Var5 = n1Var;
                bVar = bVar2;
                int i163 = i67;
                ArrayList arrayList19 = arrayList11;
                rVar = new r(arrayList19, i163, i42, i44, n1Var2, i70, i17, i37, fVar2, fVar12, k10, i28, z3, mVar, x02, r16, arrayList10, arrayList9, xVar, f0Var, j18);
                f0Var2 = f0Var;
            }
            b bVar3 = bVar;
            bVar3.h(rVar, n1Var5.o(), false);
            j jVar = bVar3.f6964v;
            List list6 = rVar.f7012a;
            Trace.beginSection("compose:pager:cache_window:keepAroundItems");
            try {
                if (jVar.a() && !list6.isEmpty()) {
                    int i164 = ((f) d8.o.h0(list6)).f6977a;
                    int i165 = ((f) d8.o.o0(list6)).f6977a;
                    for (int i166 = jVar.f6995c; i166 < i164; i166++) {
                        f0Var2.a(i166);
                    }
                    int i167 = i165 + 1;
                    int i168 = jVar.f6996d;
                    if (i167 <= i168) {
                        while (true) {
                            f0Var2.a(i167);
                            if (i167 == i168) {
                                break;
                            }
                            i167++;
                        }
                    }
                }
                return rVar;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            w2.q.k(e, h10, cVar);
            throw th;
        }
    }
}
