package h2;

import com.github.luben.zstd.BuildConfig;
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
        i4.g0 g0Var;
        i4.g0 g0Var2;
        i4.g0 g0Var3;
        List list;
        u4.o oVar;
        Integer num;
        f3.s sVar;
        e3.b bVar;
        int i10 = this.P;
        i4.g0 g0Var4 = null;
        Float f10 = null;
        Integer num2 = null;
        u4.o oVar2 = null;
        String str = null;
        g0Var4 = null;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                f4.x.f((f4.a0) obj, 0);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                y8.d[] dVarArr = f4.x.f3704a;
                f4.z zVar = f4.v.f3687l;
                y8.d dVar = f4.x.f3704a[5];
                ((f4.a0) obj).a(zVar, Boolean.TRUE);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                y8.d[] dVarArr2 = f4.x.f3704a;
                f4.z zVar2 = f4.v.f3687l;
                y8.d dVar2 = f4.x.f3704a[5];
                ((f4.a0) obj).a(zVar2, Boolean.TRUE);
                return a0Var;
            case Logger.INFO /* 4 */:
                Integer num3 = (Integer) obj;
                num3.intValue();
                return num3;
            case 5:
                f4.k kVar = new f4.k(new f.c(9), new f.c(9), false);
                y8.d[] dVarArr3 = f4.x.f3704a;
                f4.z zVar3 = f4.v.f3696u;
                y8.d dVar3 = f4.x.f3704a[12];
                ((f4.a0) obj).a(zVar3, kVar);
                return a0Var;
            case 6:
                float f11 = i4.f4186a;
                return Boolean.TRUE;
            case 7:
                f4.x.j((f4.a0) obj);
                return a0Var;
            case 8:
                y8.d[] dVarArr4 = f4.x.f3704a;
                ((f4.a0) obj).a(f4.v.f3699x, a0Var);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                b1.n0 n0Var = (b1.n0) obj;
                n0Var.f644a = 6000;
                Float valueOf = Float.valueOf(90.0f);
                n0Var.a(valueOf, 300).f643b = j2.n.f5330a;
                n0Var.a(valueOf, 1500);
                Float valueOf2 = Float.valueOf(180.0f);
                n0Var.a(valueOf2, 1800);
                n0Var.a(valueOf2, 3000);
                Float valueOf3 = Float.valueOf(270.0f);
                n0Var.a(valueOf3, 3300);
                n0Var.a(valueOf3, 4500);
                Float valueOf4 = Float.valueOf(360.0f);
                n0Var.a(valueOf4, 4800);
                n0Var.a(valueOf4, 6000);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                y8.d[] dVarArr5 = f4.x.f3704a;
                f4.z zVar4 = f4.v.f3687l;
                y8.d dVar4 = f4.x.f3704a[5];
                ((f4.a0) obj).a(zVar4, Boolean.TRUE);
                return a0Var;
            case 11:
                k2.c0 c0Var = c7.f4109a;
                return a0Var;
            case 12:
                float f12 = y7.f4466a;
                return a0Var;
            case 13:
                f4.x.j((f4.a0) obj);
                return a0Var;
            case 14:
                f4.x.j((f4.a0) obj);
                return a0Var;
            case j1.d.f4950h /* 15 */:
                y8.d[] dVarArr6 = f4.x.f3704a;
                ((f4.a0) obj).a(f4.v.e, a0Var);
                return a0Var;
            case 16:
                List list2 = (List) obj;
                Object obj2 = list2.get(0);
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj2);
                int intValue = ((Integer) obj2).intValue();
                Object obj3 = list2.get(1);
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj3);
                int intValue2 = ((Integer) obj3).intValue();
                Object obj4 = list2.get(2);
                s8.j.d("null cannot be cast to non-null type kotlin.Boolean", obj4);
                return new b8(intValue, intValue2, ((Boolean) obj4).booleanValue());
            case 17:
                float f13 = i2.a.f4556a;
                return a0Var;
            case 18:
                x3.a2 a2Var = (x3.a2) obj;
                s8.j.d("null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode", a2Var);
                i2.s0 s0Var = (i2.s0) a2Var;
                s0Var.f4622e0 = false;
                x3.l.m(s0Var);
                return Boolean.FALSE;
            case 19:
                return Boolean.valueOf(!(((i4.b) obj) instanceof i4.u));
            case 20:
                i4.r rVar = (i4.r) obj;
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(rVar.f4792b);
                sb2.append(", ");
                return a1.a.o(sb2, rVar.f4793c, ')');
            case 21:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list3 = (List) obj;
                Object obj5 = list3.get(0);
                r8.c cVar = (r8.c) i4.e0.f4703i.R;
                Boolean bool = Boolean.FALSE;
                if (s8.j.b(obj5, bool) || obj5 == null) {
                    g0Var = null;
                } else {
                    g0Var = (i4.g0) cVar.g(obj5);
                }
                Object obj6 = list3.get(1);
                if (s8.j.b(obj6, bool) || obj6 == null) {
                    g0Var2 = null;
                } else {
                    g0Var2 = (i4.g0) cVar.g(obj6);
                }
                Object obj7 = list3.get(2);
                if (s8.j.b(obj7, bool) || obj7 == null) {
                    g0Var3 = null;
                } else {
                    g0Var3 = (i4.g0) cVar.g(obj7);
                }
                Object obj8 = list3.get(3);
                if (!s8.j.b(obj8, bool) && obj8 != null) {
                    g0Var4 = (i4.g0) cVar.g(obj8);
                }
                return new i4.m0(g0Var, g0Var2, g0Var3, g0Var4);
            case 22:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list4 = (List) obj;
                Object obj9 = list4.get(1);
                l0.a aVar = i4.e0.f4697b;
                if (s8.j.b(obj9, Boolean.FALSE) || obj9 == null) {
                    list = null;
                } else {
                    list = (List) ((r8.c) aVar.R).g(obj9);
                }
                Object obj10 = list4.get(0);
                if (obj10 != null) {
                    str = (String) obj10;
                }
                s8.j.c(str);
                return new i4.g(list, str);
            case 23:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new t4.l(((Integer) obj).intValue());
            case 24:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>", obj);
                List list5 = (List) obj;
                return new t4.p(((Number) list5.get(0)).floatValue(), ((Number) list5.get(1)).floatValue());
            case 25:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list6 = (List) obj;
                Object obj11 = list6.get(0);
                u4.p[] pVarArr = u4.o.f8680b;
                r8.c cVar2 = i4.e0.f4718x.Q;
                Boolean bool2 = Boolean.FALSE;
                s8.j.b(obj11, bool2);
                if (obj11 != null) {
                    oVar = (u4.o) cVar2.g(obj11);
                } else {
                    oVar = null;
                }
                s8.j.c(oVar);
                long j7 = oVar.f8682a;
                Object obj12 = list6.get(1);
                s8.j.b(obj12, bool2);
                if (obj12 != null) {
                    oVar2 = (u4.o) cVar2.g(obj12);
                }
                s8.j.c(oVar2);
                return new t4.q(j7, oVar2.f8682a);
            case 26:
                s8.j.d("null cannot be cast to non-null type kotlin.Int", obj);
                return new m4.z(((Integer) obj).intValue());
            case 27:
                s8.j.d("null cannot be cast to non-null type kotlin.Float", obj);
                return new t4.a(((Float) obj).floatValue());
            case 28:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list7 = (List) obj;
                Object obj13 = list7.get(0);
                if (obj13 != null) {
                    num = (Integer) obj13;
                } else {
                    num = null;
                }
                s8.j.c(num);
                int intValue3 = num.intValue();
                Object obj14 = list7.get(1);
                if (obj14 != null) {
                    num2 = (Integer) obj14;
                }
                s8.j.c(num2);
                return new i4.o0(i4.f0.b(intValue3, num2.intValue()));
            default:
                s8.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                int i11 = f3.s.f3587h;
                Boolean bool3 = Boolean.FALSE;
                s8.j.b(obj15, bool3);
                if (obj15 != null) {
                    if (s8.j.b(obj15, Boolean.FALSE)) {
                        sVar = new f3.s(f3.s.f3586g);
                    } else {
                        sVar = new f3.s(f3.y.c(((Integer) obj15).intValue()));
                    }
                } else {
                    sVar = null;
                }
                s8.j.c(sVar);
                long j9 = sVar.f3588a;
                Object obj16 = list8.get(1);
                i4.d0 d0Var = i4.e0.f4720z;
                s8.j.b(obj16, bool3);
                if (obj16 != null) {
                    bVar = (e3.b) d0Var.Q.g(obj16);
                } else {
                    bVar = null;
                }
                s8.j.c(bVar);
                long j10 = bVar.f3041a;
                Object obj17 = list8.get(2);
                if (obj17 != null) {
                    f10 = (Float) obj17;
                }
                s8.j.c(f10);
                return new f3.n0(j9, j10, f10.floatValue());
        }
    }
}
