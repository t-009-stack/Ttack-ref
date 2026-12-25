package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 {
    public final void a(v3.m0 m0Var, v3.m0 m0Var2, long j7) {
        long n9 = d.n(j7, a1.P);
        if (m0Var != null) {
            int O = m0Var.O(u4.a.g(n9));
            new y0.i(y0.i.a(O, m0Var.a0(O)));
        }
        if (m0Var2 != null) {
            int O2 = m0Var2.O(u4.a.g(n9));
            new y0.i(y0.i.a(O2, m0Var2.a0(O2)));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        i0 i0Var = i0.P;
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + a1.a.c(0, i0.P.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + i0.P + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
