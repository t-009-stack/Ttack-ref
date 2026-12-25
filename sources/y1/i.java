package y1;

import x3.j1;
import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final j1 f9633a;

    /* renamed from: b, reason: collision with root package name */
    public final j8.i f9634b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.c f9635c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.c f9636d;

    /* JADX WARN: Multi-variable type inference failed */
    public i(j1 j1Var, r8.c cVar, r8.c cVar2, r8.c cVar3) {
        this.f9633a = j1Var;
        this.f9634b = (j8.i) cVar;
        this.f9635c = cVar2;
        this.f9636d = cVar3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                if (this.f9633a != iVar.f9633a || this.f9634b != iVar.f9634b || this.f9635c != iVar.f9635c || this.f9636d != iVar.f9636d) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [j8.i, r8.c] */
    @Override // x3.w0
    public final q g() {
        return new j(this.f9633a, this.f9634b, this.f9635c, this.f9636d);
    }

    @Override // x3.w0
    public final void h(q qVar) {
        k kVar;
        j jVar = (j) qVar;
        jVar.f9637f0.f9349a = null;
        j1 j1Var = this.f9633a;
        jVar.f9637f0 = j1Var;
        j1Var.f9349a = jVar;
        if (jVar.f9666c0) {
            kVar = k.R;
        } else {
            kVar = k.Q;
        }
        j1Var.f9350b = kVar;
        jVar.f9638g0 = this.f9634b;
        jVar.f9639h0 = this.f9635c;
        jVar.f9640i0 = this.f9636d;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.f9634b.hashCode() + (this.f9633a.hashCode() * 31)) * 31;
        r8.c cVar = this.f9635c;
        if (cVar != null) {
            i10 = cVar.hashCode();
        } else {
            i10 = 0;
        }
        return this.f9636d.hashCode() + ((hashCode + i10) * 31);
    }
}
