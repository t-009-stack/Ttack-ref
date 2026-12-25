package h2;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class z4 implements r8.e {
    public final /* synthetic */ int P;

    public /* synthetic */ z4(int i10) {
        this.P = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        h8.b bVar;
        boolean a10;
        boolean c10;
        i4.i iVar;
        Object a11;
        switch (this.P) {
            case 0:
                return Integer.valueOf(((v3.m0) obj).f(((Integer) obj2).intValue()));
            case BuildConfig.VERSION_CODE /* 1 */:
                return Integer.valueOf(((v3.m0) obj).O(((Integer) obj2).intValue()));
            case Logger.VERBOSE /* 2 */:
                return (t5) ((s5) obj2).f4360d.f4610g.getValue();
            case Logger.DEBUG /* 3 */:
                b8 b8Var = (b8) obj2;
                return z.c.K(Integer.valueOf(b8Var.f4099c.h()), Integer.valueOf(b8Var.f4100d.h()), Boolean.valueOf(b8Var.f4097a));
            case Logger.INFO /* 4 */:
                String str = (String) obj;
                h8.f fVar = (h8.f) obj2;
                s8.j.f("acc", str);
                s8.j.f("element", fVar);
                if (str.length() == 0) {
                    return fVar.toString();
                }
                return str + ", " + fVar;
            case 5:
                h8.h hVar = (h8.h) obj;
                h8.f fVar2 = (h8.f) obj2;
                s8.j.f("acc", hVar);
                s8.j.f("element", fVar2);
                h8.h l10 = hVar.l(fVar2.getKey());
                h8.i iVar2 = h8.i.P;
                if (l10 != iVar2) {
                    h8.d dVar = h8.d.P;
                    h8.e eVar = (h8.e) l10.C(dVar);
                    if (eVar == null) {
                        bVar = new h8.b(fVar2, l10);
                    } else {
                        h8.h l11 = l10.l(dVar);
                        if (l11 == iVar2) {
                            return new h8.b(eVar, fVar2);
                        }
                        bVar = new h8.b(eVar, new h8.b(fVar2, l11));
                    }
                    return bVar;
                }
                return fVar2;
            case 6:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 7:
                i4.g gVar = (i4.g) obj2;
                return z.c.a(gVar.Q, i4.e0.a(gVar.P, i4.e0.f4697b, (v2.b) obj));
            case 8:
                return Integer.valueOf(((t4.l) obj2).f8582a);
            case j1.d.f4947d /* 9 */:
                t4.p pVar = (t4.p) obj2;
                return z.c.a(Float.valueOf(pVar.f8586a), Float.valueOf(pVar.f8587b));
            case j1.d.f4948f /* 10 */:
                v2.b bVar2 = (v2.b) obj;
                t4.q qVar = (t4.q) obj2;
                u4.o oVar = new u4.o(qVar.f8589a);
                i4.d0 d0Var = i4.e0.f4718x;
                return z.c.a(i4.e0.a(oVar, d0Var, bVar2), i4.e0.a(new u4.o(qVar.f8590b), d0Var, bVar2));
            case 11:
                return Integer.valueOf(((m4.z) obj2).P);
            case 12:
                i4.m mVar = (i4.m) obj2;
                return z.c.a(mVar.f4766a, i4.e0.a(mVar.f4767b, i4.e0.f4704j, (v2.b) obj));
            case 13:
                return Float.valueOf(((t4.a) obj2).f8561a);
            case 14:
                v2.b bVar3 = (v2.b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(i4.e0.a((i4.e) list.get(i10), i4.e0.f4698c, bVar3));
                }
                return arrayList;
            case j1.d.f4950h /* 15 */:
                i4.o0 o0Var = (i4.o0) obj2;
                return z.c.a(Integer.valueOf((int) (o0Var.f4778a >> 32)), Integer.valueOf((int) (o0Var.f4778a & 4294967295L)));
            case 16:
                v2.b bVar4 = (v2.b) obj;
                f3.n0 n0Var = (f3.n0) obj2;
                return z.c.a(i4.e0.a(new f3.s(n0Var.f3560a), i4.e0.f4712r, bVar4), i4.e0.a(new e3.b(n0Var.f3561b), i4.e0.f4720z, bVar4), Float.valueOf(n0Var.f3562c));
            case 17:
                return Integer.valueOf(((t4.k) obj2).f8578a);
            case 18:
                return Integer.valueOf(((t4.m) obj2).f8583a);
            case 19:
                return Integer.valueOf(((t4.d) obj2).f8565a);
            case 20:
                return Integer.valueOf(((m4.v) obj2).f6596a);
            case 21:
                return Integer.valueOf(((m4.w) obj2).f6597a);
            case 22:
                v2.b bVar5 = (v2.b) obj;
                u4.o oVar2 = (u4.o) obj2;
                long j7 = u4.o.f8681c;
                if (oVar2 == null) {
                    a10 = false;
                } else {
                    a10 = u4.o.a(oVar2.f8682a, j7);
                }
                if (a10) {
                    return Boolean.FALSE;
                }
                return z.c.a(Float.valueOf(u4.o.c(oVar2.f8682a)), i4.e0.a(new u4.p(u4.o.b(oVar2.f8682a)), i4.e0.f4719y, bVar5));
            case 23:
                i4.l lVar = (i4.l) obj2;
                return z.c.a(lVar.f4759a, i4.e0.a(lVar.f4760b, i4.e0.f4704j, (v2.b) obj));
            case 24:
                long j9 = ((u4.p) obj2).f8683a;
                if (u4.p.a(j9, 8589934592L)) {
                    return 0;
                }
                if (u4.p.a(j9, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 25:
                e3.b bVar6 = (e3.b) obj2;
                if (bVar6 == null) {
                    c10 = false;
                } else {
                    c10 = e3.b.c(bVar6.f3041a, 9205357640488583168L);
                }
                if (c10) {
                    return Boolean.FALSE;
                }
                return z.c.a(Float.valueOf(Float.intBitsToFloat((int) (bVar6.f3041a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar6.f3041a & 4294967295L))));
            case 26:
                v2.b bVar7 = (v2.b) obj;
                i4.e eVar2 = (i4.e) obj2;
                Object obj3 = eVar2.f4692a;
                if (obj3 instanceof i4.u) {
                    iVar = i4.i.P;
                } else if (obj3 instanceof i4.g0) {
                    iVar = i4.i.Q;
                } else if (obj3 instanceof i4.r0) {
                    iVar = i4.i.R;
                } else if (obj3 instanceof i4.q0) {
                    iVar = i4.i.S;
                } else if (obj3 instanceof i4.m) {
                    iVar = i4.i.T;
                } else if (obj3 instanceof i4.l) {
                    iVar = i4.i.U;
                } else if (obj3 instanceof i4.i0) {
                    iVar = i4.i.V;
                } else {
                    throw new UnsupportedOperationException();
                }
                switch (iVar.ordinal()) {
                    case 0:
                        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle", obj3);
                        a11 = i4.e0.a((i4.u) obj3, i4.e0.f4702h, bVar7);
                        break;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle", obj3);
                        a11 = i4.e0.a((i4.g0) obj3, i4.e0.f4703i, bVar7);
                        break;
                    case Logger.VERBOSE /* 2 */:
                        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation", obj3);
                        a11 = i4.e0.a((i4.r0) obj3, i4.e0.f4699d, bVar7);
                        break;
                    case Logger.DEBUG /* 3 */:
                        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation", obj3);
                        a11 = i4.e0.a((i4.q0) obj3, i4.e0.e, bVar7);
                        break;
                    case Logger.INFO /* 4 */:
                        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url", obj3);
                        a11 = i4.e0.a((i4.m) obj3, i4.e0.f4700f, bVar7);
                        break;
                    case 5:
                        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable", obj3);
                        a11 = i4.e0.a((i4.l) obj3, i4.e0.f4701g, bVar7);
                        break;
                    case 6:
                        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation", obj3);
                        a11 = ((i4.i0) obj3).f4745a;
                        break;
                    default:
                        throw new RuntimeException();
                }
                return z.c.a(iVar, a11, Integer.valueOf(eVar2.f4693b), Integer.valueOf(eVar2.f4694c), eVar2.f4695d);
            case 27:
                v2.b bVar8 = (v2.b) obj;
                List list2 = ((p4.b) obj2).P;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    arrayList2.add(i4.e0.a((p4.a) list2.get(i11), i4.e0.B, bVar8));
                }
                return arrayList2;
            case 28:
                return ((p4.a) obj2).f7574a.toLanguageTag();
            default:
                v2.b bVar9 = (v2.b) obj;
                t4.i iVar3 = (t4.i) obj2;
                return z.c.a(i4.e0.a(new t4.f(iVar3.f8575a), i4.e0.D, bVar9), i4.e0.a(new t4.h(iVar3.f8576b), i4.e0.E, bVar9), i4.e0.a(new t4.g(iVar3.f8577c), i4.e0.F, bVar9));
        }
    }
}
