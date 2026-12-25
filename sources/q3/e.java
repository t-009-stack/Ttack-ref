package q3;

import a1.c0;
import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final a f7651a;

    /* renamed from: b, reason: collision with root package name */
    public final d f7652b;

    public e(a aVar, d dVar) {
        this.f7651a = aVar;
        this.f7652b = dVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!s8.j.b(eVar.f7651a, this.f7651a) || !s8.j.b(eVar.f7652b, this.f7652b)) {
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final q g() {
        return new i(this.f7651a, this.f7652b);
    }

    @Override // x3.w0
    public final void h(q qVar) {
        i iVar = (i) qVar;
        iVar.f7653d0 = this.f7651a;
        d dVar = iVar.f7654e0;
        if (dVar.f7647a == iVar) {
            dVar.f7647a = null;
        }
        d dVar2 = this.f7652b;
        if (dVar2 == null) {
            iVar.f7654e0 = new d();
        } else if (!dVar2.equals(dVar)) {
            iVar.f7654e0 = dVar2;
        }
        if (iVar.f9666c0) {
            d dVar3 = iVar.f7654e0;
            dVar3.f7647a = iVar;
            dVar3.f7648b = null;
            iVar.f7655f0 = null;
            dVar3.f7649c = new c0(7, iVar);
            dVar3.f7650d = iVar.C0();
        }
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f7651a.hashCode() * 31;
        d dVar = this.f7652b;
        if (dVar != null) {
            i10 = dVar.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }
}
