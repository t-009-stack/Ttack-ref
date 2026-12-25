package n1;

import com.oxprobabillity.hardtack.zn;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final v2.c f6813a;

    /* renamed from: b, reason: collision with root package name */
    public final zn f6814b;

    /* renamed from: c, reason: collision with root package name */
    public final y0.h0 f6815c;

    public z(v2.c cVar, zn znVar) {
        this.f6813a = cVar;
        this.f6814b = znVar;
        long[] jArr = y0.o0.f9596a;
        this.f6815c = new y0.h0();
    }

    public final r8.e a(int i10, Object obj, Object obj2) {
        y0.h0 h0Var = this.f6815c;
        y yVar = (y) h0Var.g(obj);
        if (yVar != null && yVar.f6803c == i10 && s8.j.b(yVar.f6802b, obj2)) {
            s2.d dVar = yVar.f6804d;
            if (dVar == null) {
                s2.d dVar2 = new s2.d(new x(0, yVar.e, yVar), true, 818252804);
                yVar.f6804d = dVar2;
                return dVar2;
            }
            return dVar;
        }
        y yVar2 = new y(this, i10, obj, obj2);
        h0Var.m(obj, yVar2);
        s2.d dVar3 = yVar2.f6804d;
        if (dVar3 == null) {
            s2.d dVar4 = new s2.d(new x(0, this, yVar2), true, 818252804);
            yVar2.f6804d = dVar4;
            return dVar4;
        }
        return dVar3;
    }

    public final Object b(Object obj) {
        if (obj != null) {
            y yVar = (y) this.f6815c.g(obj);
            if (yVar != null) {
                return yVar.f6802b;
            }
            a0 a0Var = (a0) this.f6814b.a();
            int d10 = a0Var.d(obj);
            if (d10 != -1) {
                return a0Var.c(d10);
            }
            return null;
        }
        return null;
    }
}
