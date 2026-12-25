package f0;

import android.os.Trace;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f3231a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public final Object f3232b;

    /* renamed from: c, reason: collision with root package name */
    public int f3233c;

    /* renamed from: d, reason: collision with root package name */
    public final x.a f3234d;
    public final HashMap e;

    /* renamed from: f, reason: collision with root package name */
    public int f3235f;

    public l0(x.a aVar) {
        Object obj = new Object();
        this.f3232b = obj;
        this.e = new HashMap();
        this.f3233c = 1;
        synchronized (obj) {
            this.f3234d = aVar;
            this.f3235f = this.f3233c;
        }
    }

    public static void c(s.b0 b0Var, b0 b0Var2) {
        if (k6.a.a()) {
            Trace.setCounter(f2.d.E("CX:State[" + b0Var + "]"), b0Var2.ordinal());
        }
    }

    public final k0 a(String str) {
        HashMap hashMap = this.e;
        for (z.k kVar : hashMap.keySet()) {
            if (str.equals(kVar.b().g())) {
                return (k0) hashMap.get(kVar);
            }
        }
        return null;
    }

    public final void b() {
        String str;
        boolean J = f2.c.J(3, "CameraStateRegistry");
        StringBuilder sb2 = this.f3231a;
        if (J) {
            sb2.setLength(0);
            sb2.append("Recalculating open cameras:\n");
            sb2.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb2.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            if (f2.c.J(3, "CameraStateRegistry")) {
                if (((k0) entry.getValue()).f3219a != null) {
                    str = ((k0) entry.getValue()).f3219a.toString();
                } else {
                    str = "UNKNOWN";
                }
                sb2.append(String.format(Locale.US, "%-45s%-22s\n", ((z.k) entry.getKey()).toString(), str));
            }
            b0 b0Var = ((k0) entry.getValue()).f3219a;
            if (b0Var != null && b0Var.P) {
                i10++;
            }
        }
        if (f2.c.J(3, "CameraStateRegistry")) {
            sb2.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb2.append("Open count: " + i10 + " (Max allowed: " + this.f3233c + ")");
            f2.c.q("CameraStateRegistry", sb2.toString());
        }
        this.f3235f = Math.max(this.f3233c - i10, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x001f, B:8:0x002e, B:11:0x0038, B:13:0x0066, B:15:0x006a, B:17:0x006e, B:23:0x0081, B:25:0x0089, B:28:0x0094, B:31:0x00a8, B:32:0x00ab, B:37:0x007a), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x001f, B:8:0x002e, B:11:0x0038, B:13:0x0066, B:15:0x006a, B:17:0x006e, B:23:0x0081, B:25:0x0089, B:28:0x0094, B:31:0x00a8, B:32:0x00ab, B:37:0x007a), top: B:3:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(s.b0 r13) {
        /*
            r12 = this;
            java.lang.String r0 = "tryOpenCamera("
            java.lang.String r1 = " --> "
            java.lang.Object r2 = r12.f3232b
            monitor-enter(r2)
            java.util.HashMap r3 = r12.e     // Catch: java.lang.Throwable -> L34
            java.lang.Object r3 = r3.get(r13)     // Catch: java.lang.Throwable -> L34
            f0.k0 r3 = (f0.k0) r3     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = "Camera must first be registered with registerCamera()"
            f2.c.j(r4, r3)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = "CameraStateRegistry"
            r5 = 3
            boolean r4 = f2.c.J(r5, r4)     // Catch: java.lang.Throwable -> L34
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L66
            java.lang.StringBuilder r4 = r12.f3231a     // Catch: java.lang.Throwable -> L34
            r4.setLength(r7)     // Catch: java.lang.Throwable -> L34
            java.lang.StringBuilder r4 = r12.f3231a     // Catch: java.lang.Throwable -> L34
            java.util.Locale r8 = java.util.Locale.US     // Catch: java.lang.Throwable -> L34
            int r8 = r12.f3235f     // Catch: java.lang.Throwable -> L34
            f0.b0 r9 = r3.f3219a     // Catch: java.lang.Throwable -> L34
            if (r9 == 0) goto L37
            boolean r9 = r9.P     // Catch: java.lang.Throwable -> L34
            if (r9 == 0) goto L37
            r9 = r6
            goto L38
        L34:
            r12 = move-exception
            goto Lad
        L37:
            r9 = r7
        L38:
            f0.b0 r10 = r3.f3219a     // Catch: java.lang.Throwable -> L34
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L34
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L34
            r11.append(r13)     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = ") [Available Cameras: "
            r11.append(r0)     // Catch: java.lang.Throwable -> L34
            r11.append(r8)     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = ", Already Open: "
            r11.append(r0)     // Catch: java.lang.Throwable -> L34
            r11.append(r9)     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = " (Previous state: "
            r11.append(r0)     // Catch: java.lang.Throwable -> L34
            r11.append(r10)     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = ")]"
            r11.append(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = r11.toString()     // Catch: java.lang.Throwable -> L34
            r4.append(r0)     // Catch: java.lang.Throwable -> L34
        L66:
            int r0 = r12.f3235f     // Catch: java.lang.Throwable -> L34
            if (r0 > 0) goto L7a
            f0.b0 r0 = r3.f3219a     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L74
            boolean r0 = r0.P     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L74
            r0 = r6
            goto L75
        L74:
            r0 = r7
        L75:
            if (r0 == 0) goto L78
            goto L7a
        L78:
            r6 = r7
            goto L81
        L7a:
            f0.b0 r0 = f0.b0.V     // Catch: java.lang.Throwable -> L34
            r3.f3219a = r0     // Catch: java.lang.Throwable -> L34
            c(r13, r0)     // Catch: java.lang.Throwable -> L34
        L81:
            java.lang.String r13 = "CameraStateRegistry"
            boolean r13 = f2.c.J(r5, r13)     // Catch: java.lang.Throwable -> L34
            if (r13 == 0) goto La6
            java.lang.StringBuilder r13 = r12.f3231a     // Catch: java.lang.Throwable -> L34
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto L92
            java.lang.String r0 = "SUCCESS"
            goto L94
        L92:
            java.lang.String r0 = "FAIL"
        L94:
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.Throwable -> L34
            r13.append(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.String r13 = "CameraStateRegistry"
            java.lang.StringBuilder r0 = r12.f3231a     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L34
            f2.c.q(r13, r0)     // Catch: java.lang.Throwable -> L34
        La6:
            if (r6 == 0) goto Lab
            r12.b()     // Catch: java.lang.Throwable -> L34
        Lab:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r6
        Lad:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.l0.d(s.b0):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0051 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f3232b
            monitor-enter(r0)
            x.a r1 = r4.f3234d     // Catch: java.lang.Throwable -> Lf
            int r1 = r1.b()     // Catch: java.lang.Throwable -> Lf
            r2 = 2
            r3 = 1
            if (r1 == r2) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r3
        Lf:
            r4 = move-exception
            goto L57
        L11:
            f0.k0 r5 = r4.a(r5)     // Catch: java.lang.Throwable -> Lf
            r1 = 0
            if (r5 == 0) goto L1b
            f0.b0 r5 = r5.f3219a     // Catch: java.lang.Throwable -> Lf
            goto L1c
        L1b:
            r5 = r1
        L1c:
            if (r6 == 0) goto L23
            f0.k0 r4 = r4.a(r6)     // Catch: java.lang.Throwable -> Lf
            goto L24
        L23:
            r4 = r1
        L24:
            if (r4 == 0) goto L28
            f0.b0 r1 = r4.f3219a     // Catch: java.lang.Throwable -> Lf
        L28:
            f0.b0 r4 = f0.b0.W     // Catch: java.lang.Throwable -> Lf
            boolean r6 = r4.equals(r5)     // Catch: java.lang.Throwable -> Lf
            r2 = 0
            if (r6 != 0) goto L3c
            f0.b0 r6 = f0.b0.X     // Catch: java.lang.Throwable -> Lf
            boolean r5 = r6.equals(r5)     // Catch: java.lang.Throwable -> Lf
            if (r5 == 0) goto L3a
            goto L3c
        L3a:
            r5 = r2
            goto L3d
        L3c:
            r5 = r3
        L3d:
            boolean r4 = r4.equals(r1)     // Catch: java.lang.Throwable -> Lf
            if (r4 != 0) goto L4e
            f0.b0 r4 = f0.b0.X     // Catch: java.lang.Throwable -> Lf
            boolean r4 = r4.equals(r1)     // Catch: java.lang.Throwable -> Lf
            if (r4 == 0) goto L4c
            goto L4e
        L4c:
            r4 = r2
            goto L4f
        L4e:
            r4 = r3
        L4f:
            if (r5 == 0) goto L54
            if (r4 == 0) goto L54
            goto L55
        L54:
            r3 = r2
        L55:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r3
        L57:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.l0.e(java.lang.String, java.lang.String):boolean");
    }
}
