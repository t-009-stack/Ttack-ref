package da;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j implements l {
    @Override // da.l
    public final boolean a(SSLSocket sSLSocket) {
        if (ca.g.f1354d && Conscrypt.isConscrypt(sSLSocket)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [da.n, java.lang.Object] */
    @Override // da.l
    public final n b(SSLSocket sSLSocket) {
        return new Object();
    }
}
