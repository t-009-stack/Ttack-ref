package b8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f987a = h("a9 ae 203c 2049 2122 2139 2194-2199 21a9-21aa 231a-231b 2328 23cf 23e9-23f3 23f8-23fa 24c2 25aa-25ab 25b6 25c0 25fb-25fe 2600-2604 260e 2611 2614-2615 2618 261d 2620 2622-2623 2626 262a 262e-262f 2638-263a 2640 2642 2648-2653 265f-2660 2663 2665-2666 2668 267b 267e-267f 2692-2697 2699 269b-269c 26a0-26a1 26a7 26aa-26ab 26b0-26b1 26bd-26be 26c4-26c5 26c8 26ce-26cf 26d1 26d3-26d4 26e9-26ea 26f0-26f5 26f7-26fa 26fd 2702 2705 2708-270d 270f 2712 2714 2716 271d 2721 2728 2733-2734 2744 2747 274c 274e 2753-2755 2757 2763-2764 2795-2797 27a1 27b0 27bf 2934-2935 2b05-2b07 2b1b-2b1c 2b50 2b55 3030 303d 3297 3299 1f004 1f02c-1f02f 1f094-1f09f 1f0af-1f0b0 1f0c0 1f0cf-1f0d0 1f0f6-1f0ff 1f170-1f171 1f17e-1f17f 1f18e 1f191-1f19a 1f1ae-1f1e5 1f201-1f20f 1f21a 1f22f 1f232-1f23a 1f23c-1f23f 1f249-1f25f 1f266-1f321 1f324-1f393 1f396-1f397 1f399-1f39b 1f39e-1f3f0 1f3f3-1f3f5 1f3f7-1f3fa 1f400-1f4fd 1f4ff-1f53d 1f549-1f54e 1f550-1f567 1f56f-1f570 1f573-1f57a 1f587 1f58a-1f58d 1f590 1f595-1f596 1f5a4-1f5a5 1f5a8 1f5b1-1f5b2 1f5bc 1f5c2-1f5c4 1f5d1-1f5d3 1f5dc-1f5de 1f5e1 1f5e3 1f5e8 1f5ef 1f5f3 1f5fa-1f64f 1f680-1f6c5 1f6cb-1f6d2 1f6d5-1f6e5 1f6e9 1f6eb-1f6f0 1f6f3-1f6ff 1f7da-1f7ff 1f80c-1f80f 1f848-1f84f 1f85a-1f85f 1f888-1f88f 1f8ae-1f8af 1f8bc-1f8bf 1f8c2-1f8cf 1f8d9-1f8ff 1f90c-1f93a 1f93c-1f945 1f947-1f9ff 1fa58-1fa5f 1fa6e-1faff 1fc00-1fffd");

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f988b = h("915-939 958-95f 978-97f 995-9a8 9aa-9b0 9b2 9b6-9b9 9dc-9dd 9df 9f0-9f1 a95-aa8 aaa-ab0 ab2-ab3 ab5-ab9 af9 b15-b28 b2a-b30 b32-b33 b35-b39 b5c-b5d b5f b71 c15-c28 c2a-c39 c58-c5a d15-d3a 1000-102a 103f 1050-1055 105a-105d 1061 1065-1066 106e-1070 1075-1081 108e 1780-17b3 1a20-1a54 1b0b-1b0c 1b13-1b33 1b45-1b4c 1b83-1ba0 1bae-1baf 1bbb-1bbd a989-a98b a98f-a9b2 a9e0-a9e4 a9e7-a9ef a9fa-a9fe aa60-aa6f aa71-aa73 aa7a aa7e-aa7f aae0-aaea abc0-abda 10a00 10a10-10a13 10a15-10a17 10a19-10a35 11103-11126 11144 11147 11380-11389 1138b 1138e 11390-113b5 11900-11906 11909 1190c-11913 11915-11916 11918-1192f 11a00 11a0b-11a32 11a50 11a5c-11a83 11f04-11f10 11f12-11f33");

    public static boolean a(int i10, int[] iArr) {
        int length = iArr.length / 2;
        int i11 = 0;
        while (i11 < length) {
            int i12 = (i11 + length) / 2;
            if (iArr[(i12 * 2) + 1] < i10) {
                i11 = i12 + 1;
            } else {
                length = i12;
            }
        }
        int i13 = i11 * 2;
        if (i13 >= iArr.length || iArr[i13] > i10) {
            return false;
        }
        return true;
    }

    public static boolean b(String str, String str2) {
        s8.j.f("part", str2);
        int f02 = a9.n.f0(str, str2, 0, false, 6);
        while (f02 >= 0) {
            if (e(f02, str) && e(str2.length() + f02, str)) {
                return true;
            }
            f02 = a9.n.f0(str, str2, f02 + 1, false, 4);
        }
        return false;
    }

    public static int c(String str) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < str.length()) {
            i10 = d(i10, str);
            i11++;
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0255, code lost:
    
        if (r0 != false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x026a, code lost:
    
        if (r0 != false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0129, code lost:
    
        if (((r2 - 44032) % 28) != 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x013d, code lost:
    
        if (r20 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0142, code lost:
    
        if (r2 < 4608) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x014d, code lost:
    
        if (r2 < 55292) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0107, code lost:
    
        if (r7 >= 55204) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010c, code lost:
    
        if (r7 >= 4448) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0114, code lost:
    
        if (r7 >= 43389) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027a A[EDGE_INSN: B:91:0x027a->B:17:0x027a BREAK  A[LOOP:0: B:7:0x0020->B:19:0x0272], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0272 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int d(int r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.r.d(int, java.lang.String):int");
    }

    public static boolean e(int i10, String str) {
        if (i10 > 0 && i10 < str.length()) {
            char charAt = str.charAt(i10 - 1);
            char charAt2 = str.charAt(i10);
            if (charAt < 768 && charAt2 < 768) {
                if (charAt != '\r' || charAt2 != '\n') {
                    return true;
                }
            } else {
                int i11 = 0;
                while (i11 < i10) {
                    i11 = d(i11, str);
                }
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public static boolean f(int i10) {
        if (i10 < 0 || i10 >= 32) {
            if ((127 > i10 || i10 >= 160) && i10 != 173 && i10 != 1564 && i10 != 6158 && i10 != 8203 && i10 != 8206 && i10 != 8207) {
                if (8232 > i10 || i10 >= 8239) {
                    if ((8288 > i10 || i10 >= 8304) && i10 != 65279) {
                        if (65520 > i10 || i10 >= 65532) {
                            if (78896 > i10 || i10 >= 78912) {
                                if (113824 > i10 || i10 >= 113828) {
                                    if (119155 > i10 || i10 >= 119163) {
                                        if (917504 > i10 || i10 >= 917536) {
                                            if (917632 > i10 || i10 >= 917760) {
                                                if (918000 > i10 || i10 >= 921600) {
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

    public static boolean g(int i10) {
        int type;
        if (i10 >= 768) {
            if (i10 != 8204 && i10 != 8205) {
                if (65438 > i10 || i10 >= 65440) {
                    if (127995 > i10 || i10 >= 128000) {
                        if ((917536 > i10 || i10 >= 917632) && (type = Character.getType(i10)) != 6 && type != 7) {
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
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int[] h(String str) {
        List r02 = a9.n.r0(str, new String[]{" "});
        ArrayList arrayList = new ArrayList();
        Iterator it = r02.iterator();
        while (it.hasNext()) {
            List<String> r03 = a9.n.r0((String) it.next(), new String[]{"-"});
            ArrayList arrayList2 = new ArrayList(d8.p.T(r03, 10));
            for (String str2 : r03) {
                z.c.d(16);
                arrayList2.add(Integer.valueOf(Integer.parseInt(str2, 16)));
            }
            d8.t.W(z.c.K(d8.o.h0(arrayList2), d8.o.o0(arrayList2)), arrayList);
        }
        return d8.o.G0(arrayList);
    }

    public static boolean i(String str, String str2) {
        s8.j.f("prefix", str2);
        if (!a9.u.R(str, str2, false) || !e(str2.length(), str)) {
            return false;
        }
        return true;
    }
}
