package j0;

import f0.q2;
import f0.t;
import s.y;
import z.s0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final t f4906a;

    public c(t tVar) {
        this.f4906a = tVar;
    }

    @Override // z.s0
    public final q2 a() {
        return this.f4906a.a();
    }

    @Override // z.s0
    public final int b() {
        int h6 = y.h(this.f4906a.b());
        if (h6 == 1) {
            return 2;
        }
        if (h6 == 2) {
            return 3;
        }
        if (h6 == 3) {
            return 1;
        }
        return 0;
    }

    @Override // z.s0
    public final long c() {
        return this.f4906a.c();
    }
}
