package ga;

import f2.f;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends f {
    public final d V;

    public a(d dVar) {
        j.f("trustRootIndex", dVar);
        this.V = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof a) && j.b(((a) obj).V, this.V)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.V.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    @Override // f2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List i(java.lang.String r9, java.util.List r10) {
        /*
            r8 = this;
            java.lang.String r0 = "chain"
            s8.j.f(r0, r10)
            java.lang.String r0 = "hostname"
            s8.j.f(r0, r9)
            java.util.ArrayDeque r9 = new java.util.ArrayDeque
            r9.<init>(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.Object r0 = r9.removeFirst()
            java.lang.String r1 = "queue.removeFirst()"
            s8.j.e(r1, r0)
            r10.add(r0)
            r0 = 0
            r1 = r0
        L22:
            r2 = 9
            if (r0 >= r2) goto Lb5
            int r2 = r10.size()
            r3 = 1
            int r2 = r2 - r3
            java.lang.Object r2 = r10.get(r2)
            java.lang.String r4 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            s8.j.d(r4, r2)
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            ga.d r5 = r8.V
            java.security.cert.X509Certificate r5 = r5.a(r2)
            if (r5 == 0) goto L67
            int r1 = r10.size()
            if (r1 > r3) goto L4b
            boolean r1 = r2.equals(r5)
            if (r1 != 0) goto L4e
        L4b:
            r10.add(r5)
        L4e:
            java.security.Principal r1 = r5.getIssuerDN()
            java.security.Principal r2 = r5.getSubjectDN()
            boolean r1 = s8.j.b(r1, r2)
            if (r1 != 0) goto L5d
            goto L65
        L5d:
            java.security.PublicKey r1 = r5.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L65
            r5.verify(r1)     // Catch: java.security.GeneralSecurityException -> L65
            goto La0
        L65:
            r1 = r3
            goto L9b
        L67:
            java.util.Iterator r3 = r9.iterator()
            java.lang.String r5 = "queue.iterator()"
            s8.j.e(r5, r3)
        L70:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L9e
            java.lang.Object r5 = r3.next()
            s8.j.d(r4, r5)
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5
            java.security.Principal r6 = r2.getIssuerDN()
            java.security.Principal r7 = r5.getSubjectDN()
            boolean r6 = s8.j.b(r6, r7)
            if (r6 != 0) goto L8e
            goto L70
        L8e:
            java.security.PublicKey r6 = r5.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L70
            r2.verify(r6)     // Catch: java.security.GeneralSecurityException -> L70
            r3.remove()
            r10.add(r5)
        L9b:
            int r0 = r0 + 1
            goto L22
        L9e:
            if (r1 == 0) goto La1
        La0:
            return r10
        La1:
            javax.net.ssl.SSLPeerUnverifiedException r8 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Failed to find a trusted cert that signed "
            r9.<init>(r10)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        Lb5:
            javax.net.ssl.SSLPeerUnverifiedException r8 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Certificate chain too long: "
            r9.<init>(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.a.i(java.lang.String, java.util.List):java.util.List");
    }
}
