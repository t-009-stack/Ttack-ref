package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s2 implements n4.d0 {
    public final i2.d0 P;
    public final int Q;
    public final int R;
    public final int S;
    public final a1.p1 T;

    public s2(i2.d0 d0Var) {
        this.P = d0Var;
        String str = d0Var.f4570a;
        char c10 = d0Var.f4571b;
        this.Q = a9.n.e0(str, c10, 0, 6);
        this.R = a9.n.j0(str, c10, 0, 6);
        this.S = d0Var.f4572c.length();
        this.T = new a1.p1(29, this);
    }

    @Override // n4.d0
    public final n4.b0 b(i4.g gVar) {
        String str = gVar.Q;
        int length = str.length();
        int i10 = 0;
        int i11 = this.S;
        if (length > i11) {
            x8.d T = f2.e.T(0, i11);
            s8.j.f("<this>", str);
            s8.j.f("range", T);
            str = str.substring(T.P, T.Q + 1);
            s8.j.e("substring(...)", str);
        }
        String str2 = BuildConfig.FLAVOR;
        int i12 = 0;
        while (i10 < str.length()) {
            int i13 = i12 + 1;
            str2 = str2 + str.charAt(i10);
            if (i13 == this.Q || i12 + 2 == this.R) {
                str2 = str2 + this.P.f4571b;
            }
            i10++;
            i12 = i13;
        }
        return new n4.b0(new i4.g(str2), this.T);
    }
}
