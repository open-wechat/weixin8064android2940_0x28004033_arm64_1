package yy1;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import nt0.h0;
import nt0.n8;
import oq4.l;
import vj.p;
import vj.s6;
import vr.v1;
import wq4.sj5;
import wq4.uj5;
import yy0.j1;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    public static Map f440523d;

    /* renamed from: a, reason: collision with root package name */
    public final String f440524a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f440525b;

    /* renamed from: c, reason: collision with root package name */
    public final u0 f440526c = new b(this);

    public d(Context context, String str, boolean z16) {
        this.f440524a = "";
        this.f440525b = null;
        this.f440525b = context;
        this.f440524a = str;
    }

    public static void a(d dVar, uj5 uj5Var) {
        dVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("add_more_friend_search_scene", 3);
        if (uj5Var != null) {
            try {
                intent.putExtra("result", uj5Var.toByteArray());
            } catch (IOException e16) {
                m2.e("MicroMsg.RedirectToChattingByPhoneHelper", "hy: IOException: %s", e16.toString());
            }
        }
        m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: more than one contact is resolved. starting to ContactSearchResultUI", null);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.k(intent, dVar.f440525b);
    }

    public final void b(String str, c cVar) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: username is null when put to cache", null);
            return;
        }
        if (f440523d == null) {
            f440523d = new HashMap();
        }
        f440523d.put(str, cVar);
    }

    public final int c(String str, uj5 uj5Var, sj5 sj5Var) {
        if (this.f440525b == null) {
            m2.s("MicroMsg.RedirectToChattingByPhoneHelper", "hy: error param. start redirect param error: context is null", null);
            return -1;
        }
        if (!x8.K0(str) && ((o3) n8.b().r()).h(str)) {
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: is friend. direct to chatting", null);
            d(str);
            return 0;
        }
        if (uj5Var != null) {
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: direct via searchResp", null);
            f(uj5Var);
            return 1;
        }
        if (sj5Var == null) {
            m2.e("MicroMsg.RedirectToChattingByPhoneHelper", "hy: no matching for starting redirect", null);
            return -1;
        }
        m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: direct via SearchContactItem", null);
        e(sj5Var);
        return 1;
    }

    public final void d(String str) {
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str);
        intent.putExtra("finish_direct", false);
        l.u(this.f440525b, ".ui.chatting.ChattingUI", intent, null);
    }

    public final void e(sj5 sj5Var) {
        if (sj5Var == null) {
            m2.e("MicroMsg.RedirectToChattingByPhoneHelper", "hy: start to profile failed: item or context is null", null);
            return;
        }
        String strG = j1.g(sj5Var.f409907d);
        if (x8.K0(strG)) {
            m2.e("MicroMsg.RedirectToChattingByPhoneHelper", "hy: start failed: no user name", null);
            return;
        }
        b(this.f440524a, new c(this, j1.g(sj5Var.f409907d), null, sj5Var));
        if (((o3) n8.b().r()).h(strG)) {
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: search item is friend. start to chatting", null);
            d(strG);
        } else {
            Intent intent = new Intent();
            ((h0) ((s6) n0.c(s6.class))).aa(intent, sj5Var, 15);
            intent.putExtra("add_more_friend_search_scene", 2);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.i(intent, this.f440525b);
        }
    }

    public final void f(uj5 uj5Var) {
        if (uj5Var == null) {
            m2.e("MicroMsg.RedirectToChattingByPhoneHelper", "hy: start to profile failed: resp or context is null", null);
            return;
        }
        String strG = j1.g(uj5Var.f411670d);
        if (x8.K0(strG)) {
            m2.e("MicroMsg.RedirectToChattingByPhoneHelper", "hy: start failed: no user name", null);
            return;
        }
        b(this.f440524a, new c(this, j1.g(uj5Var.f411670d), uj5Var, null));
        if (((o3) n8.b().r()).h(strG)) {
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: search response is friend. start to chatting", null);
            d(strG);
        } else {
            Intent intent = new Intent();
            p.a(intent, uj5Var, 15);
            intent.putExtra("add_more_friend_search_scene", 2);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.i(intent, this.f440525b);
        }
    }
}
