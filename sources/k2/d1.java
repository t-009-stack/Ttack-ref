package k2;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5548a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f5548a) {
            case 0:
                return new e1(parcel.readDouble());
            case BuildConfig.VERSION_CODE /* 1 */:
                return new f1(parcel.readFloat());
            case Logger.VERBOSE /* 2 */:
                return new g1(parcel.readInt());
            default:
                return new h1(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f5548a) {
            case 0:
                return new e1[i10];
            case BuildConfig.VERSION_CODE /* 1 */:
                return new f1[i10];
            case Logger.VERBOSE /* 2 */:
                return new g1[i10];
            default:
                return new h1[i10];
        }
    }
}
