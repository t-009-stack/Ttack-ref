package q9;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 implements o9.e, k {

    /* renamed from: a, reason: collision with root package name */
    public final o9.e f7814a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7815b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f7816c;

    public y0(o9.e eVar) {
        s8.j.f("original", eVar);
        this.f7814a = eVar;
        this.f7815b = eVar.b() + '?';
        this.f7816c = q0.b(eVar);
    }

    @Override // o9.e
    public final int a(String str) {
        s8.j.f("name", str);
        return this.f7814a.a(str);
    }

    @Override // o9.e
    public final String b() {
        return this.f7815b;
    }

    @Override // o9.e
    public final f2.h c() {
        return this.f7814a.c();
    }

    @Override // o9.e
    public final int d() {
        return this.f7814a.d();
    }

    @Override // o9.e
    public final String e(int i10) {
        return this.f7814a.e(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        if (s8.j.b(this.f7814a, ((y0) obj).f7814a)) {
            return true;
        }
        return false;
    }

    @Override // o9.e
    public final boolean f() {
        return this.f7814a.f();
    }

    @Override // q9.k
    public final Set g() {
        return this.f7816c;
    }

    @Override // o9.e
    public final List getAnnotations() {
        return this.f7814a.getAnnotations();
    }

    @Override // o9.e
    public final boolean h() {
        return true;
    }

    public final int hashCode() {
        return this.f7814a.hashCode() * 31;
    }

    @Override // o9.e
    public final List i(int i10) {
        return this.f7814a.i(i10);
    }

    @Override // o9.e
    public final o9.e j(int i10) {
        return this.f7814a.j(i10);
    }

    @Override // o9.e
    public final boolean k(int i10) {
        return this.f7814a.k(i10);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f7814a);
        sb2.append('?');
        return sb2.toString();
    }
}
