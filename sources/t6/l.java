package t6;

import com.github.luben.zstd.BuildConfig;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends AbstractSet {
    public final /* synthetic */ int P;
    public final /* synthetic */ Map Q;

    public /* synthetic */ l(int i10, Map map) {
        this.P = i10;
        this.Q = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.P) {
            case 0:
                ((n) this.Q).clear();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((n) this.Q).clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean contains(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.P
            switch(r0) {
                case 0: goto L13;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            boolean r3 = super.contains(r4)
            return r3
        La:
            java.util.Map r3 = r3.Q
            t6.n r3 = (t6.n) r3
            boolean r3 = r3.containsKey(r4)
            return r3
        L13:
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L3d
            java.util.Map r3 = r3.Q
            t6.n r3 = (t6.n) r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            r2 = 0
            if (r0 == 0) goto L2a
            t6.m r3 = r3.a(r0, r1)     // Catch: java.lang.ClassCastException -> L2a
            goto L2b
        L2a:
            r3 = r2
        L2b:
            if (r3 == 0) goto L3a
            java.lang.Object r0 = r3.W
            java.lang.Object r4 = r4.getValue()
            boolean r4 = java.util.Objects.equals(r0, r4)
            if (r4 == 0) goto L3a
            r2 = r3
        L3a:
            if (r2 == 0) goto L3d
            r1 = 1
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.l.contains(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                return new k((n) this.Q, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new k((n) this.Q, 1);
            default:
                return new y0.c((y0.e) this.Q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean remove(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.P
            switch(r0) {
                case 0: goto L20;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            boolean r4 = super.remove(r5)
            return r4
        La:
            java.util.Map r4 = r4.Q
            t6.n r4 = (t6.n) r4
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L16
            t6.m r1 = r4.a(r5, r0)     // Catch: java.lang.ClassCastException -> L16
        L16:
            r5 = 1
            if (r1 == 0) goto L1c
            r4.c(r1, r5)
        L1c:
            if (r1 == 0) goto L1f
            r0 = r5
        L1f:
            return r0
        L20:
            java.util.Map r4 = r4.Q
            t6.n r4 = (t6.n) r4
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L2a
            goto L4f
        L2a:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            r2 = 0
            if (r0 == 0) goto L38
            t6.m r0 = r4.a(r0, r1)     // Catch: java.lang.ClassCastException -> L38
            goto L39
        L38:
            r0 = r2
        L39:
            if (r0 == 0) goto L48
            java.lang.Object r3 = r0.W
            java.lang.Object r5 = r5.getValue()
            boolean r5 = java.util.Objects.equals(r3, r5)
            if (r5 == 0) goto L48
            r2 = r0
        L48:
            if (r2 != 0) goto L4b
            goto L4f
        L4b:
            r1 = 1
            r4.c(r2, r1)
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.l.remove(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.P) {
            case 0:
                return ((n) this.Q).S;
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((n) this.Q).S;
            default:
                return ((y0.e) this.Q).R;
        }
    }
}
