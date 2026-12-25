package b1;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.ag;
import com.oxprobabillity.hardtack.b3;
import com.oxprobabillity.hardtack.b9;
import com.oxprobabillity.hardtack.ec;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.jk;
import com.oxprobabillity.hardtack.ka;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.s3;
import com.oxprobabillity.hardtack.s5;
import com.oxprobabillity.hardtack.va;
import com.oxprobabillity.hardtack.vc;
import com.oxprobabillity.hardtack.vo;
import com.oxprobabillity.hardtack.w3;
import com.oxprobabillity.hardtack.x5;
import com.oxprobabillity.hardtack.xh;
import com.oxprobabillity.hardtack.y2;
import f1.o2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import k2.u2;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        long j7;
        int i10;
        int i11;
        long j9;
        int i12 = this.P;
        int i13 = 0;
        int i14 = 1;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj2 = this.T;
        Object obj3 = this.S;
        Object obj4 = this.R;
        Object obj5 = this.Q;
        switch (i12) {
            case 0:
                d dVar = (d) obj5;
                n nVar = (n) obj4;
                r8.c cVar = (r8.c) obj3;
                s8.q qVar = (s8.q) obj2;
                l lVar = (l) obj;
                e.q(lVar, dVar.f569c);
                k2.j1 j1Var = lVar.e;
                Object a10 = d.a(dVar, j1Var.getValue());
                if (!s8.j.b(a10, j1Var.getValue())) {
                    dVar.f569c.Q.setValue(a10);
                    nVar.Q.setValue(a10);
                    if (cVar != null) {
                        cVar.g(dVar);
                    }
                    lVar.a();
                    qVar.P = true;
                } else if (cVar != null) {
                    cVar.g(dVar);
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                j0 j0Var = (j0) obj4;
                s8.r rVar = (s8.r) obj3;
                d9.x xVar = (d9.x) obj2;
                long longValue = ((Long) obj).longValue();
                u2 u2Var = (u2) ((k2.z0) obj5).getValue();
                if (u2Var != null) {
                    j7 = ((Number) u2Var.getValue()).longValue();
                } else {
                    j7 = longValue;
                }
                long j10 = j0Var.f623c;
                m2.e eVar = j0Var.f621a;
                if (j10 == Long.MIN_VALUE || rVar.P != e.m(xVar.i())) {
                    j0Var.f623c = longValue;
                    Object[] objArr = eVar.P;
                    int i15 = eVar.R;
                    for (int i16 = 0; i16 < i15; i16++) {
                        ((h0) objArr[i16]).U = true;
                    }
                    rVar.P = e.m(xVar.i());
                }
                float f10 = rVar.P;
                if (f10 == 0.0f) {
                    Object[] objArr2 = eVar.P;
                    int i17 = eVar.R;
                    while (i13 < i17) {
                        h0 h0Var = (h0) objArr2[i13];
                        h0Var.R.setValue(h0Var.S.f611c);
                        h0Var.U = true;
                        i13++;
                    }
                } else {
                    long j11 = ((float) (j7 - j0Var.f623c)) / f10;
                    Object[] objArr3 = eVar.P;
                    int i18 = eVar.R;
                    boolean z3 = true;
                    for (int i19 = 0; i19 < i18; i19++) {
                        h0 h0Var2 = (h0) objArr3[i19];
                        if (!h0Var2.T) {
                            h0Var2.W.f622b.setValue(Boolean.FALSE);
                            if (h0Var2.U) {
                                h0Var2.U = false;
                                h0Var2.V = j11;
                            }
                            long j12 = j11 - h0Var2.V;
                            h0Var2.R.setValue(h0Var2.S.d(j12));
                            h0Var2.T = h0Var2.S.i(j12);
                        }
                        if (!h0Var2.T) {
                            z3 = false;
                        }
                    }
                    j0Var.f624d.setValue(Boolean.valueOf(!z3));
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                com.oxprobabillity.hardtack.h2 h2Var = com.oxprobabillity.hardtack.h2.f1698a;
                ((Boolean) obj).getClass();
                d9.z.r(h7.f1718b, null, null, new b3((k2.z0) obj5, (k2.z0) obj4, (String) obj3, (k2.z0) obj2, null), 3);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                ArrayList arrayList = (ArrayList) obj5;
                l1.i iVar = (l1.i) obj;
                s8.j.f("$this$LazyColumn", iVar);
                iVar.q(arrayList.size(), new y2(i14, new b9.f(29), arrayList), new w3(1, arrayList), new s2.d(new s5(arrayList, (r8.c) obj3, (r8.a) obj4, (String) obj2), true, 802480018));
                return a0Var;
            case Logger.INFO /* 4 */:
                k2.z0 z0Var = (k2.z0) obj4;
                r8.c cVar2 = (r8.c) obj3;
                z0Var.setValue((xh) ((List) obj5).get(((Integer) obj).intValue()));
                Map map = (Map) ((k2.z0) obj2).getValue();
                if (map != null) {
                    cVar2.g(map.get((xh) z0Var.getValue()));
                }
                return a0Var;
            case 5:
                int i20 = 2;
                b9 b9Var = (b9) obj5;
                k2.j1 j1Var2 = b9Var.f1482c;
                s3 s3Var = (s3) obj4;
                ag agVar = (ag) obj3;
                String str = (String) obj2;
                l1.i iVar2 = (l1.i) obj;
                s8.j.f("$this$ListFrame", iVar2);
                int i21 = 8;
                int i22 = 6;
                if (b9Var.b().length() == 0) {
                    ArrayList arrayList2 = s3Var.f2171a;
                    iVar2.q(arrayList2.size(), new y2(i22, new vc(26), arrayList2), new ec(arrayList2, 7), new s2.d(new jk(arrayList2, agVar, str, i14), true, 802480018));
                    ArrayList arrayList3 = s3Var.f2172b;
                    iVar2.q(arrayList3.size(), new y2(7, new vc(27), arrayList3), new ec(arrayList3, 8), new s2.d(new jk(arrayList3, agVar, str, i20), true, 802480018));
                    String str2 = (String) b9Var.e.getValue();
                    if (str2 != null) {
                        if (a9.n.h0(str2)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            l1.i.p(iVar2, null, new s2.d(new com.oxprobabillity.hardtack.i2(str2, i22), true, -724249066), 3);
                        }
                    }
                } else {
                    List list = (List) j1Var2.getValue();
                    iVar2.q(list.size(), null, new ec(list, 6), new s2.d(new jk(list, agVar, str, i13), true, 802480018));
                    if (((Boolean) b9Var.f1483d.getValue()).booleanValue()) {
                        l1.i.p(iVar2, null, x5.D, 3);
                    } else if (((List) j1Var2.getValue()).isEmpty() && b9Var.b().length() > 1) {
                        l1.i.p(iVar2, null, new s2.d(new b2.k(i21, b9Var), true, 1122655747), 3);
                    }
                }
                return a0Var;
            case 6:
                r3.y yVar = (r3.y) obj4;
                d9.x xVar2 = (d9.x) obj3;
                k2.z0 z0Var2 = (k2.z0) obj2;
                d dVar2 = (d) obj5;
                e3.b bVar = (e3.b) obj;
                ArrayList arrayList4 = vo.f2320b;
                x8.c cVar3 = (x8.c) z.c.u(arrayList4).iterator();
                if (cVar3.R) {
                    int nextInt = cVar3.nextInt();
                    if (!cVar3.R) {
                        i10 = 2;
                    } else {
                        Object obj6 = arrayList4.get(nextInt);
                        String str3 = "get(...)";
                        s8.j.e("get(...)", obj6);
                        r3.l0 l0Var = (r3.l0) yVar;
                        float intBitsToFloat = Float.intBitsToFloat((int) (((e3.b) obj6).f3041a >> 32)) * ((int) (l0Var.f7925m0 >> 32));
                        long j13 = bVar.f3041a;
                        x8.c cVar4 = cVar3;
                        int i23 = (int) (j13 >> 32);
                        float intBitsToFloat2 = intBitsToFloat - Float.intBitsToFloat(i23);
                        Object obj7 = arrayList4.get(nextInt);
                        s8.j.e("get(...)", obj7);
                        i10 = 2;
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (((e3.b) obj7).f3041a & 4294967295L)) * ((int) (l0Var.f7925m0 & 4294967295L));
                        int i24 = (int) (j13 & 4294967295L);
                        float hypot = (float) Math.hypot(intBitsToFloat2, intBitsToFloat3 - Float.intBitsToFloat(i24));
                        nextInt = nextInt;
                        while (true) {
                            int nextInt2 = cVar4.nextInt();
                            ArrayList arrayList5 = vo.f2320b;
                            Object obj8 = arrayList5.get(nextInt2);
                            s8.j.e(str3, obj8);
                            String str4 = str3;
                            float intBitsToFloat4 = (Float.intBitsToFloat((int) (((e3.b) obj8).f3041a >> 32)) * ((int) (l0Var.f7925m0 >> 32))) - Float.intBitsToFloat(i23);
                            s8.j.e(str4, arrayList5.get(nextInt2));
                            int i25 = i24;
                            int i26 = i23;
                            double d10 = intBitsToFloat4;
                            int i27 = nextInt;
                            float hypot2 = (float) Math.hypot(d10, (((int) (l0Var.f7925m0 & 4294967295L)) * Float.intBitsToFloat((int) (((e3.b) r6).f3041a & 4294967295L))) - Float.intBitsToFloat(i25));
                            if (Float.compare(hypot, hypot2) > 0) {
                                nextInt = nextInt2;
                                hypot = hypot2;
                            } else {
                                nextInt = i27;
                            }
                            x8.c cVar5 = cVar4;
                            if (cVar5.R) {
                                cVar4 = cVar5;
                                i23 = i26;
                                i24 = i25;
                                str3 = str4;
                            }
                        }
                    }
                    if (nextInt != 43) {
                        ka.a(i10);
                        z0Var2.setValue(Integer.valueOf(nextInt));
                        d9.z.r(xVar2, null, null, new va(dVar2, null, 3), 3);
                    }
                    return a0Var;
                }
                throw new NoSuchElementException();
            case 7:
                s8.r rVar2 = (s8.r) obj5;
                d6.a aVar = (d6.a) obj4;
                o2 o2Var = (o2) obj3;
                b2.a aVar2 = (b2.a) obj2;
                l lVar2 = (l) obj;
                float floatValue = ((Number) lVar2.e.getValue()).floatValue() - rVar2.P;
                if (!f1.h1.a(floatValue)) {
                    if (!f1.h1.a(floatValue - aVar.e(o2Var, floatValue))) {
                        lVar2.a();
                        return a0Var;
                    }
                    rVar2.P += floatValue;
                }
                if (((Boolean) aVar2.g(Float.valueOf(rVar2.P))).booleanValue()) {
                    lVar2.a();
                }
                return a0Var;
            case 8:
                List list2 = (List) obj5;
                s8.s sVar = (s8.s) obj4;
                List list3 = (List) obj3;
                m1.n nVar2 = (m1.n) obj2;
                n1.b1 b1Var = (n1.b1) obj;
                v3.k1 k1Var = b1Var.e;
                if (k1Var != null) {
                    i11 = k1Var.b();
                } else {
                    i11 = 0;
                }
                int i28 = 0;
                while (i13 < i11) {
                    long j14 = 0;
                    if (nVar2.f6512q == f1.n1.P) {
                        v3.k1 k1Var2 = b1Var.e;
                        if (k1Var2 != null) {
                            j14 = k1Var2.c(i13);
                        }
                        j9 = j14 & 4294967295L;
                    } else {
                        v3.k1 k1Var3 = b1Var.e;
                        if (k1Var3 != null) {
                            j14 = k1Var3.c(i13);
                        }
                        j9 = j14 >> 32;
                    }
                    i28 += (int) j9;
                    i13++;
                }
                if (list2 != null) {
                    list2.add(Integer.valueOf(i28));
                }
                if (sVar.P != list3.size()) {
                    sVar.P++;
                }
                return a0Var;
            default:
                s1.q0 q0Var = (s1.q0) obj5;
                n4.w wVar = (n4.w) obj4;
                n4.v vVar = (n4.v) obj3;
                n4.j jVar = (n4.j) obj2;
                if (q0Var.b()) {
                    l0.a aVar3 = q0Var.f8397d;
                    s1.v vVar2 = q0Var.f8414v;
                    s1.v vVar3 = q0Var.f8415w;
                    a9.l lVar3 = new a9.l();
                    q2 q2Var = new q2(aVar3, vVar2, lVar3, 20);
                    n4.q qVar2 = wVar.f6874a;
                    qVar2.a(vVar, jVar, q2Var, vVar3);
                    n4.a0 a0Var2 = new n4.a0(wVar, qVar2);
                    wVar.f6875b.set(a0Var2);
                    lVar3.Q = a0Var2;
                    q0Var.e = a0Var2;
                }
                return new Object();
        }
    }

    public /* synthetic */ a(ArrayList arrayList, r8.c cVar, r8.a aVar, String str) {
        this.P = 3;
        this.Q = arrayList;
        this.S = cVar;
        this.R = aVar;
        this.T = str;
    }

    public /* synthetic */ a(ArrayList arrayList, s8.s sVar, List list, int i10, m1.n nVar) {
        this.P = 8;
        this.Q = arrayList;
        this.R = sVar;
        this.S = list;
        this.T = nVar;
    }

    public /* synthetic */ a(List list, k2.z0 z0Var, k2.z0 z0Var2, r8.c cVar) {
        this.P = 4;
        this.Q = list;
        this.R = z0Var;
        this.T = z0Var2;
        this.S = cVar;
    }

    public /* synthetic */ a(k2.z0 z0Var, k2.z0 z0Var2, String str, k2.z0 z0Var3) {
        this.P = 2;
        com.oxprobabillity.hardtack.h2 h2Var = com.oxprobabillity.hardtack.h2.f1698a;
        this.Q = z0Var;
        this.R = z0Var2;
        this.S = str;
        this.T = z0Var3;
    }

    public /* synthetic */ a(r3.y yVar, d9.x xVar, k2.z0 z0Var, d dVar) {
        this.P = 6;
        this.R = yVar;
        this.S = xVar;
        this.T = z0Var;
        this.Q = dVar;
    }
}
