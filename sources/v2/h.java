package v2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import k2.o0;
import k2.t0;
import org.maplibre.android.log.Logger;
import s.r0;
import s.y;
import x3.f0;
import x3.t;
import x3.w1;
import y0.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements f, i0.c {
    public final /* synthetic */ int P;
    public final Object Q;
    public final Object R;
    public final Object S;

    public h(int i10) {
        this.P = i10;
        switch (i10) {
            case Logger.DEBUG /* 3 */:
                this.Q = new o0(256, 2);
                this.R = new o0(256, 2);
                this.S = new o0(16, 2);
                return;
            default:
                this.Q = new r0(23);
                this.R = new r0(23);
                this.S = new r0(23);
                return;
        }
    }

    public void a(f0 f0Var, t tVar) {
        r0 r0Var = (r0) this.Q;
        r0 r0Var2 = (r0) this.R;
        r0 r0Var3 = (r0) this.S;
        int ordinal = tVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (f0Var.X != null) {
                            r0Var3.C(f0Var);
                            return;
                        } else {
                            r0Var2.C(f0Var);
                            return;
                        }
                    }
                    throw new RuntimeException();
                }
                if (f0Var.X != null) {
                    r0Var3.C(f0Var);
                    return;
                } else {
                    r0Var.C(f0Var);
                    return;
                }
            }
            r0Var2.C(f0Var);
            r0Var3.C(f0Var);
            return;
        }
        r0Var.C(f0Var);
        r0Var3.C(f0Var);
    }

    public boolean b(f0 f0Var) {
        boolean z3;
        boolean z10;
        if (f0Var.X == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!((w1) ((r0) this.Q).Q).contains(f0Var) && !((w1) ((r0) this.R).Q).contains(f0Var)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z3 || !z10) {
            return false;
        }
        return true;
    }

    public int c(v7.f fVar) {
        ArrayList arrayList = (ArrayList) this.Q;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            x7.e eVar = (x7.e) obj;
            int i12 = eVar.f9517d;
            v7.d dVar = eVar.f9514a;
            int a10 = dVar.a(fVar);
            int i13 = a10 + 4;
            int ordinal = dVar.ordinal();
            int i14 = 4;
            if (ordinal != 1) {
                int i15 = 6;
                if (ordinal != 2) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                i13 += i12 * 13;
                            }
                        } else {
                            i13 = a10 + 12;
                        }
                    } else {
                        i13 += eVar.a() * 8;
                    }
                } else {
                    int i16 = ((i12 / 2) * 11) + i13;
                    if (i12 % 2 != 1) {
                        i15 = 0;
                    }
                    i13 = i16 + i15;
                }
            } else {
                int i17 = ((i12 / 3) * 10) + i13;
                int i18 = i12 % 3;
                if (i18 != 1) {
                    if (i18 == 2) {
                        i14 = 7;
                    } else {
                        i14 = 0;
                    }
                }
                i13 = i17 + i14;
            }
            i10 += i13;
        }
        return i10;
    }

    public boolean d() {
        boolean z3;
        if (((w1) ((r0) this.Q).Q).isEmpty() && ((w1) ((r0) this.S).Q).isEmpty() && ((w1) ((r0) this.R).Q).isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        return !z3;
    }

    public void e() {
        h0 h0Var = (h0) this.Q;
        String str = (String) this.R;
        List list = (List) h0Var.k(str);
        if (list != null) {
            list.remove((r8.a) this.S);
        }
        if (list != null && !list.isEmpty()) {
            h0Var.m(str, list);
        }
    }

    public String toString() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.Q;
                int size = arrayList.size();
                x7.e eVar = null;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    x7.e eVar2 = (x7.e) obj;
                    if (eVar != null) {
                        sb2.append(",");
                    }
                    sb2.append(eVar2.toString());
                    eVar = eVar2;
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // i0.c
    public void v(Throwable th) {
        z4.i iVar = (z4.i) this.S;
        if (th instanceof CancellationException) {
            f2.c.m(null, iVar.b(new RuntimeException(a1.a.p(new StringBuilder(), (String) this.R, " cancelled."), th)));
        } else {
            iVar.a(null);
        }
    }

    @Override // i0.c
    public void x(Object obj) {
        i0.i.e((q6.a) this.Q, (z4.i) this.S);
    }

    public h(h0 h0Var, String str, r8.a aVar) {
        this.P = 0;
        this.Q = h0Var;
        this.R = str;
        this.S = aVar;
    }

    public h(q6.a aVar, z4.i iVar, String str) {
        this.P = 4;
        this.Q = aVar;
        this.S = iVar;
        this.R = str;
    }

    public h(t0 t0Var, v7.f fVar, x7.d dVar) {
        v7.d dVar2;
        int i10;
        int i11;
        this.P = 2;
        this.S = t0Var;
        this.Q = new ArrayList();
        x7.d dVar3 = dVar;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            dVar2 = v7.d.ECI;
            if (dVar3 == null) {
                break;
            }
            int i14 = dVar3.f9511c;
            int i15 = i12 + dVar3.f9512d;
            x7.d dVar4 = dVar3.e;
            int i16 = i13;
            v7.d dVar5 = dVar3.f9509a;
            boolean z3 = (dVar5 == v7.d.BYTE && dVar4 == null && i14 != 0) || !(dVar4 == null || i14 == dVar4.f9511c);
            i10 = z3 ? 1 : i16;
            if (dVar4 == null || dVar4.f9509a != dVar5 || z3) {
                ((ArrayList) this.Q).add(0, new x7.e(this, dVar5, dVar3.f9510b, i14, i15));
                i11 = 0;
            } else {
                i11 = i15;
            }
            if (z3) {
                ((ArrayList) this.Q).add(0, new x7.e(this, dVar2, dVar3.f9510b, dVar3.f9511c, 0));
            }
            i13 = i10;
            dVar3 = dVar4;
            i12 = i11;
        }
        int i17 = i13;
        boolean z10 = t0Var.f5672a;
        v7.b bVar = (v7.b) t0Var.f5675d;
        if (z10) {
            x7.e eVar = (x7.e) ((ArrayList) this.Q).get(0);
            if (eVar != null && eVar.f9514a != dVar2 && i17 != 0) {
                ((ArrayList) this.Q).add(0, new x7.e(this, dVar2, 0, 0, 0));
            }
            ((ArrayList) this.Q).add(((x7.e) ((ArrayList) this.Q).get(0)).f9514a == dVar2 ? 1 : 0, new x7.e(this, v7.d.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i18 = fVar.f9102a;
        int i19 = 26;
        int h6 = y.h(i18 <= 9 ? 1 : i18 <= 26 ? 2 : 3);
        if (h6 == 0) {
            i19 = 9;
        } else if (h6 != 1) {
            i10 = 27;
            i19 = 40;
        } else {
            i10 = 10;
        }
        int c10 = c(fVar);
        while (i18 < i19 && !x7.b.c(c10, v7.f.c(i18), bVar)) {
            i18++;
        }
        while (i18 > i10 && x7.b.c(c10, v7.f.c(i18 - 1), bVar)) {
            i18--;
        }
        this.R = v7.f.c(i18);
    }
}
