package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import java.nio.charset.Charset;
import m6.a;
import m6.b;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i10 = iconCompat.f434a;
        if (aVar.e(1)) {
            i10 = ((b) aVar).e.readInt();
        }
        iconCompat.f434a = i10;
        byte[] bArr = iconCompat.f436c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f436c = bArr;
        iconCompat.f437d = aVar.f(iconCompat.f437d, 3);
        int i11 = iconCompat.e;
        if (aVar.e(4)) {
            i11 = ((b) aVar).e.readInt();
        }
        iconCompat.e = i11;
        int i12 = iconCompat.f438f;
        if (aVar.e(5)) {
            i12 = ((b) aVar).e.readInt();
        }
        iconCompat.f438f = i12;
        iconCompat.f439g = (ColorStateList) aVar.f(iconCompat.f439g, 6);
        String str = iconCompat.f441i;
        if (aVar.e(7)) {
            str = ((b) aVar).e.readString();
        }
        iconCompat.f441i = str;
        String str2 = iconCompat.f442j;
        if (aVar.e(8)) {
            str2 = ((b) aVar).e.readString();
        }
        iconCompat.f442j = str2;
        iconCompat.f440h = PorterDuff.Mode.valueOf(iconCompat.f441i);
        switch (iconCompat.f434a) {
            case -1:
                Parcelable parcelable = iconCompat.f437d;
                if (parcelable != null) {
                    iconCompat.f435b = parcelable;
                    return iconCompat;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return iconCompat;
            case BuildConfig.VERSION_CODE /* 1 */:
            case 5:
                Parcelable parcelable2 = iconCompat.f437d;
                if (parcelable2 != null) {
                    iconCompat.f435b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f436c;
                iconCompat.f435b = bArr3;
                iconCompat.f434a = 3;
                iconCompat.e = 0;
                iconCompat.f438f = bArr3.length;
                return iconCompat;
            case Logger.VERBOSE /* 2 */:
            case Logger.INFO /* 4 */:
            case 6:
                String str3 = new String(iconCompat.f436c, Charset.forName("UTF-16"));
                iconCompat.f435b = str3;
                if (iconCompat.f434a == 2 && iconCompat.f442j == null) {
                    iconCompat.f442j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case Logger.DEBUG /* 3 */:
                iconCompat.f435b = iconCompat.f436c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f441i = iconCompat.f440h.name();
        switch (iconCompat.f434a) {
            case -1:
                iconCompat.f437d = (Parcelable) iconCompat.f435b;
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
            case 5:
                iconCompat.f437d = (Parcelable) iconCompat.f435b;
                break;
            case Logger.VERBOSE /* 2 */:
                iconCompat.f436c = ((String) iconCompat.f435b).getBytes(Charset.forName("UTF-16"));
                break;
            case Logger.DEBUG /* 3 */:
                iconCompat.f436c = (byte[]) iconCompat.f435b;
                break;
            case Logger.INFO /* 4 */:
            case 6:
                iconCompat.f436c = iconCompat.f435b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i10 = iconCompat.f434a;
        if (-1 != i10) {
            aVar.h(1);
            ((b) aVar).e.writeInt(i10);
        }
        byte[] bArr = iconCompat.f436c;
        if (bArr != null) {
            aVar.h(2);
            Parcel parcel = ((b) aVar).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f437d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).e.writeParcelable(parcelable, 0);
        }
        int i11 = iconCompat.e;
        if (i11 != 0) {
            aVar.h(4);
            ((b) aVar).e.writeInt(i11);
        }
        int i12 = iconCompat.f438f;
        if (i12 != 0) {
            aVar.h(5);
            ((b) aVar).e.writeInt(i12);
        }
        ColorStateList colorStateList = iconCompat.f439g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f441i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).e.writeString(str);
        }
        String str2 = iconCompat.f442j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).e.writeString(str2);
        }
    }
}
