package c2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k Q;

    public /* synthetic */ j(k kVar, int i10) {
        this.P = i10;
        this.Q = kVar;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        k kVar = this.Q;
        switch (i10) {
            case 0:
                return kVar.S.f1256a;
            case BuildConfig.VERSION_CODE /* 1 */:
                return kVar.S.f1257b;
            default:
                return kVar.S.f1256a;
        }
    }
}
