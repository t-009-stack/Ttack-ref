package i4;

import com.github.luben.zstd.BuildConfig;
import j1.f2;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class z implements r8.c {
    public final /* synthetic */ int P;

    public /* synthetic */ z(int i10) {
        this.P = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String str;
        m0 m0Var;
        e eVar;
        Float f10;
        u4.p pVar;
        Float f11;
        Float f12;
        p4.a aVar;
        String str2;
        m0 m0Var2;
        t4.f fVar;
        t4.h hVar;
        t4.g gVar;
        i iVar;
        Integer num;
        Integer num2;
        String str3;
        u uVar;
        g0 g0Var;
        r0 r0Var;
        q0 q0Var;
        m mVar;
        l lVar;
        String str4;
        String str5;
        String str6;
        t4.k kVar;
        t4.m mVar2;
        u4.o oVar;
        t4.q qVar;
        w wVar;
        t4.i iVar2;
        t4.e eVar2;
        t4.d dVar;
        t4.s sVar;
        int i10;
        int i11;
        long j7;
        f3.s sVar2;
        u4.o oVar2;
        m4.z zVar;
        m4.v vVar;
        m4.w wVar2;
        String str7;
        u4.o oVar3;
        t4.a aVar2;
        t4.p pVar2;
        p4.b bVar;
        f3.s sVar3;
        t4.l lVar2;
        f3.n0 n0Var;
        Boolean bool;
        k kVar2;
        t4.r rVar;
        Boolean bool2;
        int i12 = 0;
        switch (this.P) {
            case 0:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.k(((Integer) obj).intValue());
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list = (List) obj;
                Object obj2 = list.get(0);
                if (obj2 != null) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                s8.j.c(str);
                Object obj3 = list.get(1);
                l0.a aVar3 = e0.f4704j;
                if (s8.j.b(obj3, Boolean.FALSE) || obj3 == null) {
                    m0Var = null;
                } else {
                    m0Var = (m0) ((r8.c) aVar3.R).g(obj3);
                }
                return new m(str, m0Var);
            case Logger.VERBOSE /* 2 */:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.m(((Integer) obj).intValue());
            case Logger.DEBUG /* 3 */:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.d(((Integer) obj).intValue());
            case Logger.INFO /* 4 */:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list2 = (List) obj;
                ArrayList arrayList = new ArrayList(list2.size());
                int size = list2.size();
                while (i12 < size) {
                    Object obj4 = list2.get(i12);
                    l0.a aVar4 = e0.f4698c;
                    if (s8.j.b(obj4, Boolean.FALSE) || obj4 == null) {
                        eVar = null;
                    } else {
                        eVar = (e) ((r8.c) aVar4.R).g(obj4);
                    }
                    s8.j.c(eVar);
                    arrayList.add(eVar);
                    i12++;
                }
                return arrayList;
            case 5:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new m4.v(((Integer) obj).intValue());
            case 6:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new m4.w(((Integer) obj).intValue());
            case 7:
                Boolean bool3 = Boolean.FALSE;
                if (s8.j.b(obj, bool3)) {
                    return new u4.o(u4.o.f8681c);
                }
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list3 = (List) obj;
                Object obj5 = list3.get(0);
                if (obj5 != null) {
                    f10 = (Float) obj5;
                } else {
                    f10 = null;
                }
                s8.j.c(f10);
                float floatValue = f10.floatValue();
                Object obj6 = list3.get(1);
                d0 d0Var = e0.f4719y;
                s8.j.b(obj6, bool3);
                if (obj6 != null) {
                    pVar = (u4.p) d0Var.Q.g(obj6);
                } else {
                    pVar = null;
                }
                s8.j.c(pVar);
                return new u4.o(f2.c.L(floatValue, pVar.f8683a));
            case 8:
                if (s8.j.b(obj, 0)) {
                    return new u4.p(8589934592L);
                }
                if (s8.j.b(obj, 1)) {
                    return new u4.p(4294967296L);
                }
                return new u4.p(0L);
            case j1.d.f4947d /* 9 */:
                if (s8.j.b(obj, Boolean.FALSE)) {
                    return new e3.b(9205357640488583168L);
                }
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list4 = (List) obj;
                Object obj7 = list4.get(0);
                if (obj7 != null) {
                    f11 = (Float) obj7;
                } else {
                    f11 = null;
                }
                s8.j.c(f11);
                float floatValue2 = f11.floatValue();
                Object obj8 = list4.get(1);
                if (obj8 != null) {
                    f12 = (Float) obj8;
                } else {
                    f12 = null;
                }
                s8.j.c(f12);
                float floatValue3 = f12.floatValue();
                return new e3.b((Float.floatToRawIntBits(floatValue2) << 32) | (Float.floatToRawIntBits(floatValue3) & 4294967295L));
            case j1.d.f4948f /* 10 */:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list5 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list5.size());
                int size2 = list5.size();
                while (i12 < size2) {
                    Object obj9 = list5.get(i12);
                    l0.a aVar5 = e0.B;
                    if (s8.j.b(obj9, Boolean.FALSE) || obj9 == null) {
                        aVar = null;
                    } else {
                        aVar = (p4.a) ((r8.c) aVar5.R).g(obj9);
                    }
                    s8.j.c(aVar);
                    arrayList2.add(aVar);
                    i12++;
                }
                return new p4.b(arrayList2);
            case 11:
                s8.j.d("null cannot be cast to non-null type kotlin.String", obj);
                return new p4.a((String) obj);
            case 12:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list6 = (List) obj;
                Object obj10 = list6.get(0);
                if (obj10 != null) {
                    str2 = (String) obj10;
                } else {
                    str2 = null;
                }
                s8.j.c(str2);
                Object obj11 = list6.get(1);
                l0.a aVar6 = e0.f4704j;
                if (s8.j.b(obj11, Boolean.FALSE) || obj11 == null) {
                    m0Var2 = null;
                } else {
                    m0Var2 = (m0) ((r8.c) aVar6.R).g(obj11);
                }
                return new l(str2, m0Var2);
            case 13:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list7 = (List) obj;
                Object obj12 = list7.get(0);
                float f13 = t4.f.f8568b;
                d0 d0Var2 = e0.D;
                Boolean bool4 = Boolean.FALSE;
                s8.j.b(obj12, bool4);
                if (obj12 != null) {
                    fVar = (t4.f) d0Var2.Q.g(obj12);
                } else {
                    fVar = null;
                }
                s8.j.c(fVar);
                float f14 = fVar.f8571a;
                Object obj13 = list7.get(1);
                d0 d0Var3 = e0.E;
                s8.j.b(obj13, bool4);
                if (obj13 != null) {
                    hVar = (t4.h) d0Var3.Q.g(obj13);
                } else {
                    hVar = null;
                }
                s8.j.c(hVar);
                int i13 = hVar.f8573a;
                Object obj14 = list7.get(2);
                d0 d0Var4 = e0.F;
                s8.j.b(obj14, bool4);
                if (obj14 != null) {
                    gVar = (t4.g) d0Var4.Q.g(obj14);
                } else {
                    gVar = null;
                }
                s8.j.c(gVar);
                return new t4.i(f14, i13, gVar.f8572a);
            case 14:
                s8.j.d("null cannot be cast to non-null type kotlin.Float", obj);
                float floatValue4 = ((Float) obj).floatValue();
                t4.f.a(floatValue4);
                return new t4.f(floatValue4);
            case j1.d.f4950h /* 15 */:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.h(((Integer) obj).intValue());
            case 16:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                if (obj15 != null) {
                    iVar = (i) obj15;
                } else {
                    iVar = null;
                }
                s8.j.c(iVar);
                Object obj16 = list8.get(2);
                if (obj16 != null) {
                    num = (Integer) obj16;
                } else {
                    num = null;
                }
                s8.j.c(num);
                int intValue = num.intValue();
                Object obj17 = list8.get(3);
                if (obj17 != null) {
                    num2 = (Integer) obj17;
                } else {
                    num2 = null;
                }
                s8.j.c(num2);
                int intValue2 = num2.intValue();
                Object obj18 = list8.get(4);
                if (obj18 != null) {
                    str3 = (String) obj18;
                } else {
                    str3 = null;
                }
                s8.j.c(str3);
                switch (iVar.ordinal()) {
                    case 0:
                        Object obj19 = list8.get(1);
                        l0.a aVar7 = e0.f4702h;
                        if (s8.j.b(obj19, Boolean.FALSE) || obj19 == null) {
                            uVar = null;
                        } else {
                            uVar = (u) ((r8.c) aVar7.R).g(obj19);
                        }
                        s8.j.c(uVar);
                        return new e(uVar, intValue, intValue2, str3);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        Object obj20 = list8.get(1);
                        l0.a aVar8 = e0.f4703i;
                        if (s8.j.b(obj20, Boolean.FALSE) || obj20 == null) {
                            g0Var = null;
                        } else {
                            g0Var = (g0) ((r8.c) aVar8.R).g(obj20);
                        }
                        s8.j.c(g0Var);
                        return new e(g0Var, intValue, intValue2, str3);
                    case Logger.VERBOSE /* 2 */:
                        Object obj21 = list8.get(1);
                        l0.a aVar9 = e0.f4699d;
                        if (s8.j.b(obj21, Boolean.FALSE) || obj21 == null) {
                            r0Var = null;
                        } else {
                            r0Var = (r0) ((r8.c) aVar9.R).g(obj21);
                        }
                        s8.j.c(r0Var);
                        return new e(r0Var, intValue, intValue2, str3);
                    case Logger.DEBUG /* 3 */:
                        Object obj22 = list8.get(1);
                        l0.a aVar10 = e0.e;
                        if (s8.j.b(obj22, Boolean.FALSE) || obj22 == null) {
                            q0Var = null;
                        } else {
                            q0Var = (q0) ((r8.c) aVar10.R).g(obj22);
                        }
                        s8.j.c(q0Var);
                        return new e(q0Var, intValue, intValue2, str3);
                    case Logger.INFO /* 4 */:
                        Object obj23 = list8.get(1);
                        l0.a aVar11 = e0.f4700f;
                        if (s8.j.b(obj23, Boolean.FALSE) || obj23 == null) {
                            mVar = null;
                        } else {
                            mVar = (m) ((r8.c) aVar11.R).g(obj23);
                        }
                        s8.j.c(mVar);
                        return new e(mVar, intValue, intValue2, str3);
                    case 5:
                        Object obj24 = list8.get(1);
                        l0.a aVar12 = e0.f4701g;
                        if (s8.j.b(obj24, Boolean.FALSE) || obj24 == null) {
                            lVar = null;
                        } else {
                            lVar = (l) ((r8.c) aVar12.R).g(obj24);
                        }
                        s8.j.c(lVar);
                        return new e(lVar, intValue, intValue2, str3);
                    case 6:
                        Object obj25 = list8.get(1);
                        if (obj25 != null) {
                            str4 = (String) obj25;
                        } else {
                            str4 = null;
                        }
                        s8.j.c(str4);
                        return new e(new i0(str4), intValue, intValue2, str3);
                    default:
                        throw new RuntimeException();
                }
            case 17:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.g(((Integer) obj).intValue());
            case 18:
                if (obj != null) {
                    str5 = (String) obj;
                } else {
                    str5 = null;
                }
                s8.j.c(str5);
                return new r0(str5);
            case 19:
                if (obj != null) {
                    str6 = (String) obj;
                } else {
                    str6 = null;
                }
                s8.j.c(str6);
                return new q0(str6);
            case 20:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list9 = (List) obj;
                Object obj26 = list9.get(0);
                d0 d0Var5 = e0.f4713s;
                Boolean bool5 = Boolean.FALSE;
                s8.j.b(obj26, bool5);
                if (obj26 != null) {
                    kVar = (t4.k) d0Var5.Q.g(obj26);
                } else {
                    kVar = null;
                }
                s8.j.c(kVar);
                int i14 = kVar.f8578a;
                Object obj27 = list9.get(1);
                d0 d0Var6 = e0.f4714t;
                s8.j.b(obj27, bool5);
                if (obj27 != null) {
                    mVar2 = (t4.m) d0Var6.Q.g(obj27);
                } else {
                    mVar2 = null;
                }
                s8.j.c(mVar2);
                int i15 = mVar2.f8583a;
                Object obj28 = list9.get(2);
                u4.p[] pVarArr = u4.o.f8680b;
                d0 d0Var7 = e0.f4718x;
                s8.j.b(obj28, bool5);
                if (obj28 != null) {
                    oVar = (u4.o) d0Var7.Q.g(obj28);
                } else {
                    oVar = null;
                }
                s8.j.c(oVar);
                long j9 = oVar.f8682a;
                Object obj29 = list9.get(3);
                t4.q qVar2 = t4.q.f8588c;
                l0.a aVar13 = e0.f4707m;
                if (s8.j.b(obj29, bool5) || obj29 == null) {
                    qVar = null;
                } else {
                    qVar = (t4.q) ((r8.c) aVar13.R).g(obj29);
                }
                Object obj30 = list9.get(4);
                boolean b10 = s8.j.b(obj30, bool5);
                l0.a aVar14 = f0.f4721a;
                if (b10 || obj30 == null) {
                    wVar = null;
                } else {
                    wVar = (w) ((r8.c) aVar14.R).g(obj30);
                }
                Object obj31 = list9.get(5);
                t4.i iVar3 = t4.i.f8574d;
                l0.a aVar15 = e0.C;
                if (s8.j.b(obj31, bool5) || obj31 == null) {
                    iVar2 = null;
                } else {
                    iVar2 = (t4.i) ((r8.c) aVar15.R).g(obj31);
                }
                Object obj32 = list9.get(6);
                boolean b11 = s8.j.b(obj32, bool5);
                l0.a aVar16 = f0.f4723c;
                if (b11 || obj32 == null) {
                    eVar2 = null;
                } else {
                    eVar2 = (t4.e) ((r8.c) aVar16.R).g(obj32);
                }
                s8.j.c(eVar2);
                int i16 = eVar2.f8567a;
                Object obj33 = list9.get(7);
                d0 d0Var8 = e0.f4715u;
                s8.j.b(obj33, bool5);
                if (obj33 != null) {
                    dVar = (t4.d) d0Var8.Q.g(obj33);
                } else {
                    dVar = null;
                }
                s8.j.c(dVar);
                int i17 = dVar.f8565a;
                Object obj34 = list9.get(8);
                boolean b12 = s8.j.b(obj34, bool5);
                l0.a aVar17 = f0.f4724d;
                if (b12 || obj34 == null) {
                    i10 = i16;
                    i11 = i17;
                    j7 = j9;
                    sVar = null;
                } else {
                    sVar = (t4.s) ((r8.c) aVar17.R).g(obj34);
                    i10 = i16;
                    i11 = i17;
                    j7 = j9;
                }
                return new u(i14, i15, j7, qVar, wVar, iVar2, i10, i11, sVar);
            case 21:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list10 = (List) obj;
                Object obj35 = list10.get(0);
                int i18 = f3.s.f3587h;
                Boolean bool6 = Boolean.FALSE;
                s8.j.b(obj35, bool6);
                if (obj35 != null) {
                    if (obj35.equals(bool6)) {
                        sVar2 = new f3.s(f3.s.f3586g);
                    } else {
                        sVar2 = new f3.s(f3.y.c(((Integer) obj35).intValue()));
                    }
                } else {
                    sVar2 = null;
                }
                s8.j.c(sVar2);
                long j10 = sVar2.f3588a;
                Object obj36 = list10.get(1);
                u4.p[] pVarArr2 = u4.o.f8680b;
                r8.c cVar = e0.f4718x.Q;
                s8.j.b(obj36, bool6);
                if (obj36 != null) {
                    oVar2 = (u4.o) cVar.g(obj36);
                } else {
                    oVar2 = null;
                }
                s8.j.c(oVar2);
                long j11 = oVar2.f8682a;
                Object obj37 = list10.get(2);
                m4.z zVar2 = m4.z.Q;
                l0.a aVar18 = e0.f4708n;
                if (s8.j.b(obj37, bool6) || obj37 == null) {
                    zVar = null;
                } else {
                    zVar = (m4.z) ((r8.c) aVar18.R).g(obj37);
                }
                Object obj38 = list10.get(3);
                l0.a aVar19 = e0.f4716v;
                if (s8.j.b(obj38, bool6) || obj38 == null) {
                    vVar = null;
                } else {
                    vVar = (m4.v) ((r8.c) aVar19.R).g(obj38);
                }
                Object obj39 = list10.get(4);
                l0.a aVar20 = e0.f4717w;
                if (s8.j.b(obj39, bool6) || obj39 == null) {
                    wVar2 = null;
                } else {
                    wVar2 = (m4.w) ((r8.c) aVar20.R).g(obj39);
                }
                Object obj40 = list10.get(6);
                if (obj40 != null) {
                    str7 = (String) obj40;
                } else {
                    str7 = null;
                }
                Object obj41 = list10.get(7);
                s8.j.b(obj41, bool6);
                if (obj41 != null) {
                    oVar3 = (u4.o) cVar.g(obj41);
                } else {
                    oVar3 = null;
                }
                s8.j.c(oVar3);
                long j12 = oVar3.f8682a;
                Object obj42 = list10.get(8);
                l0.a aVar21 = e0.f4709o;
                if (s8.j.b(obj42, bool6) || obj42 == null) {
                    aVar2 = null;
                } else {
                    aVar2 = (t4.a) ((r8.c) aVar21.R).g(obj42);
                }
                Object obj43 = list10.get(9);
                l0.a aVar22 = e0.f4706l;
                if (s8.j.b(obj43, bool6) || obj43 == null) {
                    pVar2 = null;
                } else {
                    pVar2 = (t4.p) ((r8.c) aVar22.R).g(obj43);
                }
                Object obj44 = list10.get(10);
                p4.b bVar2 = p4.b.R;
                l0.a aVar23 = e0.A;
                if (s8.j.b(obj44, bool6) || obj44 == null) {
                    bVar = null;
                } else {
                    bVar = (p4.b) ((r8.c) aVar23.R).g(obj44);
                }
                Object obj45 = list10.get(11);
                s8.j.b(obj45, bool6);
                if (obj45 != null) {
                    if (obj45.equals(bool6)) {
                        sVar3 = new f3.s(f3.s.f3586g);
                    } else {
                        sVar3 = new f3.s(f3.y.c(((Integer) obj45).intValue()));
                    }
                } else {
                    sVar3 = null;
                }
                s8.j.c(sVar3);
                long j13 = sVar3.f3588a;
                Object obj46 = list10.get(12);
                l0.a aVar24 = e0.f4705k;
                if (s8.j.b(obj46, bool6) || obj46 == null) {
                    lVar2 = null;
                } else {
                    lVar2 = (t4.l) ((r8.c) aVar24.R).g(obj46);
                }
                Object obj47 = list10.get(13);
                f3.n0 n0Var2 = f3.n0.f3559d;
                l0.a aVar25 = e0.f4711q;
                if (s8.j.b(obj47, bool6) || obj47 == null) {
                    n0Var = null;
                } else {
                    n0Var = (f3.n0) ((r8.c) aVar25.R).g(obj47);
                }
                return new g0(j10, j11, zVar, vVar, wVar2, (m4.p) null, str7, j12, aVar2, pVar2, bVar, j13, lVar2, n0Var, 49184);
            case 22:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list11 = (List) obj;
                Object obj48 = list11.get(0);
                if (obj48 != null) {
                    bool = (Boolean) obj48;
                } else {
                    bool = null;
                }
                s8.j.c(bool);
                boolean booleanValue = bool.booleanValue();
                Object obj49 = list11.get(1);
                boolean b13 = s8.j.b(obj49, Boolean.FALSE);
                l0.a aVar26 = f0.f4722b;
                if (b13 || obj49 == null) {
                    kVar2 = null;
                } else {
                    kVar2 = (k) ((r8.c) aVar26.R).g(obj49);
                }
                s8.j.c(kVar2);
                return new w(kVar2.f4749a, booleanValue);
            case 23:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new k(((Integer) obj).intValue());
            case 24:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.e(((Integer) obj).intValue());
            case 25:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list12 = (List) obj;
                Object obj50 = list12.get(0);
                boolean b14 = s8.j.b(obj50, Boolean.FALSE);
                l0.a aVar27 = f0.e;
                if (b14 || obj50 == null) {
                    rVar = null;
                } else {
                    rVar = (t4.r) ((r8.c) aVar27.R).g(obj50);
                }
                s8.j.c(rVar);
                int i19 = rVar.f8591a;
                Object obj51 = list12.get(1);
                if (obj51 != null) {
                    bool2 = (Boolean) obj51;
                } else {
                    bool2 = null;
                }
                s8.j.c(bool2);
                return new t4.s(i19, bool2.booleanValue());
            case 26:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.r(((Integer) obj).intValue());
            case 27:
                return ((f2) obj).f4972c;
            case 28:
                return ((f2) obj).e;
            default:
                return ((f2) obj).f4974f;
        }
    }
}
