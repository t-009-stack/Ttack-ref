package b8;

import java.lang.Character;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f866a = 3;

    /* renamed from: b, reason: collision with root package name */
    public int f867b;

    /* renamed from: c, reason: collision with root package name */
    public int f868c;

    /* renamed from: d, reason: collision with root package name */
    public Object f869d;
    public Object e;

    public /* synthetic */ b() {
    }

    public void a(int i10) {
        int i11 = this.f867b;
        int i12 = this.f868c;
        boolean z3 = false;
        if (i10 <= i12 && i11 <= i10) {
            z3 = true;
        }
        if (!z3) {
            o4.a.a("Invalid offset: " + i10 + ". Valid range is [" + i11 + " , " + i12 + ']');
        }
    }

    public int b() {
        dc.a aVar = (dc.a) this.e;
        if (aVar == null) {
            return ((String) this.f869d).length();
        }
        return (aVar.f2998b - aVar.c()) + (((String) this.f869d).length() - (this.f868c - this.f867b));
    }

    public void c(double d10, long j7) {
        int i10 = this.f868c;
        int i11 = this.f867b;
        if (i10 < i11) {
            if (i10 == ((double[]) this.e).length) {
                int min = Math.min(i11, i10 * 2);
                long[] copyOf = Arrays.copyOf((long[]) this.f869d, min);
                s8.j.e("copyOf(...)", copyOf);
                this.f869d = copyOf;
                double[] copyOf2 = Arrays.copyOf((double[]) this.e, min);
                s8.j.e("copyOf(...)", copyOf2);
                this.e = copyOf2;
            }
            int i12 = this.f868c;
            this.f868c = i12 + 1;
            ((long[]) this.f869d)[i12] = j7;
            ((double[]) this.e)[i12] = d10;
            while (i12 > 0) {
                double[] dArr = (double[]) this.e;
                double d11 = dArr[i12];
                int i13 = (i12 - 1) / 2;
                double d12 = dArr[i13];
                if (d11 < d12) {
                    long[] jArr = (long[]) this.f869d;
                    long j9 = jArr[i12];
                    jArr[i12] = jArr[i13];
                    jArr[i13] = j9;
                    dArr[i12] = d12;
                    dArr[i13] = d11;
                    i12 = i13;
                } else {
                    return;
                }
            }
            return;
        }
        double[] dArr2 = (double[]) this.e;
        int i14 = 0;
        if (d10 > dArr2[0]) {
            ((long[]) this.f869d)[0] = j7;
            dArr2[0] = d10;
            while (true) {
                int i15 = i14 * 2;
                int i16 = i15 + 1;
                int i17 = i15 + 2;
                int i18 = i14;
                if (i16 <= i17) {
                    while (true) {
                        if (i16 < this.f868c) {
                            double[] dArr3 = (double[]) this.e;
                            if (dArr3[i16] < dArr3[i18]) {
                                i18 = i16;
                            }
                        }
                        if (i16 == i17) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                if (i18 != i14) {
                    long[] jArr2 = (long[]) this.f869d;
                    long j10 = jArr2[i14];
                    jArr2[i14] = jArr2[i18];
                    jArr2[i18] = j10;
                    double[] dArr4 = (double[]) this.e;
                    double d13 = dArr4[i14];
                    dArr4[i14] = dArr4[i18];
                    dArr4[i18] = d13;
                    i14 = i18;
                } else {
                    return;
                }
            }
        }
    }

    public boolean d(int i10) {
        CharSequence charSequence = (CharSequence) this.f869d;
        int i11 = this.f867b + 1;
        if (i10 <= this.f868c && i11 <= i10) {
            if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i10))) {
                int i12 = i10 - 1;
                if (!Character.isSurrogate(charSequence.charAt(i12))) {
                    if (u5.h.d()) {
                        u5.h a10 = u5.h.a();
                        if (a10.c() != 1 || a10.b(charSequence, i12) == -1) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public boolean e(int i10) {
        int i11 = this.f867b + 1;
        if (i10 <= this.f868c && i11 <= i10) {
            return f2.b.w(Character.codePointBefore((CharSequence) this.f869d, i10));
        }
        return false;
    }

    public boolean f(int i10) {
        a(i10);
        if (((BreakIterator) this.e).isBoundary(i10)) {
            if (!h(i10) || !h(i10 - 1) || !h(i10 + 1)) {
                if (i10 <= 0 || i10 >= ((CharSequence) this.f869d).length() - 1 || (!g(i10) && !g(i10 + 1))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public boolean g(int i10) {
        CharSequence charSequence = (CharSequence) this.f869d;
        int i11 = i10 - 1;
        Character.UnicodeBlock of = Character.UnicodeBlock.of(charSequence.charAt(i11));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (!s8.j.b(of, unicodeBlock) || !s8.j.b(Character.UnicodeBlock.of(charSequence.charAt(i10)), Character.UnicodeBlock.KATAKANA)) {
            if (s8.j.b(Character.UnicodeBlock.of(charSequence.charAt(i10)), unicodeBlock) && s8.j.b(Character.UnicodeBlock.of(charSequence.charAt(i11)), Character.UnicodeBlock.KATAKANA)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean h(int i10) {
        CharSequence charSequence = (CharSequence) this.f869d;
        int i11 = this.f867b;
        if (i10 < this.f868c && i11 <= i10) {
            if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i10)) && !Character.isSurrogate(charSequence.charAt(i10))) {
                if (u5.h.d()) {
                    u5.h a10 = u5.h.a();
                    if (a10.c() != 1 || a10.b(charSequence, i10) == -1) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean i(int i10) {
        int i11 = this.f867b;
        if (i10 < this.f868c && i11 <= i10) {
            return f2.b.w(Character.codePointAt((CharSequence) this.f869d, i10));
        }
        return false;
    }

    public int j(int i10) {
        a(i10);
        int following = ((BreakIterator) this.e).following(i10);
        if (h(following - 1) && h(following) && !g(following)) {
            return j(following);
        }
        return following;
    }

    public int k(int i10) {
        a(i10);
        int preceding = ((BreakIterator) this.e).preceding(i10);
        if (h(preceding) && d(preceding) && !g(preceding)) {
            return k(preceding);
        }
        return preceding;
    }

    public void l(int i10, int i11, String str) {
        if (i10 > i11) {
            o4.a.a("start index must be less than or equal to end index: " + i10 + " > " + i11);
        }
        if (i10 < 0) {
            o4.a.a("start must be non-negative, but was " + i10);
        }
        dc.a aVar = (dc.a) this.e;
        if (aVar == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i10, 64);
            int min2 = Math.min(((String) this.f869d).length() - i11, 64);
            String str2 = (String) this.f869d;
            int i12 = i10 - min;
            s8.j.d("null cannot be cast to non-null type java.lang.String", str2);
            str2.getChars(i12, i10, cArr, 0);
            String str3 = (String) this.f869d;
            int i13 = max - min2;
            int i14 = min2 + i11;
            s8.j.d("null cannot be cast to non-null type java.lang.String", str3);
            str3.getChars(i11, i14, cArr, i13);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            dc.a aVar2 = new dc.a();
            aVar2.f2998b = max;
            aVar2.e = cArr;
            aVar2.f2999c = length;
            aVar2.f3000d = i13;
            this.e = aVar2;
            this.f867b = i12;
            this.f868c = i14;
            return;
        }
        int i15 = this.f867b;
        int i16 = i10 - i15;
        int i17 = i11 - i15;
        if (i16 >= 0 && i17 <= aVar.f2998b - aVar.c()) {
            int length2 = str.length() - (i17 - i16);
            if (length2 > aVar.c()) {
                int c10 = length2 - aVar.c();
                int i18 = aVar.f2998b;
                do {
                    i18 *= 2;
                } while (i18 - aVar.f2998b < c10);
                char[] cArr2 = new char[i18];
                d8.l.T((char[]) aVar.e, cArr2, 0, 0, aVar.f2999c);
                int i19 = aVar.f2998b;
                int i20 = aVar.f3000d;
                int i21 = i19 - i20;
                int i22 = i18 - i21;
                d8.l.T((char[]) aVar.e, cArr2, i22, i20, i21 + i20);
                aVar.e = cArr2;
                aVar.f2998b = i18;
                aVar.f3000d = i22;
            }
            int i23 = aVar.f2999c;
            if (i16 < i23 && i17 <= i23) {
                int i24 = i23 - i17;
                char[] cArr3 = (char[]) aVar.e;
                d8.l.T(cArr3, cArr3, aVar.f3000d - i24, i17, i23);
                aVar.f2999c = i16;
                aVar.f3000d -= i24;
            } else if (i16 < i23 && i17 >= i23) {
                aVar.f3000d = aVar.c() + i17;
                aVar.f2999c = i16;
            } else {
                int c11 = aVar.c() + i16;
                int c12 = aVar.c() + i17;
                int i25 = aVar.f3000d;
                char[] cArr4 = (char[]) aVar.e;
                d8.l.T(cArr4, cArr4, aVar.f2999c, i25, c11);
                aVar.f2999c += c11 - i25;
                aVar.f3000d = c12;
            }
            str.getChars(0, str.length(), (char[]) aVar.e, aVar.f2999c);
            aVar.f2999c = str.length() + aVar.f2999c;
            return;
        }
        this.f869d = toString();
        this.e = null;
        this.f867b = -1;
        this.f868c = -1;
        l(i10, i11, str);
    }

    public List m(boolean z3) {
        int i10 = this.f868c;
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(new q0(((long[]) this.f869d)[i11], ((double[]) this.e)[i11], z3));
        }
        return d8.o.A0(arrayList, new a(0, new a8.i0(1)));
    }

    public String toString() {
        switch (this.f866a) {
            case Logger.DEBUG /* 3 */:
                dc.a aVar = (dc.a) this.e;
                if (aVar == null) {
                    return (String) this.f869d;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) this.f869d, 0, this.f867b);
                sb2.append((char[]) aVar.e, 0, aVar.f2999c);
                char[] cArr = (char[]) aVar.e;
                int i10 = aVar.f3000d;
                sb2.append(cArr, i10, aVar.f2998b - i10);
                String str = (String) this.f869d;
                sb2.append((CharSequence) str, this.f868c, str.length());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public b(CharSequence charSequence, int i10, Locale locale) {
        this.f869d = charSequence;
        if (charSequence.length() < 0) {
            o4.a.a("input start index is outside the CharSequence");
        }
        if (i10 < 0 || i10 > charSequence.length()) {
            o4.a.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.f867b = Math.max(0, -50);
        this.f868c = Math.min(charSequence.length(), i10 + 50);
        wordInstance.setText(new j4.b(charSequence, i10));
    }

    public b(cc.b bVar, int i10, int i11) {
        this.e = bVar;
        this.f867b = i10;
        this.f868c = (1 << i11) - 1;
        this.f869d = new b2.s[1 << (i10 + i11)];
        int i12 = 0;
        while (true) {
            b2.s[] sVarArr = (b2.s[]) this.f869d;
            if (i12 >= sVarArr.length) {
                return;
            }
            sVarArr[i12] = new b2.s(this);
            i12++;
        }
    }

    public b(int i10) {
        this.f867b = i10;
        this.f869d = new long[Math.min(i10, 64)];
        this.e = new double[Math.min(i10, 64)];
    }
}
