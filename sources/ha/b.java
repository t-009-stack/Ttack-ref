package ha;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        e E;
        while (true) {
            try {
                reentrantLock = e.f4506h;
                reentrantLock.lock();
                try {
                    E = f2.h.E();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (E == e.f4510l) {
                e.f4510l = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (E != null) {
                    E.j();
                }
            }
        }
    }
}
