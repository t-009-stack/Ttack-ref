package b8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j0 {
    public static final String[] A;
    public static final String[] B;
    public static final String[] C;
    public static final String[] D;
    public static final String[] E;
    public static final String[] F;
    public static final String[] G;
    public static final String[] H;
    public static final String[] I;
    public static final String[] J;
    public static final String[] K;
    public static final String[] L;
    public static final String[] M;
    public static final String[] N;
    public static final String[] O;
    public static final String[] P;
    public static final String[] Q;
    public static final String[] R;
    public static final String[] S;

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f922a = h("bb dd ff gg mm nn pp rr tt");

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f923b = i("skis:ski skies:sky dying:die lying:lie tying:tie idly:idl gently:gentl ugly:ugli early:earli only:onli singly:singl sky:sky news:news howe:howe atlas:atlas cosmos:cosmos bias:bias andes:andes");

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f924c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f925d;
    public static final String[] e;

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f926f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f927g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f928h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f929i;

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f930j;

    /* renamed from: k, reason: collision with root package name */
    public static final Set f931k;

    /* renamed from: l, reason: collision with root package name */
    public static final String[] f932l;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f933m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f934n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f935o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f936p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f937q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f938r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f939s;

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f940t;

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f941u;

    /* renamed from: v, reason: collision with root package name */
    public static final String[] f942v;

    /* renamed from: w, reason: collision with root package name */
    public static final String[] f943w;

    /* renamed from: x, reason: collision with root package name */
    public static final String[] f944x;

    /* renamed from: y, reason: collision with root package name */
    public static final String[] f945y;

    /* renamed from: z, reason: collision with root package name */
    public static final String[] f946z;

    static {
        LinkedHashMap i10 = i("ational:ate tional:tion enci:ence anci:ance abli:able entli:ent izer:ize ization:ize ation:ate ator:ate alism:al aliti:al alli:al fulness:ful ousli:ous ousness:ous iveness:ive iviti:ive biliti:ble bli:ble ogi:og fulli:ful lessli:less li:");
        f924c = i10;
        LinkedHashMap i11 = i("tional:tion ational:ate alize:al icate:ic iciti:ic ical:ic ful: ness: ative:");
        f925d = i11;
        e = (String[]) i10.keySet().toArray(new String[0]);
        f926f = (String[]) i11.keySet().toArray(new String[0]);
        f927g = h("al ance ence er ic able ible ant ement ment ent ism ate iti ous ive ize ion");
        f928h = h("gener commun arsen");
        f929i = h("' 's 's'");
        f930j = h("sses ied ies us ss s");
        f931k = d8.l.q0(h("inning outing canning herring earring proceed exceed succeed"));
        f932l = h("eed eedly ed edly ing ingly");
        f933m = h("at bl iz");
        f934n = h("в вши вшись");
        f935o = h("ив ивши ившись ыв ывши ывшись");
        f936p = h("ся сь");
        f937q = h("ее ие ые ое ими ыми ей ий ый ой ем им ым ом его ого ему ому их ых ую юю ая яя ою ею");
        f938r = h("ем нн вш ющ щ");
        f939s = h("ивш ывш ующ");
        f940t = h("ла на ете йте ли й л ем н ло но ет ют ны ть ешь нно");
        f941u = h("ила ыла ена ейте уйте ите или ыли ей уй ил ыл им ым ен ило ыло ено ят ует уют ит ыт ены ить ыть ишь ую ю");
        f942v = h("а ев ов ие ье е иями ями ами еи ии и ией ей ой ий й иям ям ием ем ам ом о у ах иях ях ы ь ию ью ю ия ья я");
        f943w = h("ост ость");
        f944x = h("ейш ейше нн ь");
        f945y = h("em ern er e en es s");
        f946z = h("en er est st");
        A = h("end ung ig ik isch lich heit keit");
        B = h("lich ig");
        C = h("par col tap");
        D = h("ance iqUe isme able iste eux ances iqUes ismes ables istes atrice ateur ation atrices ateurs ations logie logies usion ution usions utions ence ences ement ements if ive ifs ives eaux aux euse euses issement issements amment emment ment ments");
        E = h("i ie ies ir ira irai iraIent irais irait iras irent irez iriez irions irons iront is issaIent issais issait issant issante issantes issants isse issent isses issez issiez issions issons it");
        String[] h6 = h("a ai aIent ais ait ant ante antes ants as asse assent asses assiez assions");
        F = h6;
        String[] h10 = h("ions er era erai eraIent erais erait eras erez eriez erions erons eront ez iez");
        s8.j.f("<this>", h10);
        s8.j.f("elements", h6);
        int length = h10.length;
        int length2 = h6.length;
        Object[] copyOf = Arrays.copyOf(h10, length + length2);
        System.arraycopy(h6, 0, copyOf, length, length2);
        s8.j.c(copyOf);
        G = (String[]) copyOf;
        H = h("ion ier Ier e");
        I = h("enn onn ett ell eill");
        J = h("me se sela selo selas selos la le lo las les los nos");
        K = h("ando iendo ar er ir yendo");
        L = h("anza anzas ico ica icos icas ismo ismos able ables ible ibles ista istas oso osa osos osas amiento amientos imiento imientos adora ador adoras adores aciones ante antes ancia ancias uciones encia encias amente mente idad idades iva ivo ivas ivos");
        M = h("ya ye yan yen yeron yendo yo yas yes yais yamos");
        String[] h11 = h("en es emos");
        N = h11;
        String[] h12 = h("aremos eremos iremos aba ada ida ara iera ad ed id ase iese aste iste an aban aran ieran asen iesen aron ieron ado ido ando iendo ar er ir as abas adas idas aras ieras ases ieses abais arais ierais aseis ieseis asteis isteis ados idos amos imos");
        s8.j.f("<this>", h11);
        s8.j.f("elements", h12);
        int length3 = h11.length;
        int length4 = h12.length;
        Object[] copyOf2 = Arrays.copyOf(h11, length3 + length4);
        System.arraycopy(h12, 0, copyOf2, length3, length4);
        s8.j.c(copyOf2);
        O = (String[]) copyOf2;
        P = h("os a o e");
        Q = h("os ic ad");
        R = h("ante able ible");
        S = h("abil ic iv");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e0, code lost:
    
        if (r0.equals("ies") == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ef, code lost:
    
        if (r10.f913b <= 4) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f1, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f4, code lost:
    
        r10.b(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f3, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e9, code lost:
    
        if (r0.equals("ied") == false) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(b8.h0 r10) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.j0.a(b8.h0):void");
    }

    public static final boolean b(int i10, String str) {
        if (i10 >= 65536 || a9.n.e0(str, (char) i10, 0, 6) < 0) {
            return false;
        }
        return true;
    }

    public static final boolean c(h0 h0Var, int i10) {
        x8.c cVar;
        Iterable T = f2.e.T(0, i10);
        if (!(T instanceof Collection) || !((Collection) T).isEmpty()) {
            Iterator it = T.iterator();
            do {
                cVar = (x8.c) it;
                if (cVar.R) {
                }
            } while (!b(((int[]) h0Var.f916f)[cVar.nextInt()], "aeiouy"));
            return true;
        }
        return false;
    }

    public static final boolean d(h0 h0Var, int i10) {
        if (i10 == 2) {
            if (b(((int[]) h0Var.f916f)[0], "aeiouy") && !b(((int[]) h0Var.f916f)[1], "aeiouy")) {
                return true;
            }
        } else if (i10 >= 2) {
            if (!b(((int[]) h0Var.f916f)[i10 - 1], "aeiouy")) {
                if (b(((int[]) h0Var.f916f)[i10 - 2], "aeiouy")) {
                    if (!b(((int[]) h0Var.f916f)[i10 - 3], "aeiouy")) {
                        return !b(((int[]) h0Var.f916f)[r3], "wxY");
                    }
                }
            }
        }
        return false;
    }

    public static final void e(h0 h0Var, String str, boolean z3, String str2) {
        if (z3) {
            h0Var.l(str.length(), str2);
        }
    }

    public static final void g(h0 h0Var) {
        if (h0Var.d(h0Var.f913b, "ic")) {
            if (h0Var.f913b - 2 >= h0Var.f915d) {
                h0Var.b(2);
            } else {
                h0Var.l(2, "iqU");
            }
        }
    }

    public static final String[] h(String str) {
        List list;
        String obj = a9.n.y0(str).toString();
        Pattern compile = Pattern.compile("\\s+");
        s8.j.e("compile(...)", compile);
        s8.j.f("input", obj);
        a9.n.o0(0);
        Matcher matcher = compile.matcher(obj);
        if (!matcher.find()) {
            list = z.c.J(obj.toString());
        } else {
            ArrayList arrayList = new ArrayList(10);
            int i10 = 0;
            do {
                arrayList.add(obj.subSequence(i10, matcher.start()).toString());
                i10 = matcher.end();
            } while (matcher.find());
            arrayList.add(obj.subSequence(i10, obj.length()).toString());
            list = arrayList;
        }
        return (String[]) list.toArray(new String[0]);
    }

    public static final LinkedHashMap i(String str) {
        String[] h6 = h(str);
        int G2 = d8.c0.G(h6.length);
        if (G2 < 16) {
            G2 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G2);
        for (String str2 : h6) {
            linkedHashMap.put(a9.n.v0(str2, ':'), a9.n.s0(str2, ':', str2));
        }
        return linkedHashMap;
    }

    public static final boolean j(h0 h0Var, String[] strArr) {
        String i10 = h0Var.i(strArr, h0Var.e);
        if (i10 == null) {
            return false;
        }
        h0Var.b(i10.length());
        return true;
    }

    public static final boolean k(h0 h0Var, String[] strArr, String[] strArr2) {
        String i10 = h0Var.i(strArr, h0Var.e);
        String i11 = h0Var.i(strArr2, h0Var.e);
        if (i10 != null && (i11 == null || i11.length() <= i10.length())) {
            int length = h0Var.f913b - i10.length();
            if (length > h0Var.e && b(((int[]) h0Var.f916f)[length - 1], "ая")) {
                h0Var.b(i10.length());
                return true;
            }
            return false;
        }
        return j(h0Var, strArr2);
    }
}
