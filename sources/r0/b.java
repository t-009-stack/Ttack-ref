package r0;

import a8.u0;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import f0.a0;
import f0.c0;
import f0.u2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static final double f7835h = Math.sqrt(2.3703703703703702d);

    /* renamed from: a, reason: collision with root package name */
    public final Size f7836a;

    /* renamed from: b, reason: collision with root package name */
    public final Rational f7837b;

    /* renamed from: c, reason: collision with root package name */
    public final Rational f7838c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f7839d;
    public final u0 e;

    /* renamed from: f, reason: collision with root package name */
    public final a0 f7840f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f7841g;

    public b(c0 c0Var, HashSet hashSet) {
        Rational rational;
        Size f10 = g0.f.f(c0Var.o().p());
        a0 o10 = c0Var.o();
        u0 u0Var = new u0(o10, f10);
        this.f7841g = new HashMap();
        this.f7836a = f10;
        if (f10.getWidth() / f10.getHeight() > f7835h) {
            rational = g0.b.f3747c;
        } else {
            rational = g0.b.f3745a;
        }
        f2.c.q("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + f10 + ") is " + rational + ".");
        this.f7837b = rational;
        Rational rational2 = g0.b.f3745a;
        if (rational.equals(rational2)) {
            rational2 = g0.b.f3747c;
        } else if (!rational.equals(g0.b.f3747c)) {
            throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
        }
        this.f7838c = rational2;
        this.f7840f = o10;
        this.f7839d = hashSet;
        this.e = u0Var;
    }

    public static Rect a(Size size, Size size2) {
        RectF rectF;
        RectF rectF2;
        Rational h6 = h(size2);
        int width = size.getWidth();
        int height = size.getHeight();
        Rational h10 = h(size);
        if (h6.floatValue() == h10.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (h6.floatValue() > h10.floatValue()) {
                float f10 = width;
                float floatValue = f10 / h6.floatValue();
                float f11 = (height - floatValue) / 2.0f;
                rectF = new RectF(0.0f, f11, f10, floatValue + f11);
            } else {
                float f12 = height;
                float floatValue2 = h6.floatValue() * f12;
                float f13 = (width - floatValue2) / 2.0f;
                rectF = new RectF(f13, 0.0f, floatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    public static boolean d(Size size, Size size2) {
        if (size.getHeight() <= size2.getHeight() && size.getWidth() <= size2.getWidth()) {
            return false;
        }
        return true;
    }

    public static Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final a b(u2 u2Var, Rect rect, int i10, boolean z3) {
        boolean z10;
        Size size;
        Size size2;
        Pair create;
        if (g0.f.c(i10)) {
            z10 = true;
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        } else {
            z10 = false;
        }
        if (z3) {
            Size f10 = g0.f.f(rect);
            Iterator it = c(u2Var).iterator();
            while (true) {
                if (it.hasNext()) {
                    Size size3 = (Size) it.next();
                    Size f11 = g0.f.f(a(size3, f10));
                    if (!d(f11, f10)) {
                        create = Pair.create(size3, f11);
                        break;
                    }
                } else {
                    create = Pair.create(f10, f10);
                    break;
                }
            }
            size = (Size) create.first;
            size2 = (Size) create.second;
        } else {
            Size f12 = g0.f.f(rect);
            List c10 = c(u2Var);
            Iterator it2 = c10.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Size size4 = (Size) it2.next();
                    Rational rational = g0.b.f3745a;
                    if (!g0.b.a(rational, f12)) {
                        rational = g0.b.f3747c;
                        if (!g0.b.a(rational, f12)) {
                            rational = h(f12);
                        }
                    }
                    if (!e(rational, size4) && !d(size4, f12)) {
                        size = size4;
                        break;
                    }
                } else {
                    Iterator it3 = c10.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            size = (Size) it3.next();
                            if (!d(size, f12)) {
                                break;
                            }
                        } else {
                            size = f12;
                            break;
                        }
                    }
                }
            }
            rect = a(f12, size);
            size2 = size;
        }
        a aVar = new a(rect, size2, size);
        if (z10) {
            return new a(new Rect(rect.top, rect.left, rect.bottom, rect.right), new Size(size2.getHeight(), size2.getWidth()), size);
        }
        return aVar;
    }

    public final List c(u2 u2Var) {
        Rational rational;
        if (this.f7839d.contains(u2Var)) {
            HashMap hashMap = this.f7841g;
            if (hashMap.containsKey(u2Var)) {
                List list = (List) hashMap.get(u2Var);
                Objects.requireNonNull(list);
                return list;
            }
            ArrayList w10 = this.e.w(u2Var);
            HashMap hashMap2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            int size = w10.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = w10.get(i10);
                i10++;
                Size size2 = (Size) obj;
                Iterator it = hashMap2.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        rational = (Rational) it.next();
                        if (g0.b.a(rational, size2)) {
                            break;
                        }
                    } else {
                        rational = null;
                        break;
                    }
                }
                if (rational != null) {
                    Size size3 = (Size) hashMap2.get(rational);
                    Objects.requireNonNull(size3);
                    if (size2.getHeight() <= size3.getHeight()) {
                        if (size2.getWidth() <= size3.getWidth()) {
                            if (size2.getWidth() == size3.getWidth() && size2.getHeight() == size3.getHeight()) {
                            }
                        }
                    }
                } else {
                    rational = h(size2);
                }
                arrayList.add(size2);
                hashMap2.put(rational, size2);
            }
            hashMap.put(u2Var, arrayList);
            return arrayList;
        }
        throw new IllegalArgumentException("Invalid child config: " + u2Var);
    }

    public final boolean e(Rational rational, Size size) {
        Rational rational2 = this.f7837b;
        if (!rational2.equals(rational) && !g0.b.a(rational, size)) {
            float floatValue = rational2.floatValue();
            float floatValue2 = rational.floatValue();
            Rational rational3 = g0.b.f3745a;
            if (!g0.b.a(rational3, size)) {
                rational3 = g0.b.f3747c;
                if (!g0.b.a(rational3, size)) {
                    rational3 = h(size);
                }
            }
            float floatValue3 = rational3.floatValue();
            if (floatValue != floatValue2 && floatValue2 != floatValue3) {
                if (floatValue > floatValue2) {
                    if (floatValue2 < floatValue3) {
                        return true;
                    }
                    return false;
                }
                if (floatValue2 > floatValue3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final ArrayList f(List list, boolean z3) {
        int i10;
        List list2;
        HashMap hashMap = new HashMap();
        Rational rational = g0.b.f3745a;
        hashMap.put(rational, new ArrayList());
        Rational rational2 = g0.b.f3747c;
        hashMap.put(rational2, new ArrayList());
        ArrayList arrayList = new ArrayList();
        arrayList.add(rational);
        arrayList.add(rational2);
        Iterator it = list.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            Size size = (Size) it.next();
            if (size.getHeight() > 0) {
                int size2 = arrayList.size();
                while (true) {
                    if (i10 < size2) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        Rational rational3 = (Rational) obj;
                        if (g0.b.a(rational3, size)) {
                            list2 = (List) hashMap.get(rational3);
                            break;
                        }
                    } else {
                        list2 = null;
                        break;
                    }
                }
                if (list2 == null) {
                    list2 = new ArrayList();
                    Rational h6 = h(size);
                    arrayList.add(h6);
                    hashMap.put(h6, list2);
                }
                list2.add(size);
            }
        }
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList2, new b8.a(12, h(this.f7836a)));
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        while (i10 < size3) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            Rational rational4 = (Rational) obj2;
            if (!rational4.equals(g0.b.f3747c) && !rational4.equals(g0.b.f3745a)) {
                List list3 = (List) hashMap.get(rational4);
                Objects.requireNonNull(list3);
                arrayList3.addAll(g(rational4, list3, z3));
            }
        }
        return arrayList3;
    }

    public final ArrayList g(Rational rational, List list, boolean z3) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (g0.b.a(rational, size)) {
                arrayList3.add(size);
            }
        }
        Collections.sort(arrayList3, new g0.c(true));
        HashSet hashSet = new HashSet(arrayList3);
        Iterator it2 = this.f7839d.iterator();
        while (true) {
            int i10 = 0;
            if (it2.hasNext()) {
                List<Size> c10 = c((u2) it2.next());
                if (!z3) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Size size2 : c10) {
                        if (!e(rational, size2)) {
                            arrayList4.add(size2);
                        }
                    }
                    c10 = arrayList4;
                }
                if (c10.isEmpty()) {
                    return new ArrayList();
                }
                if (!c10.isEmpty() && !arrayList3.isEmpty()) {
                    ArrayList arrayList5 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj = arrayList3.get(i11);
                        i11++;
                        Size size4 = (Size) obj;
                        Iterator it3 = c10.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            if (!d((Size) it3.next(), size4)) {
                                arrayList5.add(size4);
                                break;
                            }
                        }
                    }
                    arrayList3 = arrayList5;
                } else {
                    arrayList3 = new ArrayList();
                }
                if (!c10.isEmpty() && !arrayList3.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        arrayList2 = arrayList3;
                    } else {
                        arrayList2 = new ArrayList(new LinkedHashSet(arrayList3));
                    }
                    arrayList = new ArrayList();
                    int size5 = arrayList2.size();
                    while (i10 < size5) {
                        Object obj2 = arrayList2.get(i10);
                        i10++;
                        Size size6 = (Size) obj2;
                        Iterator it4 = c10.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                if (d((Size) it4.next(), size6)) {
                                    break;
                                }
                            } else {
                                arrayList.add(size6);
                                break;
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                } else {
                    arrayList = new ArrayList();
                }
                hashSet.retainAll(arrayList);
            } else {
                ArrayList arrayList6 = new ArrayList();
                int size7 = arrayList3.size();
                while (i10 < size7) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    Size size8 = (Size) obj3;
                    if (!hashSet.contains(size8)) {
                        arrayList6.add(size8);
                    }
                }
                return arrayList6;
            }
        }
    }
}
