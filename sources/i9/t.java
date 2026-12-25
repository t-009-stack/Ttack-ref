package i9;

import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements t6.p, u5.m {
    public final /* synthetic */ int P;
    public final String Q;

    public /* synthetic */ t(String str, int i10) {
        this.P = i10;
        this.Q = str;
    }

    @Override // t6.p
    public Object A() {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                throw new RuntimeException(this.Q);
            case Logger.VERBOSE /* 2 */:
                throw new RuntimeException(this.Q);
            default:
                throw new RuntimeException(this.Q);
        }
    }

    @Override // u5.m
    public boolean j(CharSequence charSequence, int i10, int i11, u5.s sVar) {
        if (TextUtils.equals(charSequence.subSequence(i10, i11), this.Q)) {
            sVar.f8722c = (sVar.f8722c & 3) | 4;
            return false;
        }
        return true;
    }

    public String toString() {
        switch (this.P) {
            case 0:
                return e2.a.k(new StringBuilder("<"), this.Q, '>');
            default:
                return super.toString();
        }
    }

    @Override // u5.m
    public Object d() {
        return this;
    }
}
