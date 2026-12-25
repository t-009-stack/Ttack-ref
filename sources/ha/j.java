package ha;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends w {
    public w e;

    public j(w wVar) {
        s8.j.f("delegate", wVar);
        this.e = wVar;
    }

    @Override // ha.w
    public final w a() {
        return this.e.a();
    }

    @Override // ha.w
    public final w b() {
        return this.e.b();
    }

    @Override // ha.w
    public final long c() {
        return this.e.c();
    }

    @Override // ha.w
    public final w d(long j7) {
        return this.e.d(j7);
    }

    @Override // ha.w
    public final boolean e() {
        return this.e.e();
    }

    @Override // ha.w
    public final void f() {
        this.e.f();
    }

    @Override // ha.w
    public final w g(long j7) {
        s8.j.f("unit", TimeUnit.MILLISECONDS);
        return this.e.g(j7);
    }
}
