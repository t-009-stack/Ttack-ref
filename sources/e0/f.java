package e0;

import com.github.luben.zstd.BuildConfig;
import f0.g2;
import f0.n;
import f0.t;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.maplibre.android.log.Logger;
import z.a1;
import z.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3012a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3013b;

    public /* synthetic */ f(int i10, Object obj) {
        this.f3012a = i10;
        this.f3013b = obj;
    }

    @Override // f0.n
    public void b(int i10, t tVar) {
        switch (this.f3012a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                r0.g gVar = (r0.g) ((WeakReference) this.f3013b).get();
                if (gVar != null) {
                    Iterator it = gVar.P.iterator();
                    while (it.hasNext()) {
                        g2 g2Var = ((p1) it.next()).f10532n;
                        Iterator it2 = g2Var.f3194g.f3274d.iterator();
                        while (it2.hasNext()) {
                            ((n) it2.next()).b(i10, new r0.h(tVar, g2Var.f3194g.f3275f, -1L));
                        }
                    }
                    return;
                }
                return;
            case Logger.VERBOSE /* 2 */:
                a1 a1Var = (a1) this.f3013b;
                synchronized (a1Var.P) {
                    try {
                        if (!a1Var.T) {
                            a1Var.X.put(tVar.c(), new j0.c(tVar));
                            a1Var.j();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            default:
                return;
        }
    }

    @Override // f0.n
    public void d(int i10) {
        switch (this.f3012a) {
            case 0:
                f2.g.N().execute(new a3.a(8, this));
                return;
            default:
                return;
        }
    }

    public f(r0.g gVar) {
        this.f3012a = 1;
        this.f3013b = new WeakReference(gVar);
    }
}
