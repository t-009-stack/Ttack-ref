package cc;

import java.io.IOException;
import java.io.InputStream;
import org.maplibre.android.log.Logger;
import wb.h;
import wb.i;
import wb.j;
import wb.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements j, i {
    public final /* synthetic */ int P;
    public int Q;

    @Override // wb.i
    public boolean a() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return false;
            default:
                return true;
        }
    }

    @Override // wb.j
    public InputStream b(InputStream inputStream, wb.a aVar) {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return new h(inputStream, this.Q);
            default:
                return new l(inputStream, this.Q, aVar);
        }
    }

    @Override // wb.j
    public int c() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return 1;
            default:
                return (l.e(this.Q) / 1024) + 104;
        }
    }

    @Override // wb.i
    public boolean d() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return true;
            default:
                return false;
        }
    }

    @Override // wb.i
    public boolean e() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return false;
            default:
                return true;
        }
    }

    public c(byte[] bArr) {
        this.P = 2;
        if (bArr.length == 1) {
            this.Q = (bArr[0] & 255) + 1;
            return;
        }
        throw new IOException("Unsupported Delta filter properties");
    }

    public c(int i10) {
        this.P = 1;
        this.Q = i10;
    }
}
