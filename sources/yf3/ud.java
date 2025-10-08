package yf3;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SavedHelloMsgReportStruct;
import com.tencent.mm.plugin.profile.ui.SayHiPictureUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.repairer.config.profile.RepairerConfigSayHiPictureEnable;
import com.tencent.mm.ui.base.MMLimitedClearEditTextWithPhoto;
import com.tencent.mm.ui.component.UIComponent;
import di5.a;
import java.util.LinkedList;
import java.util.List;
import wq4.dp3;
import wq4.q30;

/* loaded from: classes.dex */
public final class ud extends UIComponent {

    /* renamed from: d */
    public final oh5.g f435994d;

    /* renamed from: e */
    public final oh5.g f435995e;

    /* renamed from: f */
    public final oh5.g f435996f;

    /* renamed from: g */
    public final oh5.g f435997g;

    /* renamed from: h */
    public final oh5.g f435998h;

    /* renamed from: i */
    public final oh5.g f435999i;

    /* renamed from: m */
    public final oh5.g f436000m;

    /* renamed from: n */
    public final oh5.g f436001n;

    /* renamed from: o */
    public final oh5.g f436002o;

    /* renamed from: p */
    public final oh5.g f436003p;

    /* renamed from: q */
    public String f436004q;

    /* renamed from: r */
    public String f436005r;

    static {
        new ec(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f435994d = oh5.h.a(new bd(this));
        this.f435995e = oh5.h.a(new zc(this));
        this.f435996f = oh5.h.a(new kd(this));
        this.f435997g = oh5.h.a(new jc(this));
        this.f435998h = oh5.h.a(new ld(this));
        this.f435999i = oh5.h.a(new td(this));
        this.f436000m = oh5.h.a(new ad(this));
        this.f436001n = oh5.h.a(md.f435756d);
        this.f436002o = oh5.h.a(new nd(this));
        this.f436003p = oh5.h.a(new kc(this));
        this.f436005r = "";
    }

    public static final String B3(ud udVar) {
        udVar.getClass();
        pv0.o.h().getClass();
        com.tencent.mm.vfs.r7 r7Var = com.tencent.mm.vfs.q7.f199827a;
        com.tencent.mm.vfs.r6 r6VarI0 = vj0.b.i0("sayhi");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(r6VarI0.n());
        sb6.append("/");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "getSayHiPicTempPath(...)");
        return string;
    }

    public static final void C3(ud udVar, int i16, int i17) {
        udVar.getClass();
        SavedHelloMsgReportStruct savedHelloMsgReportStruct = new SavedHelloMsgReportStruct();
        savedHelloMsgReportStruct.f57233d = i16;
        savedHelloMsgReportStruct.f57234e = i17;
        savedHelloMsgReportStruct.k();
        savedHelloMsgReportStruct.o();
    }

    public final void D3(di5.l afterUpload) {
        kotlin.jvm.internal.o.g(afterUpload, "afterUpload");
        String str = this.f436004q;
        int i16 = (str == null || wk5.n0.K(str)) ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "checkUploadPicture() called with: localPath = " + str + " isSayHiPictureOpen:" + K3(), null);
        ah0.v.J(null, new ed(ph5.c1.k(new oh5.l("view_id", "friend_request_send_btn"), new oh5.l("add_username", getUsername()), new oh5.l("friend_request_id", (String) ((oh5.n) this.f436001n).getValue()), new oh5.l("friend_request_has_img", Integer.valueOf(i16 ^ 1)))));
        if (K3()) {
            if (!(str == null || wk5.n0.K(str))) {
                kotlinx.coroutines.l.d(androidx.lifecycle.z.a(getActivity()), kotlinx.coroutines.p1.f293214a, null, new ic(str, afterUpload, null), 2, null);
                return;
            }
        }
        afterUpload.invoke(null);
    }

    public final String E3(String str, a aVar) {
        if (!com.tencent.mm.vfs.w6.k(str)) {
            return null;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        String str2 = (String) aVar.invoke();
        if (!com.tencent.mm.sdk.platformtools.x.s(str, 1080, 1080, Bitmap.CompressFormat.JPEG, 80, str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SayHiPictureUIC", "createThumbNail big pic fail", null);
            return null;
        }
        if (iA == 0 || com.tencent.mm.sdk.platformtools.x.u0(str2, iA, Bitmap.CompressFormat.JPEG, 80, str2)) {
            return str2;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SayHiPictureUIC", "rotate big pic fail", null);
        return null;
    }

    public final MMLimitedClearEditTextWithPhoto F3() {
        return (MMLimitedClearEditTextWithPhoto) ((oh5.n) this.f435996f).getValue();
    }

    public final TextView G3() {
        return (TextView) ((oh5.n) this.f436002o).getValue();
    }

    public final boolean I3(dp3 dp3Var) {
        if (dp3Var == null) {
            return false;
        }
        LinkedList linkedList = dp3Var.f397477e;
        q30 q30Var = linkedList != null ? (q30) ph5.n0.X(linkedList) : null;
        if (q30Var == null) {
            return false;
        }
        String str = q30Var.f407969d;
        if (str == null || wk5.n0.K(str)) {
            return false;
        }
        String str2 = q30Var.f407970e;
        return !(str2 == null || wk5.n0.K(str2));
    }

    public final void J3(a onSpanClickCallback) {
        dp3 dp3Var;
        TextView textView;
        kotlin.jvm.internal.o.g(onSpanClickCallback, "onSpanClickCallback");
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_COMMON_SAY_HI_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        this.f436005r = strV;
        String strV2 = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_COMMON_SAY_HI_IMG_INFO_STRING_SYNC, "");
        if (TextUtils.isEmpty(strV2)) {
            dp3Var = null;
        } else {
            dp3 dp3Var2 = new dp3();
            try {
                dp3Var2.parseFrom(lq3.d.a(strV2, 0));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SayHiPictureUIC", th6, "parseImgInfo() err", new Object[0]);
            }
            dp3Var = dp3Var2;
        }
        boolean zI3 = I3(dp3Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "initCommonSayHi() called commonSayHiContent:%s hasPic:%s", Integer.valueOf(strV.length()), Boolean.valueOf(zI3));
        if ((!com.tencent.mm.sdk.platformtools.x8.K0(strV) || zI3) && (textView = (TextView) ((oh5.n) this.f436003p).getValue()) != null) {
            textView.setVisibility(0);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity activity = getActivity();
            String string = getActivity().getString(R.string.ho0, strV);
            String str = string != null ? string : "";
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str, textSize));
            androidx.lifecycle.q qVarA = androidx.lifecycle.z.a(getActivity());
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(qVarA, kotlinx.coroutines.internal.b0.f293133a, null, new qc(zI3, this, textView, strV, onSpanClickCallback, dp3Var, null), 2, null);
        }
    }

    public final boolean K3() {
        return ((Boolean) ((oh5.n) this.f436000m).getValue()).booleanValue();
    }

    public final void L3(String str) {
        if ((getActivity() instanceof SayHiWithSnsPermissionUI) || (getActivity() instanceof SayHiWithSnsPermissionUI3)) {
            String str2 = this.f436004q;
            ah0.v.J(null, new fd(ph5.c1.k(new oh5.l("view_id", "friend_request_usual_set"), new oh5.l("add_username", getUsername()), new oh5.l("friend_request_id", (String) ((oh5.n) this.f436001n).getValue()), new oh5.l("friend_request_has_img", Integer.valueOf(((str2 == null || wk5.n0.K(str2)) ? 1 : 0) ^ 1)))));
        }
        if (str == null) {
            str = "";
        }
        String str3 = this.f436004q;
        M3(str, str3 != null ? str3 : "");
    }

    public final void M3(String str, String str2) {
        boolean z16 = !TextUtils.isEmpty(str2) && com.tencent.mm.vfs.w6.k(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "setCommonSayHi() called with: commonSayHi = [" + str + "], pictureLocalPath = [" + str2 + "] hasPic:" + z16, null);
        if (G3() == null) {
            return;
        }
        G3().setVisibility(8);
        kotlinx.coroutines.l.d(getLifecycleScope(), kotlinx.coroutines.p1.f293214a, null, new jd(z16, str2, str, this, null), 2, null);
    }

    public final void N3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "showWithLocalPath() called with: localPath = " + str, null);
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        kotlinx.coroutines.l.d(androidx.lifecycle.w.a(getLifecycle()), kotlinx.coroutines.p1.f293214a, null, new sd(str, this, null), 2, null);
    }

    public final String getUsername() {
        return (String) ((oh5.n) this.f435999i).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        oh5.g gVar = this.f436003p;
        switch (i16) {
            case 101:
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                AppCompatActivity activity = getActivity();
                String strA = py2.a.a();
                ((i70.e) oVar).getClass();
                String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(activity, intent, strA);
                if (strB != null) {
                    N3(E3(strB, new cd(this)));
                    G3().setVisibility(0);
                    TextView textView = (TextView) ((oh5.n) gVar).getValue();
                    if (textView != null) {
                        textView.setVisibility(8);
                        break;
                    }
                }
                break;
            case 102:
                List stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("CropImage_OutputPath_List") : null;
                if (stringArrayListExtra == null) {
                    stringArrayListExtra = ph5.p0.f327427d;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "onResult selectImgList:" + stringArrayListExtra, null);
                if (!stringArrayListExtra.isEmpty()) {
                    Object obj = stringArrayListExtra.get(0);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    N3(E3((String) obj, new dd(this)));
                    G3().setVisibility(0);
                    TextView textView2 = (TextView) ((oh5.n) gVar).getValue();
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                        break;
                    }
                }
                break;
            case 103:
                if (intent != null ? intent.getBooleanExtra("response_delete", false) : false) {
                    F3().setShowAddPhotoLayout(true);
                    break;
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (!(getActivity() instanceof SayHiWithSnsPermissionUI) && !(getActivity() instanceof SayHiWithSnsPermissionUI3)) {
            if (getActivity() instanceof SayHiPictureUI) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "onCreate() called by SayHiPictureUI", null);
                F3().getAddPhotoLayout().setOnClickListener(new tc(this));
                F3().setShowAddPhotoLayoutChangeListener(new uc(this));
                G3().setOnClickListener(new vc(this));
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "onCreate() called by SayHiWithSnsPermissionUI", null);
        if (!((Boolean) ((oh5.n) this.f435994d).getValue()).booleanValue()) {
            ah0.v.J(null, new gc(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "onCreate() called isSayHiPictureEnable:" + (qy1.d.g().c(new RepairerConfigSayHiPictureEnable()) == 1) + " isOpenIm:" + ((Boolean) ((oh5.n) this.f435995e).getValue()).booleanValue(), null);
        if (K3()) {
            F3().getAddPhotoLayout().setOnClickListener(new wc(this));
            F3().setShowAddPhotoLayoutChangeListener(new xc(this));
        } else {
            F3().g();
        }
        G3().setOnClickListener(new yc(this));
    }
}
