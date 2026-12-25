package p2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends l {
    public final /* synthetic */ int S;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.S) {
            case 0:
                int i10 = this.R;
                this.R = i10 + 2;
                Object[] objArr = this.P;
                return new a(0, objArr[i10], objArr[i10 + 1]);
            case BuildConfig.VERSION_CODE /* 1 */:
                int i11 = this.R;
                this.R = i11 + 2;
                return this.P[i11];
            default:
                int i12 = this.R;
                this.R = i12 + 2;
                return this.P[i12 + 1];
        }
    }
}
