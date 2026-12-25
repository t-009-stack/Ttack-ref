package u0;

import a8.u0;
import androidx.lifecycle.b0;
import f0.a0;
import f0.r1;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f8631a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f8632b;

    /* renamed from: c, reason: collision with root package name */
    public i f8633c;

    /* renamed from: d, reason: collision with root package name */
    public final k f8634d;
    public i0.d e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8635f = false;

    public c(a0 a0Var, b0 b0Var, k kVar) {
        this.f8631a = a0Var;
        this.f8632b = b0Var;
        this.f8634d = kVar;
        synchronized (this) {
            this.f8633c = (i) b0Var.c();
        }
    }

    @Override // f0.r1
    public final void a(Object obj) {
        f0.b0 b0Var = (f0.b0) obj;
        f0.b0 b0Var2 = f0.b0.U;
        i iVar = i.P;
        if (b0Var != b0Var2 && b0Var != f0.b0.S && b0Var != f0.b0.R && b0Var != f0.b0.Q) {
            if ((b0Var == f0.b0.V || b0Var == f0.b0.W || b0Var == f0.b0.T) && !this.f8635f) {
                b(iVar);
                ArrayList arrayList = new ArrayList();
                a0 a0Var = this.f8631a;
                i0.b g5 = i0.i.g(i0.d.b(f2.a.o(new e0.h(this, a0Var, arrayList))), new b(this), f2.g.w());
                b bVar = new b(this);
                i0.b g10 = i0.i.g(g5, new h3.c(2, bVar), f2.g.w());
                this.e = g10;
                u0 u0Var = new u0(this, arrayList, a0Var, 27, false);
                g10.a(new i0.h(0, g10, u0Var), f2.g.w());
                this.f8635f = true;
                return;
            }
            return;
        }
        b(iVar);
        if (this.f8635f) {
            this.f8635f = false;
            i0.d dVar = this.e;
            if (dVar != null) {
                dVar.cancel(false);
                this.e = null;
            }
        }
    }

    public final void b(i iVar) {
        synchronized (this) {
            try {
                if (this.f8633c.equals(iVar)) {
                    return;
                }
                this.f8633c = iVar;
                f2.c.q("StreamStateObserver", "Update Preview stream state to " + iVar);
                this.f8632b.i(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.r1
    public final void onError(Throwable th) {
        i0.d dVar = this.e;
        if (dVar != null) {
            dVar.cancel(false);
            this.e = null;
        }
        b(i.P);
    }
}
