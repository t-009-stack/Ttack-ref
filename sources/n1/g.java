package n1;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new Object();
    public final int P;

    public g(int i10) {
        this.P = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof g) && this.P == ((g) obj).P) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.P);
    }

    public final String toString() {
        return a1.a.o(new StringBuilder("DefaultLazyKey(index="), this.P, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.P);
    }
}
