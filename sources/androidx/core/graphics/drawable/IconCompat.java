package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f433k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    public Object f435b;

    /* renamed from: j, reason: collision with root package name */
    public String f442j;

    /* renamed from: a, reason: collision with root package name */
    public int f434a = -1;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f436c = null;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f437d = null;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f438f = 0;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f439g = null;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f440h = f433k;

    /* renamed from: i, reason: collision with root package name */
    public String f441i = null;

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.core.graphics.drawable.IconCompat, androidx.versionedparcelable.CustomVersionedParcelable] */
    public static IconCompat a(int i10) {
        if (i10 != 0) {
            ?? customVersionedParcelable = new CustomVersionedParcelable();
            customVersionedParcelable.f436c = null;
            customVersionedParcelable.f437d = null;
            customVersionedParcelable.f438f = 0;
            customVersionedParcelable.f439g = null;
            customVersionedParcelable.f440h = f433k;
            customVersionedParcelable.f441i = null;
            customVersionedParcelable.f434a = 2;
            customVersionedParcelable.e = i10;
            customVersionedParcelable.f435b = BuildConfig.FLAVOR;
            customVersionedParcelable.f442j = BuildConfig.FLAVOR;
            return customVersionedParcelable;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int b() {
        int i10 = this.f434a;
        if (i10 == -1) {
            return ((Icon) this.f435b).getResId();
        }
        if (i10 == 2) {
            return this.e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri c() {
        int i10 = this.f434a;
        if (i10 == -1) {
            return ((Icon) this.f435b).getUri();
        }
        if (i10 != 4 && i10 != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse((String) this.f435b);
    }

    public final String toString() {
        String str;
        if (this.f434a == -1) {
            return String.valueOf(this.f435b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f434a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                str = "BITMAP";
                break;
            case Logger.VERBOSE /* 2 */:
                str = "RESOURCE";
                break;
            case Logger.DEBUG /* 3 */:
                str = "DATA";
                break;
            case Logger.INFO /* 4 */:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f434a) {
            case BuildConfig.VERSION_CODE /* 1 */:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f435b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f435b).getHeight());
                break;
            case Logger.VERBOSE /* 2 */:
                sb2.append(" pkg=");
                sb2.append(this.f442j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(b())));
                break;
            case Logger.DEBUG /* 3 */:
                sb2.append(" len=");
                sb2.append(this.e);
                if (this.f438f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f438f);
                    break;
                }
                break;
            case Logger.INFO /* 4 */:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f435b);
                break;
        }
        if (this.f439g != null) {
            sb2.append(" tint=");
            sb2.append(this.f439g);
        }
        if (this.f440h != f433k) {
            sb2.append(" mode=");
            sb2.append(this.f440h);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
