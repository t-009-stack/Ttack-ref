package xb;

import com.github.luben.zstd.BuildConfig;
import f2.h;
import java.security.MessageDigest;
import java.util.zip.CRC32;
import l5.a0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends a0 {
    public final /* synthetic */ int R;
    public final Object S;

    public a(int i10) {
        this.R = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.P = 32;
                this.Q = "SHA-256";
                this.S = MessageDigest.getInstance("SHA-256");
                return;
            default:
                this.S = new CRC32();
                this.P = 4;
                this.Q = "CRC32";
                return;
        }
    }

    @Override // l5.a0
    public final byte[] a() {
        switch (this.R) {
            case 0:
                byte[] bArr = new byte[4];
                CRC32 crc32 = (CRC32) this.S;
                h.n0(bArr, 0, (int) crc32.getValue());
                crc32.reset();
                return bArr;
            default:
                MessageDigest messageDigest = (MessageDigest) this.S;
                byte[] digest = messageDigest.digest();
                messageDigest.reset();
                return digest;
        }
    }

    @Override // l5.a0
    public final void f(byte[] bArr, int i10, int i11) {
        switch (this.R) {
            case 0:
                ((CRC32) this.S).update(bArr, i10, i11);
                return;
            default:
                ((MessageDigest) this.S).update(bArr, i10, i11);
                return;
        }
    }
}
