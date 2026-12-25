package k2;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 extends w2.z implements Parcelable, w2.n, z0, u2 {
    public static final Parcelable.Creator<e1> CREATOR = new d1(0);
    public k2 Q;

    public e1(double d10) {
        w2.f j7 = w2.l.j();
        k2 k2Var = new k2(d10, j7.g());
        if (!(j7 instanceof w2.a)) {
            k2Var.f9124b = new k2(d10, 1);
        }
        this.Q = k2Var;
    }

    @Override // w2.y
    public final w2.a0 a() {
        return this.Q;
    }

    @Override // w2.y
    public final w2.a0 c(w2.a0 a0Var, w2.a0 a0Var2, w2.a0 a0Var3) {
        if (((k2) a0Var2).f5591c == ((k2) a0Var3).f5591c) {
            return a0Var2;
        }
        return null;
    }

    @Override // w2.y
    public final void d(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord", a0Var);
        this.Q = (k2) a0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // w2.n
    public final p2 e() {
        return f.V;
    }

    @Override // k2.u2
    public Object getValue() {
        return Double.valueOf(h());
    }

    public final double h() {
        return ((k2) w2.l.t(this.Q, this)).f5591c;
    }

    public final void i(double d10) {
        w2.f j7;
        k2 k2Var = (k2) w2.l.h(this.Q);
        if (k2Var.f5591c == d10) {
            return;
        }
        k2 k2Var2 = this.Q;
        synchronized (w2.l.f9156c) {
            j7 = w2.l.j();
            ((k2) w2.l.o(k2Var2, this, j7, k2Var)).f5591c = d10;
        }
        w2.l.n(j7, this);
    }

    @Override // k2.z0
    public void setValue(Object obj) {
        i(((Number) obj).doubleValue());
    }

    public final String toString() {
        return "MutableDoubleState(value=" + ((k2) w2.l.h(this.Q)).f5591c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeDouble(h());
    }
}
