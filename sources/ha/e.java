package ha;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class e extends w {

    /* renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f4506h;

    /* renamed from: i, reason: collision with root package name */
    public static final Condition f4507i;

    /* renamed from: j, reason: collision with root package name */
    public static final long f4508j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f4509k;

    /* renamed from: l, reason: collision with root package name */
    public static e f4510l;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public e f4511f;

    /* renamed from: g, reason: collision with root package name */
    public long f4512g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f4506h = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        s8.j.e("newCondition(...)", newCondition);
        f4507i = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f4508j = millis;
        f4509k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [ha.e, java.lang.Object] */
    public final void h() {
        e eVar;
        long j7 = this.f4527c;
        boolean z3 = this.f4525a;
        if (j7 == 0 && !z3) {
            return;
        }
        ReentrantLock reentrantLock = f4506h;
        reentrantLock.lock();
        try {
            if (!this.e) {
                this.e = true;
                if (f4510l == null) {
                    f4510l = new Object();
                    Thread thread = new Thread("Okio Watchdog");
                    thread.setDaemon(true);
                    thread.start();
                }
                long nanoTime = System.nanoTime();
                if (j7 != 0 && z3) {
                    this.f4512g = Math.min(j7, c() - nanoTime) + nanoTime;
                } else if (j7 != 0) {
                    this.f4512g = j7 + nanoTime;
                } else if (z3) {
                    this.f4512g = c();
                } else {
                    throw new AssertionError();
                }
                long j9 = this.f4512g - nanoTime;
                e eVar2 = f4510l;
                s8.j.c(eVar2);
                while (true) {
                    eVar = eVar2.f4511f;
                    if (eVar == null || j9 < eVar.f4512g - nanoTime) {
                        break;
                    } else {
                        eVar2 = eVar;
                    }
                }
                this.f4511f = eVar;
                eVar2.f4511f = this;
                if (eVar2 == f4510l) {
                    f4507i.signal();
                }
                reentrantLock.unlock();
                return;
            }
            throw new IllegalStateException("Unbalanced enter/exit");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = f4506h;
        reentrantLock.lock();
        try {
            if (!this.e) {
                return false;
            }
            this.e = false;
            e eVar = f4510l;
            while (eVar != null) {
                e eVar2 = eVar.f4511f;
                if (eVar2 == this) {
                    eVar.f4511f = this.f4511f;
                    this.f4511f = null;
                    return false;
                }
                eVar = eVar2;
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void j() {
    }
}
