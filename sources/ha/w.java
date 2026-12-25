package ha;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class w {

    /* renamed from: d, reason: collision with root package name */
    public static final v f4524d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f4525a;

    /* renamed from: b, reason: collision with root package name */
    public long f4526b;

    /* renamed from: c, reason: collision with root package name */
    public long f4527c;

    public w a() {
        this.f4525a = false;
        return this;
    }

    public w b() {
        this.f4527c = 0L;
        return this;
    }

    public long c() {
        if (this.f4525a) {
            return this.f4526b;
        }
        throw new IllegalStateException("No deadline");
    }

    public w d(long j7) {
        this.f4525a = true;
        this.f4526b = j7;
        return this;
    }

    public boolean e() {
        return this.f4525a;
    }

    public void f() {
        if (!Thread.currentThread().isInterrupted()) {
            if (this.f4525a && this.f4526b - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    public w g(long j7) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        s8.j.f("unit", timeUnit);
        if (j7 >= 0) {
            this.f4527c = timeUnit.toNanos(j7);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j7).toString());
    }
}
