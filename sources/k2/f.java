package k2;

import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements h8.g, p2 {
    public static final b1.z Q = new b1.z(12);
    public static final /* synthetic */ f R = new f(1);
    public static final f S = new f(2);
    public static final f T = new f(3);
    public static final f U = new f(4);
    public static final f V = new f(5);
    public final /* synthetic */ int P;

    public /* synthetic */ f(int i10) {
        this.P = i10;
    }

    public static final void b(f fVar) {
        g9.d0 d0Var;
        Object obj;
        q2.b bVar;
        int i10;
        Object obj2;
        g9.d0 d0Var2 = x1.f5693z;
        do {
            d0Var = x1.f5693z;
            obj = (n2.e) d0Var.getValue();
            bVar = (q2.b) obj;
            p2.c cVar = bVar.R;
            q2.a aVar = (q2.a) cVar.get(fVar);
            if (aVar != null) {
                Object obj3 = aVar.f7645a;
                Object obj4 = aVar.f7646b;
                p2.k kVar = cVar.P;
                if (fVar != null) {
                    i10 = fVar.hashCode();
                } else {
                    i10 = 0;
                }
                p2.k v10 = kVar.v(i10, fVar, 0);
                if (kVar != v10) {
                    if (v10 == null) {
                        cVar = p2.c.R;
                    } else {
                        cVar = new p2.c(v10, cVar.Q - 1);
                    }
                }
                r2.b bVar2 = r2.b.f7869a;
                if (obj3 != bVar2) {
                    Object obj5 = cVar.get(obj3);
                    s8.j.c(obj5);
                    cVar = cVar.b(obj3, new q2.a(((q2.a) obj5).f7645a, obj4));
                }
                if (obj4 != bVar2) {
                    Object obj6 = cVar.get(obj4);
                    s8.j.c(obj6);
                    cVar = cVar.b(obj4, new q2.a(obj3, ((q2.a) obj6).f7646b));
                }
                if (obj3 != bVar2) {
                    obj2 = bVar.P;
                } else {
                    obj2 = obj4;
                }
                if (obj4 != bVar2) {
                    obj3 = bVar.Q;
                }
                bVar = new q2.b(obj2, obj3, cVar);
            }
            if (obj != bVar) {
                Object obj7 = h9.c.f4503b;
                if (obj == null) {
                    obj = obj7;
                }
            } else {
                return;
            }
        } while (!d0Var.h(obj, bVar));
    }

    @Override // k2.p2
    public boolean a(Object obj, Object obj2) {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return false;
            case Logger.DEBUG /* 3 */:
                if (obj == obj2) {
                    return true;
                }
                return false;
            default:
                return s8.j.b(obj, obj2);
        }
    }

    public String toString() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return "NeverEqualPolicy";
            case Logger.DEBUG /* 3 */:
                return "ReferentialEqualityPolicy";
            case Logger.INFO /* 4 */:
            case 6:
            default:
                return super.toString();
            case 5:
                return "StructuralEqualityPolicy";
            case 7:
                return "Empty";
        }
    }
}
