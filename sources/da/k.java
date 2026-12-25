package da;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final j f2993a = new Object();

    @Override // da.n
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // da.n
    public final String b(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // da.n
    public final boolean c() {
        boolean z3 = ca.g.f1354d;
        return ca.g.f1354d;
    }

    @Override // da.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        s8.j.f("protocols", list);
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ca.m mVar = ca.m.f1387a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) a4.a.g(list).toArray(new String[0]));
        }
    }
}
