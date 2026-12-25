package l5;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f6207a;

    /* renamed from: b, reason: collision with root package name */
    public e5.b[] f6208b;

    public m0() {
        this(new y0((y0) null));
    }

    public final void a() {
        e5.b[] bVarArr = this.f6208b;
        if (bVarArr != null) {
            e5.b bVar = bVarArr[0];
            e5.b bVar2 = bVarArr[1];
            y0 y0Var = this.f6207a;
            if (bVar2 == null) {
                bVar2 = y0Var.f6240a.g(2);
            }
            if (bVar == null) {
                bVar = y0Var.f6240a.g(1);
            }
            g(e5.b.a(bVar, bVar2));
            e5.b bVar3 = this.f6208b[f2.f.A(16)];
            if (bVar3 != null) {
                f(bVar3);
            }
            e5.b bVar4 = this.f6208b[f2.f.A(32)];
            if (bVar4 != null) {
                d(bVar4);
            }
            e5.b bVar5 = this.f6208b[f2.f.A(64)];
            if (bVar5 != null) {
                h(bVar5);
            }
        }
    }

    public abstract y0 b();

    public void c(int i10, e5.b bVar) {
        if (this.f6208b == null) {
            this.f6208b = new e5.b[10];
        }
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((i10 & i11) != 0) {
                this.f6208b[f2.f.A(i11)] = bVar;
            }
        }
    }

    public abstract void d(e5.b bVar);

    public abstract void e(e5.b bVar);

    public abstract void f(e5.b bVar);

    public abstract void g(e5.b bVar);

    public abstract void h(e5.b bVar);

    public m0(y0 y0Var) {
        this.f6207a = y0Var;
    }
}
