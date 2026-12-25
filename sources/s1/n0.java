package s1;

import y3.e2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f8372a;

    /* renamed from: b, reason: collision with root package name */
    public o0 f8373b;

    /* renamed from: c, reason: collision with root package name */
    public d3.l f8374c;

    public n0(e2 e2Var) {
        this.f8372a = e2Var;
    }

    public final boolean a(int i10) {
        e2 e2Var;
        if (i10 == 6) {
            d3.l lVar = this.f8374c;
            if (lVar != null) {
                ((d3.p) lVar).h(1, true);
                return true;
            }
            s8.j.k("focusManager");
            throw null;
        }
        if (i10 == 5) {
            d3.l lVar2 = this.f8374c;
            if (lVar2 != null) {
                ((d3.p) lVar2).h(2, true);
                return true;
            }
            s8.j.k("focusManager");
            throw null;
        }
        if (i10 == 7 && (e2Var = this.f8372a) != null) {
            ((y3.f1) e2Var).a();
            return true;
        }
        return false;
    }

    public final o0 b() {
        o0 o0Var = this.f8373b;
        if (o0Var != null) {
            return o0Var;
        }
        s8.j.k("keyboardActions");
        throw null;
    }

    public final boolean c(int i10) {
        r8.c cVar;
        if (i10 == 7) {
            cVar = b().f8380a;
        } else if (i10 == 2) {
            cVar = b().f8381b;
        } else if (i10 == 6) {
            cVar = b().f8382c;
        } else if (i10 == 5) {
            cVar = b().f8383d;
        } else if (i10 == 3) {
            cVar = b().e;
        } else if (i10 == 4) {
            cVar = b().f8384f;
        } else if (i10 == 1 || i10 == 0) {
            cVar = null;
        } else {
            throw new IllegalStateException("invalid ImeAction");
        }
        if (cVar != null) {
            cVar.g(this);
            return true;
        }
        return a(i10);
    }
}
