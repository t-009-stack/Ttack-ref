package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class hp {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f1770a = d8.l.q0(new String[]{"a", "an", "the", "is", "are", "was", "be", "to", "of", "in", "on", "for", "and", "or", "it", "i", "my", "me", "you", "your", "we", "do", "does", "how", "what", "when", "where", "why", "who", "which", "can", "could", "should", "would", "if", "with", "without", "from", "at", "by", "this", "that", "there", "have", "has", "had", "get", "got", "need", "make", "tell", "about", "am", "s", "t", "im", "not", "no", "as", "so", "will", "some", "any", "best", "way", "use", "using"});

    /* renamed from: b, reason: collision with root package name */
    public static volatile c8.j f1771b = new c8.j(null, new gp());

    public static final Set a(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            d8.t.W(f((String) it.next()), arrayList);
        }
        return d8.o.K0(arrayList);
    }

    public static gp b() {
        Object d10;
        gp gpVar;
        List list = jb.f1817a;
        gb f10 = jb.f();
        c8.j jVar = f1771b;
        if (jVar.P == f10) {
            return (gp) jVar.Q;
        }
        if (f10.f1657a.equals("en")) {
            gpVar = new gp();
        } else {
            try {
                r9.q qVar = h7.f1719c;
                String str = (String) f10.f1659c.g("Strings/" + f10.f1657a + "/words.json");
                s8.j.c(str);
                qVar.getClass();
                d10 = (gp) qVar.a(str, gp.Companion.serializer());
            } catch (Throwable th) {
                d10 = za.b.d(th);
            }
            Object gpVar2 = new gp();
            if (d10 instanceof c8.l) {
                d10 = gpVar2;
            }
            gpVar = (gp) d10;
        }
        Set a10 = a(gpVar.f1683a);
        Set a11 = a(gpVar.f1684b);
        Set a12 = a(gpVar.f1685c);
        Set set = gpVar.f1686d;
        ArrayList arrayList = new ArrayList(d8.p.T(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(d8.o.n0(f((String) it.next()), " ", null, null, null, 62));
        }
        gp gpVar3 = new gp(a10, a11, a12, d8.o.K0(arrayList));
        f1771b = new c8.j(f10, gpVar3);
        return gpVar3;
    }

    public static boolean c(char c10) {
        if (12352 > c10 || c10 >= 12544) {
            if (13312 > c10 || c10 >= 40960) {
                if (63744 <= c10 && c10 < 64256) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean d(String str) {
        s8.j.f("w", str);
        if (f1770a.contains(str)) {
            List list = jb.f1817a;
            if (jb.f().f1657a.equals("en") || str.length() < 4) {
                return true;
            }
        }
        if (b().f1683a.contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean e(String str, String str2) {
        s8.j.f("a", str);
        s8.j.f("b", str2);
        List list = jb.f1817a;
        if (!jb.f().f1657a.equals("en") && str.length() > 4 && str2.length() > 4) {
            int min = Math.min(str.length(), str2.length());
            int i10 = 0;
            while (i10 < min && z.c.f(str.charAt(i10), str2.charAt(i10), false)) {
                i10++;
            }
            int i11 = i10 - 1;
            if (a9.n.b0(i11, str) || a9.n.b0(i11, str2)) {
                i10--;
            }
            int length = str.subSequence(0, i10).toString().length();
            if (length >= 4 && length >= Math.min(str.length(), str2.length()) - 2 && length * 2 > Math.max(str.length(), str2.length())) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList f(String str) {
        s8.j.f("s", str);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        String P = a9.u.P(a9.u.O(a9.u.O(h7.f(str), (char) 305, 'i'), (char) 322, 'l'), "ß", "ss");
        int length = P.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = P.charAt(i10);
            if (!Character.isLetterOrDigit(charAt) && z.c.k(charAt) != a9.a.Q && z.c.k(charAt) != a9.a.R) {
                g(sb2, arrayList);
            } else {
                sb2.append(charAt);
            }
        }
        g(sb2, arrayList);
        return arrayList;
    }

    public static final void g(StringBuilder sb2, ArrayList arrayList) {
        if (sb2.length() > 0) {
            String sb3 = sb2.toString();
            s8.j.e("toString(...)", sb3);
            char charAt = sb3.charAt(0);
            if (1536 <= charAt && charAt < 1792) {
                ArrayList arrayList2 = new ArrayList(sb3.length());
                for (int i10 = 0; i10 < sb3.length(); i10++) {
                    char charAt2 = sb3.charAt(i10);
                    if (charAt2 != 1570 && charAt2 != 1571 && charAt2 != 1573) {
                        if (charAt2 != 1577) {
                            if (charAt2 != 1609) {
                                if (charAt2 != 1649) {
                                }
                            } else {
                                charAt2 = 1610;
                            }
                        } else {
                            charAt2 = 1607;
                        }
                        arrayList2.add(Character.valueOf(charAt2));
                    }
                    charAt2 = 1575;
                    arrayList2.add(Character.valueOf(charAt2));
                }
                String n02 = d8.o.n0(arrayList2, BuildConfig.FLAVOR, null, null, null, 62);
                Iterator it = z.c.K("وال", "بال", "كال", "فال", "لل", "ال").iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    if (a9.u.R(n02, str, false) && n02.length() - str.length() >= 3) {
                        n02 = a9.n.X(str.length(), n02);
                        break;
                    }
                }
                arrayList.add(n02);
            } else {
                char charAt3 = sb3.charAt(0);
                if (2304 <= charAt3 && charAt3 < 2432) {
                    String normalize = Normalizer.normalize(sb3, Normalizer.Form.NFD);
                    s8.j.e("normalize(...)", normalize);
                    arrayList.add(a9.u.O(a9.u.P(normalize, "़", BuildConfig.FLAVOR), (char) 2305, (char) 2306));
                } else {
                    int i11 = 0;
                    while (true) {
                        if (i11 < sb3.length()) {
                            if (c(sb3.charAt(i11))) {
                                int i12 = 0;
                                while (i12 < sb3.length()) {
                                    boolean c10 = c(sb3.charAt(i12));
                                    int i13 = i12;
                                    while (i13 < sb3.length() && c(sb3.charAt(i13)) == c10) {
                                        i13++;
                                    }
                                    if (c10 && i13 - i12 != 1) {
                                        int i14 = i13 - 1;
                                        while (i12 < i14) {
                                            String substring = sb3.substring(i12, i12 + 2);
                                            s8.j.e("substring(...)", substring);
                                            arrayList.add(substring);
                                            i12++;
                                        }
                                    } else {
                                        String substring2 = sb3.substring(i12, i13);
                                        s8.j.e("substring(...)", substring2);
                                        arrayList.add(substring2);
                                    }
                                    i12 = i13;
                                }
                            } else {
                                i11++;
                            }
                        } else {
                            arrayList.add(sb3);
                            break;
                        }
                    }
                }
            }
            sb2.setLength(0);
        }
    }
}
