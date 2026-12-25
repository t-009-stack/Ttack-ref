package a9;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements Serializable {
    public final /* synthetic */ int P = 1;
    public Object Q;

    public /* synthetic */ l() {
    }

    public static o8.h b(l lVar, String str) {
        lVar.getClass();
        s8.j.f("input", str);
        if (str.length() >= 0) {
            return new o8.h(1, new a8.u(6, lVar, str), k.W);
        }
        StringBuilder l10 = e2.a.l(0, "Start index out of bounds: ", ", input length: ");
        l10.append(str.length());
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public j a(CharSequence charSequence) {
        s8.j.f("input", charSequence);
        Matcher matcher = ((Pattern) this.Q).matcher(charSequence);
        s8.j.e("matcher(...)", matcher);
        return za.b.b(matcher, 0, charSequence);
    }

    public String c(String str, r8.c cVar) {
        s8.j.f("input", str);
        j a10 = a(str);
        if (a10 == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i10 = 0;
        do {
            sb2.append((CharSequence) str, i10, a10.b().P);
            sb2.append((CharSequence) cVar.g(a10));
            i10 = a10.b().Q + 1;
            a10 = a10.d();
            if (i10 >= length) {
                break;
            }
        } while (a10 != null);
        if (i10 < length) {
            sb2.append((CharSequence) str, i10, length);
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public final String toString() {
        switch (this.P) {
            case 0:
                String pattern = ((Pattern) this.Q).toString();
                s8.j.e("toString(...)", pattern);
                return pattern;
            default:
                return String.valueOf(this.Q);
        }
    }

    public l(String str) {
        Pattern compile = Pattern.compile(str);
        s8.j.e("compile(...)", compile);
        this.Q = compile;
    }
}
