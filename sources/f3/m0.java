package f3;

import a1.p1;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m0 extends p {

    /* renamed from: a, reason: collision with root package name */
    public p1 f3556a;

    /* renamed from: b, reason: collision with root package name */
    public long f3557b = 9205357640488583168L;

    @Override // f3.p
    public final void a(float f10, long j7, g gVar) {
        Shader shader;
        p1 p1Var = this.f3556a;
        Shader shader2 = null;
        if (p1Var == null || !e3.e.a(this.f3557b, j7)) {
            if (e3.e.c(j7)) {
                this.f3556a = null;
                this.f3557b = 9205357640488583168L;
                p1Var = null;
            } else {
                p1Var = this.f3556a;
                if (p1Var == null) {
                    p1Var = new p1(22, false);
                    this.f3556a = p1Var;
                }
                p1Var.Q = b(j7);
                this.f3556a = p1Var;
                this.f3557b = j7;
            }
        }
        long c10 = y.c(((Paint) gVar.f3530c).getColor());
        long j9 = s.f3582b;
        if (!s.c(c10, j9)) {
            gVar.B(j9);
        }
        Shader shader3 = (Shader) gVar.f3531d;
        if (p1Var != null) {
            shader = (Shader) p1Var.Q;
        } else {
            shader = null;
        }
        if (!s8.j.b(shader3, shader)) {
            if (p1Var != null) {
                shader2 = (Shader) p1Var.Q;
            }
            gVar.F(shader2);
        }
        if (r4.getAlpha() / 255.0f == f10) {
            return;
        }
        gVar.z(f10);
    }

    public abstract Shader b(long j7);
}
