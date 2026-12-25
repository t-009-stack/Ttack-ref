package y7;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public long f10253a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10254b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.e f10255c;

    /* renamed from: d, reason: collision with root package name */
    public long f10256d;
    public final HashSet e;

    /* renamed from: f, reason: collision with root package name */
    public d9.p1 f10257f;

    public x0(long j7, long j9, r8.e eVar) {
        s8.j.f("report", eVar);
        this.f10253a = j7;
        this.f10254b = j9;
        this.f10255c = eVar;
        this.f10256d = -1L;
        this.e = new HashSet();
    }

    public final synchronized void a() {
        try {
            long j7 = this.f10254b;
            long j9 = this.f10253a;
            Iterator it = this.e.iterator();
            long j10 = 0;
            while (it.hasNext()) {
                j10 += (long) (r7.f10245b.get() * ((w0) it.next()).f10244a);
            }
            long min = Math.min(j7, j9 + j10);
            if (min <= this.f10256d) {
                return;
            }
            this.f10256d = min;
            this.f10255c.e(Long.valueOf(min), Long.valueOf(this.f10254b));
        } catch (Throwable th) {
            throw th;
        }
    }
}
