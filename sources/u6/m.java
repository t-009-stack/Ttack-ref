package u6;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends r6.u {

    /* renamed from: c, reason: collision with root package name */
    public static final l f8748c = new l(1, r6.t.P);

    /* renamed from: a, reason: collision with root package name */
    public final r6.l f8749a;

    /* renamed from: b, reason: collision with root package name */
    public final r6.t f8750b;

    public m(r6.l lVar, r6.t tVar) {
        this.f8749a = lVar;
        this.f8750b = tVar;
    }

    public final Serializable a(z6.b bVar, int i10) {
        int h6 = y.h(i10);
        if (h6 != 5) {
            if (h6 != 6) {
                if (h6 != 7) {
                    if (h6 == 8) {
                        bVar.K();
                        return null;
                    }
                    throw new IllegalStateException("Unexpected token: ".concat(e2.a.v(i10)));
                }
                return Boolean.valueOf(bVar.A());
            }
            return this.f8750b.a(bVar);
        }
        return bVar.M();
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        Object arrayList;
        String str;
        Serializable arrayList2;
        boolean z3;
        int O = bVar.O();
        int h6 = y.h(O);
        if (h6 != 0) {
            if (h6 != 2) {
                arrayList = null;
            } else {
                bVar.e();
                arrayList = new t6.n(true);
            }
        } else {
            bVar.c();
            arrayList = new ArrayList();
        }
        if (arrayList == null) {
            return a(bVar, O);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (bVar.v()) {
                if (arrayList instanceof Map) {
                    str = bVar.I();
                } else {
                    str = null;
                }
                int O2 = bVar.O();
                int h10 = y.h(O2);
                if (h10 != 0) {
                    if (h10 != 2) {
                        arrayList2 = null;
                    } else {
                        bVar.e();
                        arrayList2 = new t6.n(true);
                    }
                } else {
                    bVar.c();
                    arrayList2 = new ArrayList();
                }
                if (arrayList2 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (arrayList2 == null) {
                    arrayList2 = a(bVar, O2);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(str, arrayList2);
                }
                if (z3) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    bVar.l();
                } else {
                    bVar.m();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        if (obj == null) {
            cVar.p();
            return;
        }
        r6.u c10 = this.f8749a.c(new y6.a(obj.getClass()));
        if (c10 instanceof m) {
            cVar.g();
            cVar.m();
        } else {
            c10.write(cVar, obj);
        }
    }
}
