package ha;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends e {

    /* renamed from: m, reason: collision with root package name */
    public final Socket f4523m;

    public t(Socket socket) {
        this.f4523m = socket;
    }

    @Override // ha.e
    public final void j() {
        Socket socket = this.f4523m;
        try {
            socket.close();
        } catch (AssertionError e) {
            if (f2.a.B(e)) {
                m.f4513a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                return;
            }
            throw e;
        } catch (Exception e10) {
            m.f4513a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e10);
        }
    }

    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
