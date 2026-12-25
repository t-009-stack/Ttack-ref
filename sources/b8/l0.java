package b8;

import java.text.Normalizer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f951a = d8.c0.I(new c8.j(i0.Q, d8.o.F0(d1.w("\n            a about after all also am an and any are as at be been being but by can could did do does doing for from\n            had has have having he her here hers him his how i if in into is it its itself just me more most my no nor not\n            of off on once only or other our ours out over own same she should so some such than that the their theirs them\n            then there these they this those through to too under until up very was we were what when where which while who\n            whom why will with would you your yours it's i'm don't what's\n            "))), new c8.j(i0.R, d8.o.F0(d1.w("\n            а без бы был была были было быть в вам вас ваш во вот все всех вы где да для до его ее если есть еще же за и из\n            или им их к как какие какои ко когда которыи кто ли мне можно мои мы на над нам нас наш не нет ни но ну о об он\n            она они оно от очень по под при про с со так такои там то того тоже только том ты у уже чего чем что чтобы эта эти\n            это этого этот я\n            "))), new c8.j(i0.S, d8.o.F0(d1.w("\n            aber als am an auch auf aus bei bin bis das dass dem den der des die dies diese dieser dieses doch du ein eine einem\n            einen einer eines er es fur hat haben hatte ich ihr ihre im in ist ja kann mein mit nach nicht noch nur ob oder ohne sehr\n            sein seine sich sie sind so uber um und uns unter vom von vor war warum was wenn wer werden wie wir wird wo zu zum zur\n            "))), new c8.j(i0.T, d8.o.F0(d1.w("\n            a au aux avec c'est ce ces cette comme comment dans de des du elle elles en est et etait etre eux il ils je la le les\n            leur leurs lui ma mais me mes moi mon ne nos notre nous on ou par pas pour pourquoi qu que quel quelle quelles quels qui\n            quoi sa sans se ses si son sont sur ta te tes toi ton tu un une vos votre vous y\n            "))), new c8.j(i0.U, d8.o.F0(d1.w("\n            a al algo como con cual cuando de del desde donde e el ella ellas ellos en entre era es esa ese eso esta este esto estos\n            fue ha hay la las le les lo los mas me mi mis muy no nos o para pero por porque que quien se ser si sin sobre son su sus\n            tambien te tiene tu un una uno unos y ya yo\n            "))));

    public static boolean a(int i10) {
        if (4352 > i10 || i10 >= 4608) {
            if (11904 > i10 || i10 >= 12256) {
                if (12293 > i10 || i10 >= 12296) {
                    if (12321 > i10 || i10 >= 12330) {
                        if (12352 > i10 || i10 >= 12544) {
                            if (12592 > i10 || i10 >= 12688) {
                                if (12704 > i10 || i10 >= 12800) {
                                    if (13312 > i10 || i10 >= 19904) {
                                        if (19968 > i10 || i10 >= 40960) {
                                            if (44032 > i10 || i10 >= 55216) {
                                                if (63744 > i10 || i10 >= 64256) {
                                                    if (65382 > i10 || i10 >= 65501) {
                                                        if (131072 <= i10 && i10 < 262144) {
                                                            return true;
                                                        }
                                                        return false;
                                                    }
                                                    return true;
                                                }
                                                return true;
                                            }
                                            return true;
                                        }
                                        return true;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static boolean b(int i10) {
        if (i10 < 128) {
            if ((97 > i10 || i10 >= 123) && ((48 > i10 || i10 >= 58) && ((65 > i10 || i10 >= 91) && i10 != 95))) {
                return false;
            }
        } else {
            byte type = (byte) Character.getType(i10);
            if (type != 1 && type != 2 && type != 3 && type != 4 && type != 5 && type != 9 && type != 10 && type != 11 && type != 23 && type != 6 && type != 8 && type != 7) {
                return false;
            }
        }
        return true;
    }

    public static String c(String str) {
        byte type;
        s8.j.f("text", str);
        if (d1.i(str)) {
            return d1.m(str);
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        String m10 = d1.m(str);
        if (!d1.i(m10)) {
            m10 = Normalizer.normalize(m10, Normalizer.Form.NFD);
            s8.j.e("normalize(...)", m10);
        }
        int i10 = 0;
        while (i10 < m10.length()) {
            int codePointAt = m10.codePointAt(i10);
            if (codePointAt < 768 || ((type = (byte) Character.getType(codePointAt)) != 6 && type != 8 && type != 7)) {
                sb2.appendCodePoint(codePointAt);
            }
            i10 += Character.charCount(codePointAt);
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return d1.f(sb3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        if (r5 == r12.length) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        if (b(r12[r5]) != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b6, code lost:
    
        if (r2 >= r5) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b8, code lost:
    
        r3.appendCodePoint(r12[r2]);
        r2 = r2 + 1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x005d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList d(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.l0.d(java.lang.String):java.util.ArrayList");
    }
}
