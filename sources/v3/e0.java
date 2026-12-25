package v3;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 implements n1 {
    public u4.m P = u4.m.Q;
    public float Q;
    public float R;
    public final /* synthetic */ j0 S;

    public e0(j0 j0Var) {
        this.S = j0Var;
    }

    @Override // v3.n1
    public final List E(Object obj, r8.e eVar) {
        j0 j0Var = this.S;
        j0Var.e();
        x3.f0 f0Var = j0Var.P;
        x3.b0 b0Var = f0Var.f9312w0.f9336d;
        x3.b0 b0Var2 = x3.b0.P;
        if (b0Var != b0Var2 && b0Var != x3.b0.R && b0Var != x3.b0.Q && b0Var != x3.b0.S) {
            u3.a.b("subcompose can only be used inside the measure or layout blocks");
        }
        y0.h0 h0Var = j0Var.V;
        Object g5 = h0Var.g(obj);
        if (g5 == null) {
            g5 = (x3.f0) j0Var.Y.k(obj);
            if (g5 != null) {
                if (j0Var.f9036d0 <= 0) {
                    u3.a.b("Check failed.");
                }
                j0Var.f9036d0--;
            } else {
                g5 = j0Var.l(obj);
                if (g5 == null) {
                    int i10 = j0Var.S;
                    x3.f0 f0Var2 = new x3.f0(2);
                    f0Var.f9297g0 = true;
                    f0Var.B(i10, f0Var2);
                    f0Var.f9297g0 = false;
                    g5 = f0Var2;
                }
            }
            h0Var.m(obj, g5);
        }
        x3.f0 f0Var3 = (x3.f0) g5;
        if (d8.o.k0(f0Var.o(), j0Var.S) != f0Var3) {
            int i11 = ((m2.e) ((m2.b) f0Var.o()).Q).i(f0Var3);
            if (i11 < j0Var.S) {
                u3.a.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i12 = j0Var.S;
            if (i12 != i11) {
                j0Var.i(i11, i12);
            }
        }
        j0Var.S++;
        j0Var.k(f0Var3, obj, false, eVar);
        if (b0Var != b0Var2 && b0Var != x3.b0.R) {
            return f0Var3.l();
        }
        return f0Var3.m();
    }

    @Override // v3.p0
    public final o0 Q(int i10, int i11, Map map, r8.c cVar, r8.c cVar2) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            u3.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new d0(i10, i11, map, cVar, this, this.S, cVar2);
    }

    @Override // u4.c
    public final float b() {
        return this.Q;
    }

    @Override // v3.p
    public final u4.m getLayoutDirection() {
        return this.P;
    }

    @Override // u4.c
    public final float j() {
        return this.R;
    }

    @Override // v3.p
    public final boolean o() {
        x3.b0 b0Var = this.S.P.f9312w0.f9336d;
        if (b0Var != x3.b0.S && b0Var != x3.b0.Q) {
            return false;
        }
        return true;
    }
}
