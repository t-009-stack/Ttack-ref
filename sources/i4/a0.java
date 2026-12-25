package i4;

import com.github.luben.zstd.BuildConfig;
import d9.s1;
import f1.n1;
import java.util.List;
import java.util.Map;
import k2.f1;
import k2.g1;
import k2.j1;
import k2.p2;
import n1.z0;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a0 implements r8.e {
    public final /* synthetic */ int P;

    public /* synthetic */ a0(int i10) {
        this.P = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10;
        boolean z3 = false;
        int i11 = 0;
        Integer num = null;
        switch (this.P) {
            case 0:
                return Float.valueOf(((t4.f) obj2).f8571a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return Integer.valueOf(((t4.h) obj2).f8573a);
            case Logger.VERBOSE /* 2 */:
                return Integer.valueOf(((t4.g) obj2).f8572a);
            case Logger.DEBUG /* 3 */:
                return ((r0) obj2).f4797a;
            case Logger.INFO /* 4 */:
                v2.b bVar = (v2.b) obj;
                u uVar = (u) obj2;
                Object a10 = e0.a(new t4.k(uVar.f4801a), e0.f4713s, bVar);
                Object a11 = e0.a(new t4.m(uVar.f4802b), e0.f4714t, bVar);
                Object a12 = e0.a(new u4.o(uVar.f4803c), e0.f4718x, bVar);
                t4.q qVar = uVar.f4804d;
                t4.q qVar2 = t4.q.f8588c;
                Object a13 = e0.a(qVar, e0.f4707m, bVar);
                Object a14 = e0.a(uVar.e, f0.f4721a, bVar);
                t4.i iVar = uVar.f4805f;
                t4.i iVar2 = t4.i.f8574d;
                return z.c.a(a10, a11, a12, a13, a14, e0.a(iVar, e0.C, bVar), e0.a(new t4.e(uVar.f4806g), f0.f4723c, bVar), e0.a(new t4.d(uVar.f4807h), e0.f4715u, bVar), e0.a(uVar.f4808i, f0.f4724d, bVar));
            case 5:
                return ((q0) obj2).f4790a;
            case 6:
                v2.b bVar2 = (v2.b) obj;
                g0 g0Var = (g0) obj2;
                f3.s sVar = new f3.s(g0Var.f4725a.a());
                d0 d0Var = e0.f4712r;
                Object a15 = e0.a(sVar, d0Var, bVar2);
                u4.o oVar = new u4.o(g0Var.f4726b);
                d0 d0Var2 = e0.f4718x;
                Object a16 = e0.a(oVar, d0Var2, bVar2);
                m4.z zVar = g0Var.f4727c;
                m4.z zVar2 = m4.z.Q;
                Object a17 = e0.a(zVar, e0.f4708n, bVar2);
                Object a18 = e0.a(g0Var.f4728d, e0.f4716v, bVar2);
                Object a19 = e0.a(g0Var.e, e0.f4717w, bVar2);
                String str = g0Var.f4730g;
                Object a20 = e0.a(new u4.o(g0Var.f4731h), d0Var2, bVar2);
                Object a21 = e0.a(g0Var.f4732i, e0.f4709o, bVar2);
                Object a22 = e0.a(g0Var.f4733j, e0.f4706l, bVar2);
                p4.b bVar3 = g0Var.f4734k;
                p4.b bVar4 = p4.b.R;
                Object a23 = e0.a(bVar3, e0.A, bVar2);
                Object a24 = e0.a(new f3.s(g0Var.f4735l), d0Var, bVar2);
                Object a25 = e0.a(g0Var.f4736m, e0.f4705k, bVar2);
                f3.n0 n0Var = g0Var.f4737n;
                f3.n0 n0Var2 = f3.n0.f3559d;
                return z.c.a(a15, a16, a17, a18, a19, -1, str, a20, a21, a22, a23, a24, a25, e0.a(n0Var, e0.f4711q, bVar2));
            case 7:
                v2.b bVar5 = (v2.b) obj;
                m0 m0Var = (m0) obj2;
                g0 g0Var2 = m0Var.f4768a;
                l0.a aVar = e0.f4703i;
                return z.c.a(e0.a(g0Var2, aVar, bVar5), e0.a(m0Var.f4769b, aVar, bVar5), e0.a(m0Var.f4770c, aVar, bVar5), e0.a(m0Var.f4771d, aVar, bVar5));
            case 8:
                w wVar = (w) obj2;
                Boolean valueOf = Boolean.valueOf(wVar.f4812a);
                l0.a aVar2 = e0.f4696a;
                return z.c.a(valueOf, e0.a(new k(wVar.f4813b), f0.f4722b, (v2.b) obj));
            case j1.d.f4947d /* 9 */:
                return Integer.valueOf(((k) obj2).f4749a);
            case j1.d.f4948f /* 10 */:
                return Integer.valueOf(((t4.e) obj2).f8567a);
            case 11:
                t4.s sVar2 = (t4.s) obj2;
                return z.c.a(e0.a(new t4.r(sVar2.f8594a), f0.e, (v2.b) obj), Boolean.valueOf(sVar2.f8595b));
            case 12:
                return Integer.valueOf(((t4.r) obj2).f8591a);
            case 13:
                h8.f fVar = (h8.f) obj2;
                if (!(fVar instanceof s1)) {
                    return obj;
                }
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                }
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 1;
                }
                if (i10 == 0) {
                    return fVar;
                }
                return Integer.valueOf(i10 + 1);
            case 14:
                s1 s1Var = (s1) obj;
                h8.f fVar2 = (h8.f) obj2;
                if (s1Var != null) {
                    return s1Var;
                }
                if (!(fVar2 instanceof s1)) {
                    return null;
                }
                return (s1) fVar2;
            case j1.d.f4950h /* 15 */:
                return (i9.w) obj;
            case 16:
                float intValue = ((Integer) obj).intValue() / 2.0f;
                float f10 = -1.0f;
                if (((u4.m) obj2) != u4.m.P) {
                    f10 = (-1.0f) * (-1);
                }
                return Integer.valueOf(Math.round((1 + f10) * intValue));
            case 17:
                l1.w wVar2 = (l1.w) obj2;
                return z.c.K(Integer.valueOf(wVar2.e.f6074b.h()), Integer.valueOf(wVar2.e.f6075c.h()));
            case 18:
                ((Integer) obj2).getClass();
                return new m1.b(1);
            case 19:
                m1.v vVar = (m1.v) obj2;
                return z.c.K(Integer.valueOf(vVar.f6545d.f6074b.h()), Integer.valueOf(vVar.f6545d.f6075c.h()));
            case 20:
                Map d10 = ((z0) obj2).d();
                if (d10.isEmpty()) {
                    return null;
                }
                return d10;
            case 21:
                v2.b bVar6 = (v2.b) obj;
                n4.v vVar2 = (n4.v) obj2;
                return z.c.a(e0.a(vVar2.f6871a, e0.f4696a, bVar6), e0.a(new o0(vVar2.f6872b), e0.f4710p, bVar6));
            case 22:
                o1.b bVar7 = (o1.b) obj2;
                return z.c.K(Integer.valueOf(((g1) bVar7.f6947d.f7035c).h()), Float.valueOf(f2.e.k(((f1) bVar7.f6947d.f7036d).h(), -0.5f, 0.5f)), Integer.valueOf(bVar7.m()));
            case 23:
                s1.f1 f1Var = (s1.f1) obj2;
                Float valueOf2 = Float.valueOf(f1Var.f8305a.h());
                if (((n1) f1Var.f8309f.getValue()) == n1.P) {
                    z3 = true;
                }
                return z.c.K(valueOf2, Boolean.valueOf(z3));
            case 24:
                v2.b bVar8 = (v2.b) obj;
                k2.z0 z0Var = (k2.z0) obj2;
                if (z0Var instanceof w2.n) {
                    w2.n nVar = (w2.n) z0Var;
                    Object e = ((r8.e) n4.v.f6870d.Q).e(bVar8, nVar.getValue());
                    if (e == null) {
                        return null;
                    }
                    p2 e10 = nVar.e();
                    s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>", e10);
                    return new j1(e, e10);
                }
                throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
            case 25:
                v2.e eVar = (v2.e) obj2;
                Map map = eVar.P;
                y0.h0 h0Var = eVar.Q;
                Object[] objArr = h0Var.f9571b;
                Object[] objArr2 = h0Var.f9572c;
                long[] jArr = h0Var.f9570a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j7 = jArr[i12];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((255 & j7) < 128) {
                                    int i15 = (i12 << 3) + i14;
                                    Object obj3 = objArr[i15];
                                    Map d11 = ((v2.g) objArr2[i15]).d();
                                    if (d11.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, d11);
                                    }
                                }
                                j7 >>= 8;
                            }
                            if (i13 != 8) {
                            }
                        }
                        if (i12 != length) {
                            i12++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 26:
                return obj2;
            default:
                String str2 = (String) obj;
                List list = (List) obj2;
                s8.j.f("key", str2);
                s8.j.f("args", list);
                for (Object obj4 : list) {
                    int i16 = i11 + 1;
                    if (i11 >= 0) {
                        str2 = a9.u.P(str2, "{" + i11 + "}", (String) obj4);
                        i11 = i16;
                    } else {
                        z.c.P();
                        throw null;
                    }
                }
                return str2;
        }
    }
}
