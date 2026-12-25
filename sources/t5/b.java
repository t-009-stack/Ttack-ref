package t5;

import android.os.Parcel;
import android.os.Parcelable;
import w2.o;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b implements Parcelable {
    public final Parcelable P;
    public static final a Q = new b();
    public static final Parcelable.Creator<b> CREATOR = new o(3);

    public b() {
        this.P = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.P, i10);
    }

    public b(Parcelable parcelable) {
        if (parcelable != null) {
            this.P = parcelable == Q ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.P = readParcelable == null ? Q : readParcelable;
    }
}
