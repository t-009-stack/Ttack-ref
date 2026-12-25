package p7;

import a8.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends e {

    /* renamed from: c, reason: collision with root package name */
    public final String f7589c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7590d;

    public c(e7.a aVar, String str, String str2) {
        super(aVar);
        this.f7589c = str2;
        this.f7590d = str;
    }

    @Override // p7.f
    public final String e() {
        if (((e7.a) this.f7591a).Q == 84) {
            StringBuilder sb2 = new StringBuilder();
            g(sb2, 8);
            k(sb2, 48, 20);
            int l10 = u0.l(68, 16, (e7.a) ((u0) this.f7592b).R);
            if (l10 != 38400) {
                sb2.append('(');
                sb2.append(this.f7589c);
                sb2.append(')');
                int i10 = l10 % 32;
                int i11 = l10 / 32;
                int i12 = (i11 % 12) + 1;
                int i13 = i11 / 12;
                if (i13 / 10 == 0) {
                    sb2.append('0');
                }
                sb2.append(i13);
                if (i12 / 10 == 0) {
                    sb2.append('0');
                }
                sb2.append(i12);
                if (i10 / 10 == 0) {
                    sb2.append('0');
                }
                sb2.append(i10);
            }
            return sb2.toString();
        }
        throw a7.j.a();
    }

    @Override // p7.e
    public final void i(StringBuilder sb2, int i10) {
        sb2.append('(');
        sb2.append(this.f7590d);
        sb2.append(i10 / 100000);
        sb2.append(')');
    }

    @Override // p7.e
    public final int j(int i10) {
        return i10 % 100000;
    }
}
