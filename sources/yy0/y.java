package yy0;

import com.tencent.mm.platformtools.ExportFileUtil;

/* loaded from: classes6.dex */
public class y implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f440514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f440515b;

    public y(Runnable runnable, Runnable runnable2) {
        this.f440514a = runnable;
        this.f440515b = runnable2;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr[0] == 0) {
            ExportFileUtil.a(this.f440514a);
        } else {
            ExportFileUtil.a(this.f440515b);
        }
    }
}
