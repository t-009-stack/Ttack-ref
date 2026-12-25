package da;

import android.net.ssl.SSLSockets;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements n {
    @Override // da.n
    public final boolean a(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // da.n
    public final String b(SSLSocket sSLSocket) {
        boolean equals;
        String applicationProtocol = sSLSocket.getApplicationProtocol();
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
        ca.m mVar = ca.m.f1387a;
        return a4.a.k();
    }

    @Override // da.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        s8.j.f("protocols", list);
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ca.m mVar = ca.m.f1387a;
            sSLParameters.setApplicationProtocols((String[]) a4.a.g(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
