package zl4;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.pluginsdk.ui.span.j1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import tl4.n0;

/* loaded from: classes13.dex */
public class f0 extends a {

    /* renamed from: f */
    public final WXRTEditText f446206f;

    public f0(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        WXRTEditText wXRTEditText = (WXRTEditText) view.findViewById(R.id.m8b);
        this.f446206f = wXRTEditText;
        if (n0Var.f365683q != 2 || !this.f446193d.f365684r) {
            wXRTEditText.setKeyListener(null);
            wXRTEditText.setFocusable(false);
            wXRTEditText.setClickable(true);
        }
        wXRTEditText.F = this;
        wXRTEditText.setEditTextType(0);
        this.f446193d.k(wXRTEditText);
        wXRTEditText.getViewTreeObserver().addOnGlobalLayoutListener(new c0(this));
    }

    @Override // zl4.a
    public int h() {
        return 1;
    }

    @Override // zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        long jP0;
        String strV0;
        Bundle bundleA;
        WXRTEditText wXRTEditText = this.f446206f;
        wXRTEditText.setPosInDataList(i16);
        pl4.i iVar = (pl4.i) cVar;
        iVar.f328360f = wXRTEditText;
        iVar.f328358d = null;
        iVar.f328359e = null;
        tl4.d dVar = this.f446194e;
        pl4.c cVarL = dVar.l(i16 - 1);
        int i18 = 0;
        if (cVarL != null && cVarL.c() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) wXRTEditText.getLayoutParams();
            layoutParams.topMargin = 0;
            wXRTEditText.setLayoutParams(layoutParams);
        }
        pl4.c cVarL2 = dVar.l(i16 + 1);
        if (cVarL2 != null && cVarL2.c() == 1) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) wXRTEditText.getLayoutParams();
            layoutParams2.bottomMargin = 0;
            wXRTEditText.setLayoutParams(layoutParams2);
        }
        n0 n0Var = this.f446193d;
        int i19 = n0Var.f365683q;
        if (i19 == 1) {
            i8 i8VarCh = sn0.g0.ch(n0Var.f365669c, n0Var.f365668b);
            if (i8VarCh != null) {
                strV0 = i8VarCh.V0();
                jP0 = i8VarCh.P0();
            } else {
                jP0 = 0;
                strV0 = null;
            }
            if (n0Var.f365667a) {
                bundleA = j1.f180785q.a(strV0 != null ? vt0.d.a(strV0) : -1);
            } else {
                bundleA = j1.f180784p.a(strV0 != null ? vt0.d.a(strV0) : -1);
            }
            bundleA.putInt("geta8key_scene", 73);
            bundleA.putLong("msgSvrId", jP0);
            bundleA.putString("msgUsername", n0Var.f365670d);
            bundleA.putInt("KMsgType", 49);
            bundleA.putString("geta8key_username", n0Var.f365669c);
        } else if (i19 == 2) {
            bundleA = j1.f180783o.a(-1);
        } else if (i19 != 4) {
            bundleA = null;
        } else {
            bundleA = j1.f180786r.a(-1);
            bundleA.putString("serverMsgID", n0Var.f365671e);
            bundleA.putInt("geta8key_scene", 97);
            bundleA.putString("msgUsername", n0Var.f365672f);
            bundleA.putString("geta8key_username", n0Var.f365672f);
        }
        if (n0Var.f365683q == 2 && n0Var.f365684r) {
            x3.h(new e0(this, iVar, bundleA));
        } else {
            wXRTEditText.setRichTextEditing(iVar.f328407s);
            x90.r rVar = com.tencent.mm.pluginsdk.ui.span.a0.f180720c;
            int i26 = n0Var.f365683q;
            if (i26 == 2) {
                i18 = 9;
            } else if (i26 == 1) {
                i18 = 8;
            }
            com.tencent.mm.pluginsdk.ui.span.a0.q(wXRTEditText, bundleA, rVar, i18);
        }
        m2.j("MicroMsg.Note.NoteTextItemHolder", "TextItemHolder position is " + getLayoutPosition(), null);
    }
}
