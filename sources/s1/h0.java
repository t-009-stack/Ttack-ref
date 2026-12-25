package s1;

import com.oxprobabillity.hardtack.vb;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 implements v3.z {

    /* renamed from: a, reason: collision with root package name */
    public final f1 f8319a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8320b;

    /* renamed from: c, reason: collision with root package name */
    public final n4.b0 f8321c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.a f8322d;

    public h0(f1 f1Var, int i10, n4.b0 b0Var, r8.a aVar) {
        this.f8319a = f1Var;
        this.f8320b = i10;
        this.f8321c = b0Var;
        this.f8322d = aVar;
    }

    @Override // v3.z
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        long j9;
        if (m0Var.Z(u4.a.g(j7)) < u4.a.h(j7)) {
            j9 = j7;
        } else {
            j9 = j7;
            j7 = u4.a.a(j9, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        v3.c1 e = m0Var.e(j7);
        int min = Math.min(e.P, u4.a.h(j9));
        return p0Var.x0(min, e.Q, d8.w.P, new vb(this, p0Var, e, min, 2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (s8.j.b(this.f8319a, h0Var.f8319a) && this.f8320b == h0Var.f8320b && s8.j.b(this.f8321c, h0Var.f8321c) && s8.j.b(this.f8322d, h0Var.f8322d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8322d.hashCode() + ((this.f8321c.hashCode() + a1.a.c(this.f8320b, this.f8319a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f8319a + ", cursorOffset=" + this.f8320b + ", transformedText=" + this.f8321c + ", textLayoutResultProvider=" + this.f8322d + ')';
    }
}
