package m1;

import c8.a0;
import com.oxprobabillity.hardtack.xa;
import d1.g1;
import f1.n1;
import h2.a2;
import n1.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f6564a;

    public y(v vVar) {
        this.f6564a = vVar;
    }

    @Override // n1.u0
    public final int a() {
        long g5;
        v vVar = this.f6564a;
        if (vVar.g().f6512q == n1.P) {
            g5 = vVar.g().g() & 4294967295L;
        } else {
            g5 = vVar.g().g() >> 32;
        }
        return (int) g5;
    }

    @Override // n1.u0
    public final float b() {
        v vVar = this.f6564a;
        return (vVar.f6545d.f6074b.h() * 500) + vVar.f6545d.f6075c.h();
    }

    @Override // n1.u0
    public final f4.d c() {
        return new f4.d(-1, -1);
    }

    @Override // n1.u0
    public final Object d(int i10, a2 a2Var) {
        l0.a aVar = v.f6541w;
        v vVar = this.f6564a;
        vVar.getClass();
        Object d10 = vVar.d(g1.P, new xa(vVar, i10, null, 20), a2Var);
        i8.a aVar2 = i8.a.P;
        a0 a0Var = a0.f1343a;
        if (d10 != aVar2) {
            d10 = a0Var;
        }
        if (d10 == aVar2) {
            return d10;
        }
        return a0Var;
    }

    @Override // n1.u0
    public final int e() {
        v vVar = this.f6564a;
        return (-vVar.g().f6509n) + vVar.g().f6513r;
    }

    @Override // n1.u0
    public final float f() {
        v vVar = this.f6564a;
        int h6 = vVar.f6545d.f6074b.h();
        int h10 = vVar.f6545d.f6075c.h();
        if (vVar.c()) {
            return (h6 * 500) + h10 + 100;
        }
        return (h6 * 500) + h10;
    }
}
