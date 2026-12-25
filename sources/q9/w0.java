package q9;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 implements o9.e {

    /* renamed from: a, reason: collision with root package name */
    public final String f7808a;

    /* renamed from: b, reason: collision with root package name */
    public final o9.d f7809b;

    public w0(String str, o9.d dVar) {
        s8.j.f("kind", dVar);
        this.f7808a = str;
        this.f7809b = dVar;
    }

    @Override // o9.e
    public final int a(String str) {
        s8.j.f("name", str);
        g();
        throw null;
    }

    @Override // o9.e
    public final String b() {
        return this.f7808a;
    }

    @Override // o9.e
    public final f2.h c() {
        return this.f7809b;
    }

    @Override // o9.e
    public final int d() {
        return 0;
    }

    @Override // o9.e
    public final String e(int i10) {
        g();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (s8.j.b(this.f7808a, w0Var.f7808a) && s8.j.b(this.f7809b, w0Var.f7809b)) {
            return true;
        }
        return false;
    }

    public final void g() {
        throw new IllegalStateException(a1.a.p(new StringBuilder("Primitive descriptor "), this.f7808a, " does not have elements"));
    }

    public final int hashCode() {
        return (this.f7809b.hashCode() * 31) + this.f7808a.hashCode();
    }

    @Override // o9.e
    public final List i(int i10) {
        g();
        throw null;
    }

    @Override // o9.e
    public final o9.e j(int i10) {
        g();
        throw null;
    }

    @Override // o9.e
    public final boolean k(int i10) {
        g();
        throw null;
    }

    public final String toString() {
        return e2.a.k(new StringBuilder("PrimitiveDescriptor("), this.f7808a, ')');
    }
}
