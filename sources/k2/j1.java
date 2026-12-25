package k2;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 extends w2.z implements Parcelable, w2.n {
    public static final Parcelable.Creator<j1> CREATOR = new Object();
    public final p2 Q;
    public o2 R;

    public j1(Object obj, p2 p2Var) {
        this.Q = p2Var;
        w2.f j7 = w2.l.j();
        o2 o2Var = new o2(j7.g(), obj);
        if (!(j7 instanceof w2.a)) {
            o2Var.f9124b = new o2(1, obj);
        }
        this.R = o2Var;
    }

    @Override // w2.y
    public final w2.a0 a() {
        return this.R;
    }

    @Override // w2.y
    public final w2.a0 c(w2.a0 a0Var, w2.a0 a0Var2, w2.a0 a0Var3) {
        if (this.Q.a(((o2) a0Var2).f5618c, ((o2) a0Var3).f5618c)) {
            return a0Var2;
        }
        return null;
    }

    @Override // w2.y
    public final void d(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>", a0Var);
        this.R = (o2) a0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // w2.n
    public final p2 e() {
        return this.Q;
    }

    @Override // k2.u2
    public final Object getValue() {
        return ((o2) w2.l.t(this.R, this)).f5618c;
    }

    @Override // k2.z0
    public final void setValue(Object obj) {
        w2.f j7;
        o2 o2Var = (o2) w2.l.h(this.R);
        if (!this.Q.a(o2Var.f5618c, obj)) {
            o2 o2Var2 = this.R;
            synchronized (w2.l.f9156c) {
                j7 = w2.l.j();
                ((o2) w2.l.o(o2Var2, this, j7, o2Var)).f5618c = obj;
            }
            w2.l.n(j7, this);
        }
    }

    public final String toString() {
        return "MutableState(value=" + ((o2) w2.l.h(this.R)).f5618c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11;
        parcel.writeValue(getValue());
        f fVar = f.S;
        p2 p2Var = this.Q;
        if (s8.j.b(p2Var, fVar)) {
            i11 = 0;
        } else if (s8.j.b(p2Var, f.V)) {
            i11 = 1;
        } else if (s8.j.b(p2Var, f.T)) {
            i11 = 2;
        } else {
            throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
        }
        parcel.writeInt(i11);
    }
}
