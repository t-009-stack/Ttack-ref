package i1;

import android.os.Parcel;
import f3.s;
import u4.o;
import u4.p;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public Parcel f4554a;

    public long a() {
        int i10 = s.f3587h;
        long readLong = this.f4554a.readLong();
        long j7 = 63 & readLong;
        if (j7 < 16) {
            return readLong;
        }
        return (readLong & (-64)) | (j7 + 1);
    }

    public long b() {
        long j7;
        Parcel parcel = this.f4554a;
        byte readByte = parcel.readByte();
        if (readByte == 1) {
            j7 = 4294967296L;
        } else if (readByte == 2) {
            j7 = 8589934592L;
        } else {
            j7 = 0;
        }
        if (p.a(j7, 0L)) {
            return o.f8681c;
        }
        return f2.c.L(parcel.readFloat(), j7);
    }

    public void c(byte b10) {
        this.f4554a.writeByte(b10);
    }

    public void d(float f10) {
        this.f4554a.writeFloat(f10);
    }

    public void e(long j7) {
        long b10 = o.b(j7);
        byte b11 = 0;
        if (!p.a(b10, 0L)) {
            if (p.a(b10, 4294967296L)) {
                b11 = 1;
            } else if (p.a(b10, 8589934592L)) {
                b11 = 2;
            }
        }
        c(b11);
        if (!p.a(o.b(j7), 0L)) {
            d(o.c(j7));
        }
    }
}
