package k2;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 extends w2.z implements Parcelable, w2.n, z0, u2 {
    public static final Parcelable.Creator<g1> CREATOR = new d1(2);
    public m2 Q;

    public g1(int i10) {
        w2.f j7 = w2.l.j();
        m2 m2Var = new m2(j7.g(), i10);
        if (!(j7 instanceof w2.a)) {
            m2Var.f9124b = new m2(1, i10);
        }
        this.Q = m2Var;
    }

    @Override // w2.y
    public final w2.a0 a() {
        return this.Q;
    }

    @Override // w2.y
    public final w2.a0 c(w2.a0 a0Var, w2.a0 a0Var2, w2.a0 a0Var3) {
        if (((m2) a0Var2).f5608c == ((m2) a0Var3).f5608c) {
            return a0Var2;
        }
        return null;
    }

    @Override // w2.y
    public final void d(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord", a0Var);
        this.Q = (m2) a0Var;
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
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((m2) w2.l.t(this.Q, this)).f5608c;
    }

    public final void i(int i10) {
        w2.f j7;
        m2 m2Var = (m2) w2.l.h(this.Q);
        if (m2Var.f5608c != i10) {
            m2 m2Var2 = this.Q;
            synchronized (w2.l.f9156c) {
                j7 = w2.l.j();
                ((m2) w2.l.o(m2Var2, this, j7, m2Var)).f5608c = i10;
            }
            w2.l.n(j7, this);
        }
    }

    @Override // k2.z0
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((m2) w2.l.h(this.Q)).f5608c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(h());
    }
}
