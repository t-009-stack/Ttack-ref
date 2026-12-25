package s1;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8366a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8367b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8368c;

    public /* synthetic */ l1(int i10, Object obj, Object obj2) {
        this.f8366a = i10;
        this.f8367b = obj;
        this.f8368c = obj2;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        ArrayList arrayList;
        ArrayList arrayList2;
        List list2;
        c8.j jVar;
        switch (this.f8366a) {
            case 0:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = list.get(i10);
                    if (!(((v3.m0) obj).i() instanceof m1)) {
                        arrayList3.add(obj);
                    }
                }
                List list3 = (List) ((r8.a) this.f8368c).a();
                if (list3 != null) {
                    ArrayList arrayList4 = new ArrayList(list3.size());
                    int size2 = list3.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        e3.c cVar = (e3.c) list3.get(i11);
                        if (cVar != null) {
                            float f10 = cVar.f3043b;
                            float f11 = cVar.f3042a;
                            v3.m0 m0Var = (v3.m0) arrayList3.get(i11);
                            int floor = (int) Math.floor(cVar.f3044c - f11);
                            float f12 = cVar.f3045d - f10;
                            arrayList2 = arrayList3;
                            list2 = list3;
                            v3.c1 e = m0Var.e(u4.b.b(floor, (int) Math.floor(f12), 5));
                            int round = Math.round(f11);
                            jVar = new c8.j(e, new u4.j((Math.round(f10) & 4294967295L) | (round << 32)));
                        } else {
                            arrayList2 = arrayList3;
                            list2 = list3;
                            jVar = null;
                        }
                        if (jVar != null) {
                            arrayList4.add(jVar);
                        }
                        i11++;
                        arrayList3 = arrayList2;
                        list3 = list2;
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                ArrayList arrayList5 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    Object obj2 = list.get(i12);
                    if (((v3.m0) obj2).i() instanceof m1) {
                        arrayList5.add(obj2);
                    }
                }
                return p0Var.x0(u4.a.h(j7), u4.a.g(j7), d8.w.P, new h(6, arrayList, m0.n(arrayList5, (r8.a) this.f8367b)));
            default:
                ((y4.w) this.f8367b).setParentLayoutDirection((u4.m) this.f8368c);
                return p0Var.x0(0, 0, d8.w.P, y4.c.T);
        }
    }
}
