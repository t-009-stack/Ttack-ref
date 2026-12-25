package n1;

import k2.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6751a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f6752b;

    /* renamed from: d, reason: collision with root package name */
    public int f6754d;
    public k0 e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6755f;

    /* renamed from: c, reason: collision with root package name */
    public int f6753c = -1;

    /* renamed from: g, reason: collision with root package name */
    public final j1 f6756g = k2.s.x(null);

    public k0(Object obj, l0 l0Var) {
        this.f6751a = obj;
        this.f6752b = l0Var;
    }

    public final k0 a() {
        if (this.f6755f) {
            i1.b.c("Pin should not be called on an already disposed item ");
        }
        if (this.f6754d == 0) {
            this.f6752b.P.add(this);
            k0 k0Var = (k0) this.f6756g.getValue();
            if (k0Var != null) {
                k0Var.a();
            } else {
                k0Var = null;
            }
            this.e = k0Var;
        }
        this.f6754d++;
        return this;
    }

    public final void b() {
        if (!this.f6755f) {
            if (this.f6754d <= 0) {
                i1.b.c("Release should only be called once");
            }
            int i10 = this.f6754d - 1;
            this.f6754d = i10;
            if (i10 == 0) {
                this.f6752b.P.remove(this);
                k0 k0Var = this.e;
                if (k0Var != null) {
                    k0Var.b();
                }
                this.e = null;
            }
        }
    }
}
