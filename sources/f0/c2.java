package f0;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c2 implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f3136a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final d2 f3137b;

    public c2(d2 d2Var) {
        this.f3137b = d2Var;
    }

    @Override // f0.d2
    public final void a(g2 g2Var) {
        if (!this.f3136a.get()) {
            this.f3137b.a(g2Var);
        }
    }

    public final void b() {
        this.f3136a.set(true);
    }
}
