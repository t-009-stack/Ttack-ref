package r5;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import m.d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7960a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7961b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f9.c cVar, Handler handler) {
        super(handler);
        this.f7961b = cVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f7960a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z3, Uri uri) {
        switch (this.f7960a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                ((f9.c) this.f7961b).r(a0.f1343a);
                return;
            default:
                super.onChange(z3, uri);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d1 d1Var) {
        super(new Handler());
        this.f7961b = d1Var;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z3) {
        Cursor cursor;
        switch (this.f7960a) {
            case 0:
                d1 d1Var = (d1) this.f7961b;
                if (!d1Var.Q || (cursor = d1Var.R) == null || cursor.isClosed()) {
                    return;
                }
                d1Var.P = d1Var.R.requery();
                return;
            default:
                super.onChange(z3);
                return;
        }
    }
}
