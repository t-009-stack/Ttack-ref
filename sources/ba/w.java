package ba;

import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends ha.e {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x f1135m;

    public w(x xVar) {
        this.f1135m = xVar;
    }

    @Override // ha.e
    public final void j() {
        this.f1135m.e(9);
        p pVar = this.f1135m.f1137b;
        synchronized (pVar) {
            long j7 = pVar.f1116c0;
            long j9 = pVar.f1115b0;
            if (j7 < j9) {
                return;
            }
            pVar.f1115b0 = j9 + 1;
            pVar.f1117d0 = System.nanoTime() + 1000000000;
            pVar.W.c(new n(a1.a.p(new StringBuilder(), pVar.R, " ping"), pVar, 0), 0L);
        }
    }

    public final void k() {
        if (!i()) {
        } else {
            throw new SocketTimeoutException("timeout");
        }
    }
}
