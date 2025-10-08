package yf3;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.contact.a;
import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.cw4;
import wq4.dw4;

/* loaded from: classes.dex */
public final class qb extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public ProfileEditPhoneNumberView f435866d;

    /* renamed from: e, reason: collision with root package name */
    public FlowLayout f435867e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f435868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final boolean B3(String phone) {
        kotlin.jvm.internal.o.g(phone, "phone");
        ProfileEditPhoneNumberView profileEditPhoneNumberView = this.f435866d;
        if (profileEditPhoneNumberView == null) {
            kotlin.jvm.internal.o.o("editPhoneNumberView");
            throw null;
        }
        if (!profileEditPhoneNumberView.f()) {
            return false;
        }
        ProfileEditPhoneNumberView profileEditPhoneNumberView2 = this.f435866d;
        if (profileEditPhoneNumberView2 != null) {
            profileEditPhoneNumberView2.c(phone, false, false);
            return true;
        }
        kotlin.jvm.internal.o.o("editPhoneNumberView");
        throw null;
    }

    public final void C3(com.tencent.mm.storage.d3 d3Var) {
        ArrayList arrayListD3 = D3();
        if (d3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(d3Var.h1()) || arrayListD3.size() == 0) {
            return;
        }
        String strH1 = d3Var.h1();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListD3.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (ti1.e.c(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiAddPhoneUIC", "no phone after check", null);
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strH1, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0 || !d3VarN.u2()) {
            return;
        }
        String strA = a.a(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiAddPhoneUIC", "[dealModPhoneNumberList] username:%s %s", strH1, strA);
        d3Var.b3(strA);
        a.d(d3Var);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().l0(d3Var);
    }

    public final ArrayList D3() {
        ProfileEditPhoneNumberView profileEditPhoneNumberView = this.f435866d;
        if (profileEditPhoneNumberView != null) {
            ArrayList<String> phoneNumberList = profileEditPhoneNumberView.getPhoneNumberList();
            return phoneNumberList == null ? new ArrayList() : phoneNumberList;
        }
        kotlin.jvm.internal.o.o("editPhoneNumberView");
        throw null;
    }

    public final dw4 E3() {
        dw4 dw4Var = new dw4();
        Iterator it = D3().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (ti1.e.c(str)) {
                cw4 cw4Var = new cw4();
                cw4Var.f396837d = str;
                dw4Var.f397710e.add(cw4Var);
            }
        }
        dw4Var.f397709d = dw4Var.f397710e.size();
        return dw4Var;
    }

    public final void F3() {
        View viewFindViewById = findViewById(R.id.f42340jp2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f435866d = (ProfileEditPhoneNumberView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tmd);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f435867e = (FlowLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.jcz);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f435868f = (TextView) viewFindViewById3;
        ProfileEditPhoneNumberView profileEditPhoneNumberView = this.f435866d;
        if (profileEditPhoneNumberView != null) {
            profileEditPhoneNumberView.f179517m = new pb(this);
        } else {
            kotlin.jvm.internal.o.o("editPhoneNumberView");
            throw null;
        }
    }

    public final void G3(String str, String str2) {
        oh5.f0 f0Var;
        int i16;
        View viewFindViewById = findViewById(R.id.tha);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiAddPhoneUIC", "showAddPhoneWidget", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/SayHiAddPhoneUIC", "showAddPhoneWidget", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i17 = 1;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN != null) {
            ProfileEditPhoneNumberView profileEditPhoneNumberView = this.f435866d;
            if (profileEditPhoneNumberView == null) {
                kotlin.jvm.internal.o.o("editPhoneNumberView");
                throw null;
            }
            profileEditPhoneNumberView.f179525d = d3VarN;
            String str3 = d3VarN.f248423x1;
            profileEditPhoneNumberView.f179512e = str2;
            profileEditPhoneNumberView.f179513f = str3;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                i16 = 0;
            } else {
                profileEditPhoneNumberView.b(profileEditPhoneNumberView.f179512e, true, false);
                i16 = 1;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(profileEditPhoneNumberView.f179513f)) {
                String[] strArrC = a.c(profileEditPhoneNumberView.f179525d, profileEditPhoneNumberView.f179513f);
                profileEditPhoneNumberView.f179514g = strArrC;
                if (strArrC != null) {
                    int i18 = i16;
                    while (true) {
                        String[] strArr = profileEditPhoneNumberView.f179514g;
                        if (i18 >= strArr.length + i16) {
                            break;
                        }
                        profileEditPhoneNumberView.b(strArr[i18 - i16].trim(), false, false);
                        i18++;
                    }
                    i16 = i18;
                }
            }
            if (i16 < 5) {
                profileEditPhoneNumberView.g();
            } else {
                profileEditPhoneNumberView.d();
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ProfileEditPhoneNumberView profileEditPhoneNumberView2 = this.f435866d;
            if (profileEditPhoneNumberView2 == null) {
                kotlin.jvm.internal.o.o("editPhoneNumberView");
                throw null;
            }
            profileEditPhoneNumberView2.f179512e = str2;
            profileEditPhoneNumberView2.f179513f = "";
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                i17 = 0;
            } else {
                profileEditPhoneNumberView2.b(profileEditPhoneNumberView2.f179512e, true, false);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(profileEditPhoneNumberView2.f179513f)) {
                String[] strArrC2 = a.c(profileEditPhoneNumberView2.f179525d, profileEditPhoneNumberView2.f179513f);
                profileEditPhoneNumberView2.f179514g = strArrC2;
                if (strArrC2 != null) {
                    int i19 = i17;
                    while (true) {
                        String[] strArr2 = profileEditPhoneNumberView2.f179514g;
                        if (i19 >= strArr2.length + i17) {
                            break;
                        }
                        profileEditPhoneNumberView2.b(strArr2[i19 - i17].trim(), false, false);
                        i19++;
                    }
                    i17 = i19;
                }
            }
            if (i17 < 5) {
                profileEditPhoneNumberView2.g();
            } else {
                profileEditPhoneNumberView2.d();
            }
        }
    }
}
