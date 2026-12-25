package b6;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import b1.e2;
import g9.d0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f856a;

    public m(k kVar) {
        this.f856a = kVar;
    }

    public final void onBackCancelled() {
        k kVar = this.f856a;
        e2 e2Var = kVar.f834a;
        if (e2Var != null) {
            if (!kVar.f835b) {
                e2Var.h(kVar, null);
            }
            g gVar = (g) e2Var.Q;
            gVar.getClass();
            if (kVar.equals(gVar.f842h) && -1 == gVar.f841g) {
                d dVar = gVar.f840f;
                if (dVar == null) {
                    dVar = gVar.c(-1);
                }
                gVar.f840f = null;
                gVar.f841g = 0;
                gVar.f842h = null;
                if (dVar != null) {
                    dVar.a();
                }
                d0 d0Var = gVar.f836a;
                d0Var.getClass();
                d0Var.h(null, h.f849x);
            }
            kVar.f835b = false;
            return;
        }
        throw new IllegalStateException("This input is not added to any dispatcher.");
    }

    public final void onBackInvoked() {
        this.f856a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        s8.j.f("backEvent", backEvent);
        b a10 = za.b.a(backEvent);
        k kVar = this.f856a;
        e2 e2Var = kVar.f834a;
        if (e2Var != null) {
            if (kVar.f835b) {
                g gVar = (g) e2Var.Q;
                gVar.getClass();
                if (kVar.equals(gVar.f842h) && -1 == gVar.f841g) {
                    d dVar = gVar.f840f;
                    if (dVar == null) {
                        dVar = gVar.c(-1);
                    }
                    if (dVar != null) {
                        dVar.c(a10);
                    }
                    d0 d0Var = gVar.f836a;
                    i iVar = new i(a10);
                    d0Var.getClass();
                    d0Var.h(null, iVar);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("This input is not added to any dispatcher.");
    }

    public final void onBackStarted(BackEvent backEvent) {
        s8.j.f("backEvent", backEvent);
        b a10 = za.b.a(backEvent);
        k kVar = this.f856a;
        e2 e2Var = kVar.f834a;
        if (e2Var != null) {
            if (!kVar.f835b) {
                e2Var.h(kVar, a10);
                kVar.f835b = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("This input is not added to any dispatcher.");
    }
}
