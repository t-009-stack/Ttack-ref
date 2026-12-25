package wb;

import java.lang.ref.SoftReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends a {

    /* renamed from: b, reason: collision with root package name */
    public final b8.o f9218b = new b8.o();

    public d() {
        new b8.o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        r4 = r0.f9215a;
        r2 = r0.f9216b;
        r3 = r4[r2];
        r4[r2] = null;
        r0.f9216b = (r2 - 1) & 511;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        monitor-exit(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        r3 = (java.lang.ref.Reference) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r3 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r4 = r3.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r4 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        monitor-enter(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // wb.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] a(int r5) {
        /*
            r4 = this;
            b8.o r4 = r4.f9218b
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = 0
            if (r5 >= r0) goto L9
            goto L34
        L9:
            monitor-enter(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r0 = r4.get(r0)     // Catch: java.lang.Throwable -> L3f
            wb.b r0 = (wb.b) r0     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L18
            goto L34
        L18:
            monitor-enter(r0)
            java.lang.Object[] r4 = r0.f9215a     // Catch: java.lang.Throwable -> L3c
            int r2 = r0.f9216b     // Catch: java.lang.Throwable -> L3c
            r3 = r4[r2]     // Catch: java.lang.Throwable -> L3c
            r4[r2] = r1     // Catch: java.lang.Throwable -> L3c
            int r2 = r2 + (-1)
            r4 = r2 & 511(0x1ff, float:7.16E-43)
            r0.f9216b = r4     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)
            java.lang.ref.Reference r3 = (java.lang.ref.Reference) r3
            if (r3 != 0) goto L2d
            goto L34
        L2d:
            java.lang.Object r4 = r3.get()
            if (r4 == 0) goto L18
            r1 = r4
        L34:
            byte[] r1 = (byte[]) r1
            if (r1 != 0) goto L3b
            byte[] r4 = new byte[r5]
            return r4
        L3b:
            return r1
        L3c:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r4
        L3f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.d.a(int):byte[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wb.a
    public final void b(byte[] bArr) {
        b bVar;
        b8.o oVar = this.f9218b;
        int length = bArr.length;
        if (length < 32768) {
            return;
        }
        synchronized (oVar) {
            try {
                bVar = (b) oVar.get(Integer.valueOf(length));
                if (bVar == null) {
                    bVar = new b();
                    oVar.put(Integer.valueOf(length), bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        SoftReference softReference = new SoftReference(bArr);
        synchronized (bVar) {
            int i10 = (bVar.f9216b + 1) & 511;
            bVar.f9216b = i10;
            bVar.f9215a[i10] = softReference;
        }
    }
}
