package ba;

import a8.o0;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends x9.a {
    public final /* synthetic */ int e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1110f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(String str, Object obj, int i10) {
        super(str, true);
        this.e = i10;
        this.f1110f = obj;
    }

    @Override // x9.a
    public final long a() {
        switch (this.e) {
            case 0:
                p pVar = (p) this.f1110f;
                pVar.getClass();
                try {
                    pVar.f1125l0.m(2, 0, false);
                    return -1L;
                } catch (IOException e) {
                    pVar.c(2, 2, e);
                    return -1L;
                }
            case BuildConfig.VERSION_CODE /* 1 */:
                ((r8.a) this.f1110f).a();
                return -1L;
            default:
                o0 o0Var = (o0) this.f1110f;
                long nanoTime = System.nanoTime();
                Iterator it = ((ConcurrentLinkedQueue) o0Var.f244d).iterator();
                int i10 = 0;
                long j7 = Long.MIN_VALUE;
                y9.k kVar = null;
                int i11 = 0;
                while (it.hasNext()) {
                    y9.k kVar2 = (y9.k) it.next();
                    s8.j.e("connection", kVar2);
                    synchronized (kVar2) {
                        if (o0Var.c(kVar2, nanoTime) > 0) {
                            i11++;
                        } else {
                            i10++;
                            long j9 = nanoTime - kVar2.f10354q;
                            if (j9 > j7) {
                                kVar = kVar2;
                                j7 = j9;
                            }
                        }
                    }
                }
                long j10 = o0Var.f241a;
                if (j7 < j10 && i10 <= 5) {
                    if (i10 > 0) {
                        return j10 - j7;
                    }
                    if (i11 <= 0) {
                        return -1L;
                    }
                    return j10;
                }
                s8.j.c(kVar);
                synchronized (kVar) {
                    if (!kVar.f10353p.isEmpty()) {
                        return 0L;
                    }
                    if (kVar.f10354q + j7 != nanoTime) {
                        return 0L;
                    }
                    kVar.f10347j = true;
                    ((ConcurrentLinkedQueue) o0Var.f244d).remove(kVar);
                    Socket socket = kVar.f10342d;
                    s8.j.c(socket);
                    v9.b.e(socket);
                    if (!((ConcurrentLinkedQueue) o0Var.f244d).isEmpty()) {
                        return 0L;
                    }
                    ((x9.b) o0Var.f242b).a();
                    return 0L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o0 o0Var, String str) {
        super(str, true);
        this.e = 2;
        this.f1110f = o0Var;
    }
}
