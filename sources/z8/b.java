package z8;

import com.github.luben.zstd.BuildConfig;
import d8.b0;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements h, c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10701a;

    /* renamed from: b, reason: collision with root package name */
    public final h f10702b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10703c;

    public b(h hVar, int i10, int i11) {
        this.f10701a = i11;
        switch (i11) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f10702b = hVar;
                this.f10703c = i10;
                if (i10 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
            default:
                s8.j.f("sequence", hVar);
                this.f10702b = hVar;
                this.f10703c = i10;
                if (i10 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
        }
    }

    @Override // z8.c
    public final h a(int i10) {
        switch (this.f10701a) {
            case 0:
                int i11 = this.f10703c;
                int i12 = i11 + i10;
                if (i12 < 0) {
                    return new b(this, i10, 1);
                }
                return new n(this.f10702b, i11, i12);
            default:
                if (i10 < this.f10703c) {
                    return new b(this.f10702b, i10, 1);
                }
                return this;
        }
    }

    @Override // z8.c
    public final h b(int i10) {
        switch (this.f10701a) {
            case 0:
                int i11 = this.f10703c + i10;
                if (i11 < 0) {
                    return new b(this, i10, 0);
                }
                return new b(this.f10702b, i11, 0);
            default:
                int i12 = this.f10703c;
                if (i10 >= i12) {
                    return d.f10704a;
                }
                return new n(this.f10702b, i10, i12);
        }
    }

    @Override // z8.h
    public final Iterator iterator() {
        switch (this.f10701a) {
            case 0:
                return new b0(this);
            default:
                return new b0(this, (byte) 0);
        }
    }
}
