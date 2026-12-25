package d9;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2959a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2960b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f2959a = i10;
        this.f2960b = obj;
    }

    @Override // d9.i
    public final void a(Throwable th) {
        switch (this.f2959a) {
            case 0:
                ((ScheduledFuture) this.f2960b).cancel(false);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((r8.c) this.f2960b).g(th);
                return;
            default:
                ((l0) this.f2960b).a();
                return;
        }
    }

    public final String toString() {
        switch (this.f2959a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f2960b) + ']';
            case BuildConfig.VERSION_CODE /* 1 */:
                return "CancelHandler.UserSupplied[" + ((r8.c) this.f2960b).getClass().getSimpleName() + '@' + z.k(this) + ']';
            default:
                return "DisposeOnCancel[" + ((l0) this.f2960b) + ']';
        }
    }
}
