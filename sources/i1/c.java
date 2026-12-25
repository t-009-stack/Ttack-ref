package i1;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;
import s2.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c extends CancellationException {
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, int i10) {
        super(str);
        this.P = i10;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.P) {
            case 0:
                setStackTrace(d.f4555a);
                return this;
            case BuildConfig.VERSION_CODE /* 1 */:
                setStackTrace(i.f8473a);
                return this;
            default:
                setStackTrace(u3.b.f8669a);
                return this;
        }
    }
}
