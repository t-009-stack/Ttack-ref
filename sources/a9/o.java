package a9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class o extends a.a {
    public static String D(String str) {
        List list;
        Comparable comparable;
        int i10;
        String str2;
        s8.j.f("<this>", str);
        f fVar = new f(str);
        if (!fVar.hasNext()) {
            list = d8.v.P;
        } else {
            Object next = fVar.next();
            if (!fVar.hasNext()) {
                list = z.c.J(next);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (fVar.hasNext()) {
                    arrayList.add(fVar.next());
                }
                list = arrayList;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!n.h0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(d8.p.T(arrayList2, 10));
        int size = arrayList2.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList2.get(i12);
            i12++;
            String str3 = (String) obj2;
            int length = str3.length();
            int i13 = 0;
            while (true) {
                if (i13 < length) {
                    if (!z.c.G(str3.charAt(i13))) {
                        break;
                    }
                    i13++;
                } else {
                    i13 = -1;
                    break;
                }
            }
            if (i13 == -1) {
                i13 = str3.length();
            }
            arrayList3.add(Integer.valueOf(i13));
        }
        Iterator it = arrayList3.iterator();
        if (!it.hasNext()) {
            comparable = null;
        } else {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        }
        Integer num = (Integer) comparable;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        int length2 = str.length();
        list.size();
        int v10 = z.c.v(list);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list) {
            int i14 = i11 + 1;
            if (i11 >= 0) {
                String str4 = (String) obj3;
                if ((i11 == 0 || i11 == v10) && n.h0(str4)) {
                    str2 = null;
                } else {
                    str2 = n.X(i10, str4);
                }
                if (str2 != null) {
                    arrayList4.add(str2);
                }
                i11 = i14;
            } else {
                z.c.P();
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder(length2);
        d8.o.m0(arrayList4, sb2, null, 124);
        return sb2.toString();
    }

    public static String E(String str) {
        List list;
        s8.j.f("<this>", str);
        if (!n.h0("|")) {
            f fVar = new f(str);
            if (!fVar.hasNext()) {
                list = d8.v.P;
            } else {
                Object next = fVar.next();
                if (!fVar.hasNext()) {
                    list = z.c.J(next);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    while (fVar.hasNext()) {
                        arrayList.add(fVar.next());
                    }
                    list = arrayList;
                }
            }
            int length = str.length();
            list.size();
            int v10 = z.c.v(list);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            int i10 = 0;
            while (true) {
                String str2 = null;
                if (it.hasNext()) {
                    Object next2 = it.next();
                    int i11 = i10 + 1;
                    if (i10 >= 0) {
                        String str3 = (String) next2;
                        if ((i10 != 0 && i10 != v10) || !n.h0(str3)) {
                            int length2 = str3.length();
                            int i12 = 0;
                            while (true) {
                                if (i12 < length2) {
                                    if (!z.c.G(str3.charAt(i12))) {
                                        break;
                                    }
                                    i12++;
                                } else {
                                    i12 = -1;
                                    break;
                                }
                            }
                            if (i12 != -1 && u.Q(str3, "|", i12, false)) {
                                str2 = str3.substring("|".length() + i12);
                                s8.j.e("substring(...)", str2);
                            }
                            if (str2 == null) {
                                str2 = str3;
                            }
                        }
                        if (str2 != null) {
                            arrayList2.add(str2);
                        }
                        i10 = i11;
                    } else {
                        z.c.P();
                        throw null;
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder(length);
                    d8.o.m0(arrayList2, sb2, null, 124);
                    return sb2.toString();
                }
            }
        } else {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
    }
}
