package p2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class c extends d8.f implements n2.d {
    public static final c R = new c(k.e, 0);
    public final k P;
    public final int Q;

    public c(k kVar, int i10) {
        this.P = kVar;
        this.Q = i10;
    }

    @Override // n2.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e builder() {
        return new e(this);
    }

    public final c b(Object obj, q2.a aVar) {
        int i10;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        d5.d u10 = this.P.u(obj, i10, aVar, 0);
        if (u10 == null) {
            return this;
        }
        return new c((k) u10.f2871c, this.Q + u10.f2870b);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        int i10;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return this.P.d(i10, obj, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int i10;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return this.P.g(i10, obj, 0);
    }
}
