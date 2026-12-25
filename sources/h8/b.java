package h8;

import com.github.luben.zstd.BuildConfig;
import h2.z4;
import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements h, Serializable {
    public final h P;
    public final f Q;

    public b(f fVar, h hVar) {
        s8.j.f("left", hVar);
        s8.j.f("element", fVar);
        this.P = hVar;
        this.Q = fVar;
    }

    @Override // h8.h
    public final f C(g gVar) {
        s8.j.f("key", gVar);
        while (true) {
            f C = this.Q.C(gVar);
            if (C != null) {
                return C;
            }
            h hVar = this.P;
            if (hVar instanceof b) {
                this = (b) hVar;
            } else {
                return hVar.C(gVar);
            }
        }
    }

    @Override // h8.h
    public final h G(h hVar) {
        s8.j.f("context", hVar);
        if (hVar == i.P) {
            return this;
        }
        return (h) hVar.n(this, new z4(5));
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                int i10 = 2;
                b bVar2 = bVar;
                int i11 = 2;
                while (true) {
                    h hVar = bVar2.P;
                    if (hVar instanceof b) {
                        bVar2 = (b) hVar;
                    } else {
                        bVar2 = null;
                    }
                    if (bVar2 == null) {
                        break;
                    }
                    i11++;
                }
                b bVar3 = this;
                while (true) {
                    h hVar2 = bVar3.P;
                    if (hVar2 instanceof b) {
                        bVar3 = (b) hVar2;
                    } else {
                        bVar3 = null;
                    }
                    if (bVar3 == null) {
                        break;
                    }
                    i10++;
                }
                if (i11 == i10) {
                    while (true) {
                        f fVar = this.Q;
                        if (!s8.j.b(bVar.C(fVar.getKey()), fVar)) {
                            z3 = false;
                            break;
                        }
                        h hVar3 = this.P;
                        if (hVar3 instanceof b) {
                            this = (b) hVar3;
                        } else {
                            s8.j.d("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element", hVar3);
                            f fVar2 = (f) hVar3;
                            z3 = s8.j.b(bVar.C(fVar2.getKey()), fVar2);
                            break;
                        }
                    }
                    if (z3) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.Q.hashCode() + this.P.hashCode();
    }

    @Override // h8.h
    public final h l(g gVar) {
        s8.j.f("key", gVar);
        f fVar = this.Q;
        f C = fVar.C(gVar);
        h hVar = this.P;
        if (C != null) {
            return hVar;
        }
        h l10 = hVar.l(gVar);
        if (l10 == hVar) {
            return this;
        }
        if (l10 == i.P) {
            return fVar;
        }
        return new b(fVar, l10);
    }

    @Override // h8.h
    public final Object n(Object obj, r8.e eVar) {
        return eVar.e(this.P.n(obj, eVar), this.Q);
    }

    public final String toString() {
        return e2.a.k(new StringBuilder("["), (String) n(BuildConfig.FLAVOR, new z4(4)), ']');
    }
}
