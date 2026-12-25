package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class pf {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f2041a;

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f2042b;

    static {
        Map I = d8.c0.I(new c8.j('a', ".-"), new c8.j('b', "-..."), new c8.j('c', "-.-."), new c8.j('d', "-.."), new c8.j('e', "."), new c8.j('f', "..-."), new c8.j('g', "--."), new c8.j('h', "...."), new c8.j('i', ".."), new c8.j('j', ".---"), new c8.j('k', "-.-"), new c8.j('l', ".-.."), new c8.j('m', "--"), new c8.j('n', "-."), new c8.j('o', "---"), new c8.j('p', ".--."), new c8.j('q', "--.-"), new c8.j('r', ".-."), new c8.j('s', "..."), new c8.j('t', "-"), new c8.j('u', "..-"), new c8.j('v', "...-"), new c8.j('w', ".--"), new c8.j('x', "-..-"), new c8.j('y', "-.--"), new c8.j('z', "--.."), new c8.j('0', "-----"), new c8.j('1', ".----"), new c8.j('2', "..---"), new c8.j('3', "...--"), new c8.j('4', "....-"), new c8.j('5', "....."), new c8.j('6', "-...."), new c8.j('7', "--..."), new c8.j('8', "---.."), new c8.j('9', "----."), new c8.j('.', ".-.-.-"), new c8.j(',', "--..--"), new c8.j('?', "..--.."), new c8.j('/', "-..-."), new c8.j('\'', ".----."), new c8.j('!', "-.-.--"), new c8.j('-', "-....-"));
        f2041a = I;
        Set<Map.Entry> entrySet = I.entrySet();
        int G = d8.c0.G(d8.p.T(entrySet, 10));
        if (G < 16) {
            G = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G);
        for (Map.Entry entry : entrySet) {
            linkedHashMap.put(entry.getValue(), entry.getKey());
        }
        f2042b = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map, java.lang.Object] */
    public static String a(String str) {
        List<String> list;
        s8.j.f("s", str);
        String f10 = h7.f(str);
        Pattern compile = Pattern.compile("\\s+");
        s8.j.e("compile(...)", compile);
        int i10 = 0;
        a9.n.o0(0);
        Matcher matcher = compile.matcher(f10);
        if (!matcher.find()) {
            list = z.c.J(f10.toString());
        } else {
            ArrayList arrayList = new ArrayList(10);
            int i11 = 0;
            do {
                arrayList.add(f10.subSequence(i11, matcher.start()).toString());
                i11 = matcher.end();
            } while (matcher.find());
            arrayList.add(f10.subSequence(i11, f10.length()).toString());
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(d8.p.T(list, 10));
        for (String str2 : list) {
            ArrayList arrayList3 = new ArrayList();
            for (int i12 = 0; i12 < str2.length(); i12++) {
                String str3 = (String) f2041a.get(Character.valueOf(str2.charAt(i12)));
                if (str3 != null) {
                    arrayList3.add(str3);
                }
            }
            arrayList2.add(d8.o.n0(arrayList3, " ", null, null, null, 62));
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList2.size();
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        return d8.o.n0(arrayList4, " / ", null, null, null, 62);
    }
}
