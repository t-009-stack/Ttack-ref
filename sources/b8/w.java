package b8;

import java.nio.charset.Charset;
import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: h, reason: collision with root package name */
    public static final HashSet f1016h = d8.o.F0(d1.w("area base br col embed hr img input link meta param source track wbr"));

    /* renamed from: i, reason: collision with root package name */
    public static final HashSet f1017i = d8.o.F0(d1.w("script style textarea title xmp noembed noframes iframe"));

    /* renamed from: j, reason: collision with root package name */
    public static final HashSet f1018j = d8.o.F0(d1.w("head nav noscript template svg math select button object audio video canvas footer dialog form"));

    /* renamed from: k, reason: collision with root package name */
    public static final HashSet f1019k = d8.o.F0(d1.w("\n            p div ul ol dl dt dd table tbody thead tfoot caption section article main header aside address blockquote\n            figure figcaption details summary hr center fieldset pre\n            "));

    /* renamed from: l, reason: collision with root package name */
    public static final HashSet f1020l = d8.o.F0(d1.w("h1 h2 h3 h4 h5 h6"));

    /* renamed from: m, reason: collision with root package name */
    public static final HashSet f1021m = d8.o.F0(d1.w("div span table sup ul ol section aside a style figure dl header small"));

    /* renamed from: n, reason: collision with root package name */
    public static final HashSet f1022n = d8.o.F0(d1.w("\n            toc mw-editsection reference reflist references mw-references-wrap navbox navbox-styles vertical-navbox sidebar noprint\n            metadata mw-jump-link sistersitebox catlinks printfooter mw-cite-backlink cite-bracket ambox mbox-small hatnote\n            mw-empty-elt visually-hidden sr-only nhsuk-u-visually-hidden nhsuk-skip-link skip-link breadcrumb breadcrumbs\n            shortdescription nomobile navigation\n            "));

    /* renamed from: o, reason: collision with root package name */
    public static final HashSet f1023o = d8.o.F0(d1.w("infobox infobox_v2 infobox_v3 taxobox"));

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f1024a;

    /* renamed from: b, reason: collision with root package name */
    public int f1025b;

    /* renamed from: c, reason: collision with root package name */
    public final m0 f1026c = new m0();

    /* renamed from: d, reason: collision with root package name */
    public final m0 f1027d = new m0();
    public v e;

    /* renamed from: f, reason: collision with root package name */
    public v f1028f;

    /* renamed from: g, reason: collision with root package name */
    public int f1029g;

    public w(byte[] bArr) {
        this.f1024a = bArr;
    }

    public static int b(int i10) {
        if (48 <= i10 && i10 < 58) {
            return i10 - 48;
        }
        if (65 <= i10 && i10 < 71) {
            return i10 - 55;
        }
        if (97 <= i10 && i10 < 103) {
            return i10 - 87;
        }
        return -1;
    }

    public static boolean e(int i10) {
        if (i10 != 32) {
            if (9 > i10 || i10 >= 14) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int a(int i10) {
        return this.f1024a[i10] & 255;
    }

    public final void c(int i10) {
        boolean z3;
        m0 d10 = d();
        if (this.f1029g > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb2 = d10.f952a;
        StringBuilder sb3 = d10.f952a;
        if ((9 > i10 || i10 >= 14) && i10 != 32 && i10 != 160 && ((8192 > i10 || i10 >= 8203) && i10 != 8239 && i10 != 12288)) {
            if ((i10 < 0 || i10 >= 32) && i10 != 127 && i10 != 173 && i10 != 8203 && i10 != 8206 && i10 != 8207 && i10 != 8288 && i10 != 65279) {
                if (d10.f955d && sb2.length() != d10.e) {
                    sb2.append(" | ");
                    d10.f953b += 3;
                } else if (d10.f954c && sb3.length() != d10.e) {
                    sb3.append(' ');
                    d10.f953b++;
                }
                d10.f955d = false;
                d10.f954c = false;
                sb2.appendCodePoint(i10);
                d10.f953b++;
                return;
            }
            return;
        }
        if (!z3) {
            d10.f954c = true;
            return;
        }
        if (i10 == 10) {
            d10.d();
        } else if (i10 != 13) {
            sb2.append(' ');
            d10.f953b++;
        }
    }

    public final m0 d() {
        if (this.f1028f != null) {
            return this.f1027d;
        }
        return this.f1026c;
    }

    public final String f(int i10, int i11) {
        for (int i12 = i10; i12 < i11; i12++) {
            int a10 = a(i12);
            if (65 <= a10 && a10 < 91) {
                int i13 = i11 - i10;
                char[] cArr = new char[i13];
                for (int i14 = 0; i14 < i13; i14++) {
                    int a11 = a(i10 + i14);
                    if (65 <= a11 && a11 < 91) {
                        a11 |= 32;
                    }
                    cArr[i14] = (char) a11;
                }
                return new String(cArr);
            }
        }
        Charset charset = a9.b.f264b;
        return new String(this.f1024a, i10, i11 - i10, charset);
    }

    public final boolean g(int i10, String str) {
        if (str.length() + i10 <= this.f1024a.length) {
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                if ((a(i10 + i11) | 32) == (str.charAt(i11) | ' ')) {
                }
            }
            return true;
        }
        return false;
    }
}
