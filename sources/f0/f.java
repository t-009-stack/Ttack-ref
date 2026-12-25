package f0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f3165a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f3166b;

    public f(Executor executor, Handler handler) {
        if (executor != null) {
            this.f3165a = executor;
            if (handler != null) {
                this.f3166b = handler;
                return;
            }
            throw new NullPointerException("Null schedulerHandler");
        }
        throw new NullPointerException("Null cameraExecutor");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f3165a.equals(fVar.f3165a) && this.f3166b.equals(fVar.f3166b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3166b.hashCode() ^ ((this.f3165a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f3165a + ", schedulerHandler=" + this.f3166b + "}";
    }
}
