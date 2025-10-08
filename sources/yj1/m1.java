package yj1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class m1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public static final m1 f437227d = new m1();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e16) {
            m2.e("BizFans.BizFansSettingUI", "showProgressDlg onCancel exp: %s ", e16.getLocalizedMessage());
        }
    }
}
