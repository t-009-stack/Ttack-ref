package m7;

import a7.m;
import a7.n;
import a7.o;
import a7.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f6655d = {1, 1, 1};
    public static final int[] e = {1, 1, 1, 1, 1};

    /* renamed from: f, reason: collision with root package name */
    public static final int[][] f6656f;

    /* renamed from: g, reason: collision with root package name */
    public static final int[][] f6657g;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f6658a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public final j f6659b = new j(0);

    /* renamed from: c, reason: collision with root package name */
    public final j f6660c = new j(1);

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f6656f = iArr;
        int[][] iArr2 = new int[20];
        f6657g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f6656f[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f6657g[i10] = iArr4;
        }
    }

    public static int h(e7.a aVar, int[] iArr, int i10, int[][] iArr2) {
        h.e(i10, aVar, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float d10 = h.d(iArr, iArr2[i12], 0.7f);
            if (d10 < f10) {
                i11 = i12;
                f10 = d10;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw a7.j.a();
    }

    public static int[] l(e7.a aVar, int i10, boolean z3, int[] iArr, int[] iArr2) {
        int e10;
        int i11 = aVar.Q;
        if (z3) {
            e10 = aVar.f(i10);
        } else {
            e10 = aVar.e(i10);
        }
        int length = iArr.length;
        boolean z10 = z3;
        int i12 = 0;
        int i13 = e10;
        while (e10 < i11) {
            if (aVar.d(e10) != z10) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    if (h.d(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i13, e10};
                    }
                    i13 += iArr2[0] + iArr2[1];
                    int i14 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i12] = 0;
                    i12--;
                } else {
                    i12++;
                }
                iArr2[i12] = 1;
                z10 = !z10;
            }
            e10++;
        }
        throw a7.j.a();
    }

    public static int[] m(e7.a aVar) {
        int[] iArr = new int[3];
        int[] iArr2 = null;
        boolean z3 = false;
        int i10 = 0;
        while (!z3) {
            Arrays.fill(iArr, 0, 3, 0);
            iArr2 = l(aVar, i10, false, f6655d, iArr);
            int i11 = iArr2[0];
            int i12 = iArr2[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                z3 = aVar.h(i13, i11);
            }
            i10 = i12;
        }
        return iArr2;
    }

    @Override // m7.h
    public n b(int i10, e7.a aVar, Map map) {
        return k(i10, aVar, m(aVar), map);
    }

    public boolean g(String str) {
        int length = str.length();
        if (length != 0) {
            int i10 = length - 1;
            int digit = Character.digit(str.charAt(i10), 10);
            CharSequence subSequence = str.subSequence(0, i10);
            int length2 = subSequence.length();
            int i11 = 0;
            for (int i12 = length2 - 1; i12 >= 0; i12 -= 2) {
                int charAt = subSequence.charAt(i12) - '0';
                if (charAt >= 0 && charAt <= 9) {
                    i11 += charAt;
                } else {
                    throw a7.f.a();
                }
            }
            int i13 = i11 * 3;
            for (int i14 = length2 - 2; i14 >= 0; i14 -= 2) {
                int charAt2 = subSequence.charAt(i14) - '0';
                if (charAt2 >= 0 && charAt2 <= 9) {
                    i13 += charAt2;
                } else {
                    throw a7.f.a();
                }
            }
            if ((1000 - i13) % 10 == digit) {
                return true;
            }
        }
        return false;
    }

    public int[] i(e7.a aVar, int i10) {
        return l(aVar, i10, false, f6655d, new int[3]);
    }

    public abstract int j(e7.a aVar, int[] iArr, StringBuilder sb2);

    public n k(int i10, e7.a aVar, int[] iArr, Map map) {
        int i11;
        int[] iArr2;
        if (map == null || map.get(a7.d.X) == null) {
            StringBuilder sb2 = this.f6658a;
            int i12 = 0;
            sb2.setLength(0);
            int[] i13 = i(aVar, j(aVar, iArr, sb2));
            int i14 = i13[1];
            int i15 = (i14 - i13[0]) + i14;
            if (i15 < aVar.Q && aVar.h(i14, i15)) {
                String sb3 = sb2.toString();
                if (sb3.length() >= 8) {
                    if (g(sb3)) {
                        a7.a n9 = n();
                        float f10 = i10;
                        String str = null;
                        n nVar = new n(sb3, null, new p[]{new p((iArr[1] + iArr[0]) / 2.0f, f10), new p((i13[1] + i13[0]) / 2.0f, f10)}, n9);
                        try {
                            n b10 = this.f6659b.b(i10, i13[1], aVar);
                            nVar.b(o.X, b10.f149a);
                            nVar.a(b10.e);
                            p[] pVarArr = b10.f151c;
                            p[] pVarArr2 = nVar.f151c;
                            if (pVarArr2 == null) {
                                nVar.f151c = pVarArr;
                            } else if (pVarArr != null && pVarArr.length > 0) {
                                p[] pVarArr3 = new p[pVarArr2.length + pVarArr.length];
                                System.arraycopy(pVarArr2, 0, pVarArr3, 0, pVarArr2.length);
                                System.arraycopy(pVarArr, 0, pVarArr3, pVarArr2.length, pVarArr.length);
                                nVar.f151c = pVarArr3;
                            }
                            i11 = b10.f149a.length();
                        } catch (m unused) {
                            i11 = 0;
                        }
                        if (map == null) {
                            iArr2 = null;
                        } else {
                            iArr2 = (int[]) map.get(a7.d.Y);
                        }
                        if (iArr2 != null) {
                            for (int i16 : iArr2) {
                                if (i11 != i16) {
                                }
                            }
                            throw a7.j.a();
                        }
                        if (n9 == a7.a.W || n9 == a7.a.f134d0) {
                            j jVar = this.f6660c;
                            synchronized (jVar) {
                                if (((ArrayList) jVar.f6653a).isEmpty()) {
                                    jVar.a(new int[]{0, 19}, "US/CA");
                                    jVar.a(new int[]{30, 39}, "US");
                                    jVar.a(new int[]{60, 139}, "US/CA");
                                    jVar.a(new int[]{300, 379}, "FR");
                                    jVar.a(new int[]{380}, "BG");
                                    jVar.a(new int[]{383}, "SI");
                                    jVar.a(new int[]{385}, "HR");
                                    jVar.a(new int[]{387}, "BA");
                                    jVar.a(new int[]{400, 440}, "DE");
                                    jVar.a(new int[]{450, 459}, "JP");
                                    jVar.a(new int[]{460, 469}, "RU");
                                    jVar.a(new int[]{471}, "TW");
                                    jVar.a(new int[]{474}, "EE");
                                    jVar.a(new int[]{475}, "LV");
                                    jVar.a(new int[]{476}, "AZ");
                                    jVar.a(new int[]{477}, "LT");
                                    jVar.a(new int[]{478}, "UZ");
                                    jVar.a(new int[]{479}, "LK");
                                    jVar.a(new int[]{480}, "PH");
                                    jVar.a(new int[]{481}, "BY");
                                    jVar.a(new int[]{482}, "UA");
                                    jVar.a(new int[]{484}, "MD");
                                    jVar.a(new int[]{485}, "AM");
                                    jVar.a(new int[]{486}, "GE");
                                    jVar.a(new int[]{487}, "KZ");
                                    jVar.a(new int[]{489}, "HK");
                                    jVar.a(new int[]{490, 499}, "JP");
                                    jVar.a(new int[]{500, 509}, "GB");
                                    jVar.a(new int[]{520}, "GR");
                                    jVar.a(new int[]{528}, "LB");
                                    jVar.a(new int[]{529}, "CY");
                                    jVar.a(new int[]{531}, "MK");
                                    jVar.a(new int[]{535}, "MT");
                                    jVar.a(new int[]{539}, "IE");
                                    jVar.a(new int[]{540, 549}, "BE/LU");
                                    jVar.a(new int[]{560}, "PT");
                                    jVar.a(new int[]{569}, "IS");
                                    jVar.a(new int[]{570, 579}, "DK");
                                    jVar.a(new int[]{590}, "PL");
                                    jVar.a(new int[]{594}, "RO");
                                    jVar.a(new int[]{599}, "HU");
                                    jVar.a(new int[]{600, 601}, "ZA");
                                    jVar.a(new int[]{603}, "GH");
                                    jVar.a(new int[]{608}, "BH");
                                    jVar.a(new int[]{609}, "MU");
                                    jVar.a(new int[]{611}, "MA");
                                    jVar.a(new int[]{613}, "DZ");
                                    jVar.a(new int[]{616}, "KE");
                                    jVar.a(new int[]{618}, "CI");
                                    jVar.a(new int[]{619}, "TN");
                                    jVar.a(new int[]{621}, "SY");
                                    jVar.a(new int[]{622}, "EG");
                                    jVar.a(new int[]{624}, "LY");
                                    jVar.a(new int[]{625}, "JO");
                                    jVar.a(new int[]{626}, "IR");
                                    jVar.a(new int[]{627}, "KW");
                                    jVar.a(new int[]{628}, "SA");
                                    jVar.a(new int[]{629}, "AE");
                                    jVar.a(new int[]{640, 649}, "FI");
                                    jVar.a(new int[]{690, 695}, "CN");
                                    jVar.a(new int[]{700, 709}, "NO");
                                    jVar.a(new int[]{729}, "IL");
                                    jVar.a(new int[]{730, 739}, "SE");
                                    jVar.a(new int[]{740}, "GT");
                                    jVar.a(new int[]{741}, "SV");
                                    jVar.a(new int[]{742}, "HN");
                                    jVar.a(new int[]{743}, "NI");
                                    jVar.a(new int[]{744}, "CR");
                                    jVar.a(new int[]{745}, "PA");
                                    jVar.a(new int[]{746}, "DO");
                                    jVar.a(new int[]{750}, "MX");
                                    jVar.a(new int[]{754, 755}, "CA");
                                    jVar.a(new int[]{759}, "VE");
                                    jVar.a(new int[]{760, 769}, "CH");
                                    jVar.a(new int[]{770}, "CO");
                                    jVar.a(new int[]{773}, "UY");
                                    jVar.a(new int[]{775}, "PE");
                                    jVar.a(new int[]{777}, "BO");
                                    jVar.a(new int[]{779}, "AR");
                                    jVar.a(new int[]{780}, "CL");
                                    jVar.a(new int[]{784}, "PY");
                                    jVar.a(new int[]{785}, "PE");
                                    jVar.a(new int[]{786}, "EC");
                                    jVar.a(new int[]{789, 790}, "BR");
                                    jVar.a(new int[]{800, 839}, "IT");
                                    jVar.a(new int[]{840, 849}, "ES");
                                    jVar.a(new int[]{850}, "CU");
                                    jVar.a(new int[]{858}, "SK");
                                    jVar.a(new int[]{859}, "CZ");
                                    jVar.a(new int[]{860}, "YU");
                                    jVar.a(new int[]{865}, "MN");
                                    jVar.a(new int[]{867}, "KP");
                                    jVar.a(new int[]{868, 869}, "TR");
                                    jVar.a(new int[]{870, 879}, "NL");
                                    jVar.a(new int[]{880}, "KR");
                                    jVar.a(new int[]{885}, "TH");
                                    jVar.a(new int[]{888}, "SG");
                                    jVar.a(new int[]{890}, "IN");
                                    jVar.a(new int[]{893}, "VN");
                                    jVar.a(new int[]{896}, "PK");
                                    jVar.a(new int[]{899}, "ID");
                                    jVar.a(new int[]{900, 919}, "AT");
                                    jVar.a(new int[]{930, 939}, "AU");
                                    jVar.a(new int[]{940, 949}, "AZ");
                                    jVar.a(new int[]{955}, "MY");
                                    jVar.a(new int[]{958}, "MO");
                                }
                            }
                            int parseInt = Integer.parseInt(sb3.substring(0, 3));
                            int size = ((ArrayList) jVar.f6653a).size();
                            int i17 = 0;
                            while (true) {
                                if (i17 >= size) {
                                    break;
                                }
                                int[] iArr3 = (int[]) ((ArrayList) jVar.f6653a).get(i17);
                                int i18 = iArr3[0];
                                if (parseInt < i18) {
                                    break;
                                }
                                if (iArr3.length != 1) {
                                    i18 = iArr3[1];
                                }
                                if (parseInt <= i18) {
                                    str = (String) ((ArrayList) jVar.f6654b).get(i17);
                                    break;
                                }
                                i17++;
                            }
                            if (str != null) {
                                nVar.b(o.W, str);
                            }
                        }
                        if (n9 == a7.a.V) {
                            i12 = 4;
                        }
                        nVar.b(o.f154b0, "]E" + i12);
                        return nVar;
                    }
                    throw a7.c.a();
                }
                throw a7.f.a();
            }
            throw a7.j.a();
        }
        throw new ClassCastException();
    }

    public abstract a7.a n();
}
