package d9;

import com.oxprobabillity.hardtack.cm;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t extends h8.a implements h8.e {
    public static final s Q = new s(h8.d.P, new cm(24));

    public t() {
        super(h8.d.P);
    }

    @Override // h8.a, h8.h
    public final h8.f C(h8.g gVar) {
        h8.f fVar;
        s8.j.f("key", gVar);
        if (gVar instanceof s) {
            s sVar = (s) gVar;
            h8.g gVar2 = this.P;
            if ((gVar2 == sVar || sVar.Q == gVar2) && (fVar = (h8.f) sVar.P.g(this)) != null) {
                return fVar;
            }
        } else if (h8.d.P == gVar) {
            return this;
        }
        return null;
    }

    public abstract void I(h8.h hVar, Runnable runnable);

    public void J(h8.h hVar, Runnable runnable) {
        i9.b.i(this, hVar, runnable);
    }

    public boolean K(h8.h hVar) {
        return !(this instanceof x1);
    }

    public t L(int i10) {
        i9.b.a(i10);
        return new i9.h(this, i10);
    }

    @Override // h8.a, h8.h
    public final h8.h l(h8.g gVar) {
        s8.j.f("key", gVar);
        if (gVar instanceof s) {
            s sVar = (s) gVar;
            h8.g gVar2 = this.P;
            if (gVar2 != sVar && sVar.Q != gVar2) {
                return this;
            }
            if (((h8.f) sVar.P.g(this)) == null) {
                return this;
            }
        } else if (h8.d.P != gVar) {
            return this;
        }
        return h8.i.P;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + z.k(this);
    }
}
