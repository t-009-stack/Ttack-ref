package p7;

import a8.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d extends f {
    public final void g(StringBuilder sb2, int i10) {
        sb2.append("(01)");
        int length = sb2.length();
        sb2.append('9');
        h(sb2, i10, length);
    }

    public final void h(StringBuilder sb2, int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            int l10 = u0.l((i13 * 10) + i10, 10, (e7.a) ((u0) this.f7592b).R);
            if (l10 / 100 == 0) {
                sb2.append('0');
            }
            if (l10 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(l10);
        }
        int i14 = 0;
        for (int i15 = 0; i15 < 13; i15++) {
            int charAt = sb2.charAt(i15 + i11) - '0';
            if ((i15 & 1) == 0) {
                charAt *= 3;
            }
            i14 += charAt;
        }
        int i16 = 10 - (i14 % 10);
        if (i16 != 10) {
            i12 = i16;
        }
        sb2.append(i12);
    }
}
