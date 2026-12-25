package q9;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i0 implements o9.e {

    /* renamed from: a, reason: collision with root package name */
    public final o9.e f7741a;

    public i0(o9.e eVar) {
        this.f7741a = eVar;
    }

    @Override // o9.e
    public final int a(String str) {
        s8.j.f("name", str);
        Integer T = a9.u.T(str);
        if (T != null) {
            return T.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    @Override // o9.e
    public final f2.h c() {
        return o9.i.f7131i;
    }

    @Override // o9.e
    public final int d() {
        return 1;
    }

    @Override // o9.e
    public final String e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i0) {
                i0 i0Var = (i0) obj;
                if (s8.j.b(this.f7741a, i0Var.f7741a) && s8.j.b(b(), i0Var.b())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return b().hashCode() + (this.f7741a.hashCode() * 31);
    }

    @Override // o9.e
    public final List i(int i10) {
        if (i10 >= 0) {
            return d8.v.P;
        }
        StringBuilder l10 = e2.a.l(i10, "Illegal index ", ", ");
        l10.append(b());
        l10.append(" expects only non-negative indices");
        throw new IllegalArgumentException(l10.toString().toString());
    }

    @Override // o9.e
    public final o9.e j(int i10) {
        if (i10 >= 0) {
            return this.f7741a;
        }
        StringBuilder l10 = e2.a.l(i10, "Illegal index ", ", ");
        l10.append(b());
        l10.append(" expects only non-negative indices");
        throw new IllegalArgumentException(l10.toString().toString());
    }

    @Override // o9.e
    public final boolean k(int i10) {
        if (i10 >= 0) {
            return false;
        }
        StringBuilder l10 = e2.a.l(i10, "Illegal index ", ", ");
        l10.append(b());
        l10.append(" expects only non-negative indices");
        throw new IllegalArgumentException(l10.toString().toString());
    }

    public final String toString() {
        return b() + '(' + this.f7741a + ')';
    }
}
