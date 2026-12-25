package b8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f1004a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f1005b;

    static {
        String[] strArr = {"amp", "lt", "gt", "quot", "nbsp", "copy", "reg", "deg", "times", "middot", "AMP", "LT", "GT", "QUOT"};
        HashSet hashSet = new HashSet(d8.c0.G(14));
        for (int i10 = 0; i10 < 14; i10++) {
            hashSet.add(strArr[i10]);
        }
        f1004a = hashSet;
        HashMap hashMap = new HashMap();
        ArrayList w10 = d1.w("\n            amp & AMP & lt < LT < gt > GT > quot \" QUOT \" apos ' OElig Œ oelig œ Scaron Š scaron š Yuml Ÿ fnof ƒ circ ˆ tilde ˜\n            thetasym ϑ upsih ϒ piv ϖ ndash – mdash — horbar ― lsquo ‘ rsquo ’ sbquo ‚ ldquo “ rdquo ” bdquo „ dagger † Dagger ‡\n            bull • hellip … permil ‰ prime ′ Prime ″ lsaquo ‹ rsaquo › oline ‾ frasl ⁄ euro € image ℑ weierp ℘ real ℜ trade ™\n            alefsym ℵ larr ← uarr ↑ rarr → darr ↓ harr ↔ crarr ↵ lArr ⇐ uArr ⇑ rArr ⇒ dArr ⇓ hArr ⇔ forall ∀ part ∂ exist ∃\n            empty ∅ nabla ∇ isin ∈ notin ∉ ni ∋ prod ∏ sum ∑ minus − lowast ∗ radic √ prop ∝ infin ∞ ang ∠ and ∧ or ∨ cap ∩ cup ∪\n            int ∫ there4 ∴ sim ∼ cong ≅ asymp ≈ ne ≠ equiv ≡ le ≤ ge ≥ sub ⊂ sup ⊃ nsub ⊄ sube ⊆ supe ⊇ oplus ⊕ otimes ⊗ perp ⊥\n            sdot ⋅ lceil ⌈ rceil ⌉ lfloor ⌊ rfloor ⌋ lang 〈 rang 〉 loz ◊ spades ♠ clubs ♣ hearts ♥ diams ♦ check ✓ star ☆\n            starf ★ phone ☎ num # dollar $ percnt % lpar ( rpar ) ast * plus + comma , period . sol / colon : semi ; equals =\n            quest ? commat @ lsqb [ lbrack [ bsol \\ rsqb ] rbrack ] Hat ^ lowbar _ grave ` lcub { lbrace { verbar | vert |\n            rcub } rbrace } excl ! hyphen ‐ dash ‐ inodot ı\n            ");
        int Q = f2.h.Q(0, w10.size() - 1, 2);
        if (Q >= 0) {
            int i11 = 0;
            while (true) {
                hashMap.put(w10.get(i11), Integer.valueOf(((String) w10.get(i11 + 1)).codePointAt(0)));
                if (i11 == Q) {
                    break;
                } else {
                    i11 += 2;
                }
            }
        }
        hashMap.put("ensp", 8194);
        hashMap.put("emsp", 8195);
        hashMap.put("thinsp", 8201);
        hashMap.put("hairsp", 8202);
        hashMap.put("zwnj", 8204);
        hashMap.put("zwj", 8205);
        hashMap.put("lrm", 8206);
        hashMap.put("rlm", 8207);
        hashMap.put("NewLine", 10);
        hashMap.put("Tab", 9);
        ArrayList w11 = d1.w("\n            nbsp iexcl cent pound curren yen brvbar sect uml copy ordf laquo not shy reg macr deg plusmn sup2 sup3 acute micro para\n            middot cedil sup1 ordm raquo frac14 frac12 frac34 iquest Agrave Aacute Acirc Atilde Auml Aring AElig Ccedil Egrave Eacute\n            Ecirc Euml Igrave Iacute Icirc Iuml ETH Ntilde Ograve Oacute Ocirc Otilde Ouml times Oslash Ugrave Uacute Ucirc Uuml Yacute\n            THORN szlig agrave aacute acirc atilde auml aring aelig ccedil egrave eacute ecirc euml igrave iacute icirc iuml eth ntilde\n            ograve oacute ocirc otilde ouml divide oslash ugrave uacute ucirc uuml yacute thorn yuml\n            ");
        int size = w11.size();
        int i12 = 0;
        int i13 = 0;
        while (i13 < size) {
            Object obj = w11.get(i13);
            i13++;
            int i14 = i12 + 1;
            if (i12 >= 0) {
                hashMap.put((String) obj, Integer.valueOf(i12 + 160));
                i12 = i14;
            } else {
                z.c.P();
                throw null;
            }
        }
        ArrayList w12 = d1.w("alpha beta gamma delta epsilon zeta eta theta iota kappa lambda mu nu xi omicron pi rho sigmaf sigma tau upsilon phi chi psi omega");
        int size2 = w12.size();
        int i15 = 0;
        int i16 = 0;
        while (i16 < size2) {
            Object obj2 = w12.get(i16);
            i16++;
            int i17 = i15 + 1;
            if (i15 >= 0) {
                String str = (String) obj2;
                hashMap.put(str, Integer.valueOf(i15 + 945));
                if (!s8.j.b(str, "sigmaf")) {
                    char upperCase = Character.toUpperCase(str.charAt(0));
                    String substring = str.substring(1);
                    s8.j.e("substring(...)", substring);
                    hashMap.put(upperCase + substring, Integer.valueOf(i15 + 913));
                }
                i15 = i17;
            } else {
                z.c.P();
                throw null;
            }
        }
        f1005b = hashMap;
    }
}
