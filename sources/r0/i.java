package r0;

import f0.a0;
import f0.a1;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends a1 {

    /* renamed from: b, reason: collision with root package name */
    public final String f7859b;

    /* renamed from: c, reason: collision with root package name */
    public int f7860c;

    public i(a0 a0Var) {
        super(a0Var);
        this.f7859b = "virtual-" + a0Var.g() + "-" + UUID.randomUUID().toString();
    }

    @Override // f0.a1, f0.a0
    public final int e() {
        return k(0);
    }

    @Override // f0.a1, f0.a0
    public final String g() {
        return this.f7859b;
    }

    @Override // f0.a1, f0.a0
    public final int k(int i10) {
        return g0.f.i(this.f3124a.k(i10) - this.f7860c);
    }
}
