package s1;

import d1.q1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p1 implements v3.z {

    /* renamed from: a, reason: collision with root package name */
    public final f1 f8390a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8391b;

    /* renamed from: c, reason: collision with root package name */
    public final n4.b0 f8392c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.a f8393d;

    public p1(f1 f1Var, int i10, n4.b0 b0Var, r8.a aVar) {
        this.f8390a = f1Var;
        this.f8391b = i10;
        this.f8392c = b0Var;
        this.f8393d = aVar;
    }

    @Override // v3.z
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        v3.c1 e = m0Var.e(u4.a.a(j7, 0, 0, 0, Integer.MAX_VALUE, 7));
        int min = Math.min(e.Q, u4.a.g(j7));
        return p0Var.x0(e.P, min, d8.w.P, new q1(this, e, min));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        if (s8.j.b(this.f8390a, p1Var.f8390a) && this.f8391b == p1Var.f8391b && s8.j.b(this.f8392c, p1Var.f8392c) && s8.j.b(this.f8393d, p1Var.f8393d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8393d.hashCode() + ((this.f8392c.hashCode() + a1.a.c(this.f8391b, this.f8390a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f8390a + ", cursorOffset=" + this.f8391b + ", transformedText=" + this.f8392c + ", textLayoutResultProvider=" + this.f8393d + ')';
    }
}
