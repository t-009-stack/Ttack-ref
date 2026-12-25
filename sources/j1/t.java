package j1;

import com.oxprobabillity.hardtack.cm;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.e f5053a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5054b;

    public t(y2.e eVar, boolean z3) {
        this.f5053a = eVar;
        this.f5054b = z3;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, s8.s] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, s8.s] */
    @Override // v3.n0
    public final v3.o0 c(final v3.p0 p0Var, final List list, long j7) {
        long j9;
        boolean isEmpty = list.isEmpty();
        d8.w wVar = d8.w.P;
        if (isEmpty) {
            return p0Var.x0(u4.a.j(j7), u4.a.i(j7), wVar, new cm(16));
        }
        if (this.f5054b) {
            j9 = j7;
        } else {
            j9 = j7 & (-8589934589L);
        }
        if (list.size() == 1) {
            v3.m0 m0Var = (v3.m0) list.get(0);
            m0Var.i();
            v3.c1 e = m0Var.e(j9);
            int max = Math.max(u4.a.j(j7), e.P);
            int max2 = Math.max(u4.a.i(j7), e.Q);
            return p0Var.x0(max, max2, wVar, new r(e, m0Var, p0Var, max, max2, this));
        }
        final v3.c1[] c1VarArr = new v3.c1[list.size()];
        final ?? obj = new Object();
        obj.P = u4.a.j(j7);
        final ?? obj2 = new Object();
        obj2.P = u4.a.i(j7);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            v3.m0 m0Var2 = (v3.m0) list.get(i10);
            m0Var2.i();
            v3.c1 e10 = m0Var2.e(j9);
            c1VarArr[i10] = e10;
            obj.P = Math.max(obj.P, e10.P);
            obj2.P = Math.max(obj2.P, e10.Q);
        }
        return p0Var.x0(obj.P, obj2.P, wVar, new r8.c() { // from class: j1.s
            @Override // r8.c
            public final Object g(Object obj3) {
                v3.b1 b1Var = (v3.b1) obj3;
                v3.c1[] c1VarArr2 = c1VarArr;
                int length = c1VarArr2.length;
                int i11 = 0;
                int i12 = 0;
                while (i12 < length) {
                    int i13 = i11;
                    v3.c1 c1Var = c1VarArr2[i12];
                    s8.j.d("null cannot be cast to non-null type androidx.compose.ui.layout.Placeable", c1Var);
                    q.b(b1Var, c1Var, (v3.m0) list.get(i13), p0Var.getLayoutDirection(), obj.P, obj2.P, this.f5053a);
                    i12++;
                    i11 = i13 + 1;
                }
                return c8.a0.f1343a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof t) {
                t tVar = (t) obj;
                if (!s8.j.b(this.f5053a, tVar.f5053a) || this.f5054b != tVar.f5054b) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5054b) + (this.f5053a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f5053a + ", propagateMinConstraints=" + this.f5054b + ')';
    }
}
