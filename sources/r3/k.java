package r3;

import d2.s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final m2.e f7909a = new m2.e(new j[16]);

    /* renamed from: b, reason: collision with root package name */
    public final y0.d0 f7910b = new y0.d0(10);

    public boolean a(y0.q qVar, v3.u uVar, s1 s1Var, boolean z3) {
        m2.e eVar = this.f7909a;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!((j) objArr[i11]).a(qVar, uVar, s1Var, z3) && !z10) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public void b(s1 s1Var) {
        m2.e eVar = this.f7909a;
        int i10 = eVar.R;
        while (true) {
            i10--;
            if (-1 < i10) {
                if (((j) eVar.P[i10]).f7903d.f8493c == 0) {
                    eVar.k(i10);
                }
            } else {
                return;
            }
        }
    }
}
