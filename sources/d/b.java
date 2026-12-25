package d;

import b.b0;
import b1.e2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f2454a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f2455b;

    /* JADX WARN: Multi-variable type inference failed */
    public b(e2 e2Var, b0 b0Var) {
        this.f2454a = e2Var;
        this.f2455b = b0Var;
        if ((e2Var == null ? b0Var : e2Var) != null) {
        } else {
            throw new IllegalArgumentException("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        }
    }
}
