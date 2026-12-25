package s1;

import android.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 {
    public static final /* synthetic */ u0[] Q;
    public final Object P;

    static {
        u0[] u0VarArr = {new u0("Cut", 0, v1.e.f8989a, R.string.cut, R.attr.actionModeCutDrawable), new u0("Copy", 1, v1.e.f8990b, R.string.copy, R.attr.actionModeCopyDrawable), new u0("Paste", 2, v1.e.f8991c, R.string.paste, R.attr.actionModePasteDrawable), new u0("SelectAll", 3, v1.e.f8992d, R.string.selectAll, R.attr.actionModeSelectAllDrawable), new u0("Autofill", 4, v1.e.e, R.string.autofill, 0)};
        Q = u0VarArr;
        f2.e.t(u0VarArr);
    }

    public u0(String str, int i10, Object obj, int i11, int i12) {
        this.P = obj;
    }

    public static u0 valueOf(String str) {
        return (u0) Enum.valueOf(u0.class, str);
    }

    public static u0[] values() {
        return (u0[]) Q.clone();
    }
}
