package g0;

import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import b1.z;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends b0 {

    /* renamed from: l, reason: collision with root package name */
    public o.f f3772l;

    /* renamed from: m, reason: collision with root package name */
    public final z.d f3773m;

    /* renamed from: n, reason: collision with root package name */
    public final z f3774n;

    /* renamed from: o, reason: collision with root package name */
    public androidx.lifecycle.z f3775o;

    public e(z.d dVar) {
        z zVar = new z(1);
        this.f3772l = new o.f();
        this.f3773m = dVar;
        this.f3774n = zVar;
    }

    @Override // androidx.lifecycle.z
    public final Object c() {
        androidx.lifecycle.z zVar = this.f3775o;
        if (zVar == null) {
            return this.f3773m;
        }
        Object c10 = zVar.c();
        this.f3774n.getClass();
        return c10;
    }

    @Override // androidx.lifecycle.z
    public final void e() {
        Iterator it = this.f3772l.iterator();
        while (true) {
            o.b bVar = (o.b) it;
            if (bVar.hasNext()) {
                a0 a0Var = (a0) ((Map.Entry) bVar.next()).getValue();
                a0Var.f465a.d(a0Var);
            } else {
                return;
            }
        }
    }

    @Override // androidx.lifecycle.z
    public final void f() {
        Iterator it = this.f3772l.iterator();
        while (true) {
            o.b bVar = (o.b) it;
            if (bVar.hasNext()) {
                ((a0) ((Map.Entry) bVar.next()).getValue()).b();
            } else {
                return;
            }
        }
    }
}
