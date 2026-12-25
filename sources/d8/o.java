package d8;

import com.github.luben.zstd.BuildConfig;
import h2.k1;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class o extends t {
    public static List A0(Iterable iterable, Comparator comparator) {
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return H0(iterable);
            }
            Object[] array = collection.toArray(new Object[0]);
            l.n0(array, comparator);
            return l.M(array);
        }
        List J0 = J0(iterable);
        s.V(J0, comparator);
        return J0;
    }

    public static long B0(Iterable iterable) {
        s8.j.f("<this>", iterable);
        Iterator it = iterable.iterator();
        long j7 = 0;
        while (it.hasNext()) {
            j7 += ((Number) it.next()).longValue();
        }
        return j7;
    }

    public static List C0(Iterable iterable, int i10) {
        Object next;
        s8.j.f("<this>", iterable);
        if (i10 >= 0) {
            if (i10 == 0) {
                return v.P;
            }
            if (iterable instanceof Collection) {
                if (i10 >= ((Collection) iterable).size()) {
                    return H0(iterable);
                }
                if (i10 == 1) {
                    if (iterable instanceof List) {
                        next = h0((List) iterable);
                    } else {
                        Iterator it = iterable.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                    }
                    return z.c.J(next);
                }
            }
            ArrayList arrayList = new ArrayList(i10);
            Iterator it2 = iterable.iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
                i11++;
                if (i11 == i10) {
                    break;
                }
            }
            return z.c.M(arrayList);
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Requested element count ", " is less than zero.").toString());
    }

    public static List D0(List list, int i10) {
        s8.j.f("<this>", list);
        if (i10 >= 0) {
            if (i10 == 0) {
                return v.P;
            }
            int size = list.size();
            if (i10 >= size) {
                return H0(list);
            }
            if (i10 == 1) {
                return z.c.J(o0(list));
            }
            ArrayList arrayList = new ArrayList(i10);
            if (list instanceof RandomAccess) {
                for (int i11 = size - i10; i11 < size; i11++) {
                    arrayList.add(list.get(i11));
                }
            } else {
                ListIterator listIterator = list.listIterator(size - i10);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Requested element count ", " is less than zero.").toString());
    }

    public static final void E0(Iterable iterable, AbstractCollection abstractCollection) {
        s8.j.f("<this>", iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static HashSet F0(ArrayList arrayList) {
        s8.j.f("<this>", arrayList);
        HashSet hashSet = new HashSet(c0.G(p.T(arrayList, 12)));
        E0(arrayList, hashSet);
        return hashSet;
    }

    public static int[] G0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            iArr[i10] = ((Number) obj).intValue();
            i10++;
        }
        return iArr;
    }

    public static List H0(Iterable iterable) {
        Object next;
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return I0(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return z.c.J(next);
            }
            return v.P;
        }
        return z.c.M(J0(iterable));
    }

    public static ArrayList I0(Collection collection) {
        s8.j.f("<this>", collection);
        return new ArrayList(collection);
    }

    public static final List J0(Iterable iterable) {
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            return I0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        E0(iterable, arrayList);
        return arrayList;
    }

    public static Set K0(Iterable iterable) {
        Object next;
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(c0.G(collection.size()));
                    E0(iterable, linkedHashSet);
                    return linkedHashSet;
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return h0.E(next);
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            E0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return linkedHashSet2;
                }
                return h0.E(linkedHashSet2.iterator().next());
            }
        }
        return x.P;
    }

    public static ArrayList L0(List list, List list2) {
        s8.j.f("<this>", list);
        s8.j.f("other", list2);
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(p.T(list, 10), p.T(list2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new c8.j(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static List M0(Iterable iterable) {
        s8.j.f("<this>", iterable);
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return v.P;
        }
        ArrayList arrayList = new ArrayList();
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            arrayList.add(new c8.j(next, next2));
            next = next2;
        }
        return arrayList;
    }

    public static final int Y(List list, int i10) {
        if (i10 >= 0 && i10 <= z.c.v(list)) {
            return z.c.v(list) - i10;
        }
        StringBuilder l10 = e2.a.l(i10, "Element index ", " must be in range [");
        l10.append(new x8.b(0, z.c.v(list), 1));
        l10.append("].");
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public static final int Z(List list, int i10) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        StringBuilder l10 = e2.a.l(i10, "Position index ", " must be in range [");
        l10.append(new x8.b(0, list.size(), 1));
        l10.append("].");
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public static double a0(ArrayList arrayList) {
        int size = arrayList.size();
        double d10 = 0.0d;
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            d10 += ((Number) obj).floatValue();
            i10++;
            if (i10 < 0) {
                z.c.O();
                throw null;
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return d10 / i10;
    }

    public static ArrayList b0(Iterable iterable, int i10) {
        Iterator x10;
        int i11;
        s8.j.f("<this>", iterable);
        ca.k.b(i10, i10);
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            List list = (List) iterable;
            int size = list.size();
            int i12 = size / i10;
            if (size % i10 == 0) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            ArrayList arrayList = new ArrayList(i12 + i11);
            int i13 = 0;
            while (i13 >= 0 && i13 < size) {
                int i14 = size - i13;
                if (i10 <= i14) {
                    i14 = i10;
                }
                ArrayList arrayList2 = new ArrayList(i14);
                for (int i15 = 0; i15 < i14; i15++) {
                    arrayList2.add(list.get(i15 + i13));
                }
                arrayList.add(arrayList2);
                i13 += i10;
            }
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = iterable.iterator();
        s8.j.f("iterator", it);
        if (!it.hasNext()) {
            x10 = u.P;
        } else {
            x10 = f2.b.x(new i0(i10, i10, it, false, null));
        }
        while (x10.hasNext()) {
            arrayList3.add((List) x10.next());
        }
        return arrayList3;
    }

    public static ArrayList c0(Iterable iterable, int i10, r8.c cVar) {
        Iterator x10;
        s8.j.f("<this>", iterable);
        ca.k.b(i10, i10);
        int i11 = 1;
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            List list = (List) iterable;
            int size = list.size();
            int i12 = size / i10;
            int i13 = 0;
            if (size % i10 == 0) {
                i11 = 0;
            }
            ArrayList arrayList = new ArrayList(i12 + i11);
            d dVar = new d(list);
            while (i13 >= 0 && i13 < size) {
                int i14 = size - i13;
                if (i10 <= i14) {
                    i14 = i10;
                }
                int i15 = i14 + i13;
                h0.j.c(i13, i15, dVar.S.size());
                dVar.Q = i13;
                dVar.R = i15 - i13;
                arrayList.add(cVar.g(dVar));
                i13 += i10;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = iterable.iterator();
        s8.j.f("iterator", it);
        if (!it.hasNext()) {
            x10 = u.P;
        } else {
            x10 = f2.b.x(new i0(i10, i10, it, true, null));
        }
        while (x10.hasNext()) {
            arrayList2.add(cVar.g((List) x10.next()));
        }
        return arrayList2;
    }

    public static boolean d0(Iterable iterable, Object obj) {
        int i10;
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            i10 = ((List) iterable).indexOf(obj);
        } else {
            Iterator it = iterable.iterator();
            int i11 = 0;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (i11 >= 0) {
                        if (s8.j.b(obj, next)) {
                            i10 = i11;
                            break;
                        }
                        i11++;
                    } else {
                        z.c.P();
                        throw null;
                    }
                } else {
                    i10 = -1;
                    break;
                }
            }
        }
        if (i10 < 0) {
            return false;
        }
        return true;
    }

    public static List e0(Iterable iterable) {
        LinkedHashSet linkedHashSet;
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            linkedHashSet = new LinkedHashSet((Collection) iterable);
        } else {
            linkedHashSet = new LinkedHashSet();
            E0(iterable, linkedHashSet);
        }
        return H0(linkedHashSet);
    }

    public static List f0(List list, int i10) {
        if (i10 >= 0) {
            if (i10 == 0) {
                return H0(list);
            }
            int size = list.size() - i10;
            if (size <= 0) {
                return v.P;
            }
            if (size == 1) {
                return z.c.J(o0(list));
            }
            ArrayList arrayList = new ArrayList(size);
            if (list instanceof RandomAccess) {
                int size2 = list.size();
                while (i10 < size2) {
                    arrayList.add(list.get(i10));
                    i10++;
                }
            } else {
                ListIterator listIterator = list.listIterator(i10);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Requested element count ", " is less than zero.").toString());
    }

    public static List g0(List list) {
        s8.j.f("<this>", list);
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return C0(list, size);
    }

    public static Object h0(List list) {
        s8.j.f("<this>", list);
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object i0(Iterable iterable) {
        s8.j.f("<this>", iterable);
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        return it.next();
    }

    public static Object j0(List list) {
        s8.j.f("<this>", list);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object k0(List list, int i10) {
        s8.j.f("<this>", list);
        if (i10 >= 0 && i10 < list.size()) {
            return list.get(i10);
        }
        return null;
    }

    public static final void l0(Iterable iterable, StringBuilder sb2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, r8.c cVar) {
        s8.j.f("<this>", iterable);
        sb2.append(charSequence2);
        int i10 = 0;
        for (Object obj : iterable) {
            i10++;
            if (i10 > 1) {
                sb2.append(charSequence);
            }
            a.a.b(sb2, obj, cVar);
        }
        sb2.append(charSequence3);
    }

    public static /* synthetic */ void m0(List list, StringBuilder sb2, k1 k1Var, int i10) {
        if ((i10 & 64) != 0) {
            k1Var = null;
        }
        l0(list, sb2, "\n", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "...", k1Var);
    }

    public static String n0(Iterable iterable, String str, String str2, String str3, r8.c cVar, int i10) {
        String str4;
        String str5;
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        String str6 = str;
        if ((i10 & 2) != 0) {
            str4 = BuildConfig.FLAVOR;
        } else {
            str4 = str2;
        }
        if ((i10 & 4) != 0) {
            str5 = BuildConfig.FLAVOR;
        } else {
            str5 = str3;
        }
        if ((i10 & 32) != 0) {
            cVar = null;
        }
        s8.j.f("<this>", iterable);
        s8.j.f("prefix", str4);
        StringBuilder sb2 = new StringBuilder();
        l0(iterable, sb2, str6, str4, str5, "...", cVar);
        return sb2.toString();
    }

    public static Object o0(List list) {
        s8.j.f("<this>", list);
        if (!list.isEmpty()) {
            return list.get(z.c.v(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object p0(Iterable iterable) {
        s8.j.f("<this>", iterable);
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object q0(List list) {
        s8.j.f("<this>", list);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable r0(List list) {
        s8.j.f("<this>", list);
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Comparable comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) < 0) {
                    comparable = comparable2;
                }
            }
            return comparable;
        }
        throw new NoSuchElementException();
    }

    public static Comparable s0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Comparable comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
            return comparable;
        }
        throw new NoSuchElementException();
    }

    public static ArrayList t0(List list, Object obj) {
        s8.j.f("<this>", list);
        ArrayList arrayList = new ArrayList(p.T(list, 10));
        boolean z3 = false;
        for (Object obj2 : list) {
            boolean z10 = true;
            if (!z3 && s8.j.b(obj2, obj)) {
                z3 = true;
                z10 = false;
            }
            if (z10) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static List u0(List list, Iterable iterable) {
        s8.j.f("<this>", list);
        Collection X = t.X(iterable);
        if (X.isEmpty()) {
            return H0(list);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!X.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList v0(Collection collection, Iterable iterable) {
        s8.j.f("<this>", collection);
        s8.j.f("elements", iterable);
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection2.size() + collection.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        t.W(iterable, arrayList2);
        return arrayList2;
    }

    public static ArrayList w0(Collection collection, Object obj) {
        s8.j.f("<this>", collection);
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List x0(Iterable iterable) {
        s8.j.f("<this>", iterable);
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return H0(iterable);
        }
        List J0 = J0(iterable);
        Collections.reverse(J0);
        return J0;
    }

    public static Object y0(List list) {
        s8.j.f("<this>", list);
        int size = list.size();
        if (size != 0) {
            if (size == 1) {
                return list.get(0);
            }
            throw new IllegalArgumentException("List has more than one element.");
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static List z0(Iterable iterable) {
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return H0(iterable);
            }
            Object[] array = collection.toArray(new Comparable[0]);
            Comparable[] comparableArr = (Comparable[]) array;
            s8.j.f("<this>", comparableArr);
            if (comparableArr.length > 1) {
                Arrays.sort(comparableArr);
            }
            return l.M(array);
        }
        List J0 = J0(iterable);
        if (((ArrayList) J0).size() > 1) {
            Collections.sort(J0);
        }
        return J0;
    }
}
