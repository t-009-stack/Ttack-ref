package f0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3151a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3152b;

    public /* synthetic */ e0(int i10, Object obj) {
        this.f3151a = i10;
        this.f3152b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, java.lang.Iterable] */
    @Override // f0.r1
    public final void a(Object obj) {
        s.m mVar;
        d8.v vVar;
        switch (this.f3151a) {
            case 0:
                List list = (List) obj;
                if (((f0) this.f3152b).f3173h.get() && (mVar = ((f0) this.f3152b).f3169c) != null) {
                    if (list != null) {
                        ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
                        Iterator it = list.iterator();
                        while (true) {
                            vVar = arrayList;
                            if (it.hasNext()) {
                                arrayList.add(((z.o) it.next()).a());
                            }
                        }
                    } else {
                        vVar = d8.v.P;
                    }
                    try {
                        mVar.e(vVar);
                        LinkedHashSet<String> a10 = mVar.a();
                        ArrayList arrayList2 = new ArrayList(d8.p.T(a10, 10));
                        for (String str : a10) {
                            s8.j.c(str);
                            arrayList2.add(new z.o(z.c.L(str), null));
                        }
                        f0 f0Var = (f0) this.f3152b;
                        List H0 = d8.o.H0(f0Var.f3172g);
                        if (!arrayList2.equals(H0)) {
                            Set K0 = d8.o.K0(H0);
                            Set K02 = d8.o.K0(arrayList2);
                            Set B = d8.h0.B(K02, K0);
                            Set B2 = d8.h0.B(K0, K02);
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList(d8.p.T(arrayList2, 10));
                            int size = arrayList2.size();
                            int i10 = 0;
                            while (i10 < size) {
                                Object obj2 = arrayList2.get(i10);
                                i10++;
                                arrayList4.add(((z.o) obj2).a());
                            }
                            try {
                                Iterator it2 = B2.iterator();
                                while (it2.hasNext()) {
                                    f0Var.c(((z.o) it2.next()).a());
                                }
                                j0 j0Var = f0Var.f3170d;
                                if (j0Var != null) {
                                    f2.c.q("CameraPresencePrvdr", "Updating CameraRepository...");
                                    j0Var.a(arrayList4);
                                    arrayList3.add(j0Var);
                                    f2.c.q("CameraPresencePrvdr", "CameraRepository updated successfully.");
                                }
                                if (!f0Var.f3174i.isEmpty()) {
                                    f2.c.q("CameraPresencePrvdr", "Updating " + f0Var.f3174i.size() + " dependent listeners...");
                                    Iterator it3 = f0Var.f3174i.iterator();
                                    while (it3.hasNext()) {
                                        i1 i1Var = (i1) it3.next();
                                        i1Var.a(arrayList4);
                                        arrayList3.add(i1Var);
                                    }
                                }
                                f0Var.f3172g = arrayList2;
                                Iterator it4 = B.iterator();
                                while (it4.hasNext()) {
                                    f0Var.a(((z.o) it4.next()).a());
                                }
                                f0Var.b(B, B2);
                                return;
                            } catch (Exception e) {
                                f2.c.v("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e);
                                ArrayList arrayList5 = new ArrayList(d8.p.T(H0, 10));
                                Iterator it5 = H0.iterator();
                                while (it5.hasNext()) {
                                    arrayList5.add(((z.o) it5.next()).a());
                                }
                                Iterator it6 = new d8.e0(arrayList3).iterator();
                                while (true) {
                                    d8.d0 d0Var = (d8.d0) it6;
                                    if (((ListIterator) d0Var.Q).hasPrevious()) {
                                        i1 i1Var2 = (i1) ((ListIterator) d0Var.Q).previous();
                                        try {
                                            i1Var2.a(arrayList5);
                                        } catch (Exception e10) {
                                            f2.c.v("CameraPresencePrvdr", "Failed to rollback listener: " + i1Var2, e10);
                                        }
                                    } else {
                                        Iterator it7 = B2.iterator();
                                        while (it7.hasNext()) {
                                            f0Var.a(((z.o) it7.next()).a());
                                        }
                                        Iterator it8 = B.iterator();
                                        while (it8.hasNext()) {
                                            f0Var.c(((z.o) it8.next()).a());
                                        }
                                        return;
                                    }
                                }
                            }
                        } else {
                            return;
                        }
                    } catch (Exception e11) {
                        f2.c.v("CameraPresencePrvdr", "CameraFactory failed to update. Triggering refresh.", e11);
                        d6.a aVar = ((f0) this.f3152b).e;
                        if (aVar != null) {
                            aVar.f();
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
                break;
            default:
                ((k5.a) this.f3152b).accept(obj);
                return;
        }
    }

    @Override // f0.r1
    public final void onError(Throwable th) {
        switch (this.f3151a) {
            case 0:
                s8.j.f("t", th);
                f0 f0Var = (f0) this.f3152b;
                if (f0Var.f3173h.get()) {
                    f2.c.v("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", th);
                    d6.a aVar = f0Var.e;
                    if (aVar != null) {
                        aVar.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                f2.c.v("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
                return;
        }
    }
}
