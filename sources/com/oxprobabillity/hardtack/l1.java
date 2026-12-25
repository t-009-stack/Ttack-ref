package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1(int i10, h8.c cVar, int i11) {
        super(i10, cVar);
        this.T = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((l1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((l1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((l1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((l1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((l1) m((h8.c) obj2, (g9.w) obj)).o(c8.a0.f1343a);
            default:
                return ((l1) m((h8.c) obj2, (k2.v1) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                l1 l1Var = new l1(2, cVar, 0);
                l1Var.U = obj;
                return l1Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                l1 l1Var2 = new l1(2, cVar, 1);
                l1Var2.U = obj;
                return l1Var2;
            case Logger.VERBOSE /* 2 */:
                l1 l1Var3 = new l1(2, cVar, 2);
                l1Var3.U = obj;
                return l1Var3;
            case Logger.DEBUG /* 3 */:
                l1 l1Var4 = new l1(2, cVar, 3);
                l1Var4.U = obj;
                return l1Var4;
            case Logger.INFO /* 4 */:
                l1 l1Var5 = new l1(2, cVar, 4);
                l1Var5.U = obj;
                return l1Var5;
            default:
                l1 l1Var6 = new l1(2, cVar, 5);
                l1Var6.U = obj;
                return l1Var6;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        Object d10;
        List list;
        Object d11;
        Object d12;
        Object d13;
        Object d14;
        boolean z3 = true;
        Object obj2 = null;
        switch (this.T) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                try {
                    r9.q qVar = h7.f1719c;
                    p1 p1Var = p1.f2026a;
                    String X = o8.j.X(new File(ym.b(), "catalog.json"));
                    qVar.getClass();
                    d10 = (List) qVar.a(X, new q9.d(s1.Companion.serializer(), 0));
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (d10 instanceof c8.l) {
                    d10 = null;
                }
                List list2 = (List) d10;
                if (list2 == null || list2.size() <= 500) {
                    list2 = null;
                }
                if (list2 == null) {
                    r9.q qVar2 = h7.f1719c;
                    String a10 = ym.a("Data/catalog.json");
                    qVar2.getClass();
                    list = (List) qVar2.a(a10, new q9.d(s1.Companion.serializer(), 0));
                } else {
                    list = list2;
                }
                j1 j1Var = new j1(list);
                if (list2 != null) {
                    p1 p1Var2 = p1.f2026a;
                    obj2 = new Long(new File(ym.b(), "catalog.json").lastModified());
                }
                return new c8.j(j1Var, obj2);
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                try {
                    c8.o oVar = gg.f1669a;
                    d11 = (List) gg.a("https://library.kiwix.org/catalog/v2/entries?count=-1", new b9.f(18));
                } catch (Throwable th2) {
                    d11 = za.b.d(th2);
                }
                if (d11 instanceof c8.l) {
                    d11 = null;
                }
                List list3 = (List) d11;
                if (list3 == null) {
                    return null;
                }
                if (list3.size() <= 500) {
                    list3 = null;
                }
                if (list3 == null) {
                    return null;
                }
                return new j1(list3);
            case Logger.VERBOSE /* 2 */:
                i8.a aVar3 = i8.a.P;
                za.b.H(obj);
                try {
                    fe feVar = fe.f1630a;
                    y7.i o10 = fe.o();
                    if (o10 != null) {
                        d12 = (List) o10.U.c(new v2.d(4));
                    } else {
                        d12 = null;
                    }
                } catch (Throwable th3) {
                    d12 = za.b.d(th3);
                }
                if (d12 instanceof c8.l) {
                    d12 = null;
                }
                List list4 = (List) d12;
                List list5 = d8.v.P;
                if (list4 == null) {
                    list4 = list5;
                }
                try {
                    y7.i iVar = fe.f1636h;
                    if (iVar != null) {
                        d13 = (List) iVar.U.c(new v2.d(4));
                    } else {
                        d13 = null;
                    }
                } catch (Throwable th4) {
                    d13 = za.b.d(th4);
                }
                if (!(d13 instanceof c8.l)) {
                    obj2 = d13;
                }
                List list6 = (List) obj2;
                if (list6 != null) {
                    list5 = list6;
                }
                return new c8.j(list4, list5);
            case Logger.DEBUG /* 3 */:
                i8.a aVar4 = i8.a.P;
                za.b.H(obj);
                try {
                    r9.q qVar3 = h7.f1719c;
                    c8.o oVar2 = gg.f1669a;
                    k2.j1 j1Var2 = zo.f2448a;
                    String str = (String) gg.a("https://oxdev.net/hardtack-android.json", new cm(14));
                    qVar3.getClass();
                    d14 = (qj) qVar3.a(str, qj.Companion.serializer());
                } catch (Throwable th5) {
                    d14 = za.b.d(th5);
                }
                if (d14 instanceof c8.l) {
                    return null;
                }
                return d14;
            case Logger.INFO /* 4 */:
                i8.a aVar5 = i8.a.P;
                za.b.H(obj);
                if (((g9.w) this.U) == g9.w.P) {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            default:
                i8.a aVar6 = i8.a.P;
                za.b.H(obj);
                if (((k2.v1) this.U) != k2.v1.P) {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }
}
