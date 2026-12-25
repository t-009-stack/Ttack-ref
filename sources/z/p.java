package z;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final p f10517b;

    /* renamed from: c, reason: collision with root package name */
    public static final p f10518c;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f10519a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new f0.j1(0));
        f10517b = new p(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new f0.j1(1));
        f10518c = new p(linkedHashSet2);
    }

    public p(LinkedHashSet linkedHashSet) {
        this.f10519a = linkedHashSet;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        Iterator it = this.f10519a.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            List<f0.a0> unmodifiableList = Collections.unmodifiableList(arrayList2);
            f0.j1 j1Var = (f0.j1) nVar;
            j1Var.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (f0.a0 a0Var : unmodifiableList) {
                f2.c.d("The camera info doesn't contain internal implementation.", a0Var instanceof f0.a0);
                if (a0Var.f() == j1Var.f3212b) {
                    arrayList3.add(a0Var);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Iterator it = this.f10519a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar instanceof f0.j1) {
                Integer valueOf = Integer.valueOf(((f0.j1) nVar).f3212b);
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public final f0.c0 c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((f0.c0) it.next()).b());
        }
        ArrayList a10 = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            f0.c0 c0Var = (f0.c0) it2.next();
            if (a10.contains(c0Var.b())) {
                linkedHashSet2.add(c0Var);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (f0.c0) it3.next();
        }
        StringBuilder sb2 = new StringBuilder("Cams:");
        sb2.append(linkedHashSet.size());
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            f0.a0 o10 = ((f0.c0) it4.next()).o();
            sb2.append(" Id:" + o10.g() + "  Lens:" + o10.f());
        }
        String sb3 = sb2.toString();
        StringBuilder sb4 = new StringBuilder();
        LinkedHashSet linkedHashSet3 = this.f10519a;
        sb4.append("PhyId:null  Filters:" + linkedHashSet3.size());
        Iterator it5 = linkedHashSet3.iterator();
        while (it5.hasNext()) {
            n nVar = (n) it5.next();
            sb4.append(" Id:");
            nVar.getClass();
            sb4.append(n.f10496a);
            if (nVar instanceof f0.j1) {
                sb4.append(" LensFilter:");
                sb4.append(((f0.j1) nVar).f3212b);
            }
        }
        throw new IllegalArgumentException("No available camera can be found. " + sb3 + " " + sb4.toString());
    }
}
