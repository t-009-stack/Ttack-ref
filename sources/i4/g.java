package i4;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements CharSequence {
    public final List P;
    public final String Q;
    public final ArrayList R;
    public final ArrayList S;

    static {
        l0.a aVar = e0.f4696a;
    }

    public g(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.P = list;
        this.Q = str;
        int i10 = 0;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i11 = 0; i11 < size; i11++) {
                e eVar = (e) list.get(i11);
                Object obj = eVar.f4692a;
                if (obj instanceof g0) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(eVar);
                } else if (obj instanceof u) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(eVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.R = arrayList;
        this.S = arrayList2;
        List A0 = arrayList2 != null ? d8.o.A0(arrayList2, new f(i10)) : null;
        if (A0 == null || A0.isEmpty()) {
            return;
        }
        int i12 = ((e) d8.o.h0(A0)).f4694c;
        y0.v vVar = y0.j.f9580a;
        y0.v vVar2 = new y0.v(1);
        vVar2.a(i12);
        int size2 = A0.size();
        for (int i13 = 1; i13 < size2; i13++) {
            e eVar2 = (e) A0.get(i13);
            while (true) {
                if (vVar2.f9613b != 0) {
                    int d10 = vVar2.d();
                    int i14 = eVar2.f4693b;
                    int i15 = eVar2.f4694c;
                    if (i14 >= d10) {
                        vVar2.e(vVar2.f9613b - 1);
                    } else if (i15 > d10) {
                        o4.a.a("Paragraph overlap not allowed, end " + i15 + " should be less than or equal to " + d10);
                    }
                }
            }
            vVar2.a(eVar2.f4694c);
        }
    }

    public final List a(int i10) {
        List list = this.P;
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                e eVar = (e) obj;
                if ((eVar.f4692a instanceof n) && h.b(0, i10, eVar.f4693b, eVar.f4694c)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return d8.v.P;
    }

    public final g b(r8.c cVar) {
        d dVar = new d(this);
        ArrayList arrayList = dVar.R;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) cVar.g(((c) arrayList.get(i10)).a(Integer.MIN_VALUE));
            arrayList.set(i10, new c(eVar.f4692a, eVar.f4693b, eVar.f4694c, eVar.f4695d));
        }
        return dVar.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x009c, code lost:
    
        if (r2.isEmpty() != false) goto L29;
     */
    @Override // java.lang.CharSequence
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final i4.g subSequence(int r10, int r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 > r11) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            r2 = 41
            java.lang.String r3 = "start ("
            if (r1 != 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r10)
            java.lang.String r4 = ") should be less or equal to end ("
            r1.append(r4)
            r1.append(r11)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            o4.a.a(r1)
        L26:
            java.lang.String r1 = r9.Q
            if (r10 != 0) goto L31
            int r4 = r1.length()
            if (r11 != r4) goto L31
            return r9
        L31:
            java.lang.String r1 = r1.substring(r10, r11)
            java.lang.String r4 = "substring(...)"
            s8.j.e(r4, r1)
            i4.g r4 = i4.h.f4740a
            if (r10 > r11) goto L3f
            goto L59
        L3f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r10)
            java.lang.String r3 = ") should be less than or equal to end ("
            r4.append(r3)
            r4.append(r11)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            o4.a.a(r2)
        L59:
            java.util.List r9 = r9.P
            if (r9 != 0) goto L5e
            goto L9e
        L5e:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r9.size()
            r2.<init>(r3)
            int r3 = r9.size()
        L6b:
            if (r0 >= r3) goto L98
            java.lang.Object r4 = r9.get(r0)
            i4.e r4 = (i4.e) r4
            int r5 = r4.f4693b
            int r6 = r4.f4694c
            boolean r5 = i4.h.b(r10, r11, r5, r6)
            if (r5 == 0) goto L95
            i4.e r5 = new i4.e
            java.lang.Object r7 = r4.f4692a
            int r8 = r4.f4693b
            int r8 = java.lang.Math.max(r10, r8)
            int r8 = r8 - r10
            int r6 = java.lang.Math.min(r11, r6)
            int r6 = r6 - r10
            java.lang.String r4 = r4.f4695d
            r5.<init>(r7, r8, r6, r4)
            r2.add(r5)
        L95:
            int r0 = r0 + 1
            goto L6b
        L98:
            boolean r9 = r2.isEmpty()
            if (r9 == 0) goto L9f
        L9e:
            r2 = 0
        L9f:
            i4.g r9 = new i4.g
            r9.<init>(r2, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.g.subSequence(int, int):i4.g");
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.Q.charAt(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (s8.j.b(this.Q, gVar.Q) && s8.j.b(this.P, gVar.P)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.Q.hashCode() * 31;
        List list = this.P;
        if (list != null) {
            i10 = list.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.Q.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.Q;
    }

    public /* synthetic */ g(String str) {
        this(str, d8.v.P);
    }

    public g(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
