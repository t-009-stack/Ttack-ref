package da;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final g f2989a = new Object();

    @Override // da.n
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // da.n
    public final String b(SSLSocket sSLSocket) {
        boolean equals;
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null) {
            equals = true;
        } else {
            equals = applicationProtocol.equals(BuildConfig.FLAVOR);
        }
        if (equals) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // da.n
    public final boolean c() {
        boolean z3 = ca.d.f1351d;
        return ca.d.f1351d;
    }

    @Override // da.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        s8.j.f("protocols", list);
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            ca.m mVar = ca.m.f1387a;
            parameters.setApplicationProtocols((String[]) a4.a.g(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
