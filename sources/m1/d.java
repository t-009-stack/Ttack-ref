package m1;

import f1.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements n1.q {

    /* renamed from: a, reason: collision with root package name */
    public final v f6467a;

    public d(v vVar) {
        this.f6467a = vVar;
    }

    @Override // n1.q
    public final int a() {
        return this.f6467a.g().f6511p;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.lang.Object] */
    @Override // n1.q
    public final int b() {
        return ((o) d8.o.o0(this.f6467a.g().f6508m)).f6515a;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.lang.Object] */
    @Override // n1.q
    public final boolean c() {
        return !this.f6467a.g().f6508m.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, java.lang.Object] */
    @Override // n1.q
    public final int d() {
        long g5;
        boolean z3;
        int i10;
        long j7;
        v vVar = this.f6467a;
        int i11 = 0;
        if (vVar.g().f6508m.isEmpty()) {
            return 0;
        }
        n g10 = vVar.g();
        n1 n1Var = g10.f6512q;
        n1 n1Var2 = n1.P;
        if (n1Var == n1Var2) {
            g5 = g10.g() & 4294967295L;
        } else {
            g5 = g10.g() >> 32;
        }
        int i12 = (int) g5;
        n g11 = vVar.g();
        if (g11.f6512q == n1Var2) {
            z3 = true;
        } else {
            z3 = false;
        }
        ?? r32 = g11.f6508m;
        if (!r32.isEmpty()) {
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i13 < r32.size()) {
                int F = f2.d.F(z3, g11, i13);
                if (F == -1) {
                    i13++;
                } else {
                    int i16 = 0;
                    while (i13 < r32.size() && f2.d.F(z3, g11, i13) == F) {
                        if (z3) {
                            j7 = ((o) r32.get(i13)).f6527n & 4294967295L;
                        } else {
                            j7 = ((o) r32.get(i13)).f6527n >> 32;
                        }
                        i16 = Math.max(i16, (int) j7);
                        i13++;
                    }
                    i14 += i16;
                    i15++;
                }
            }
            i11 = (i14 / i15) + g11.f6514s;
        }
        if (i11 == 0 || (i10 = i12 / i11) < 1) {
            return 1;
        }
        return i10;
    }

    @Override // n1.q
    public final int e() {
        return this.f6467a.f6545d.f6074b.h();
    }
}
