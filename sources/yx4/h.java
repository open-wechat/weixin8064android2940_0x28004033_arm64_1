package yx4;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.k8;
import dz0.ua;
import nt0.n8;
import s53.e0;
import vj.a8;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f440288d;

    /* renamed from: e */
    public final /* synthetic */ String f440289e;

    public h(o oVar, String str) {
        this.f440288d = oVar;
        this.f440289e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0 e0VarV = n8.b().v();
        o oVar = this.f440288d;
        String str = oVar.f440301b;
        k8 k8Var = (k8) e0VarV;
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM ");
        sb6.append(k8Var.ya(str));
        sb6.append(" WHERE talker= '");
        x8.n(str);
        sb6.append(str);
        sb6.append("' AND type IN (3,39,13)");
        Cursor cursorA = k8Var.f183579r.a(sb6.toString(), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        StringBuilder sb7 = new StringBuilder("reportExpose >> ");
        sb7.append(i16);
        sb7.append(", ");
        String sugTextList = this.f440289e;
        sb7.append(sugTextList);
        m2.j("MicroMsg.MediaHistoryQueryHeaderUI", sb7.toString(), null);
        a8 a8Var = (a8) n0.c(a8.class);
        String userName = oVar.f440301b;
        int i17 = oVar.f440302c;
        ((ua) a8Var).getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(sugTextList, "sugTextList");
        fs4.k.f233220b = userName;
        fs4.k.f233222d = i17;
        fs4.k.f233223e = sugTextList;
        fs4.k.f233226h = i16;
        ((ua) ((a8) n0.c(a8.class))).fa(1);
    }
}
