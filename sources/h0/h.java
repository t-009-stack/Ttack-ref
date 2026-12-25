package h0;

import com.github.luben.zstd.BuildConfig;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4011a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f4012b;

    public h(int i10) {
        this.f4011a = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f4012b = new AtomicInteger(0);
                return;
            case Logger.VERBOSE /* 2 */:
                this.f4012b = new AtomicInteger(0);
                return;
            default:
                this.f4012b = new AtomicInteger(0);
                return;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f4011a) {
            case 0:
                Thread thread = new Thread(runnable);
                Locale locale = Locale.US;
                thread.setName("CameraX-camerax_io_" + this.f4012b.getAndIncrement());
                return thread;
            case BuildConfig.VERSION_CODE /* 1 */:
                Thread thread2 = new Thread(runnable);
                thread2.setName("arch_disk_io_" + this.f4012b.getAndIncrement());
                return thread2;
            default:
                Thread thread3 = new Thread(new t0.c(6, runnable));
                thread3.setPriority(7);
                Locale locale2 = Locale.US;
                thread3.setName("CameraX-core_camera_" + this.f4012b.getAndIncrement());
                return thread3;
        }
    }
}
