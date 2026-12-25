package x7;

import k2.t0;
import v2.h;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final v7.d f9514a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9515b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9516c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9517d;
    public final /* synthetic */ h e;

    public e(h hVar, v7.d dVar, int i10, int i11, int i12) {
        this.e = hVar;
        this.f9514a = dVar;
        this.f9515b = i10;
        this.f9516c = i11;
        this.f9517d = i12;
    }

    public final int a() {
        v7.d dVar = this.f9514a;
        v7.d dVar2 = v7.d.BYTE;
        int i10 = this.f9517d;
        if (dVar == dVar2) {
            t0 t0Var = (t0) this.e.S;
            e7.e eVar = (e7.e) t0Var.f5674c;
            String str = (String) t0Var.f5673b;
            int i11 = this.f9515b;
            return str.substring(i11, i10 + i11).getBytes(eVar.f3086a[this.f9516c].charset()).length;
        }
        return i10;
    }

    public final String toString() {
        t0 t0Var = (t0) this.e.S;
        StringBuilder sb2 = new StringBuilder();
        v7.d dVar = this.f9514a;
        sb2.append(dVar);
        sb2.append('(');
        if (dVar == v7.d.ECI) {
            e7.e eVar = (e7.e) t0Var.f5674c;
            sb2.append(eVar.f3086a[this.f9516c].charset().displayName());
        } else {
            String str = (String) t0Var.f5673b;
            int i10 = this.f9517d;
            int i11 = this.f9515b;
            String substring = str.substring(i11, i10 + i11);
            StringBuilder sb3 = new StringBuilder();
            for (int i12 = 0; i12 < substring.length(); i12++) {
                if (substring.charAt(i12) >= ' ' && substring.charAt(i12) <= '~') {
                    sb3.append(substring.charAt(i12));
                } else {
                    sb3.append('.');
                }
            }
            sb2.append(sb3.toString());
        }
        sb2.append(')');
        return sb2.toString();
    }
}
