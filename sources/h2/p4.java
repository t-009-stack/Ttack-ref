package h2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class p4 extends s8.p implements y8.c {
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p4(int i10, int i11, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i10);
        this.W = i11;
    }

    @Override // r8.a
    public final Object a() {
        return get();
    }

    @Override // s8.c
    public final y8.a d() {
        s8.u.f8510a.getClass();
        return this;
    }

    @Override // y8.c
    public final Object get() {
        switch (this.W) {
            case 0:
                return ((k2.u2) this.Q).getValue();
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((k2.u2) this.Q).getValue();
            case Logger.VERBOSE /* 2 */:
                return this.Q.getClass().getSimpleName();
            case Logger.DEBUG /* 3 */:
                return ((k2.u2) this.Q).getValue();
            case Logger.INFO /* 4 */:
                return ((k2.u2) this.Q).getValue();
            default:
                return ((k2.u2) this.Q).getValue();
        }
    }
}
