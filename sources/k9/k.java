package k9;

import i9.u;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5879a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f5880b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f5881c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f5882d;
    public static final long e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f5883f;

    static {
        String str;
        int i10 = u.f4884a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f5879a = str;
        f5880b = i9.b.k("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i11 = u.f4884a;
        if (i11 < 2) {
            i11 = 2;
        }
        f5881c = i9.b.l(i11, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f5882d = i9.b.l(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(i9.b.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f5883f = g.f5878a;
    }
}
