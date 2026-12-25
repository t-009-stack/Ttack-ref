package o8;

import java.io.File;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends b {

    /* renamed from: b, reason: collision with root package name */
    public boolean f7092b;

    /* renamed from: c, reason: collision with root package name */
    public File[] f7093c;

    /* renamed from: d, reason: collision with root package name */
    public int f7094d;
    public boolean e;

    @Override // o8.g
    public final File a() {
        boolean z3 = this.e;
        File file = this.f7099a;
        if (!z3 && this.f7093c == null) {
            File[] listFiles = file.listFiles();
            this.f7093c = listFiles;
            if (listFiles == null) {
                this.e = true;
            }
        }
        File[] fileArr = this.f7093c;
        if (fileArr != null && this.f7094d < fileArr.length) {
            s8.j.c(fileArr);
            int i10 = this.f7094d;
            this.f7094d = i10 + 1;
            return fileArr[i10];
        }
        if (!this.f7092b) {
            this.f7092b = true;
            return file;
        }
        return null;
    }
}
