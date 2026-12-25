package z7;

import android.net.nsd.NsdServiceInfo;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ NsdServiceInfo Q;
    public final /* synthetic */ b0 R;

    public /* synthetic */ x(NsdServiceInfo nsdServiceInfo, b0 b0Var, int i10) {
        this.P = i10;
        this.Q = nsdServiceInfo;
        this.R = b0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (s8.j.b(r4, r5) != false) goto L21;
     */
    @Override // r8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a() {
        /*
            r5 = this;
            int r0 = r5.P
            switch(r0) {
                case 0: goto L4d;
                default: goto L5;
            }
        L5:
            z7.b0 r0 = r5.R
            java.util.HashMap r0 = r0.f10629i
            android.net.nsd.NsdServiceInfo r5 = r5.Q
            java.lang.String r1 = r5.getServiceName()
            if (r1 != 0) goto L13
            java.lang.String r1 = ""
        L13:
            int r2 = r1.length()
            r3 = 16
            r4 = 0
            if (r2 != r3) goto L28
            byte[] r1 = u8.b.K(r1)
            if (r1 == 0) goto L28
            a8.b r2 = new a8.b
            r2.<init>(r1)
            goto L29
        L28:
            r2 = r4
        L29:
            if (r2 == 0) goto L4a
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r1 < r3) goto L47
            java.lang.Object r1 = r0.get(r2)
            android.net.nsd.NsdServiceInfo r1 = (android.net.nsd.NsdServiceInfo) r1
            if (r1 == 0) goto L3d
            android.net.Network r4 = u.b.f(r1)
        L3d:
            android.net.Network r5 = u.b.f(r5)
            boolean r5 = s8.j.b(r4, r5)
            if (r5 == 0) goto L4a
        L47:
            r0.remove(r2)
        L4a:
            c8.a0 r5 = c8.a0.f1343a
            return r5
        L4d:
            android.net.nsd.NsdServiceInfo r0 = r5.Q
            java.lang.String r1 = r0.getServiceName()
            if (r1 != 0) goto L57
            java.lang.String r1 = ""
        L57:
            int r2 = r1.length()
            r3 = 16
            r4 = 0
            if (r2 != r3) goto L6b
            byte[] r1 = u8.b.K(r1)
            if (r1 == 0) goto L6b
            a8.b r4 = new a8.b
            r4.<init>(r1)
        L6b:
            if (r4 == 0) goto L81
            z7.b0 r5 = r5.R
            a8.j0 r1 = r5.f10622a
            a8.b r1 = r1.f218g
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L81
            java.util.HashMap r1 = r5.f10629i
            r1.put(r4, r0)
            r5.d()
        L81:
            c8.a0 r5 = c8.a0.f1343a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.x.a():java.lang.Object");
    }
}
