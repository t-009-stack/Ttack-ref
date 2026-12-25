package l1;

import com.oxprobabillity.hardtack.m4;
import f1.n1;
import h2.a2;
import k2.f0;
import n1.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f5998a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f5999b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6000c;

    public e(w wVar, boolean z3) {
        this.f5999b = wVar;
        this.f6000c = z3;
        this.f5998a = k2.s.q(new m4(wVar, 2));
    }

    @Override // n1.u0
    public final int a() {
        long g5;
        w wVar = this.f5999b;
        if (wVar.h().f6052p == n1.P) {
            g5 = wVar.h().g() & 4294967295L;
        } else {
            g5 = wVar.h().g() >> 32;
        }
        return (int) g5;
    }

    @Override // n1.u0
    public final float b() {
        w wVar = this.f5999b;
        return (wVar.e.f6074b.h() * 500) + wVar.e.f6075c.h();
    }

    @Override // n1.u0
    public final f4.d c() {
        boolean z3 = this.f6000c;
        f0 f0Var = this.f5998a;
        if (z3) {
            return new f4.d(((Number) f0Var.getValue()).intValue(), 1);
        }
        return new f4.d(1, ((Number) f0Var.getValue()).intValue());
    }

    @Override // n1.u0
    public final Object d(int i10, a2 a2Var) {
        Object j7 = w.j(this.f5999b, i10, a2Var);
        if (j7 == i8.a.P) {
            return j7;
        }
        return c8.a0.f1343a;
    }

    @Override // n1.u0
    public final int e() {
        w wVar = this.f5999b;
        return (-wVar.h().f6048l) + wVar.h().f6053q;
    }

    @Override // n1.u0
    public final float f() {
        w wVar = this.f5999b;
        int h6 = wVar.e.f6074b.h();
        int h10 = wVar.e.f6075c.h();
        if (wVar.c()) {
            return (h6 * 500) + h10 + 100;
        }
        return (h6 * 500) + h10;
    }
}
