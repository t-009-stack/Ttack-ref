package a9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements Iterator, t8.a {
    public int P = -1;
    public int Q;
    public int R;
    public x8.d S;
    public int T;
    public final /* synthetic */ d U;

    public c(d dVar) {
        this.U = dVar;
        int l10 = f2.e.l(0, 0, dVar.f265a.length());
        this.Q = l10;
        this.R = l10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r6 < r3) goto L10;
     */
    /* JADX WARN: Type inference failed for: r0v7, types: [x8.d, x8.b] */
    /* JADX WARN: Type inference failed for: r0v8, types: [x8.d, x8.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.R
            r1 = 0
            if (r0 >= 0) goto Lb
            r7.P = r1
            r0 = 0
            r7.S = r0
            return
        Lb:
            a9.d r2 = r7.U
            int r3 = r2.f266b
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L1a
            int r6 = r7.T
            int r6 = r6 + r5
            r7.T = r6
            if (r6 >= r3) goto L22
        L1a:
            java.lang.CharSequence r3 = r2.f265a
            int r3 = r3.length()
            if (r0 <= r3) goto L34
        L22:
            x8.d r0 = new x8.d
            int r1 = r7.Q
            java.lang.CharSequence r2 = r2.f265a
            int r2 = a9.n.a0(r2)
            r0.<init>(r1, r2, r5)
            r7.S = r0
            r7.R = r4
            goto L79
        L34:
            r8.e r0 = r2.f267c
            java.lang.CharSequence r3 = r2.f265a
            int r6 = r7.R
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.e(r3, r6)
            c8.j r0 = (c8.j) r0
            if (r0 != 0) goto L58
            x8.d r0 = new x8.d
            int r1 = r7.Q
            java.lang.CharSequence r2 = r2.f265a
            int r2 = a9.n.a0(r2)
            r0.<init>(r1, r2, r5)
            r7.S = r0
            r7.R = r4
            goto L79
        L58:
            java.lang.Object r2 = r0.P
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.Q
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.Q
            x8.d r3 = f2.e.T(r3, r2)
            r7.S = r3
            int r2 = r2 + r0
            r7.Q = r2
            if (r0 != 0) goto L76
            r1 = r5
        L76:
            int r2 = r2 + r1
            r7.R = r2
        L79:
            r7.P = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a9.c.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.P == -1) {
            a();
        }
        if (this.P == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.P == -1) {
            a();
        }
        if (this.P != 0) {
            x8.d dVar = this.S;
            s8.j.d("null cannot be cast to non-null type kotlin.ranges.IntRange", dVar);
            this.S = null;
            this.P = -1;
            return dVar;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
