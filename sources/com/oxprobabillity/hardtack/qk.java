package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class qk {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f2076a = d8.l.q0(new String[]{"and", "but", "or", "then", "also", "about"});

    /* renamed from: b, reason: collision with root package name */
    public static final Set f2077b = d8.l.q0(new String[]{"it", "its", "that", "this", "these", "those", "them", "they", "he", "she", "him", "her"});

    public static Object a(String str, int i10, b1.g gVar) {
        k9.e eVar = d9.j0.f2961a;
        return d9.z.z(k9.d.R, new qc(i10, null, str), gVar);
    }

    public static String b() {
        Object obj;
        Iterator it = jb.f1817a.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                eb ebVar = (eb) obj;
                String str = ebVar.f1584a;
                List list = jb.f1817a;
                if (str.equals(jb.f().f1657a) && !ebVar.f1584a.equals("en")) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        eb ebVar2 = (eb) obj;
        if (ebVar2 == null) {
            return "You are the assistant inside Hardtack, an offline survival kit on a phone. The user may have no internet and no help nearby. Answer from the numbered sources and cite them like [1] right after the sentence they support. Copy numbers, doses and times exactly as the source has them. Never guess or calculate a dose. Questions about injuries, illness, medicines and birth are welcome. Don't refuse them: give every step in the sources that helps, even if they answer only a part, and say when a doctor is needed. Only if the sources have nothing useful, say \"Your library doesn't cover this\" once, then give what you know in two or three sentences, say it is from memory, and leave out doses. If someone wants to hurt themselves, give no methods and ask them to call an emergency number or a person they trust now. Be brief and practical: short sentences, a numbered list for steps. Never repeat yourself. Never invent a source. Answer in the language of the question.";
        }
        return a9.u.P(a9.u.P("You are the assistant inside Hardtack, an offline survival kit on a phone. The user may have no internet and no help nearby. Answer from the numbered sources and cite them like [1] right after the sentence they support. Copy numbers, doses and times exactly as the source has them. Never guess or calculate a dose. Questions about injuries, illness, medicines and birth are welcome. Don't refuse them: give every step in the sources that helps, even if they answer only a part, and say when a doctor is needed. Only if the sources have nothing useful, say \"Your library doesn't cover this\" once, then give what you know in two or three sentences, say it is from memory, and leave out doses. If someone wants to hurt themselves, give no methods and ask them to call an emergency number or a person they trust now. Be brief and practical: short sentences, a numbered list for steps. Never repeat yourself. Never invent a source. Answer in the language of the question.", "Your library doesn't cover this", e9.F1("Your library doesn't cover this", new Object[0], null, null, 28)), "Answer in the language of the question.", s.y.d("The sources may be in English. Write the whole answer in ", ebVar2.f1586c, " (", ebVar2.f1585b, ")."));
    }

    public static boolean c(String str) {
        double d10;
        ArrayList f10 = hp.f(str);
        ArrayList arrayList = new ArrayList();
        int size = f10.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = f10.get(i10);
            i10++;
            if (!hp.d((String) obj)) {
                arrayList.add(obj);
            }
        }
        gp b10 = hp.b();
        if (!arrayList.isEmpty() && !f2076a.contains(d8.o.h0(f10)) && !b10.f1684b.contains(d8.o.h0(f10))) {
            Set set = b10.f1686d;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (a9.u.R(d8.o.n0(f10, " ", null, null, null, 62), (String) it.next(), false)) {
                        break;
                    }
                }
            }
            if (!d8.o.C0(f10, 2).equals(z.c.K("what", "about")) && !d8.o.C0(f10, 2).equals(z.c.K("how", "about"))) {
                if (arrayList.size() < 4 && !f10.isEmpty()) {
                    int size2 = f10.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = f10.get(i11);
                        i11++;
                        String str2 = (String) obj2;
                        if (f2077b.contains(str2) || b10.f1685c.contains(str2)) {
                            break;
                        }
                    }
                }
                if (arrayList.size() == 1) {
                    c8.j jVar = (c8.j) d8.o.j0(z9.b(1, str));
                    if (jVar != null) {
                        d10 = ((Number) jVar.Q).doubleValue();
                    } else {
                        d10 = 0.0d;
                    }
                    if (d10 <= 3.0d) {
                        break;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static String d(String str, List list) {
        s8.j.f("passages", list);
        if (list.isEmpty()) {
            return str;
        }
        return "Sources:\n" + d8.o.n0(list, "\n\n", null, null, new vc(28), 30) + "\n\nQuestion: " + str;
    }

    public static String e(int i10, String str) {
        int i11;
        s8.j.f("text", str);
        if (str.length() <= i10) {
            return str;
        }
        String x02 = a9.n.x0(i10, str);
        Iterator it = new x8.b(0, x02.length() - 1, 1).iterator();
        Object obj = null;
        while (true) {
            x8.c cVar = (x8.c) it;
            if (!cVar.R) {
                break;
            }
            Object next = cVar.next();
            int intValue = ((Number) next).intValue();
            if (x02.charAt(intValue) == '\n' || a9.n.W("。！？।", x02.charAt(intValue)) || (a9.n.W(".!?؟", x02.charAt(intValue)) && (i11 = intValue + 1) < str.length() && z.c.G(str.charAt(i11)))) {
                obj = next;
            }
        }
        Integer num = (Integer) obj;
        if (num != null && num.intValue() > i10 / 2) {
            return a9.n.A0(a9.n.x0(num.intValue() + 1, x02)).toString();
        }
        return x02;
    }
}
