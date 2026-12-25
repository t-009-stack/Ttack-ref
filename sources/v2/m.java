package v2;

import i4.a0;
import java.util.Arrays;
import k2.r;
import k2.s;
import s1.i1;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final l0.a f8997a = new l0.a(25, new a0(26), new d(1));

    public static final String a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final l0.a b(r8.e eVar, r8.c cVar) {
        com.oxprobabillity.hardtack.m mVar = new com.oxprobabillity.hardtack.m(eVar);
        w.b(1, cVar);
        return new l0.a(25, mVar, cVar);
    }

    public static final Object c(Object[] objArr, r8.a aVar, r rVar, int i10) {
        return d(Arrays.copyOf(objArr, objArr.length), f8997a, aVar, rVar, ((i10 << 6) & 7168) | 384);
    }

    public static final Object d(Object[] objArr, l lVar, r8.a aVar, r rVar, int i10) {
        Object[] objArr2;
        l lVar2;
        boolean z3;
        final Object obj;
        Object obj2;
        Object e;
        long j7 = rVar.T;
        z.c.d(36);
        final String l10 = Long.toString(j7, 36);
        s8.j.e("toString(...)", l10);
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>", lVar);
        final g gVar = (g) rVar.k(j.f8996a);
        Object Q = rVar.Q();
        Object obj3 = null;
        Object obj4 = k2.m.f5607a;
        if (Q == obj4) {
            if (gVar != null && (e = gVar.e(l10)) != null) {
                obj2 = lVar.h(e);
            } else {
                obj2 = null;
            }
            if (obj2 == null) {
                obj2 = aVar.a();
            }
            objArr2 = objArr;
            lVar2 = lVar;
            Object bVar = new b(lVar2, gVar, l10, obj2, objArr2);
            rVar.m0(bVar);
            Q = bVar;
        } else {
            objArr2 = objArr;
            lVar2 = lVar;
        }
        final b bVar2 = (b) Q;
        if (Arrays.equals(objArr2, bVar2.T)) {
            obj3 = bVar2.S;
        }
        if (obj3 == null) {
            obj3 = aVar.a();
        }
        boolean i11 = rVar.i(bVar2);
        if ((((i10 & 112) ^ 48) > 32 && rVar.i(lVar2)) || (i10 & 48) == 32) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean i12 = i11 | z3 | rVar.i(gVar) | rVar.g(l10) | rVar.i(obj3) | rVar.i(objArr2);
        Object Q2 = rVar.Q();
        if (!i12 && Q2 != obj4) {
            obj = obj3;
        } else {
            final Object[] objArr3 = objArr2;
            obj = obj3;
            final l lVar3 = lVar2;
            Object obj5 = new r8.a() { // from class: v2.a
                @Override // r8.a
                public final Object a() {
                    boolean z10;
                    b bVar3 = b.this;
                    g gVar2 = bVar3.Q;
                    g gVar3 = gVar;
                    boolean z11 = true;
                    if (gVar2 != gVar3) {
                        bVar3.Q = gVar3;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    String str = bVar3.R;
                    String str2 = l10;
                    if (!s8.j.b(str, str2)) {
                        bVar3.R = str2;
                    } else {
                        z11 = z10;
                    }
                    bVar3.P = lVar3;
                    bVar3.S = obj;
                    bVar3.T = objArr3;
                    f fVar = bVar3.U;
                    if (fVar != null && z11) {
                        ((h) fVar).e();
                        bVar3.U = null;
                        bVar3.c();
                    }
                    return c8.a0.f1343a;
                }
            };
            rVar.m0(obj5);
            Q2 = obj5;
        }
        s.i((r8.a) Q2, rVar);
        return obj;
    }

    public static final Object e(Object[] objArr, l lVar, r8.a aVar, r rVar, int i10) {
        return d(Arrays.copyOf(objArr, objArr.length), lVar, aVar, rVar, ((i10 << 3) & 7168) | 384);
    }

    public static final e f(r rVar) {
        rVar.c0(1967007413);
        Object[] objArr = new Object[0];
        Object Q = rVar.Q();
        if (Q == k2.m.f5607a) {
            Q = new i1(2);
            rVar.m0(Q);
        }
        e eVar = (e) e(objArr, e.T, (r8.a) Q, rVar, 384);
        eVar.R = (g) rVar.k(j.f8996a);
        rVar.q(false);
        return eVar;
    }
}
