package h0;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f4009a;

    public c(Runnable runnable) {
        this.f4009a = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f4009a.run();
        return null;
    }
}
