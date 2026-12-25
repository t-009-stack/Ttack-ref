package g;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.oxprobabillity.hardtack.MainActivity;
import d8.c0;
import d8.l;
import d8.o;
import d8.v;
import d8.w;
import f2.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends e {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3744g;

    public /* synthetic */ b(int i10) {
        this.f3744g = i10;
    }

    @Override // f2.e
    public final a D(MainActivity mainActivity, Object obj) {
        boolean z3;
        int checkPermission;
        switch (this.f3744g) {
            case 0:
                j.f("input", (String[]) obj);
                return null;
            default:
                String[] strArr = (String[]) obj;
                j.f("input", strArr);
                if (strArr.length == 0) {
                    return new a(w.P);
                }
                int length = strArr.length;
                int i10 = 0;
                while (true) {
                    z3 = true;
                    if (i10 < length) {
                        String str = strArr[i10];
                        if (str != null) {
                            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                                if (new b5.e(mainActivity).f824a.areNotificationsEnabled()) {
                                    checkPermission = 0;
                                } else {
                                    checkPermission = -1;
                                }
                            } else {
                                checkPermission = mainActivity.checkPermission(str, Process.myPid(), Process.myUid());
                            }
                            if (checkPermission != 0) {
                                z3 = false;
                            }
                            if (!z3) {
                                z3 = false;
                            } else {
                                i10++;
                            }
                        } else {
                            throw new NullPointerException("permission must be non-null");
                        }
                    }
                }
                if (z3) {
                    int G = c0.G(strArr.length);
                    if (G < 16) {
                        G = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(G);
                    for (String str2 : strArr) {
                        linkedHashMap.put(str2, Boolean.TRUE);
                    }
                    return new a(linkedHashMap);
                }
                return null;
        }
    }

    @Override // f2.e
    public final Object K(Intent intent, int i10) {
        boolean z3;
        switch (this.f3744g) {
            case 0:
                if (i10 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Uri data = intent.getData();
                    if (data != null) {
                        linkedHashSet.add(data);
                    }
                    ClipData clipData = intent.getClipData();
                    if (clipData != null || !linkedHashSet.isEmpty()) {
                        if (clipData != null) {
                            int itemCount = clipData.getItemCount();
                            for (int i11 = 0; i11 < itemCount; i11++) {
                                Uri uri = clipData.getItemAt(i11).getUri();
                                if (uri != null) {
                                    linkedHashSet.add(uri);
                                }
                            }
                        }
                        return new ArrayList(linkedHashSet);
                    }
                }
                return v.P;
            default:
                if (i10 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i12 : intArrayExtra) {
                            if (i12 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            arrayList.add(Boolean.valueOf(z3));
                        }
                        return c0.O(o.L0(l.f0(stringArrayExtra), arrayList));
                    }
                }
                return w.P;
        }
    }

    @Override // f2.e
    public final Intent q(MainActivity mainActivity, Object obj) {
        switch (this.f3744g) {
            case 0:
                String[] strArr = (String[]) obj;
                j.f("input", strArr);
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
                j.e("setType(...)", type);
                return type;
            default:
                String[] strArr2 = (String[]) obj;
                j.f("input", strArr2);
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr2);
                j.e("putExtra(...)", putExtra);
                return putExtra;
        }
    }
}
