package f0;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 implements z.g1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3205b;

    /* renamed from: c, reason: collision with root package name */
    public final z.g1 f3206c;

    public i0(long j7, int i10) {
        this.f3205b = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f3206c = new r2(j7, new h0(j7));
                return;
            default:
                this.f3206c = new i0(j7, 1);
                return;
        }
    }

    @Override // z.g1
    public final long a() {
        switch (this.f3205b) {
            case 0:
                return ((r2) ((i0) this.f3206c).f3206c).f3277b;
            default:
                return ((r2) this.f3206c).f3277b;
        }
    }

    @Override // z.g1
    public final z.f1 b(g0 g0Var) {
        switch (this.f3205b) {
            case 0:
                if (!((r2) ((i0) this.f3206c).f3206c).b(g0Var).f10471b) {
                    Throwable th = g0Var.f3187c;
                    if (th instanceof o0) {
                        f2.c.u("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                        if (((o0) th).P > 0) {
                            return z.f1.f10469f;
                        }
                    }
                    return z.f1.f10468d;
                }
                return z.f1.e;
            default:
                return ((r2) this.f3206c).b(g0Var);
        }
    }
}
