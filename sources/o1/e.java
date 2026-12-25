package o1;

import com.oxprobabillity.hardtack.ja;
import d1.g1;
import f1.n1;
import h2.a2;
import n1.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f6975a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6976b;

    public e(b bVar, boolean z3) {
        this.f6975a = bVar;
        this.f6976b = z3;
    }

    @Override // n1.u0
    public final int a() {
        long g5;
        b bVar = this.f6975a;
        if (bVar.l().e == n1.P) {
            g5 = bVar.l().g() & 4294967295L;
        } else {
            g5 = bVar.l().g() >> 32;
        }
        return (int) g5;
    }

    @Override // n1.u0
    public final float b() {
        return (float) f2.a.h(this.f6975a);
    }

    @Override // n1.u0
    public final f4.d c() {
        boolean z3 = this.f6976b;
        b bVar = this.f6975a;
        if (z3) {
            return new f4.d(bVar.m(), 1);
        }
        return new f4.d(1, bVar.m());
    }

    @Override // n1.u0
    public final Object d(int i10, a2 a2Var) {
        b bVar = this.f6975a;
        Object d10 = bVar.d(g1.P, new ja(bVar, i10, null, 2), a2Var);
        i8.a aVar = i8.a.P;
        c8.a0 a0Var = c8.a0.f1343a;
        if (d10 != aVar) {
            d10 = a0Var;
        }
        if (d10 == aVar) {
            return d10;
        }
        return a0Var;
    }

    @Override // n1.u0
    public final int e() {
        b bVar = this.f6975a;
        return (-bVar.l().f7016f) + bVar.l().f7015d;
    }

    @Override // n1.u0
    public final float f() {
        b bVar = this.f6975a;
        return (float) d0.a(bVar.l(), bVar.m());
    }
}
