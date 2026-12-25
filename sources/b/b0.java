package b;

import android.window.OnBackInvokedDispatcher;
import b1.e2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f522a;

    /* renamed from: b, reason: collision with root package name */
    public final c8.o f523b = z.c.I(new a0.a(4, this));

    public b0(Runnable runnable) {
        this.f522a = runnable;
    }

    public final void a(androidx.lifecycle.t tVar, w wVar) {
        androidx.lifecycle.v g5 = tVar.g();
        if (g5.f495c == androidx.lifecycle.o.P) {
            return;
        }
        v vVar = new v(wVar, new x(tVar, wVar));
        wVar.f553a.add(vVar);
        vVar.g(false);
        e2.b(b(), vVar);
        a0 a0Var = new a0(vVar, this, g5);
        g5.a(a0Var);
        wVar.f555c.add(a0Var);
    }

    public final e2 b() {
        return ((z) this.f523b.getValue()).f558c;
    }

    public final void c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().f(new b6.k(onBackInvokedDispatcher, 0), 1);
        b().f(new b6.k(onBackInvokedDispatcher, 1000000), 0);
    }
}
