package y2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements r {

    /* renamed from: a, reason: collision with root package name */
    public final r f9660a;

    /* renamed from: b, reason: collision with root package name */
    public final r f9661b;

    public l(r rVar, r rVar2) {
        this.f9660a = rVar;
        this.f9661b = rVar2;
    }

    @Override // y2.r
    public final Object a(Object obj, r8.e eVar) {
        return this.f9661b.a(this.f9660a.a(obj, eVar), eVar);
    }

    @Override // y2.r
    public final boolean b(r8.c cVar) {
        if (this.f9660a.b(cVar) && this.f9661b.b(cVar)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (s8.j.b(this.f9660a, lVar.f9660a) && s8.j.b(this.f9661b, lVar.f9661b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f9661b.hashCode() * 31) + this.f9660a.hashCode();
    }

    public final String toString() {
        return e2.a.k(new StringBuilder("["), (String) a(BuildConfig.FLAVOR, k.Q), ']');
    }
}
