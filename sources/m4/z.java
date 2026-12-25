package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements Comparable {
    public static final z Q;
    public static final z R;
    public static final z S;
    public static final z T;
    public static final z U;
    public static final z V;
    public static final z W;
    public static final z X;
    public final int P;

    static {
        z zVar = new z(100);
        z zVar2 = new z(200);
        z zVar3 = new z(300);
        z zVar4 = new z(400);
        Q = zVar4;
        z zVar5 = new z(500);
        R = zVar5;
        z zVar6 = new z(600);
        S = zVar6;
        z zVar7 = new z(700);
        z zVar8 = new z(800);
        z zVar9 = new z(900);
        T = zVar4;
        U = zVar5;
        V = zVar6;
        W = zVar7;
        X = zVar9;
        z.c.K(zVar, zVar2, zVar3, zVar4, zVar5, zVar6, zVar7, zVar8, zVar9);
    }

    public z(int i10) {
        this.P = i10;
        boolean z3 = false;
        if (1 <= i10 && i10 < 1001) {
            z3 = true;
        }
        if (!z3) {
            o4.a.a("Font weight can be in range [1, 1000]. Current value: " + i10);
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(z zVar) {
        return s8.j.g(this.P, zVar.P);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        if (this.P == ((z) obj).P) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.P;
    }

    public final String toString() {
        return a1.a.o(new StringBuilder("FontWeight(weight="), this.P, ')');
    }
}
