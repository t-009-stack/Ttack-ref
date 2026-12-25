package o8;

import java.io.File;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends b {

    /* renamed from: b, reason: collision with root package name */
    public boolean f7096b;

    /* renamed from: c, reason: collision with root package name */
    public File[] f7097c;

    /* renamed from: d, reason: collision with root package name */
    public int f7098d;

    @Override // o8.g
    public final File a() {
        boolean z3 = this.f7096b;
        File file = this.f7099a;
        if (!z3) {
            this.f7096b = true;
            return file;
        }
        File[] fileArr = this.f7097c;
        if (fileArr != null && this.f7098d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] listFiles = file.listFiles();
            this.f7097c = listFiles;
            if (listFiles == null || listFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.f7097c;
        s8.j.c(fileArr2);
        int i10 = this.f7098d;
        this.f7098d = i10 + 1;
        return fileArr2[i10];
    }
}
