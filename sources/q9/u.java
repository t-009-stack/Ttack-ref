package q9;

import com.oxprobabillity.hardtack.c7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends s0 {

    /* renamed from: l, reason: collision with root package name */
    public final o9.h f7800l;

    /* renamed from: m, reason: collision with root package name */
    public final c8.o f7801m;

    public u(String str, int i10) {
        super(str, null, i10);
        this.f7800l = o9.h.f7129h;
        this.f7801m = z.c.I(new c7(str, i10, this, 3));
    }

    @Override // q9.s0, o9.e
    public final f2.h c() {
        return this.f7800l;
    }

    @Override // q9.s0
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof o9.e)) {
                o9.e eVar = (o9.e) obj;
                if (eVar.c() != o9.h.f7129h || !this.f7786a.equals(eVar.b()) || !s8.j.b(q0.b(this), q0.b(eVar))) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // q9.s0
    public final int hashCode() {
        int i10;
        int hashCode = this.f7786a.hashCode();
        c8.r rVar = new c8.r(this);
        int i11 = 1;
        while (rVar.hasNext()) {
            int i12 = i11 * 31;
            String str = (String) rVar.next();
            if (str != null) {
                i10 = str.hashCode();
            } else {
                i10 = 0;
            }
            i11 = i12 + i10;
        }
        return (hashCode * 31) + i11;
    }

    @Override // q9.s0, o9.e
    public final o9.e j(int i10) {
        return ((o9.e[]) this.f7801m.getValue())[i10];
    }

    @Override // q9.s0
    public final String toString() {
        return d8.o.n0(new d8.a0(1, this), ", ", this.f7786a.concat("("), ")", null, 56);
    }
}
