package y9;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import u9.m;
import u9.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements Runnable {
    public final u9.d P;
    public volatile AtomicInteger Q = new AtomicInteger(0);
    public final /* synthetic */ i R;

    public f(i iVar, u9.d dVar) {
        this.R = iVar;
        this.P = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        String concat = "OkHttp ".concat(((m) this.R.Q.f8083b).f());
        i iVar = this.R;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(concat);
        try {
            iVar.S.h();
            boolean z3 = false;
            try {
                try {
                } catch (Throwable th) {
                    iVar.P.P.p(this);
                    throw th;
                }
            } catch (IOException e) {
                e = e;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.P.b(iVar, iVar.h());
                qVar = iVar.P;
            } catch (IOException e10) {
                e = e10;
                z3 = true;
                if (z3) {
                    ca.m mVar = ca.m.f1387a;
                    ca.m mVar2 = ca.m.f1387a;
                    String str = "Callback failure for " + i.a(iVar);
                    mVar2.getClass();
                    ca.m.i(str, 4, e);
                } else {
                    this.P.a(iVar, e);
                }
                qVar = iVar.P;
                qVar.P.p(this);
            } catch (Throwable th3) {
                th = th3;
                z3 = true;
                iVar.d();
                if (!z3) {
                    IOException iOException = new IOException("canceled due to " + th);
                    u8.b.a(iOException, th);
                    this.P.a(iVar, iOException);
                }
                throw th;
            }
            qVar.P.p(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
