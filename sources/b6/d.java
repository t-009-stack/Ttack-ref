package b6;

import b1.e2;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public u8.b f829a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f830b;

    /* renamed from: c, reason: collision with root package name */
    public e2 f831c;

    public abstract void a();

    public abstract void b();

    public abstract void c(b bVar);

    public abstract void d(b bVar);

    public final void e() {
        e2 e2Var = this.f831c;
        if (e2Var != null && ((LinkedHashSet) e2Var.R).remove(this)) {
            g gVar = (g) e2Var.Q;
            gVar.getClass();
            if (equals(gVar.f840f)) {
                if (gVar.f841g == -1) {
                    a();
                }
                gVar.f840f = null;
                gVar.f841g = 0;
                gVar.f842h = null;
            }
            gVar.f839d.remove(this);
            gVar.e.remove(this);
            this.f831c = null;
            gVar.b();
        }
    }

    public final void f(boolean z3) {
        g gVar;
        if (this.f830b != z3) {
            this.f830b = z3;
            e2 e2Var = this.f831c;
            if (e2Var != null && (gVar = (g) e2Var.Q) != null) {
                gVar.b();
            }
        }
    }
}
