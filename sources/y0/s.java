package y0;

import androidx.lifecycle.v0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f9602a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f9603b;

    /* renamed from: c, reason: collision with root package name */
    public final t6.e f9604c;

    /* renamed from: d, reason: collision with root package name */
    public int f9605d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f9606f;

    public s(int i10) {
        this.f9602a = i10;
        if (i10 > 0) {
            this.f9603b = new v0(2);
            this.f9604c = new t6.e(20);
        } else {
            z0.a.c("maxSize <= 0");
            throw null;
        }
    }

    public final Object a(Object obj) {
        s8.j.f("key", obj);
        synchronized (this.f9604c) {
            v0 v0Var = this.f9603b;
            v0Var.getClass();
            Object obj2 = v0Var.f501a.get(obj);
            if (obj2 != null) {
                this.e++;
                return obj2;
            }
            this.f9606f++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x008d, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            s8.j.f(r0, r6)
            t6.e r0 = r5.f9604c
            monitor-enter(r0)
            int r1 = r5.f9605d     // Catch: java.lang.Throwable -> L22
            int r1 = r1 + 1
            r5.f9605d = r1     // Catch: java.lang.Throwable -> L22
            androidx.lifecycle.v0 r1 = r5.f9603b     // Catch: java.lang.Throwable -> L22
            r1.getClass()     // Catch: java.lang.Throwable -> L22
            java.util.LinkedHashMap r1 = r1.f501a     // Catch: java.lang.Throwable -> L22
            java.lang.Object r6 = r1.put(r6, r7)     // Catch: java.lang.Throwable -> L22
            if (r6 == 0) goto L25
            int r7 = r5.f9605d     // Catch: java.lang.Throwable -> L22
            int r7 = r7 + (-1)
            r5.f9605d = r7     // Catch: java.lang.Throwable -> L22
            goto L25
        L22:
            r5 = move-exception
            goto L98
        L25:
            monitor-exit(r0)
            int r7 = r5.f9602a
        L28:
            t6.e r0 = r5.f9604c
            monitor-enter(r0)
            int r1 = r5.f9605d     // Catch: java.lang.Throwable -> L3e
            if (r1 < 0) goto L8e
            androidx.lifecycle.v0 r1 = r5.f9603b     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.f501a     // Catch: java.lang.Throwable -> L3e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L40
            int r1 = r5.f9605d     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto L8e
            goto L40
        L3e:
            r5 = move-exception
            goto L96
        L40:
            int r1 = r5.f9605d     // Catch: java.lang.Throwable -> L3e
            if (r1 <= r7) goto L8c
            androidx.lifecycle.v0 r1 = r5.f9603b     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.f501a     // Catch: java.lang.Throwable -> L3e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L4f
            goto L8c
        L4f:
            androidx.lifecycle.v0 r1 = r5.f9603b     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.f501a     // Catch: java.lang.Throwable -> L3e
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = "<get-entries>(...)"
            s8.j.e(r2, r1)     // Catch: java.lang.Throwable -> L3e
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r1 = d8.o.i0(r1)     // Catch: java.lang.Throwable -> L3e
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto L68
            monitor-exit(r0)
            return r6
        L68:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L3e
            androidx.lifecycle.v0 r3 = r5.f9603b     // Catch: java.lang.Throwable -> L3e
            r3.getClass()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = "key"
            s8.j.f(r4, r2)     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r3 = r3.f501a     // Catch: java.lang.Throwable -> L3e
            r3.remove(r2)     // Catch: java.lang.Throwable -> L3e
            int r2 = r5.f9605d     // Catch: java.lang.Throwable -> L3e
            java.lang.String r3 = "value"
            s8.j.f(r3, r1)     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 + (-1)
            r5.f9605d = r2     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)
            goto L28
        L8c:
            monitor-exit(r0)
            return r6
        L8e:
            java.lang.String r5 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3e
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L3e
            throw r6     // Catch: java.lang.Throwable -> L3e
        L96:
            monitor-exit(r0)
            throw r5
        L98:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.s.b(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final Object c(Object obj) {
        Object remove;
        synchronized (this.f9604c) {
            v0 v0Var = this.f9603b;
            v0Var.getClass();
            remove = v0Var.f501a.remove(obj);
            if (remove != null) {
                this.f9605d--;
            }
        }
        return remove;
    }

    public final String toString() {
        int i10;
        String str;
        synchronized (this.f9604c) {
            try {
                int i11 = this.e;
                int i12 = this.f9606f + i11;
                if (i12 != 0) {
                    i10 = (i11 * 100) / i12;
                } else {
                    i10 = 0;
                }
                str = "LruCache[maxSize=" + this.f9602a + ",hits=" + this.e + ",misses=" + this.f9606f + ",hitRate=" + i10 + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
