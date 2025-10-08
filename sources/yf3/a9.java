package yf3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import rz0.a;
import wq4.lq4;

/* loaded from: classes7.dex */
public abstract class a9 implements com.tencent.mm.modelbase.u0, op4.e {

    /* renamed from: d */
    public boolean f435373d = false;

    /* renamed from: e */
    public final /* synthetic */ NormalUserFooterPreference f435374e;

    public a9(NormalUserFooterPreference normalUserFooterPreference) {
        this.f435374e = normalUserFooterPreference;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(yf3.a9 r11) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.a9.b(yf3.a9):void");
    }

    @Override // op4.e
    public void A0(String str, int i16, lq4 lq4Var) {
        rz0.d0 d0Var;
        NormalUserFooterPreference normalUserFooterPreference = this.f435374e;
        if (i16 != 0) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(lq4Var.f404323d)) {
                tw4.e1.r(normalUserFooterPreference.C1, lq4Var.f404323d, lq4Var.f404324e);
                return;
            } else {
                MMActivity mMActivity = normalUserFooterPreference.C1;
                tw4.e1.r(mMActivity, mMActivity.getString(R.string.t1), "");
                return;
            }
        }
        if (!str.equals(normalUserFooterPreference.K.h1())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NormalUserFooterPreference", "not current contact %s,%s", normalUserFooterPreference.K.h1(), str);
            return;
        }
        int i17 = normalUserFooterPreference.M;
        if (i17 == 12) {
            rz0.v1 v1VarH = nz0.k.sa().h(str);
            if (v1VarH != null) {
                v1VarH.f351031b = 1;
                nz0.k.sa().i(v1VarH.f351030a, v1VarH);
            }
        } else if (i17 == 13) {
            a aVarG = nz0.k.aa().g(str);
            if (aVarG != null && !com.tencent.mm.sdk.platformtools.x8.K0(aVarG.f350866u)) {
                aVarG.f350860o = 1;
                nz0.k.aa().i(aVarG.e(), aVarG);
            }
        } else if (i17 != 31) {
            switch (i17) {
                case 58:
                case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                case 60:
                    nz0.k.ga().d1(str, 2, 0);
                    break;
            }
        } else {
            rz0.e0 e0VarFa = nz0.k.fa();
            e0VarFa.getClass();
            Cursor cursorA = e0VarFa.f350921d.a("select facebookfriend.fbid,facebookfriend.fbname,facebookfriend.fbimgkey,facebookfriend.status,facebookfriend.username,facebookfriend.nickname,facebookfriend.nicknamepyinitial,facebookfriend.nicknamequanpin,facebookfriend.sex,facebookfriend.personalcard,facebookfriend.province,facebookfriend.city,facebookfriend.signature,facebookfriend.alias,facebookfriend.type,facebookfriend.email from facebookfriend   where facebookfriend.username = \"" + str + "\"", null, 2);
            if (cursorA == null) {
                d0Var = null;
            } else {
                if (cursorA.moveToFirst()) {
                    d0Var = new rz0.d0();
                    d0Var.a(cursorA);
                } else {
                    d0Var = null;
                }
                cursorA.close();
            }
            if (d0Var != null) {
                d0Var.f350897d = 100;
                nz0.k.fa().e0(d0Var);
            }
        }
        if (normalUserFooterPreference.M == 9) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "add scene unkown, check the contact getsource: " + normalUserFooterPreference.K.getSource(), null);
            int source = normalUserFooterPreference.K.getSource();
            if (source == 10 || source == 13) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "delete the system contact info added by wechat", null);
            }
        }
        if (normalUserFooterPreference.N == 0) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(intent, normalUserFooterPreference.f186180d);
        } else {
            MMActivity mMActivity2 = normalUserFooterPreference.C1;
            mMActivity2.setResult(-1, mMActivity2.getIntent().putExtra("_delete_ok_", true));
            ((Activity) normalUserFooterPreference.f186180d).finish();
        }
    }

    public final void a(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NormalUserFooterPreference", "mod stranger remark, username is null", null);
            return;
        }
        Intent intent = new Intent();
        NormalUserFooterPreference normalUserFooterPreference = this.f435374e;
        intent.putExtra("Contact_Scene", normalUserFooterPreference.M);
        intent.putExtra("Contact_mode_name_type", 0);
        intent.putExtra("Contact_ModStrangerRemark", true);
        intent.putExtra("Contact_User", normalUserFooterPreference.K.h1());
        intent.putExtra("Contact_Nick", normalUserFooterPreference.K.S0());
        intent.putExtra("Contact_RemarkName", normalUserFooterPreference.K.F0());
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.v(intent, normalUserFooterPreference.f186180d);
    }

    public void c() throws Throwable {
        String strAa;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        NormalUserFooterPreference normalUserFooterPreference = this.f435374e;
        g0Var.c(14553, 2, 2, normalUserFooterPreference.K.h1());
        String strH1 = normalUserFooterPreference.K.h1();
        if (nt0.b2.K(strH1)) {
            normalUserFooterPreference.K.s3();
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.l(strH1, true));
            ((com.tencent.mm.storage.o3) nt0.n8.b().r()).k(strH1);
            ((com.tencent.mm.storage.f2) nt0.n8.b().m()).x0(strH1);
            return;
        }
        this.f435373d = false;
        Context context = normalUserFooterPreference.f186180d;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), normalUserFooterPreference.f186180d.getString(R.string.zq), true, true, new l8(this));
        if (this.f435373d) {
            strAa = null;
        } else {
            strAa = ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).aa(normalUserFooterPreference.K.h1());
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
            d(strH1);
            return;
        }
        r3VarP.dismiss();
        Context context2 = normalUserFooterPreference.f186180d;
        tw4.e1.K(context2, false, context2.getString(R.string.kl3, strAa), null, normalUserFooterPreference.f186180d.getString(R.string.fs8), normalUserFooterPreference.f186180d.getString(R.string.boj), new m8(this), new n8(this, r3VarP, strH1), -1, R.color.ch);
    }

    public final void d(String str) {
        this.f435374e.K.s3();
        if (com.tencent.mm.storage.d3.d4(str)) {
            ((lo.h) ((r53.p3) bv4.n0.c(r53.p3.class))).aa(str);
            ((nt0.w6) nt0.x7.a()).d(str);
        } else {
            ti1.n nVar = (ti1.n) ((op4.g) rg0.j1.s(op4.g.class));
            nVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeleteContactService", "delete contact %s", str);
            nVar.a(str, true);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r10 = this;
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference r1 = r10.f435374e
            int r2 = r1.M
            r3 = 45
            r4 = 1
            java.lang.String r5 = "k_outside_expose_proof_item_list"
            if (r2 == r4) goto L98
            r6 = 2
            if (r2 == r6) goto L98
            r7 = 3
            if (r2 == r7) goto L98
            r8 = 9
            r9 = 35
            if (r2 == r8) goto La6
            r8 = 18
            if (r2 == r8) goto L84
            switch(r2) {
                case 12: goto L98;
                case 13: goto L98;
                case 14: goto La6;
                default: goto L23;
            }
        L23:
            switch(r2) {
                case 22: goto L70;
                case 23: goto L70;
                case 24: goto L70;
                case 25: goto L3b;
                case 26: goto L70;
                case 27: goto L70;
                case 28: goto L70;
                case 29: goto L70;
                case 30: goto L2b;
                default: goto L26;
            }
        L26:
            switch(r2) {
                case 58: goto L98;
                case 59: goto L98;
                case 60: goto L98;
                default: goto L29;
            }
        L29:
            goto La6
        L2b:
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.h1()
            r9 = 7
            java.util.ArrayList r2 = yv0.a.b(r9, r2)
            r0.putStringArrayListExtra(r5, r2)
            goto La6
        L3b:
            boolean r2 = r1.P
            if (r2 == 0) goto L41
            r4 = 6
            goto L42
        L41:
            r4 = 5
        L42:
            r9 = r4
            if (r2 == 0) goto L53
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.h1()
            java.util.ArrayList r2 = yv0.a.b(r9, r2)
            r0.putExtra(r5, r2)
            goto La6
        L53:
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.D2
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L62
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.D2
            goto L68
        L62:
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.h1()
        L68:
            java.util.ArrayList r2 = yv0.a.a(r2)
            r0.putExtra(r5, r2)
            goto La6
        L70:
            boolean r2 = r1.P
            if (r2 == 0) goto L75
            r7 = 4
        L75:
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.h1()
            java.util.ArrayList r2 = yv0.a.d(r2)
            r0.putStringArrayListExtra(r5, r2)
            r9 = r7
            goto La6
        L84:
            boolean r2 = r1.P
            if (r2 == 0) goto L89
            r4 = r6
        L89:
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.h1()
            java.util.ArrayList r2 = yv0.a.c(r2)
            r0.putStringArrayListExtra(r5, r2)
            r9 = r4
            goto La6
        L98:
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.h1()
            java.util.ArrayList r2 = yv0.a.b(r3, r2)
            r0.putExtra(r5, r2)
            r9 = r3
        La6:
            com.tencent.mm.storage.d3 r2 = r1.K
            boolean r2 = r2.u2()
            if (r2 != 0) goto Laf
            goto Lb0
        Laf:
            r3 = r9
        Lb0:
            com.tencent.mm.storage.d3 r2 = r1.K
            java.lang.String r2 = r2.h1()
            java.lang.String r4 = "k_username"
            r0.putExtra(r4, r2)
            java.lang.String r2 = "showShare"
            r4 = 0
            r0.putExtra(r2, r4)
            java.lang.String r2 = com.tencent.mm.ui.p2.f196340a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r2 = java.lang.String.format(r2, r3)
            java.lang.String r3 = "rawUrl"
            r0.putExtra(r3, r2)
            com.tencent.mm.ui.MMActivity r1 = r1.C1
            r2 = 0
            java.lang.String r3 = "webview"
            java.lang.String r4 = ".ui.tools.WebViewUI"
            oq4.l.j(r1, r3, r4, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.a9.e():void");
    }

    public abstract void f();

    public void g() {
        NormalUserFooterPreference normalUserFooterPreference = this.f435374e;
        if (normalUserFooterPreference.U) {
            normalUserFooterPreference.C1.showOptionMenu(false);
            return;
        }
        if (nt0.w1.s().equals(normalUserFooterPreference.K.h1())) {
            return;
        }
        if (!normalUserFooterPreference.K.u2()) {
            k(false, false);
        } else {
            if (com.tencent.mm.storage.d3.K3(normalUserFooterPreference.K.h1())) {
                return;
            }
            j();
        }
    }

    public void h() {
        f();
        g();
        NormalUserFooterPreference normalUserFooterPreference = this.f435374e;
        normalUserFooterPreference.f144971v1.setOnClickListener(new u8(this));
        normalUserFooterPreference.f144976y1.setOnClickListener(new v8(this));
        normalUserFooterPreference.f144972w1.setOnClickListener(new w8(this));
        normalUserFooterPreference.f144966q1.setOnClickListener(new x8(this));
        normalUserFooterPreference.f144968s1.setOnClickListener(new y8(this));
        normalUserFooterPreference.f144974x1.setOnClickListener(new z8(this));
        ((ArrayList) ((ti1.n) ((op4.g) rg0.j1.s(op4.g.class))).f364719d).add(this);
    }

    public void i() {
        ((ti1.n) ((op4.g) rg0.j1.s(op4.g.class))).c(this);
    }

    public void j() {
        this.f435374e.C1.addIconOptionMenu(0, R.raw.icons_outlined_more, new o8(this));
    }

    public void k(boolean z16, boolean z17) {
        if (z16 && z17) {
            return;
        }
        this.f435374e.C1.addIconOptionMenu(0, R.raw.icons_outlined_more, new t8(this, z16, z17));
    }

    public final void l() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f435374e.C1, 1, false);
        i1Var.f198461i = new i8(this);
        i1Var.U1 = true;
        i1Var.P1 = true;
        i1Var.f198469q = new j8(this);
        i1Var.u();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
    }
}
