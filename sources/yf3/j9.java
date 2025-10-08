package yf3;

import android.database.Cursor;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nh5.a;

/* loaded from: classes7.dex */
public class j9 extends a9 {

    /* renamed from: f */
    public final /* synthetic */ NormalUserFooterPreference f435664f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(NormalUserFooterPreference normalUserFooterPreference) {
        super(normalUserFooterPreference);
        this.f435664f = normalUserFooterPreference;
    }

    @Override // yf3.a9
    public void f() {
        boolean z16;
        NormalUserFooterPreference normalUserFooterPreference = this.f435664f;
        a.g(null, !nt0.b2.B(normalUserFooterPreference.K.h1()));
        View view = normalUserFooterPreference.f144964p0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = normalUserFooterPreference.f144967r1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (normalUserFooterPreference.U) {
            normalUserFooterPreference.f144975y0.setOnClickListener(new e9(this));
            if (normalUserFooterPreference.K.u2()) {
                normalUserFooterPreference.f144975y0.setVisibility(0);
            } else {
                normalUserFooterPreference.f144975y0.setVisibility(8);
            }
            normalUserFooterPreference.f144970u1.setVisibility(8);
            normalUserFooterPreference.f144971v1.setVisibility(8);
            normalUserFooterPreference.f144976y1.setVisibility(8);
            normalUserFooterPreference.f144972w1.setVisibility(8);
            normalUserFooterPreference.f144977z1.setVisibility(8);
            return;
        }
        normalUserFooterPreference.f144970u1.setOnClickListener(new f9(this));
        if (normalUserFooterPreference.K.u2()) {
            normalUserFooterPreference.f144970u1.setVisibility(8);
            normalUserFooterPreference.f144971v1.setVisibility(0);
            if (normalUserFooterPreference.X() || normalUserFooterPreference.K.h1().equals(nt0.w1.s()) || nt0.b2.B(normalUserFooterPreference.K.h1()) || com.tencent.mm.storage.d3.K3(normalUserFooterPreference.K.h1()) || com.tencent.mm.storage.d3.d4(normalUserFooterPreference.K.h1()) || com.tencent.mm.storage.d3.u4(normalUserFooterPreference.K.h1())) {
                normalUserFooterPreference.f144972w1.setVisibility(8);
            } else {
                normalUserFooterPreference.f144972w1.setVisibility(0);
            }
            com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
            String strH1 = normalUserFooterPreference.K.h1();
            com.tencent.mm.storage.o3 o3Var = (com.tencent.mm.storage.o3) h7VarR;
            o3Var.getClass();
            if (com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
                z16 = false;
            } else {
                StringBuilder sb6 = new StringBuilder("select count(*) from ");
                sb6.append(com.tencent.mm.storage.o3.a0(strH1));
                sb6.append(" where type & 8 !=0 and username=");
                ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
                sb6.append(xu4.a0.q(strH1));
                Cursor cursorA = ((xu4.a0) o3Var.f183662d).a(sb6.toString(), null, 2);
                z16 = cursorA.moveToFirst() && cursorA.getInt(0) > 0;
                cursorA.close();
            }
            if (z16) {
                normalUserFooterPreference.f144974x1.setVisibility(0);
                normalUserFooterPreference.M = normalUserFooterPreference.K.getSource();
            }
        } else {
            normalUserFooterPreference.f144970u1.setVisibility(0);
            normalUserFooterPreference.f144971v1.setVisibility(8);
            normalUserFooterPreference.f144976y1.setVisibility(8);
            normalUserFooterPreference.f144972w1.setVisibility(8);
        }
        if (normalUserFooterPreference.K.r2()) {
            normalUserFooterPreference.f144977z1.setVisibility(0);
        } else {
            normalUserFooterPreference.f144977z1.setVisibility(8);
        }
    }

    @Override // yf3.a9
    public void h() {
        super.h();
    }

    @Override // yf3.a9
    public void i() {
        super.i();
    }

    public void m() {
        String str;
        int i16;
        NormalUserFooterPreference normalUserFooterPreference = this.f435664f;
        if (((int) normalUserFooterPreference.K.f61774x2) == 0) {
            if (((com.tencent.mm.storage.o3) nt0.n8.b().r()).i0(normalUserFooterPreference.K) != -1) {
                normalUserFooterPreference.K = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(normalUserFooterPreference.K.h1(), true);
            }
        }
        String str2 = "";
        if (normalUserFooterPreference.Q || (i16 = normalUserFooterPreference.M) == 12) {
            long j16 = normalUserFooterPreference.R;
            String str3 = normalUserFooterPreference.S;
            if (j16 != 0 && str3 != null && !str3.equals("")) {
                rz0.v1 v1VarG = nz0.k.sa().g(normalUserFooterPreference.R);
                if (v1VarG == null) {
                    rz0.v1 v1Var = new rz0.v1();
                    v1Var.f351034e = "";
                    v1Var.f351030a = normalUserFooterPreference.R;
                    v1Var.f351040k = normalUserFooterPreference.S;
                    v1Var.f351033d = normalUserFooterPreference.K.h1();
                    v1Var.f351044o |= 1;
                    rz0.w1 w1VarSa = nz0.k.sa();
                    w1VarSa.getClass();
                    v1Var.f351046q = -1;
                    if (((int) w1VarSa.f351050d.y("qqlist", "qq", v1Var.b(), false)) != -1) {
                        w1VarSa.b(2, w1VarSa, "" + v1Var.f351030a);
                    }
                } else {
                    v1VarG.f351030a = normalUserFooterPreference.R;
                    v1VarG.f351040k = normalUserFooterPreference.S;
                    v1VarG.f351033d = normalUserFooterPreference.K.h1();
                    v1VarG.f351044o |= 1;
                    nz0.k.sa().i(normalUserFooterPreference.R, v1VarG);
                }
            }
        } else if (i16 == 58 || i16 == 59 || i16 == 60) {
            nz0.k.ga().d1(normalUserFooterPreference.K.h1(), 1, 0);
        }
        MMActivity mMActivity = normalUserFooterPreference.C1;
        String stringExtra = mMActivity.getIntent().getStringExtra("Contact_Mobile_MD5");
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Contact_full_Mobile_MD5");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (!stringExtra.equals("") || !stringExtra2.equals("")) {
            rz0.a aVarH = nz0.k.aa().h(stringExtra);
            if (aVarH == null) {
                aVarH = nz0.k.aa().h(stringExtra2);
                stringExtra = stringExtra2;
            }
            if (aVarH != null) {
                nz0.k.aa().i(stringExtra, aVarH);
            }
        }
        xp4.a aVar = new xp4.a(normalUserFooterPreference.f186180d, new g9(this));
        LinkedList linkedList = new LinkedList();
        linkedList.add(Integer.valueOf(normalUserFooterPreference.M));
        String stringExtra3 = mMActivity.getIntent().getStringExtra("source_from_user_name");
        String stringExtra4 = mMActivity.getIntent().getStringExtra("source_from_nick_name");
        aVar.f425875t = stringExtra3;
        aVar.f425876u = stringExtra4;
        aVar.f425863e = new h9(this, stringExtra3, stringExtra4);
        String stringExtra5 = mMActivity.getIntent().getStringExtra("room_name");
        String stringExtra6 = mMActivity.getIntent().getStringExtra("AntispamTicket");
        if (!TextUtils.isEmpty(stringExtra6)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "add contact case 1:%s", stringExtra6);
            aVar.m(stringExtra6);
            aVar.a(normalUserFooterPreference.K.h1(), "", linkedList);
            return;
        }
        if (TextUtils.isEmpty(stringExtra5)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "add contact case 2, %s", normalUserFooterPreference.K.f248426y1);
            aVar.m(normalUserFooterPreference.K.f248426y1);
            aVar.b(normalUserFooterPreference.K.h1(), linkedList, false, "");
            return;
        }
        if (!TextUtils.isEmpty(aVar.f425872q)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "add contact case 3, %s", normalUserFooterPreference.K.f248426y1);
            aVar.m(normalUserFooterPreference.K.f248426y1);
            aVar.a(normalUserFooterPreference.K.h1(), stringExtra5, linkedList);
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(normalUserFooterPreference.K.h1(), true);
        if (d3VarN != null && (str = d3VarN.f248426y1) != null) {
            str2 = str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "dkverify footer add:%s chat:%s ticket:%s", normalUserFooterPreference.K.h1(), stringExtra5, str2);
        if (TextUtils.isEmpty(str2)) {
            ((nt0.w6) nt0.x7.a()).a(normalUserFooterPreference.K.h1(), stringExtra5, new i9(this, aVar, stringExtra5, linkedList));
        } else {
            aVar.m(str2);
            aVar.a(normalUserFooterPreference.K.h1(), stringExtra5, linkedList);
        }
    }
}
