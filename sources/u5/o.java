package u5;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public int f8701a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final r f8702b;

    /* renamed from: c, reason: collision with root package name */
    public r f8703c;

    /* renamed from: d, reason: collision with root package name */
    public r f8704d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f8705f;

    public o(r rVar) {
        this.f8702b = rVar;
        this.f8703c = rVar;
    }

    public final void a() {
        this.f8701a = 1;
        this.f8703c = this.f8702b;
        this.f8705f = 0;
    }

    public final boolean b() {
        v5.a b10 = this.f8703c.f8718b.b();
        int a10 = b10.a(6);
        if ((a10 != 0 && ((ByteBuffer) b10.S).get(a10 + b10.P) != 0) || this.e == 65039) {
            return true;
        }
        return false;
    }
}
