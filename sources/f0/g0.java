package f0;

import android.os.SystemClock;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f3185a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3186b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f3187c;

    public g0(long j7, Exception exc) {
        this.f3186b = SystemClock.elapsedRealtime() - j7;
        if (exc instanceof o0) {
            this.f3185a = 2;
            this.f3187c = exc;
            return;
        }
        if (exc instanceof z.z0) {
            Throwable cause = exc.getCause();
            exc = cause != null ? cause : exc;
            this.f3187c = exc;
            if (exc instanceof z.q) {
                this.f3185a = 2;
                return;
            } else if (exc instanceof IllegalArgumentException) {
                this.f3185a = 1;
                return;
            } else {
                this.f3185a = 0;
                return;
            }
        }
        this.f3185a = 0;
        this.f3187c = exc;
    }
}
