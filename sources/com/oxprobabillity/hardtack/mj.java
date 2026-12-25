package com.oxprobabillity.hardtack;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.github.luben.zstd.BuildConfig;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class mj implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;

    public /* synthetic */ mj(String str, String str2, int i10) {
        this.P = i10;
        this.Q = str;
        this.R = str2;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        String str = this.R;
        String str2 = this.Q;
        switch (i10) {
            case 0:
                return new gj(str2, str);
            case BuildConfig.VERSION_CODE /* 1 */:
                nm nmVar = nm.f1961a;
                if (nm.c()) {
                    Locale forLanguageTag = Locale.forLanguageTag(str2);
                    if (nm.d().isLanguageAvailable(forLanguageTag) >= 0) {
                        nm.d().setLanguage(forLanguageTag);
                    }
                    ((AudioManager) nm.f1965f.getValue()).requestAudioFocus((AudioFocusRequest) nm.f1966g.getValue());
                    nm.d().speak(str, 1, null, String.valueOf(str.hashCode()));
                }
                return a0Var;
            default:
                nm nmVar2 = nm.f1961a;
                nm.f();
                nm.e(str2, str);
                return a0Var;
        }
    }
}
