package h2;

import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.xa;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v3 extends b.w {

    /* renamed from: d, reason: collision with root package name */
    public final d9.x f4405d;
    public final b1.d e;

    /* renamed from: f, reason: collision with root package name */
    public final jp f4406f;

    public v3(boolean z3, d9.x xVar, b1.d dVar, jp jpVar) {
        super(z3);
        this.f4405d = xVar;
        this.e = dVar;
        this.f4406f = jpVar;
    }

    @Override // b.w
    public final void a() {
        d9.z.r(this.f4405d, null, null, new xa(this, null, 17), 3);
    }

    @Override // b.w
    public final void b() {
        this.f4406f.a();
    }

    @Override // b.w
    public final void c(b.a aVar) {
        d9.z.r(this.f4405d, null, null, new u3(this, aVar, null, 0), 3);
    }

    @Override // b.w
    public final void d(b.a aVar) {
        d9.z.r(this.f4405d, null, null, new u3(this, aVar, null, 1), 3);
    }
}
