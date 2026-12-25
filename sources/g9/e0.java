package g9;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends h9.d {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f3929a = new AtomicReference(null);

    @Override // h9.d
    public final boolean a(h9.b bVar) {
        AtomicReference atomicReference = this.f3929a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(u.f3933b);
        return true;
    }

    @Override // h9.d
    public final h8.c[] b(h9.b bVar) {
        this.f3929a.set(null);
        return h9.c.f4502a;
    }
}
