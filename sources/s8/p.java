package s8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p extends c implements y8.d {
    public final boolean V;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        /*
            r8 = this;
            r0 = 1
            r13 = r13 & r0
            r1 = 0
            if (r13 != r0) goto Lc
            r7 = r0
        L6:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            goto Le
        Lc:
            r7 = r1
            goto L6
        Le:
            r2.<init>(r3, r4, r5, r6, r7)
            r2.V = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.p.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof p) {
                p pVar = (p) obj;
                if (f().equals(pVar.f()) && this.S.equals(pVar.S) && this.T.equals(pVar.T) && j.b(this.Q, pVar.Q)) {
                    return true;
                }
                return false;
            }
            if (obj instanceof y8.d) {
                return obj.equals(h());
            }
            return false;
        }
        return true;
    }

    public final y8.a h() {
        if (this.V) {
            return this;
        }
        y8.a aVar = this.P;
        if (aVar == null) {
            y8.a d10 = d();
            this.P = d10;
            return d10;
        }
        return aVar;
    }

    public final int hashCode() {
        return this.T.hashCode() + a1.a.e(f().hashCode() * 31, 31, this.S);
    }

    public final String toString() {
        y8.a h6 = h();
        if (h6 != this) {
            return h6.toString();
        }
        return a1.a.p(new StringBuilder("property "), this.S, " (Kotlin reflection is not available)");
    }
}
