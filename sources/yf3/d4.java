package yf3;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.profile.ui.ContactSocialInfoUI;
import rz0.a;

/* loaded from: classes7.dex */
public class d4 implements tw4.c1 {

    /* renamed from: a */
    public final /* synthetic */ String[] f435478a;

    /* renamed from: b */
    public final /* synthetic */ ContactSocialInfoUI f435479b;

    public d4(ContactSocialInfoUI contactSocialInfoUI, String[] strArr) {
        this.f435479b = contactSocialInfoUI;
        this.f435478a = strArr;
    }

    @Override // tw4.c1
    public void l(int i16) {
        int iLastIndexOf;
        a aVar;
        ContactSocialInfoUI contactSocialInfoUI = this.f435479b;
        if (i16 == 0) {
            String str = contactSocialInfoUI.f144951h;
            if (str == null || str.length() == 0 || (iLastIndexOf = contactSocialInfoUI.f144951h.lastIndexOf(32) + 1) <= 0) {
                return;
            }
            contactSocialInfoUI.M6(contactSocialInfoUI.f144951h.substring(iLastIndexOf));
            return;
        }
        if (i16 == 1) {
            String str2 = contactSocialInfoUI.f144951h;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            String strSubstring = contactSocialInfoUI.f144951h.substring(0, contactSocialInfoUI.f144951h.lastIndexOf(32));
            if (strSubstring == null || strSubstring.length() == 0) {
                return;
            }
            nt0.b2.n0(contactSocialInfoUI.f144949f, strSubstring.trim());
            return;
        }
        if (i16 == 2) {
            String[] strArr = this.f435478a;
            if (strArr == null || strArr.length <= 2 || (aVar = contactSocialInfoUI.f144950g) == null || contactSocialInfoUI.f144949f == null) {
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(aVar.f350861p)) {
                String strH1 = contactSocialInfoUI.f144949f.h1();
                String str3 = contactSocialInfoUI.f144950g.f350861p;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strH1) || com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    co.a.makeText(contactSocialInfoUI.getContext(), contactSocialInfoUI.getContext().getString(R.string.bgr), 0).show();
                    return;
                }
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                Bitmap bitmapJ = com.tencent.mm.modelavatar.b1.da().j(strH1);
                if (bitmapJ == null) {
                    co.a.makeText(contactSocialInfoUI.getContext(), contactSocialInfoUI.getContext().getString(R.string.bgs), 0).show();
                    com.tencent.mm.modelavatar.l0 l0Var = new com.tencent.mm.modelavatar.l0();
                    l0Var.a(strH1, new e4(contactSocialInfoUI, l0Var, strH1, str3));
                    return;
                } else if (contactSocialInfoUI.O6(str3, bitmapJ)) {
                    co.a.makeText(contactSocialInfoUI.getContext(), contactSocialInfoUI.getContext().getString(R.string.bgt), 0).show();
                    return;
                } else {
                    co.a.makeText(contactSocialInfoUI.getContext(), contactSocialInfoUI.getContext().getString(R.string.bgr), 0).show();
                    return;
                }
            }
        } else if (i16 != 3) {
            return;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("fromScene", 2);
        intent.putExtra("reportArgs", bundle);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
        Bundle bundleExtra = intent.getBundleExtra("reportArgs");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11621, Integer.valueOf(bundleExtra != null ? bundleExtra.getInt("fromScene") : 0), 0);
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoR = com.tencent.mm.plugin.downloader.model.r0.i().r("http://dianhua.qq.com/cgi-bin/cloudgrptemplate?t=dianhuaben_download&channel=100008");
        if (fileDownloadTaskInfoR == null || fileDownloadTaskInfoR.f91602f != 3) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPhoneBookHelper", "weixin phonebook already download successfully, install directly", null);
        if (com.tencent.mm.vfs.w6.k(fileDownloadTaskInfoR.f91603g)) {
            com.tencent.mm.pluginsdk.model.app.o1.d(contactSocialInfoUI, fileDownloadTaskInfoR.f91603g, null, false);
        }
    }
}
