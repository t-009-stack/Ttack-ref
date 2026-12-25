package c2;

import i4.l0;
import i4.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements u4.c {
    public l0 P;
    public final /* synthetic */ e Q;

    public d(e eVar) {
        this.Q = eVar;
    }

    public final l0 a(long j7, long j9) {
        long j10;
        long j11;
        e eVar = this.Q;
        p0 p0Var = eVar.f1208l;
        if (u4.o.d(j9)) {
            j10 = f.a(eVar.f1208l.f4787a.f4726b, j9);
        } else {
            j10 = j9;
        }
        if (!u4.o.a(j10, eVar.f1208l.f4787a.f4726b)) {
            eVar.f(p0.a(eVar.f1208l, 0L, j10, null, null, 0L, null, 0, 0, 0L, null, 16777213));
        }
        if (eVar.f1202f > 1) {
            u4.m mVar = eVar.f1210n;
            s8.j.c(mVar);
            j11 = eVar.h(j7, mVar);
        } else {
            j11 = j7;
        }
        u4.m mVar2 = eVar.f1210n;
        s8.j.c(mVar2);
        i4.p b10 = eVar.b(j11, mVar2);
        u4.m mVar3 = eVar.f1210n;
        s8.j.c(mVar3);
        l0 g5 = eVar.g(mVar3, j11, b10);
        this.P = g5;
        eVar.f(p0Var);
        return g5;
    }

    @Override // u4.c
    public final float b() {
        u4.c cVar = this.Q.f1207k;
        s8.j.c(cVar);
        return cVar.b();
    }

    @Override // u4.c
    public final float b0(long j7) {
        if (u4.o.d(j7)) {
            e eVar = this.Q;
            if (!u4.o.d(eVar.f1208l.f4787a.f4726b)) {
                long j9 = eVar.f1208l.f4787a.f4726b;
                u4.p[] pVarArr = u4.o.f8680b;
                if (!u4.o.a(j9, u4.o.f8681c)) {
                    return u4.o.c(j7) * b0(eVar.f1208l.f4787a.f4726b);
                }
                throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            }
            throw new IllegalStateException("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
        }
        return b() * J(j7);
    }

    @Override // u4.c
    public final float j() {
        u4.c cVar = this.Q.f1207k;
        s8.j.c(cVar);
        return cVar.j();
    }
}
