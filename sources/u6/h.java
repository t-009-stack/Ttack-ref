package u6;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends z6.b {

    /* renamed from: i0, reason: collision with root package name */
    public static final g f8733i0 = new g();

    /* renamed from: j0, reason: collision with root package name */
    public static final Object f8734j0 = new Object();

    /* renamed from: e0, reason: collision with root package name */
    public Object[] f8735e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f8736f0;

    /* renamed from: g0, reason: collision with root package name */
    public String[] f8737g0;

    /* renamed from: h0, reason: collision with root package name */
    public int[] f8738h0;

    @Override // z6.b
    public final boolean A() {
        W(8);
        boolean asBoolean = ((JsonPrimitive) b0()).getAsBoolean();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return asBoolean;
    }

    @Override // z6.b
    public final double C() {
        int O = O();
        if (O != 7 && O != 6) {
            throw new IllegalStateException("Expected " + e2.a.v(7) + " but was " + e2.a.v(O) + Y());
        }
        double asDouble = ((JsonPrimitive) a0()).getAsDouble();
        if (!this.Q && (Double.isNaN(asDouble) || Double.isInfinite(asDouble))) {
            throw new IOException("JSON forbids NaN and infinities: " + asDouble);
        }
        b0();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return asDouble;
    }

    @Override // z6.b
    public final int E() {
        int O = O();
        if (O != 7 && O != 6) {
            throw new IllegalStateException("Expected " + e2.a.v(7) + " but was " + e2.a.v(O) + Y());
        }
        int asInt = ((JsonPrimitive) a0()).getAsInt();
        b0();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return asInt;
    }

    @Override // z6.b
    public final long G() {
        int O = O();
        if (O != 7 && O != 6) {
            throw new IllegalStateException("Expected " + e2.a.v(7) + " but was " + e2.a.v(O) + Y());
        }
        long asLong = ((JsonPrimitive) a0()).getAsLong();
        b0();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return asLong;
    }

    @Override // z6.b
    public final String I() {
        return Z(false);
    }

    @Override // z6.b
    public final void K() {
        W(9);
        b0();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // z6.b
    public final String M() {
        int O = O();
        if (O != 6 && O != 7) {
            throw new IllegalStateException("Expected " + e2.a.v(6) + " but was " + e2.a.v(O) + Y());
        }
        String asString = ((JsonPrimitive) b0()).getAsString();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return asString;
    }

    @Override // z6.b
    public final int O() {
        if (this.f8736f0 == 0) {
            return 10;
        }
        Object a02 = a0();
        if (a02 instanceof Iterator) {
            boolean z3 = this.f8735e0[this.f8736f0 - 2] instanceof JsonObject;
            Iterator it = (Iterator) a02;
            if (it.hasNext()) {
                if (z3) {
                    return 5;
                }
                c0(it.next());
                return O();
            }
            if (!z3) {
                return 2;
            }
            return 4;
        }
        if (a02 instanceof JsonObject) {
            return 3;
        }
        if (a02 instanceof JsonArray) {
            return 1;
        }
        if (a02 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) a02;
            if (jsonPrimitive.isString()) {
                return 6;
            }
            if (jsonPrimitive.isBoolean()) {
                return 8;
            }
            if (jsonPrimitive.isNumber()) {
                return 7;
            }
            throw new AssertionError();
        }
        if (a02 instanceof r6.o) {
            return 9;
        }
        if (a02 == f8734j0) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new IOException("Custom JsonElement subclass " + a02.getClass().getName() + " is not supported");
    }

    @Override // z6.b
    public final void U() {
        int h6 = y.h(O());
        if (h6 != 1) {
            if (h6 != 9) {
                if (h6 != 3) {
                    if (h6 != 4) {
                        b0();
                        int i10 = this.f8736f0;
                        if (i10 > 0) {
                            int[] iArr = this.f8738h0;
                            int i11 = i10 - 1;
                            iArr[i11] = iArr[i11] + 1;
                            return;
                        }
                        return;
                    }
                    Z(true);
                    return;
                }
                m();
                return;
            }
            return;
        }
        l();
    }

    public final void W(int i10) {
        if (O() == i10) {
            return;
        }
        throw new IllegalStateException("Expected " + e2.a.v(i10) + " but was " + e2.a.v(O()) + Y());
    }

    public final String X(boolean z3) {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = 0;
        while (true) {
            int i11 = this.f8736f0;
            if (i10 < i11) {
                Object[] objArr = this.f8735e0;
                Object obj = objArr[i10];
                if (obj instanceof JsonArray) {
                    i10++;
                    if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                        int i12 = this.f8738h0[i10];
                        if (z3 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                            i12--;
                        }
                        sb2.append('[');
                        sb2.append(i12);
                        sb2.append(']');
                    }
                } else if ((obj instanceof JsonObject) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                    sb2.append('.');
                    String str = this.f8737g0[i10];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
                i10++;
            } else {
                return sb2.toString();
            }
        }
    }

    public final String Y() {
        return " at path " + X(false);
    }

    public final String Z(boolean z3) {
        String str;
        W(5);
        Map.Entry entry = (Map.Entry) ((Iterator) a0()).next();
        String str2 = (String) entry.getKey();
        String[] strArr = this.f8737g0;
        int i10 = this.f8736f0 - 1;
        if (z3) {
            str = "<skipped>";
        } else {
            str = str2;
        }
        strArr[i10] = str;
        c0(entry.getValue());
        return str2;
    }

    public final Object a0() {
        return this.f8735e0[this.f8736f0 - 1];
    }

    public final Object b0() {
        Object[] objArr = this.f8735e0;
        int i10 = this.f8736f0 - 1;
        this.f8736f0 = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    @Override // z6.b
    public final void c() {
        W(1);
        c0(((JsonArray) a0()).iterator());
        this.f8738h0[this.f8736f0 - 1] = 0;
    }

    public final void c0(Object obj) {
        int i10 = this.f8736f0;
        Object[] objArr = this.f8735e0;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f8735e0 = Arrays.copyOf(objArr, i11);
            this.f8738h0 = Arrays.copyOf(this.f8738h0, i11);
            this.f8737g0 = (String[]) Arrays.copyOf(this.f8737g0, i11);
        }
        Object[] objArr2 = this.f8735e0;
        int i12 = this.f8736f0;
        this.f8736f0 = i12 + 1;
        objArr2[i12] = obj;
    }

    @Override // z6.b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f8735e0 = new Object[]{f8734j0};
        this.f8736f0 = 1;
    }

    @Override // z6.b
    public final void e() {
        W(3);
        c0(((JsonObject) a0()).entrySet().iterator());
    }

    @Override // z6.b
    public final void l() {
        W(2);
        b0();
        b0();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // z6.b
    public final void m() {
        W(4);
        this.f8737g0[this.f8736f0 - 1] = null;
        b0();
        b0();
        int i10 = this.f8736f0;
        if (i10 > 0) {
            int[] iArr = this.f8738h0;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // z6.b
    public final String o() {
        return X(false);
    }

    @Override // z6.b
    public final String toString() {
        return h.class.getSimpleName() + Y();
    }

    @Override // z6.b
    public final String u() {
        return X(true);
    }

    @Override // z6.b
    public final boolean v() {
        int O = O();
        if (O != 4 && O != 2 && O != 10) {
            return true;
        }
        return false;
    }
}
