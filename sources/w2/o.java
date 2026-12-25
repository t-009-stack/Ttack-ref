package w2;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import m.a1;
import m.m1;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9164a;

    public /* synthetic */ o(int i10) {
        this.f9164a = i10;
    }

    public static p a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = o.class.getClassLoader();
        }
        int readInt = parcel.readInt();
        if (readInt == 0) {
            return new p();
        }
        o2.f e = o2.i.Q.e();
        for (int i10 = 0; i10 < readInt; i10++) {
            e.add(parcel.readValue(classLoader));
        }
        return new p(e.c());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f9164a) {
            case 0:
                return a(parcel, null);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new a1(parcel, null);
            case Logger.VERBOSE /* 2 */:
                return new m1(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return t5.b.Q;
                }
                throw new IllegalStateException("superState must be null");
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f9164a) {
            case 0:
                return new p[i10];
            case BuildConfig.VERSION_CODE /* 1 */:
                return new a1[i10];
            case Logger.VERBOSE /* 2 */:
                return new m1[i10];
            default:
                return new t5.b[i10];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f9164a) {
            case 0:
                return a(parcel, classLoader);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new a1(parcel, classLoader);
            case Logger.VERBOSE /* 2 */:
                return new m1(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return t5.b.Q;
                }
                throw new IllegalStateException("superState must be null");
        }
    }
}
