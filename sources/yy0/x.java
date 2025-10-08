package yy0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class x implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f4.a f440510a;

    public x(f4.a aVar) {
        this.f440510a = aVar;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        int i17 = iArr[0];
        f4.a aVar = this.f440510a;
        if (i17 == 0) {
            m2.j("MicroMsg.ExportFileUtil", "[+] onPermissionGranted", null);
            aVar.accept(Boolean.TRUE);
        } else {
            m2.j("MicroMsg.ExportFileUtil", "[-] onPermissionGranted", null);
            aVar.accept(Boolean.FALSE);
        }
    }
}
