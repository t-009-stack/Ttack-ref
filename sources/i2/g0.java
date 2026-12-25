package i2;

import com.oxprobabillity.hardtack.u3;
import h2.o3;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements y4.y {
    public final long P;
    public final u4.c Q;
    public final int R;
    public final u3 S;
    public final b T;
    public final b U;
    public final f1 V;
    public final f1 W;
    public final c X;
    public final c Y;
    public final c Z;

    /* renamed from: a0, reason: collision with root package name */
    public final g1 f4585a0;

    /* renamed from: b0, reason: collision with root package name */
    public final g1 f4586b0;

    public g0(long j7, u4.c cVar, u3 u3Var) {
        int P = cVar.P(o3.f4309a);
        this.P = j7;
        this.Q = cVar;
        this.R = P;
        this.S = u3Var;
        int P2 = cVar.P(Float.intBitsToFloat((int) (j7 >> 32)));
        y2.h hVar = y2.c.f9650b0;
        this.T = new b(hVar, hVar, P2);
        y2.h hVar2 = y2.c.f9652d0;
        this.U = new b(hVar2, hVar2, P2);
        this.V = new f1(y2.a.f9646c);
        this.W = new f1(y2.a.f9647d);
        int P3 = cVar.P(Float.intBitsToFloat((int) (j7 & 4294967295L)));
        y2.i iVar = y2.c.Y;
        y2.i iVar2 = y2.c.f9649a0;
        this.X = new c(iVar, iVar2, P3);
        this.Y = new c(iVar2, iVar, P3);
        this.Z = new c(y2.c.Z, iVar, P3);
        this.f4585a0 = new g1(iVar, P);
        this.f4586b0 = new g1(iVar2, P);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g0) {
                g0 g0Var = (g0) obj;
                if (this.P == g0Var.P && s8.j.b(this.Q, g0Var.Q) && this.R == g0Var.R && s8.j.b(this.S, g0Var.S)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.S.hashCode() + a1.a.c(this.R, (this.Q.hashCode() + (Long.hashCode(this.P) * 31)) * 31, 31);
    }

    @Override // y4.y
    public final long t(u4.k kVar, long j7, u4.m mVar, long j9) {
        f1 f1Var;
        u4.k kVar2;
        long j10;
        char c10;
        int i10;
        g1 g1Var;
        int i11;
        char c11 = ' ';
        int i12 = (int) (j7 >> 32);
        if (((int) (kVar.a() >> 32)) < i12 / 2) {
            f1Var = this.V;
        } else {
            f1Var = this.W;
        }
        int i13 = 0;
        List K = z.c.K(this.T, this.U, f1Var);
        int size = K.size();
        int i14 = 0;
        while (true) {
            if (i14 < size) {
                q0 q0Var = (q0) K.get(i14);
                int i15 = (int) (j9 >> c11);
                int i16 = size;
                c10 = c11;
                j10 = j7;
                int i17 = i14;
                kVar2 = kVar;
                i10 = q0Var.a(kVar2, j10, i15, mVar);
                if (i17 == z.c.v(K) || (i10 >= 0 && i15 + i10 <= i12)) {
                    break;
                }
                i14 = i17 + 1;
                size = i16;
                c11 = c10;
            } else {
                kVar2 = kVar;
                j10 = j7;
                c10 = c11;
                i10 = 0;
                break;
            }
        }
        int i18 = (int) (j10 & 4294967295L);
        if (((int) (kVar2.a() & 4294967295L)) < i18 / 2) {
            g1Var = this.f4585a0;
        } else {
            g1Var = this.f4586b0;
        }
        List K2 = z.c.K(this.X, this.Y, this.Z, g1Var);
        int size2 = K2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            int i20 = (int) (j9 & 4294967295L);
            int a10 = ((r0) K2.get(i19)).a(kVar2, j10, i20);
            if (i19 == z.c.v(K2) || (a10 >= (i11 = this.R) && i20 + a10 <= i18 - i11)) {
                i13 = a10;
                break;
            }
        }
        long j11 = (i10 << c10) | (i13 & 4294967295L);
        this.S.e(kVar2, f2.a.a(j11, j9));
        return j11;
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) u4.g.a(this.P)) + ", density=" + this.Q + ", verticalMargin=" + this.R + ", onPositionCalculated=" + this.S + ')';
    }
}
