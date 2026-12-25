package s;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends f0.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8148a = 0;

    /* renamed from: b, reason: collision with root package name */
    public Object f8149b;

    /* renamed from: c, reason: collision with root package name */
    public Object f8150c;

    public /* synthetic */ i() {
    }

    @Override // f0.n
    public void a(int i10) {
        switch (this.f8148a) {
            case 0:
                Iterator it = ((HashSet) this.f8149b).iterator();
                while (it.hasNext()) {
                    f0.n nVar = (f0.n) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.f8150c).get(nVar)).execute(new b2.g(nVar, i10, 2));
                    } catch (RejectedExecutionException e) {
                        f2.c.v("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e);
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // f0.n
    public final void b(int i10, f0.t tVar) {
        switch (this.f8148a) {
            case 0:
                Iterator it = ((HashSet) this.f8149b).iterator();
                while (it.hasNext()) {
                    f0.n nVar = (f0.n) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.f8150c).get(nVar)).execute(new b.j(nVar, i10, tVar, 4));
                    } catch (RejectedExecutionException e) {
                        f2.c.v("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e);
                    }
                }
                return;
            default:
                ((z4.i) this.f8149b).a(null);
                ((f0.a0) this.f8150c).j(this);
                return;
        }
    }

    @Override // f0.n
    public void c(int i10, e0.g gVar) {
        switch (this.f8148a) {
            case 0:
                Iterator it = ((HashSet) this.f8149b).iterator();
                while (it.hasNext()) {
                    f0.n nVar = (f0.n) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.f8150c).get(nVar)).execute(new b.j(nVar, i10, gVar, 3));
                    } catch (RejectedExecutionException e) {
                        f2.c.v("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e);
                    }
                }
                return;
            default:
                return;
        }
    }

    public i(z4.i iVar, f0.a0 a0Var) {
        this.f8149b = iVar;
        this.f8150c = a0Var;
    }
}
