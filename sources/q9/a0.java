package q9;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 extends s0 {

    /* renamed from: l, reason: collision with root package name */
    public final boolean f7703l;

    public a0(String str, b0 b0Var) {
        super(str, b0Var, 1);
        this.f7703l = true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [c8.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [c8.g, java.lang.Object] */
    @Override // q9.s0
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a0) {
                o9.e eVar = (o9.e) obj;
                if (this.f7786a.equals(eVar.b())) {
                    a0 a0Var = (a0) obj;
                    if (a0Var.f7703l && Arrays.equals((o9.e[]) this.f7794j.getValue(), (o9.e[]) a0Var.f7794j.getValue())) {
                        int d10 = eVar.d();
                        int i10 = this.f7788c;
                        if (i10 == d10) {
                            for (int i11 = 0; i11 < i10; i11++) {
                                if (s8.j.b(j(i11).b(), eVar.j(i11).b()) && s8.j.b(j(i11).c(), eVar.j(i11).c())) {
                                }
                            }
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // o9.e
    public final boolean f() {
        return this.f7703l;
    }

    @Override // q9.s0
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
