package k2;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 extends w2.z implements Parcelable, w2.n, z0, u2 {
    public static final Parcelable.Creator<h1> CREATOR = new d1(3);
    public n2 Q;

    public h1(long j7) {
        w2.f j9 = w2.l.j();
        n2 n2Var = new n2(j9.g(), j7);
        if (!(j9 instanceof w2.a)) {
            n2Var.f9124b = new n2(1, j7);
        }
        this.Q = n2Var;
    }

    @Override // w2.y
    public final w2.a0 a() {
        return this.Q;
    }

    @Override // w2.y
    public final w2.a0 c(w2.a0 a0Var, w2.a0 a0Var2, w2.a0 a0Var3) {
        if (((n2) a0Var2).f5615c == ((n2) a0Var3).f5615c) {
            return a0Var2;
        }
        return null;
    }

    @Override // w2.y
    public final void d(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord", a0Var);
        this.Q = (n2) a0Var;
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
        return Long.valueOf(h());
    }

    public final long h() {
        return ((n2) w2.l.t(this.Q, this)).f5615c;
    }

    public final void i(long j7) {
        w2.f j9;
        n2 n2Var = (n2) w2.l.h(this.Q);
        if (n2Var.f5615c != j7) {
            n2 n2Var2 = this.Q;
            synchronized (w2.l.f9156c) {
                j9 = w2.l.j();
                ((n2) w2.l.o(n2Var2, this, j9, n2Var)).f5615c = j7;
            }
            w2.l.n(j9, this);
        }
    }

    @Override // k2.z0
    public void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((n2) w2.l.h(this.Q)).f5615c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(h());
    }
}
