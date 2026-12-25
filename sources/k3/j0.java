package k3;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 extends h0 {
    public final String P;
    public final List Q;
    public final int R;
    public final f3.p S;
    public final float T;
    public final f3.p U;
    public final float V;
    public final float W;
    public final int X;
    public final int Y;
    public final float Z;

    /* renamed from: a0, reason: collision with root package name */
    public final float f5831a0;

    /* renamed from: b0, reason: collision with root package name */
    public final float f5832b0;

    /* renamed from: c0, reason: collision with root package name */
    public final float f5833c0;

    public j0(String str, List list, int i10, f3.p pVar, float f10, f3.p pVar2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
        this.P = str;
        this.Q = list;
        this.R = i10;
        this.S = pVar;
        this.T = f10;
        this.U = pVar2;
        this.V = f11;
        this.W = f12;
        this.X = i11;
        this.Y = i12;
        this.Z = f13;
        this.f5831a0 = f14;
        this.f5832b0 = f15;
        this.f5833c0 = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j0.class == obj.getClass()) {
            j0 j0Var = (j0) obj;
            if (s8.j.b(this.P, j0Var.P) && s8.j.b(this.S, j0Var.S) && this.T == j0Var.T && s8.j.b(this.U, j0Var.U) && this.V == j0Var.V && this.W == j0Var.W && this.X == j0Var.X && this.Y == j0Var.Y && this.Z == j0Var.Z && this.f5831a0 == j0Var.f5831a0 && this.f5832b0 == j0Var.f5832b0 && this.f5833c0 == j0Var.f5833c0 && this.R == j0Var.R && s8.j.b(this.Q, j0Var.Q)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.Q.hashCode() + (this.P.hashCode() * 31)) * 31;
        int i11 = 0;
        f3.p pVar = this.S;
        if (pVar != null) {
            i10 = pVar.hashCode();
        } else {
            i10 = 0;
        }
        int b10 = a1.a.b(this.T, (hashCode + i10) * 31, 31);
        f3.p pVar2 = this.U;
        if (pVar2 != null) {
            i11 = pVar2.hashCode();
        }
        return Integer.hashCode(this.R) + a1.a.b(this.f5833c0, a1.a.b(this.f5832b0, a1.a.b(this.f5831a0, a1.a.b(this.Z, a1.a.c(this.Y, a1.a.c(this.X, a1.a.b(this.W, a1.a.b(this.V, (b10 + i11) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
