package x7;

import k2.t0;
import v7.f;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final v7.d f9509a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9510b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9511c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9512d;
    public final d e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9513f;

    public d(t0 t0Var, v7.d dVar, int i10, int i11, int i12, d dVar2, f fVar) {
        int i13;
        int i14;
        this.f9509a = dVar;
        this.f9510b = i10;
        v7.d dVar3 = v7.d.BYTE;
        if (dVar != dVar3 && dVar2 != null) {
            i13 = dVar2.f9511c;
        } else {
            i13 = i11;
        }
        this.f9511c = i13;
        this.f9512d = i12;
        this.e = dVar2;
        boolean z3 = false;
        if (dVar2 != null) {
            i14 = dVar2.f9513f;
        } else {
            i14 = 0;
        }
        if ((dVar == dVar3 && dVar2 == null && i13 != 0) || (dVar2 != null && i13 != dVar2.f9511c)) {
            z3 = true;
        }
        int i15 = 4;
        i14 = (dVar2 == null || dVar != dVar2.f9509a || z3) ? i14 + dVar.a(fVar) + 4 : i14;
        int ordinal = dVar.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i14 += 13;
                    }
                } else {
                    i14 += ((String) t0Var.f5673b).substring(i10, i12 + i10).getBytes(((e7.e) t0Var.f5674c).f3086a[i11].charset()).length * 8;
                    if (z3) {
                        i14 += 12;
                    }
                }
            } else {
                i14 += i12 != 1 ? 11 : 6;
            }
        } else {
            if (i12 != 1) {
                if (i12 == 2) {
                    i15 = 7;
                } else {
                    i15 = 10;
                }
            }
            i14 += i15;
        }
        this.f9513f = i14;
    }
}
