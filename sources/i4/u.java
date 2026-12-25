package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements b {

    /* renamed from: a, reason: collision with root package name */
    public final int f4801a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4802b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4803c;

    /* renamed from: d, reason: collision with root package name */
    public final t4.q f4804d;
    public final w e;

    /* renamed from: f, reason: collision with root package name */
    public final t4.i f4805f;

    /* renamed from: g, reason: collision with root package name */
    public final int f4806g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4807h;

    /* renamed from: i, reason: collision with root package name */
    public final t4.s f4808i;

    public u(int i10, int i11, long j7, t4.q qVar, w wVar, t4.i iVar, int i12, int i13, t4.s sVar) {
        this.f4801a = i10;
        this.f4802b = i11;
        this.f4803c = j7;
        this.f4804d = qVar;
        this.e = wVar;
        this.f4805f = iVar;
        this.f4806g = i12;
        this.f4807h = i13;
        this.f4808i = sVar;
        if (!u4.o.a(j7, u4.o.f8681c) && u4.o.c(j7) < 0.0f) {
            o4.a.b("lineHeight can't be negative (" + u4.o.c(j7) + ')');
        }
    }

    public final u a(u uVar) {
        if (uVar == null) {
            return this;
        }
        return v.a(this, uVar.f4801a, uVar.f4802b, uVar.f4803c, uVar.f4804d, uVar.e, uVar.f4805f, uVar.f4806g, uVar.f4807h, uVar.f4808i);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof u) {
                u uVar = (u) obj;
                if (this.f4801a == uVar.f4801a && this.f4802b == uVar.f4802b && u4.o.a(this.f4803c, uVar.f4803c) && s8.j.b(this.f4804d, uVar.f4804d) && s8.j.b(this.e, uVar.e) && s8.j.b(this.f4805f, uVar.f4805f) && this.f4806g == uVar.f4806g && this.f4807h == uVar.f4807h && s8.j.b(this.f4808i, uVar.f4808i)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int c10 = a1.a.c(this.f4802b, Integer.hashCode(this.f4801a) * 31, 31);
        u4.p[] pVarArr = u4.o.f8680b;
        int g5 = a1.a.g(this.f4803c, c10, 31);
        int i13 = 0;
        t4.q qVar = this.f4804d;
        if (qVar != null) {
            i10 = qVar.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = (g5 + i10) * 31;
        w wVar = this.e;
        if (wVar != null) {
            i11 = wVar.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        t4.i iVar = this.f4805f;
        if (iVar != null) {
            i12 = iVar.hashCode();
        } else {
            i12 = 0;
        }
        int c11 = a1.a.c(this.f4807h, a1.a.c(this.f4806g, (i15 + i12) * 31, 31), 31);
        t4.s sVar = this.f4808i;
        if (sVar != null) {
            i13 = sVar.hashCode();
        }
        return c11 + i13;
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) t4.k.a(this.f4801a)) + ", textDirection=" + ((Object) t4.m.a(this.f4802b)) + ", lineHeight=" + ((Object) u4.o.e(this.f4803c)) + ", textIndent=" + this.f4804d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f4805f + ", lineBreak=" + ((Object) t4.e.a(this.f4806g)) + ", hyphens=" + ((Object) t4.d.a(this.f4807h)) + ", textMotion=" + this.f4808i + ')';
    }
}
