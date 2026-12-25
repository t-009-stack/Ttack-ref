package u6;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends r6.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8767a;

    public /* synthetic */ u(int i10) {
        this.f8767a = i10;
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        switch (this.f8767a) {
            case 0:
                return new AtomicBoolean(bVar.A());
            default:
                try {
                    return new AtomicInteger(bVar.E());
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        switch (this.f8767a) {
            case 0:
                cVar.G(((AtomicBoolean) obj).get());
                return;
            default:
                cVar.z(((AtomicInteger) obj).get());
                return;
        }
    }
}
