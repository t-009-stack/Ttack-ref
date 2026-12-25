package hb;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import org.maplibre.android.http.NativeHttpRequest;
import s.y;
import u9.d;
import u9.m;
import u9.t;
import u9.u;
import y9.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public NativeHttpRequest f4530a;

    @Override // u9.d
    public void a(i iVar, IOException iOException) {
        c(iVar, iOException);
    }

    @Override // u9.d
    public void b(i iVar, t tVar) {
        int i10 = tVar.S;
        boolean z3 = false;
        if (200 <= i10 && i10 < 300) {
            z3 = true;
        }
        String str = tVar.R;
        if (z3) {
            f2.c.K(2, "[HTTP] Request was successful (code = " + i10 + ").");
        } else {
            if (TextUtils.isEmpty(str)) {
                str = "No additional information";
            }
            f2.c.K(3, "[HTTP] Request with response = " + i10 + ": " + str);
        }
        u uVar = tVar.V;
        try {
            if (uVar == null) {
                f2.c.K(6, "[HTTP] Received empty response body");
                return;
            }
            try {
                byte[] c10 = uVar.c();
                tVar.close();
                this.f4530a.onResponse(tVar.S, t.c("ETag", tVar), t.c("Last-Modified", tVar), t.c("Cache-Control", tVar), t.c("Expires", tVar), t.c("Retry-After", tVar), t.c("x-rate-limit-reset", tVar), c10);
            } catch (IOException e) {
                c(iVar, e);
                tVar.close();
            }
        } catch (Throwable th) {
            tVar.close();
            throw th;
        }
    }

    public void c(i iVar, Exception exc) {
        String str;
        int i10;
        int i11;
        String str2;
        if (exc.getMessage() != null) {
            str = exc.getMessage();
        } else {
            str = "Error processing the request";
        }
        if (!(exc instanceof NoRouteToHostException) && !(exc instanceof UnknownHostException) && !(exc instanceof SocketException) && !(exc instanceof ProtocolException) && !(exc instanceof SSLException)) {
            if (exc instanceof InterruptedIOException) {
                i10 = 1;
            } else {
                i10 = 2;
            }
        } else {
            i10 = 0;
        }
        if (iVar != null) {
            String str3 = ((m) iVar.Q.f8083b).f8903h;
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 == 0) {
                i11 = 4;
            } else {
                i11 = 5;
            }
            if (i10 == 1) {
                str2 = "temporary";
            } else if (i10 == 0) {
                str2 = "connection";
            } else {
                str2 = "permanent";
            }
            f2.c.K(i11, y.d("Request failed due to a ", str2, " error: ", str, " "));
        }
        this.f4530a.handleFailure(i10, str);
    }
}
