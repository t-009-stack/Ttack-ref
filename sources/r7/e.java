package r7;

import a7.p;
import java.util.Formatter;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final a f8003a;

    /* renamed from: b, reason: collision with root package name */
    public final l0.a[] f8004b;

    /* renamed from: c, reason: collision with root package name */
    public c f8005c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8006d;

    public e(a aVar, c cVar) {
        this.f8003a = aVar;
        int i10 = aVar.f7987b;
        this.f8006d = i10;
        this.f8005c = cVar;
        this.f8004b = new l0.a[i10 + 2];
    }

    public final void a(l0.a aVar) {
        p pVar;
        p pVar2;
        boolean z3;
        if (aVar != null) {
            f fVar = (f) aVar;
            a[] aVarArr = (a[]) fVar.R;
            for (a aVar2 : aVarArr) {
                if (aVar2 != null) {
                    aVar2.b();
                }
            }
            a aVar3 = this.f8003a;
            fVar.K(aVarArr, aVar3);
            c cVar = (c) fVar.Q;
            boolean z10 = fVar.S;
            if (z10) {
                pVar = cVar.f7993b;
            } else {
                pVar = cVar.f7995d;
            }
            if (z10) {
                pVar2 = cVar.f7994c;
            } else {
                pVar2 = cVar.e;
            }
            int z11 = fVar.z((int) pVar2.f157b);
            int i10 = -1;
            int i11 = 1;
            int i12 = 0;
            for (int z12 = fVar.z((int) pVar.f157b); z12 < z11; z12++) {
                a aVar4 = aVarArr[z12];
                if (aVar4 != null) {
                    int i13 = aVar4.f7990f;
                    int i14 = i13 - i10;
                    if (i14 == 0) {
                        i12++;
                    } else {
                        if (i14 == 1) {
                            i11 = Math.max(i11, i12);
                            i10 = aVar4.f7990f;
                        } else if (i14 >= 0 && i13 < aVar3.f7990f && i14 <= z12) {
                            if (i11 > 2) {
                                i14 *= i11 - 2;
                            }
                            if (i14 >= z12) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            for (int i15 = 1; i15 <= i14 && !z3; i15++) {
                                if (aVarArr[z12 - i15] != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                            if (z3) {
                                aVarArr[z12] = null;
                            } else {
                                i10 = aVar4.f7990f;
                            }
                        } else {
                            aVarArr[z12] = null;
                        }
                        i12 = 1;
                    }
                }
            }
        }
    }

    public final String toString() {
        l0.a[] aVarArr = this.f8004b;
        l0.a aVar = aVarArr[0];
        int i10 = this.f8006d;
        if (aVar == null) {
            aVar = aVarArr[i10 + 1];
        }
        Formatter formatter = new Formatter();
        for (int i11 = 0; i11 < ((a[]) aVar.R).length; i11++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i11));
                for (int i12 = 0; i12 < i10 + 2; i12++) {
                    l0.a aVar2 = aVarArr[i12];
                    if (aVar2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        a aVar3 = ((a[]) aVar2.R)[i11];
                        if (aVar3 == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(aVar3.f7990f), Integer.valueOf(aVar3.e));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}
