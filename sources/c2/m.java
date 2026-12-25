package c2;

import d2.b0;
import d2.h1;
import d2.i1;
import d2.y;
import d2.y0;
import d2.z;
import s1.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public long f1250a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f1251b = 0;

    /* renamed from: c, reason: collision with root package name */
    public y f1252c = z.f2804d;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f1253d;
    public final /* synthetic */ h1 e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f1254f;

    public m(j jVar, h1 h1Var, long j7) {
        this.f1253d = jVar;
        this.e = h1Var;
        this.f1254f = j7;
    }

    @Override // s1.w0
    public final void a() {
        b0 b0Var;
        long j7 = this.f1254f;
        h1 h1Var = this.e;
        if (i1.a(h1Var, j7) && (b0Var = h1Var.f2692h) != null) {
            b0Var.a();
        }
    }

    @Override // s1.w0
    public final void d(long j7, y yVar) {
        this.f1252c = yVar;
        v3.u uVar = (v3.u) this.f1253d.a();
        h1 h1Var = this.e;
        if (uVar != null) {
            if (uVar.F()) {
                y yVar2 = this.f1252c;
                y0 y0Var = h1Var.f2690f;
                if (y0Var != null) {
                    y0Var.j(Boolean.TRUE, uVar, new e3.b(j7), yVar2);
                }
                this.f1250a = j7;
            } else {
                return;
            }
        }
        if (!i1.a(h1Var, this.f1254f)) {
            return;
        }
        this.f1251b = 0L;
    }

    @Override // s1.w0
    public final void e(long j7) {
        v3.u uVar = (v3.u) this.f1253d.a();
        if (uVar != null && uVar.F()) {
            h1 h1Var = this.e;
            if (i1.a(h1Var, this.f1254f)) {
                long f10 = e3.b.f(this.f1251b, j7);
                this.f1251b = f10;
                long f11 = e3.b.f(this.f1250a, f10);
                if (h1Var.b(uVar, f11, this.f1250a, this.f1252c, true)) {
                    this.f1250a = f11;
                    this.f1251b = 0L;
                }
            }
        }
    }

    @Override // s1.w0
    public final void onCancel() {
        b0 b0Var;
        long j7 = this.f1254f;
        h1 h1Var = this.e;
        if (i1.a(h1Var, j7) && (b0Var = h1Var.f2692h) != null) {
            b0Var.a();
        }
    }

    @Override // s1.w0
    public final void b() {
    }

    @Override // s1.w0
    public final void c() {
    }
}
