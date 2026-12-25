package l1;

import f1.k2;
import f1.v1;
import k2.f1;
import k2.g1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6078a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f6079b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2 f6080c;

    public /* synthetic */ t(v1 v1Var, k2 k2Var, int i10) {
        this.f6078a = i10;
        this.f6080c = k2Var;
        this.f6079b = v1Var;
    }

    @Override // f1.v1
    public final float a(float f10) {
        switch (this.f6078a) {
            case 0:
                return this.f6079b.a(f10);
            default:
                return this.f6079b.a(f10);
        }
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    public final int b(int i10) {
        Object obj;
        switch (this.f6078a) {
            case 0:
                p h6 = ((w) this.f6080c).h();
                if (h6.f6047k.isEmpty()) {
                    return 0;
                }
                int c10 = c();
                if (i10 <= e() && c10 <= i10) {
                    ?? r10 = h6.f6047k;
                    int size = r10.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 < size) {
                            obj = r10.get(i11);
                            if (((q) obj).f6055a != i10) {
                                i11++;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    q qVar = (q) obj;
                    if (qVar == null) {
                        return 0;
                    }
                    return qVar.f6066m;
                }
                return ((i10 - c()) * f2.h.q0(h6)) - d();
            default:
                o1.a0 a0Var = (o1.a0) this.f6080c;
                return (int) (f2.e.m(f2.a.h(a0Var) + u8.b.I(((a0Var.o() * (i10 - ((g1) a0Var.f6947d.f7035c).h())) - (((f1) a0Var.f6947d.f7036d).h() * a0Var.o())) + 0), a0Var.f6950h, a0Var.f6949g) - f2.a.h(a0Var));
        }
    }

    public final int c() {
        switch (this.f6078a) {
            case 0:
                return ((w) this.f6080c).e.f6074b.h();
            default:
                return ((o1.a0) this.f6080c).e;
        }
    }

    public final int d() {
        switch (this.f6078a) {
            case 0:
                return ((w) this.f6080c).e.f6075c.h();
            default:
                return ((o1.a0) this.f6080c).f6948f;
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List, java.lang.Object] */
    public final int e() {
        switch (this.f6078a) {
            case 0:
                q qVar = (q) d8.o.q0(((w) this.f6080c).h().f6047k);
                if (qVar != null) {
                    return qVar.f6055a;
                }
                return 0;
            default:
                return ((o1.f) d8.o.o0(((o1.a0) this.f6080c).l().f7012a)).f6977a;
        }
    }

    public final void f(int i10) {
        switch (this.f6078a) {
            case 0:
                ((w) this.f6080c).k(i10);
                return;
            default:
                ((o1.a0) this.f6080c).t(0 / r2.o(), i10, true);
                return;
        }
    }
}
