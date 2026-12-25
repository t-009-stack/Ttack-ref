package b1;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j2 implements c2, k2.c, n4.p {
    public final /* synthetic */ int P;
    public final int Q;
    public int R;
    public final Object S;

    public j2(n4.p pVar, int i10, int i11) {
        this.P = 4;
        this.S = pVar;
        this.Q = i10;
        this.R = i11;
    }

    @Override // k2.c
    public void a(Object obj, r8.e eVar) {
        ((k2.c) this.S).a(obj, eVar);
    }

    @Override // k2.c
    public void b(int i10, Object obj) {
        int i11;
        k2.c cVar = (k2.c) this.S;
        if (this.R == 0) {
            i11 = this.Q;
        } else {
            i11 = 0;
        }
        cVar.b(i10 + i11, obj);
    }

    @Override // k2.c
    public void e(Object obj) {
        this.R++;
        ((k2.c) this.S).e(obj);
    }

    @Override // k2.c
    public void f() {
        ((k2.c) this.S).f();
    }

    @Override // k2.c
    public void g(int i10, Object obj) {
        int i11;
        k2.c cVar = (k2.c) this.S;
        if (this.R == 0) {
            i11 = this.Q;
        } else {
            i11 = 0;
        }
        cVar.g(i10 + i11, obj);
    }

    @Override // k2.c
    public void i(int i10, int i11, int i12) {
        int i13;
        if (this.R == 0) {
            i13 = this.Q;
        } else {
            i13 = 0;
        }
        ((k2.c) this.S).i(i10 + i13, i11 + i13, i12);
    }

    @Override // k2.c
    public Object j() {
        return ((k2.c) this.S).j();
    }

    @Override // k2.c
    public void k(int i10, int i11) {
        int i12;
        k2.c cVar = (k2.c) this.S;
        if (this.R == 0) {
            i12 = this.Q;
        } else {
            i12 = 0;
        }
        cVar.k(i10 + i12, i11);
    }

    @Override // b1.c2
    public int l() {
        return this.R;
    }

    @Override // k2.c
    public void m() {
        boolean z3;
        if (this.R > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            k2.u.a("OffsetApplier up called with no corresponding down");
        }
        this.R--;
        ((k2.c) this.S).m();
    }

    public byte o(int i10, int i11) {
        return ((byte[][]) this.S)[i11][i10];
    }

    public void p(int i10, int i11, int i12) {
        ((byte[][]) this.S)[i11][i10] = (byte) i12;
    }

    @Override // b1.a2
    public s q(long j7, s sVar, s sVar2, s sVar3) {
        return ((e2) this.S).q(j7, sVar, sVar2, sVar3);
    }

    @Override // b1.a2
    public s r(long j7, s sVar, s sVar2, s sVar3) {
        return ((e2) this.S).r(j7, sVar, sVar2, sVar3);
    }

    public String toString() {
        switch (this.P) {
            case 5:
                int i10 = this.Q;
                int i11 = this.R;
                StringBuilder sb2 = new StringBuilder((i10 * 2 * i11) + 2);
                for (int i12 = 0; i12 < i11; i12++) {
                    byte[] bArr = ((byte[][]) this.S)[i12];
                    for (int i13 = 0; i13 < i10; i13++) {
                        byte b10 = bArr[i13];
                        if (b10 != 0) {
                            if (b10 != 1) {
                                sb2.append("  ");
                            } else {
                                sb2.append(" 1");
                            }
                        } else {
                            sb2.append(" 0");
                        }
                    }
                    sb2.append('\n');
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // n4.p
    public int v(int i10) {
        int v10 = ((n4.p) this.S).v(i10);
        if (i10 >= 0 && i10 <= this.R) {
            s1.o1.c(v10, this.Q, i10);
        }
        return v10;
    }

    @Override // b1.c2
    public int w() {
        return this.Q;
    }

    @Override // n4.p
    public int y(int i10) {
        int y5 = ((n4.p) this.S).y(i10);
        if (i10 >= 0 && i10 <= this.Q) {
            s1.o1.b(y5, this.R, i10);
        }
        return y5;
    }

    public j2() {
        this.P = 1;
        this.S = new j2[256];
        this.Q = 0;
        this.R = 0;
    }

    public j2(int i10, int i11, int i12) {
        this.P = i12;
        switch (i12) {
            case 5:
                this.S = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
                this.Q = i10;
                this.R = i11;
                return;
            default:
                this.S = null;
                this.Q = i10;
                int i13 = i11 & 7;
                this.R = i13 == 0 ? 8 : i13;
                return;
        }
    }

    public j2(k2.c cVar, int i10) {
        this.P = 2;
        this.S = cVar;
        this.Q = i10;
    }

    public j2(int i10, int i11, r8.a aVar) {
        this.P = 3;
        this.Q = i10;
        this.R = i11;
        this.S = aVar;
    }

    public j2(int i10, int i11, y yVar) {
        this.P = 0;
        this.Q = i10;
        this.R = i11;
        this.S = new e2(new f0(i10, i11, yVar));
    }
}
