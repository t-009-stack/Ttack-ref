package b6;

import b1.e2;
import d8.t;
import d8.v;
import g9.d0;
import g9.q;
import g9.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f836a = u.b(h.f849x);

    /* renamed from: b, reason: collision with root package name */
    public final d0 f837b;

    /* renamed from: c, reason: collision with root package name */
    public final q f838c;

    /* renamed from: d, reason: collision with root package name */
    public final d8.k f839d;
    public final d8.k e;

    /* renamed from: f, reason: collision with root package name */
    public d f840f;

    /* renamed from: g, reason: collision with root package name */
    public int f841g;

    /* renamed from: h, reason: collision with root package name */
    public f f842h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f843i;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f844j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f845k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f846l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f847m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f848n;

    public g() {
        d0 b10 = u.b(new e());
        this.f837b = b10;
        this.f838c = new q(b10);
        this.f839d = new d8.k();
        this.e = new d8.k();
        this.f843i = new LinkedHashSet();
        this.f844j = new LinkedHashSet();
        this.f845k = new LinkedHashSet();
    }

    public final void a(e2 e2Var, f fVar, int i10) {
        LinkedHashSet linkedHashSet;
        boolean z3;
        s8.j.f("dispatcher", e2Var);
        if (fVar.f834a == null) {
            if (i10 != 0) {
                if (i10 != 1) {
                    linkedHashSet = this.f843i;
                } else {
                    linkedHashSet = this.f844j;
                }
            } else {
                linkedHashSet = this.f845k;
            }
            linkedHashSet.add(fVar);
            fVar.f834a = e2Var;
            s8.j.f("history", (e) this.f838c.P.getValue());
            if (i10 != 0) {
                if (i10 != 1) {
                    z3 = this.f848n;
                } else {
                    z3 = this.f846l;
                }
            } else {
                z3 = this.f847m;
            }
            fVar.b(z3);
            return;
        }
        throw new IllegalArgumentException(("Input '" + fVar + "' is already added to dispatcher " + fVar.f834a + '.').toString());
    }

    public final void b() {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        e eVar;
        boolean z14 = true;
        d8.k kVar = this.f839d;
        if (kVar == null || !kVar.isEmpty()) {
            Iterator it = kVar.iterator();
            while (it.hasNext()) {
                if (((d) it.next()).f830b) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        d8.k kVar2 = this.e;
        if (kVar2 == null || !kVar2.isEmpty()) {
            Iterator it2 = kVar2.iterator();
            while (it2.hasNext()) {
                if (((d) it2.next()).f830b) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        if (!z3 && !z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (this.f847m != z3) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (this.f846l != z10) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (this.f848n == z11) {
            z14 = false;
        }
        LinkedHashSet linkedHashSet = this.f845k;
        if (z12) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((f) it3.next()).b(z3);
            }
        }
        LinkedHashSet linkedHashSet2 = this.f844j;
        if (z13) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((f) it4.next()).b(z10);
            }
        }
        LinkedHashSet linkedHashSet3 = this.f843i;
        if (z14) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((f) it5.next()).b(z11);
            }
        }
        this.f847m = z3;
        this.f846l = z10;
        this.f848n = z11;
        d dVar = this.f840f;
        if (dVar == null) {
            dVar = c(0);
        }
        d dVar2 = this.f840f;
        if (dVar2 == null) {
            dVar2 = c(0);
        }
        if (s8.j.b(dVar2, dVar)) {
            if (dVar2 == null) {
                eVar = new e();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = kVar.iterator();
                while (it6.hasNext()) {
                    boolean z15 = ((d) it6.next()).f830b;
                }
                Iterator<E> it7 = kVar2.iterator();
                while (it7.hasNext()) {
                    boolean z16 = ((d) it7.next()).f830b;
                }
                u8.b bVar = dVar2.f829a;
                e8.c e = z.c.e();
                t.W(arrayList, e);
                e.add(bVar);
                t.W(v.P, e);
                eVar = new e(z.c.c(e), arrayList.size());
            }
            d0 d0Var = this.f837b;
            if (!s8.j.b((e) d0Var.getValue(), eVar)) {
                d0Var.h(null, eVar);
                Iterator it8 = linkedHashSet.iterator();
                while (it8.hasNext()) {
                    ((f) it8.next()).getClass();
                }
                Iterator it9 = linkedHashSet2.iterator();
                while (it9.hasNext()) {
                    ((f) it9.next()).getClass();
                }
                Iterator it10 = linkedHashSet3.iterator();
                while (it10.hasNext()) {
                    ((f) it10.next()).getClass();
                }
            }
        }
    }

    public final d c(int i10) {
        Object obj;
        Object obj2;
        d8.k kVar = this.e;
        d8.k kVar2 = this.f839d;
        Object obj3 = null;
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 == 1) {
                    Iterator it = kVar2.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).getClass();
                    }
                    Iterator it2 = kVar.iterator();
                    while (it2.hasNext()) {
                        ((d) it2.next()).getClass();
                    }
                    return null;
                }
                throw new IllegalStateException(("Unsupported direction: '" + i10 + "'.").toString());
            }
            Iterator it3 = kVar2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    obj2 = it3.next();
                    if (((d) obj2).f830b) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            d dVar = (d) obj2;
            if (dVar == null) {
                Iterator it4 = kVar.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next = it4.next();
                    if (((d) next).f830b) {
                        obj3 = next;
                        break;
                    }
                }
                return (d) obj3;
            }
            return dVar;
        }
        Iterator it5 = kVar2.iterator();
        while (true) {
            if (it5.hasNext()) {
                obj = it5.next();
                if (((d) obj).f830b) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        d dVar2 = (d) obj;
        if (dVar2 == null) {
            Iterator it6 = kVar.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                Object next2 = it6.next();
                if (((d) next2).f830b) {
                    obj3 = next2;
                    break;
                }
            }
            return (d) obj3;
        }
        return dVar2;
    }
}
